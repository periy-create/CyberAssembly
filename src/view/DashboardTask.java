package view;

import model.CentralSoldadura;
import model.CintaTransportadora;
import model.SupervisorCentral;
import model.TaulerRegistre;
import tasks.AGVTask;
import tasks.RobotTask;

import java.util.List;

public class DashboardTask implements Runnable {
    private final CintaTransportadora cinta;
    private final CentralSoldadura central;
    private final TaulerRegistre tauler;
    private final SupervisorCentral supervisor;
    private final List<RobotTask> robots;

    public DashboardTask(CintaTransportadora cinta, CentralSoldadura central,
                         TaulerRegistre tauler, SupervisorCentral supervisor,
                         List<RobotTask> robots) {
        this.cinta = cinta;
        this.central = central;
        this.tauler = tauler;
        this.supervisor = supervisor;
        this.robots = robots;
    }

    @Override
    public void run() {
        try {
            while (!Thread.currentThread().isInterrupted()) {
                pintar();
                Thread.sleep(500);
            }
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }

    private void pintar() {
        StringBuilder sb = new StringBuilder();
        sb.append("\n==================== CYBERASSEMBLY ====================\n");
        sb.append(supervisor.isAlerta()
                ? "SUPERVISOR: *** ALERTA SUPERESCALFAMENT ***\n"
                : "SUPERVISOR: normal\n");
        sb.append("Estacions ocupades: ").append(central.getOcupades())
          .append("/").append(central.getTotal()).append("\n");
        sb.append("Cinta: ").append(cinta.getSize())
          .append("/").append(cinta.getCapacitat()).append("\n");
        sb.append("Certificats signats: ").append(tauler.getCertificats()).append("\n");
        sb.append("Bateries produïdes: ").append(AGVTask.getTotalBateries())
          .append(" | Cotxes finalitzats: ").append(RobotTask.getCotxesFinalitzats()).append("\n");
        sb.append("--- Robots ---\n");
        for (RobotTask r : robots) {
            sb.append("Robot ").append(r.getId()).append(": ").append(r.getEstat()).append("\n");
        }
        System.out.print(sb);
    }
}