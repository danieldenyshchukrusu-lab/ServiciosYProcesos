package ProgramacionMultiHiloUD2.ActividadesAmpliacion.actividad05;

public class Main {
    public static void main(String[] args) {
        HiloSumador[] hilos = new HiloSumador[100];

        for (int i = 0; i < hilos.length; i++) {
            hilos[i] = new HiloSumador();
            hilos[i].start();
        }

        for (int i = 0; i < hilos.length; i++) {
            try {
                hilos[i].join();   // main espera a los 100 hilos
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }

        System.out.println("Resultado esperado: 1000");
        System.out.println("Resultado obtenido: " + Contador.suma);
    }
}
