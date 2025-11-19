package es.etg.dam.ceramica;

public class Vendedor implements Runnable {
    private Exposicion exposicion;

    public Vendedor(Exposicion exposicion) {
        this.exposicion = exposicion;
    }

    public void run() {
        for (int  i = 0; i < 10; i++) {
            exposicion.vender();
            try {
                Thread.sleep(300);
            } catch (InterruptedException e) {
            }
        }
    }
}