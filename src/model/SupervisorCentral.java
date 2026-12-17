package model;

public class SupervisorCentral {
    private boolean alerta = false;

    public synchronized void esperarSiAlerta() throws InterruptedException {
        while (alerta) {
            wait();
        }
    }

    public synchronized void activarAlerta() {
        alerta = true;
    }

    public synchronized void resoldreAlerta() {
        alerta = false;
        notifyAll();
    }

    public synchronized boolean isAlerta() {
        return alerta;
    }
}