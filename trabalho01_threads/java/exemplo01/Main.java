package exemplo01;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;

public class Main {
    private static final int TOTAL = 121;

    public static void main(String[] args) throws InterruptedException {
        ExecutorService executor = Executors.newFixedThreadPool(2);
        IBuffer sharedLocation = new Buffer();

        // escritor e leitor trocam a mesma quantidade de valores, então ambos terminam
        executor.submit(new Leitor(sharedLocation, TOTAL));
        executor.submit(new Escritor(sharedLocation, TOTAL));

        executor.shutdown();
        if (!executor.awaitTermination(1, TimeUnit.MINUTES)) {
            System.err.println("Timeout: forçando o encerramento das threads.");
            executor.shutdownNow();
        }
    }
}
