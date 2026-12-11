// Exercício 02: cria MAX_THREADS threads e mostra o ID de cada uma
#include <pthread.h>
#include <stdio.h>

#define MAX_THREADS 5

void *exercicio02(void *arg)
{
    (void) arg;
    printf("Nova thread criada. TID = %lu\n", (unsigned long) pthread_self());
    return NULL;
}

int main(void)
{
    pthread_t threads[MAX_THREADS];

    for (int i = 0; i < MAX_THREADS; i++)
        pthread_create(&threads[i], NULL, exercicio02, NULL); // exercicio02 é a rotina da thread

    printf("main thread aguarda a finalização de todas as worker threads antes de terminar...\n");
    for (int i = 0; i < MAX_THREADS; i++)
        pthread_join(threads[i], NULL);

    return 0;
}
