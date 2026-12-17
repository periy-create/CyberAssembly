package model;

import java.util.concurrent.Semaphore;

public class TaulerRegistre {
    private final Semaphore mutex = new Semaphore(1, true);
    private volatile int certificats = 0;

    public void signar(int idRobot) throws InterruptedException {
        mutex.acquire();
        try {
            // Secció crítica: només un robot signa alhora
            certificats++;
            System.out.println("   Robot " + idRobot + " signa certificat #" + certificats);
            Thread.sleep(100);
        } finally {
            mutex.release();
        }
    }

    public int getCertificats() {
        return certificats;
    }
}