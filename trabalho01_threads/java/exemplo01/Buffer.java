package exemplo01;

// Buffer de uma posição compartilhado entre Escritor (produtor) e Leitor (consumidor)
public class Buffer implements IBuffer {
    private int buffer = 0;
    private boolean occupied = false;

    @Override
    public synchronized void escrever(int value) {
        while (occupied) {
            try {
                wait();
            } catch (InterruptedException exception) {
                Thread.currentThread().interrupt();
                return;
            }
        }
        this.buffer = value;
        occupied = true;
        System.out.println("ESCREVEU " + buffer);
        notifyAll();
    }

    @Override
    public synchronized int ler() {
        while (!occupied) {
            try {
                wait();
            } catch (InterruptedException exception) {
                Thread.currentThread().interrupt();
                return -1;
            }
        }
        int value = buffer;
        System.out.println("LEU " + value);
        occupied = false;
        notifyAll();
        return value;
    }
}
