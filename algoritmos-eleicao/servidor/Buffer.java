package servidor;

public class Buffer {
    private int conteudo;
    private boolean disponivel;

    public synchronized void set(int idProdutor, int valor) throws InterruptedException {
        while (disponivel) {
            System.out.println("-----Produtor #" + idProdutor + " esperando...");
            wait();
        }
        conteudo = valor;
        System.out.println("-----Produtor #" + idProdutor + " colocou " + conteudo);
        disponivel = true;
        notifyAll();
    }

    public synchronized int get(int idConsumidor) throws InterruptedException {
        while (!disponivel) {
            System.out.println("-----Consumidor #" + idConsumidor + " esperando...");
            wait();
        }
        System.out.println("-----Consumidor #" + idConsumidor + " consumiu: " + conteudo);
        disponivel = false;
        notifyAll();
        return conteudo;
    }
}
