// Exercício 03: MAX_THREADS threads incrementam um contador global compartilhado
#include <pthread.h>
#include <stdio.h>

#define MAX_THREADS 5

unsigned long contador_global = 0;
pthread_mutex_t mutex = PTHREAD_MUTEX_INITIALIZER;

void *exercicio03(void *arg)
{
    (void) arg;
    unsigned long tid = (unsigned long) pthread_self();
    printf("Nova thread criada. TID = %lu\n", tid);

    // seção crítica: sem o mutex, as threads podem sobrescrever a soma umas das outras
    pthread_mutex_lock(&mutex);
    contador_global = contador_global + tid;
    printf("contador_global + tid = %lu\n", contador_global);
    pthread_mutex_unlock(&mutex);

    return NULL;
}

int main(void)
{
    pthread_t threads[MAX_THREADS];

    for (int i = 0; i < MAX_THREADS; i++)
        pthread_create(&threads[i], NULL, exercicio03, NULL); // exercicio03 é a rotina da thread

    printf("main thread aguarda a finalização de todas as worker threads antes de terminar...\n");
    for (int i = 0; i < MAX_THREADS; i++)
        pthread_join(threads[i], NULL);

    printf("contador_global final = %lu\n", contador_global);
    return 0;
}
