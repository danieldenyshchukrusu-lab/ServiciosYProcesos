package ProgramacionMultiHiloUD2.ActividadesAmpliacion.actividad01;

public class HiloSuma extends Thread {
    private static final long N = 2000000000L;

    @Override
    public void run() {
        double suma = 0;
        for (long i = 1; i <= N; i++) {
            suma += i;
        }
        System.out.println("La suma de los " + N + " primeros números es " + suma);
    }
}
