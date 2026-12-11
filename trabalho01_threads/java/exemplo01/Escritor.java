package exemplo01;

public class Escritor implements Runnable {
    private final IBuffer sharedLocation;
    private final int total;

    public Escritor(IBuffer shared, int total) {
        this.sharedLocation = shared;
        this.total = total;
    }

    @Override
    public void run() {
        for (int z = 0; z < total; z++) {
            sharedLocation.escrever(z);
        }
    }
}
