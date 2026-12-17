package tasks;

import model.CentralSoldadura;
import model.CintaTransportadora;
import model.SupervisorCentral;
import model.TaulerRegistre;
import java.util.concurrent.atomic.AtomicInteger;

public class RobotTask implements Runnable {
    private final int id;
    private final CintaTransportadora cinta;
    private final CentralSoldadura central;
    private final TaulerRegistre tauler;
    private final SupervisorCentral supervisor;
    private static final AtomicInteger cotxesFinalitzats = new AtomicInteger(0);
    private volatile String estat = "INICIANT";

    public RobotTask(int id, CintaTransportadora cinta, CentralSoldadura central,
                     TaulerRegistre tauler, SupervisorCentral supervisor) {
        this.id = id;
        this.cinta = cinta;
        this.central = central;
        this.tauler = tauler;
        this.supervisor = supervisor;
    }

    @Override
    public void run() {
        try {
            while (!Thread.currentThread().isInterrupted()) {
                if (supervisor.isAlerta()) {
                    estat = "PAUSAT (alerta)";
                }
                supervisor.esperarSiAlerta();

                estat = "ESPERA BATERIA";
                int bateria = cinta.agafar();

                estat = "ESPERA ESTACIO (bat. " + bateria + ")";
                int estacio = central.entrar();
                try {
                    estat = "SOLDANT (est. " + estacio + ", bat. " + bateria + ")";
                    Thread.sleep(500 + (int) (Math.random() * 500));
                } finally {
                    central.sortir(estacio);
                }

                estat = "ESPERA TAULER";
                tauler.signar(id);

                cotxesFinalitzats.incrementAndGet();
                estat = "COTXE FINALITZAT";
            }
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        } finally {
            estat = "ATURAT";
        }
    }

    public String getEstat() { return estat; }
    public int getId() { return id; }
    public static int getCotxesFinalitzats() { return cotxesFinalitzats.get(); }
}