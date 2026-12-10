package ProgramacionMultiHiloUD2.ActividadesAmpliacion.actividad03;

public class Main {
    public static void main(String[] args) {
        HiloSuma hiloSuma = new HiloSuma("Hilo1");
        HiloResta hiloResta = new HiloResta("Hilo2");

        long inicio = System.currentTimeMillis();

        hiloSuma.start();
        hiloResta.start();

        try {
            Thread.sleep(1000);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }

        long fin = System.currentTimeMillis();
        System.out.println("Han terminado los 2 hilos y han tardado " + (fin - inicio) + " milisegundos.");
    }
}
