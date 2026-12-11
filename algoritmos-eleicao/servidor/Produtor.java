package servidor;

public class Produtor extends Thread {
    private final int idProdutor;
    private final Buffer pilha;
    private final int producaoTotal;

    public Produtor(int id, Buffer p, int producaoTotal) {
        idProdutor = id;
        pilha = p;
        this.producaoTotal = producaoTotal;
    }

    @Override
    public void run() {
        try {
            for (int i = 0; i < producaoTotal; i++) {
                pilha.set(idProdutor, i);
            }
            System.out.println("-----Produtor #" + idProdutor + " concluido!");
        } catch (InterruptedException e) {
            System.out.println("-----Produtor #" + idProdutor + " interrompido.");
        }
    }
}
