package ProgramacionMultiHiloUD2.ActividadesAmpliacion.actividad01;

public class Main {
    public static void main(String[] args) {
        HiloSuma hiloSuma = new HiloSuma();
        HiloResta hiloResta = new HiloResta();

        long inicio = System.currentTimeMillis();

        hiloSuma.start();
        hiloResta.start();

        try {
            hiloSuma.join();   // el main espera a que termine el hilo de la suma
            hiloResta.join();  // y después al de la resta
        } catch (InterruptedException e) {
            e.printStackTrace();
        }

        long fin = System.currentTimeMillis();
        System.out.println("Han terminado los 2 hilos y han tardado " + (fin - inicio) + " milisegundos.");
    }
}
