package exemplo01;

public class Leitor implements Runnable {
    private final IBuffer sharedLocation;
    private final int total;

    public Leitor(IBuffer shared, int total) {
        this.sharedLocation = shared;
        this.total = total;
    }

    @Override
    public void run() {
        for (int x = 0; x < total; x++) {
            sharedLocation.ler();
        }
    }
}
