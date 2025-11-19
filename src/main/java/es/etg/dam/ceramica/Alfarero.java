package es.etg.dam.ceramica;

public class Alfarero implements Runnable {
    private Exposicion exposicion;

    public Alfarero(Exposicion exposicion) {
        this.exposicion = exposicion;
    }

    public void run() {
        for (int i = 0; i < 10; i++) {
            exposicion.exponer();

            try {
                Thread.sleep(1000);
            } catch (InterruptedException e) {
                System.err.println(e.getMessage());
            }
        }
    }
}