package tasks;

import model.CintaTransportadora;
import java.util.concurrent.atomic.AtomicInteger;

public class AGVTask implements Runnable {
    private final int id;
    private final CintaTransportadora cinta;
    private static final AtomicInteger comptadorBateries = new AtomicInteger(0);

    public AGVTask(int id, CintaTransportadora cinta) {
        this.id = id;
        this.cinta = cinta;
    }

    @Override
    public void run() {
        try {
            while (!Thread.currentThread().isInterrupted()) {
                Thread.sleep(200 + (int) (Math.random() * 300)); // fabricar
                int bateria = comptadorBateries.incrementAndGet();
                cinta.dipositar(bateria);
            }
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }

    public static int getTotalBateries() {
        return comptadorBateries.get();
    }
}