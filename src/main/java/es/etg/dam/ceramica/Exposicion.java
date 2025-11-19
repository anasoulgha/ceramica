package es.etg.dam.ceramica;

public class Exposicion {
      public static final String MSG_EXPOSICION = "El Alfrero : obra ";
    public static final String MSG_EXPOSICION_FIN = " en venta";
    public static final String MSG_VENTA = "El Vendedor: obra ";
    public static final String MSG_VENTA_FIN = " vendida";

    private boolean ocupado = false;
    private int plato = 0;

    public synchronized void exponer() {
        while (ocupado) {
        try {
                wait();
            } catch (InterruptedException e) {
                System.err.println(e.getMessage());}
        }
        plato++;
        System.out.println(MSG_EXPOSICION +plato +MSG_EXPOSICION_FIN);
        ocupado =true;

        notify();
    }

    public synchronized void vender() {
        while (!ocupado) {
            try {
                wait();
            } catch (InterruptedException e) {
                System.err.println(e.getMessage());}
        }
        System.out.println(MSG_VENTA +plato + MSG_VENTA_FIN);
        ocupado = false;
        notify();
    }
}

