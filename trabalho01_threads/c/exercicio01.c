// Exercício 01: cria uma thread e mostra o seu ID
#include <pthread.h>
#include <stdio.h>

void *exercicio01(void *arg)
{
    (void) arg;
    printf("Nova thread criada. TID = %lu\n", (unsigned long) pthread_self());
    return NULL;
}

int main(void)
{
    pthread_t thread;

    printf("A criar uma nova thread\n");
    int ret = pthread_create(&thread, NULL, exercicio01, NULL);
    printf("pthread_create: %d\n", ret);
    if (ret != 0)
        return 1;

    pthread_join(thread, NULL);
    return 0;
}
