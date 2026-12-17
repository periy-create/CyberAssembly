package model;

import java.util.concurrent.Semaphore;

public class CentralSoldadura {
    private final Semaphore places;
    private final boolean[] ocupada;

    public CentralSoldadura(int n) {
        this.places = new Semaphore(n, true);
        this.ocupada = new boolean[n];
    }

    public int entrar() throws InterruptedException {
        places.acquire();
        synchronized (ocupada) {
            for (int i = 0; i < ocupada.length; i++) {
                if (!ocupada[i]) {
                    ocupada[i] = true;
                    return i;
                }
            }
        }
        throw new IllegalStateException("Inconsistència: sense estació lliure");
    }

    public void sortir(int estacio) {
        synchronized (ocupada) {
            ocupada[estacio] = false;
        }
        places.release();
    }

    public int getOcupades() {
        synchronized (ocupada) {
            int count = 0;
            for (boolean o : ocupada) {
                if (o) count++;
            }
            return count;
        }
    }

    public int getTotal() {
        return ocupada.length;
    }
}