package tasks;

import model.SupervisorCentral;

public class SupervisorTask implements Runnable {
    private final SupervisorCentral supervisor;

    public SupervisorTask(SupervisorCentral supervisor) {
        this.supervisor = supervisor;
    }

    @Override
    public void run() {
        try {
            while (!Thread.currentThread().isInterrupted()) {
                Thread.sleep(4000 + (int) (Math.random() * 4000)); // temps normal
                supervisor.activarAlerta();
                Thread.sleep(2000 + (int) (Math.random() * 1500)); // alerta activa
                supervisor.resoldreAlerta();
            }
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        } finally {
            supervisor.resoldreAlerta(); // no deixar robots penjats en acabar
        }
    }
}