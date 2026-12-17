package model;

import java.util.LinkedList;
import java.util.Queue;
import java.util.concurrent.locks.Condition;
import java.util.concurrent.locks.ReentrantLock;

public class CintaTransportadora {
    private final Queue<Integer> baterias = new LinkedList<>();
    private final int capacitat;
    private final ReentrantLock lock = new ReentrantLock();
    private final Condition cintaNoPlena = lock.newCondition();
    private final Condition cintaNoBuida = lock.newCondition();

    public CintaTransportadora(int capacitat) {
        this.capacitat = capacitat;
    }

    public void dipositar(int bateria) throws InterruptedException {
        lock.lock();
        try {
            while (baterias.size() == capacitat) {
                cintaNoPlena.await();
            }
            baterias.add(bateria);
            cintaNoBuida.signal();
        } finally {
            lock.unlock();
        }
    }

    public int agafar() throws InterruptedException {
        lock.lock();
        try {
            while (baterias.isEmpty()) {
                cintaNoBuida.await();
            }
            int b = baterias.poll();
            cintaNoPlena.signal();
            return b;
        } finally {
            lock.unlock();
        }
    }

    public int getSize() {
        lock.lock();
        try {
            return baterias.size();
        } finally {
            lock.unlock();
        }
    }

    public int getCapacitat() {
        return capacitat;
    }
}