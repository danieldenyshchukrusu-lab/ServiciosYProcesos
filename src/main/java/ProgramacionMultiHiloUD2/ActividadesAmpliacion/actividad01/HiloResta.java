package ProgramacionMultiHiloUD2.ActividadesAmpliacion.actividad01;

public class HiloResta extends Thread{
    private static final long N = 2000000000L;

    @Override
    public void run() {
        double resta = 0;
        for (long i = 1; i <= N; i++) {
            resta -= i;
        }
        System.out.println("La resta de los " + N + " primeros números es " + resta);
    }
}
