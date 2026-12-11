/* Lab 2 (OpenCL): subtração de dois arrays na GPU, c[i] = a[i] - b[i] */
#define CL_TARGET_OPENCL_VERSION 120
#define CL_USE_DEPRECATED_OPENCL_1_2_APIS
#include <stdio.h>
#include <stdlib.h>
#ifdef __APPLE__
#include <OpenCL/cl.h>
#else
#include <CL/cl.h>
#endif
#define ARRAY_LENGTH 1000

/* Encerra o programa se uma chamada OpenCL retornar erro */
#define CHECK(err, msg) \
	do { \
		if ((err) != CL_SUCCESS) { \
			fprintf(stderr, "Erro OpenCL %d em %s\n", (int) (err), (msg)); \
			exit(EXIT_FAILURE); \
		} \
	} while (0)

int main(void)
{
	/* Variáveis para armazenamento de referências a
	objetos OpenCL */
	cl_platform_id platformId;
	cl_device_id deviceId;
	cl_context context;
	cl_command_queue queue;
	cl_program program;
	cl_kernel kernel;
	cl_mem bufA;
	cl_mem bufB;
	cl_mem bufC;

	/* Variáveis diversas da aplicação */
	int* hostA;
	int* hostB;
	int* hostC;
	size_t globalSize[1] = { ARRAY_LENGTH };
	int i;
	cl_int err;

	/* Código-fonte do kernel */
	const char* source =
	"__kernel void ArrayDiff( \
	__global const int* a, \
	__global const int* b, \
	__global int* c) \
	{ \
	int id = get_global_id(0); \
	c[id] = a[id] - b[id]; \
	}";

	/* Obtenção de identificadores de plataforma
	e dispositivo. Será solicitada uma GPU. */
	err = clGetPlatformIDs(1, &platformId, NULL);
	CHECK(err, "clGetPlatformIDs");
	err = clGetDeviceIDs(platformId, CL_DEVICE_TYPE_GPU,
	1, &deviceId, NULL);
	if (err == CL_DEVICE_NOT_FOUND)
	{
		/* Sem GPU disponível: usa o dispositivo padrão (ex.: CPU) */
		fprintf(stderr, "GPU não encontrada, usando o dispositivo padrão.\n");
		err = clGetDeviceIDs(platformId, CL_DEVICE_TYPE_DEFAULT,
		1, &deviceId, NULL);
	}
	CHECK(err, "clGetDeviceIDs");

	/* Criação do contexto */
	context = clCreateContext(0, 1, &deviceId,
	NULL, NULL, &err);
	CHECK(err, "clCreateContext");

	/* Criação da fila de comandos para o
	dispositivo encontrado */
	queue = clCreateCommandQueue(context, deviceId,
	0, &err);
	CHECK(err, "clCreateCommandQueue");

	/* Criação do objeto de programa a partir do
	código-fonte armazenado na string source */
	program = clCreateProgramWithSource(context, 1, &source,
	NULL, &err);
	CHECK(err, "clCreateProgramWithSource");

	/* Compilação do programa para todos os
	dispositivos do contexto */
	err = clBuildProgram(program, 0, NULL, NULL, NULL, NULL);
	if (err != CL_SUCCESS)
	{
		/* Mostra o log de compilação do kernel */
		char buildLog[4096];
		clGetProgramBuildInfo(program, deviceId, CL_PROGRAM_BUILD_LOG,
		sizeof(buildLog), buildLog, NULL);
		fprintf(stderr, "%s\n", buildLog);
	}
	CHECK(err, "clBuildProgram");

	/* Obtenção de um kernel a partir do
	programa compilado */
	kernel = clCreateKernel(program, "ArrayDiff", &err);
	CHECK(err, "clCreateKernel");

	/* Alocação e inicialização dos arrays no hospedeiro */
	hostA = (int*) malloc(ARRAY_LENGTH * sizeof(int));
	hostB = (int*) malloc(ARRAY_LENGTH * sizeof(int));
	hostC = (int*) malloc(ARRAY_LENGTH * sizeof(int));
	if (hostA == NULL || hostB == NULL || hostC == NULL)
	{
		fprintf(stderr, "Falha ao alocar memória no hospedeiro\n");
		return EXIT_FAILURE;
	}
	for (i = 0; i < ARRAY_LENGTH; ++i)
	{
	hostA[i] = rand() % 101 - 50;
	hostB[i] = rand() % 101 - 50;
	}

	/* Criação dos objetos de memória para comunicação com
	a memória global do dispositivo encontrado */
	bufA = clCreateBuffer(context, CL_MEM_READ_ONLY,
	ARRAY_LENGTH * sizeof(int), NULL, &err);
	CHECK(err, "clCreateBuffer(bufA)");
	bufB = clCreateBuffer(context, CL_MEM_READ_ONLY,
	ARRAY_LENGTH * sizeof(int), NULL, &err);
	CHECK(err, "clCreateBuffer(bufB)");
	bufC = clCreateBuffer(context, CL_MEM_WRITE_ONLY,
	ARRAY_LENGTH * sizeof(int), NULL, &err);
	CHECK(err, "clCreateBuffer(bufC)");

	/* Transferência dos arrays de entrada para a memória
	do dispositivo */
	err = clEnqueueWriteBuffer(queue, bufA, CL_TRUE, 0,
	ARRAY_LENGTH * sizeof(int), hostA, 0,
	NULL, NULL);
	CHECK(err, "clEnqueueWriteBuffer(bufA)");
	err = clEnqueueWriteBuffer(queue, bufB, CL_TRUE, 0,
	ARRAY_LENGTH * sizeof(int), hostB, 0,
	NULL, NULL);
	CHECK(err, "clEnqueueWriteBuffer(bufB)");

	/* Configuração dos argumentos do kernel */
	err = clSetKernelArg(kernel, 0, sizeof(cl_mem), &bufA);
	err |= clSetKernelArg(kernel, 1, sizeof(cl_mem), &bufB);
	err |= clSetKernelArg(kernel, 2, sizeof(cl_mem), &bufC);
	CHECK(err, "clSetKernelArg");

	/* Envio do kernel para execução no dispositivo */
	err = clEnqueueNDRangeKernel(queue, kernel, 1, NULL,
	globalSize, NULL, 0, NULL, NULL);
	CHECK(err, "clEnqueueNDRangeKernel");

	/* Sincronização (bloqueia hospedeiro até término da
	execução do kernel) */
	clFinish(queue);

	/* Transferência dos resultados da computação para a
	memória do hospedeiro */
	err = clEnqueueReadBuffer(queue, bufC, CL_TRUE, 0,
	ARRAY_LENGTH * sizeof(int), hostC, 0,
	NULL, NULL);
	CHECK(err, "clEnqueueReadBuffer");

	/* Impressão dos resultados na saída padrão */
	for (i = 0; i < ARRAY_LENGTH; ++i)
	printf("%d - %d = %d\n", hostA[i], hostB[i], hostC[i]);

	/* Liberação de recursos e encerramento da aplicação */
	clReleaseMemObject(bufA);
	clReleaseMemObject(bufB);
	clReleaseMemObject(bufC);
	clReleaseKernel(kernel);
	clReleaseProgram(program);
	clReleaseCommandQueue(queue);
	clReleaseContext(context);
	free(hostA);
	free(hostB);
	free(hostC);
	return 0;
}
