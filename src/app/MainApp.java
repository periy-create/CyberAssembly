package app;

import model.*;
import tasks.*;
import view.DashboardTask;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class MainApp {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Nombre de robots: ");
        int nRobots = sc.nextInt();
        System.out.print("Nombre d'AGVs: ");
        int nAgvs = sc.nextInt();
        System.out.print("Estacions de soldadura: ");
        int nEstacions = sc.nextInt();
        System.out.print("Capacitat de la cinta: ");
        int capCinta = sc.nextInt();
        System.out.print("Durada de la simulació (segons): ");
        int segons = sc.nextInt();

        CintaTransportadora cinta = new CintaTransportadora(capCinta);
        CentralSoldadura central = new CentralSoldadura(nEstacions);
        TaulerRegistre tauler = new TaulerRegistre();
        SupervisorCentral supervisor = new SupervisorCentral();

        List<RobotTask> robotTasks = new ArrayList<>();
        List<Thread> fils = new ArrayList<>();

        for (int i = 1; i <= nAgvs; i++) {
            fils.add(new Thread(new AGVTask(i, cinta), "AGV-" + i));
        }
        for (int i = 1; i <= nRobots; i++) {
            RobotTask rt = new RobotTask(i, cinta, central, tauler, supervisor);
            robotTasks.add(rt);
            fils.add(new Thread(rt, "Robot-" + i));
        }
        fils.add(new Thread(new SupervisorTask(supervisor), "Supervisor"));
        fils.add(new Thread(new DashboardTask(cinta, central, tauler, supervisor, robotTasks), "Dashboard"));

        for (Thread t : fils) t.start();

        try {
            Thread.sleep(segons * 1000L);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }

        for (Thread t : fils) t.interrupt();
        for (Thread t : fils) {
            try {
                t.join();
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
        }

        System.out.println("\n========== RESUM FINAL ==========");
        System.out.println("Bateries produïdes: " + AGVTask.getTotalBateries());
        System.out.println("Cotxes finalitzats: " + RobotTask.getCotxesFinalitzats());
        System.out.println("Certificats signats: " + tauler.getCertificats());
        System.out.println("Simulació finalitzada correctament.");
    }
}