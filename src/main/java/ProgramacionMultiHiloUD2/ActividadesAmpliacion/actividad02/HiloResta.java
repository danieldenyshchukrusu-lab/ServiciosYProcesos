package ProgramacionMultiHiloUD2.ActividadesAmpliacion.actividad02;

public class HiloResta extends Thread {

    String nombre;

    public HiloResta(String nombre) {
        this.nombre = nombre;
    }

    private static final long N = 2000000000L;

    @Override
    public void run() {
        double resta = 0;
        for (long i = 1; i <= N; i++) {
            resta -= i;
        }
        System.out.println("La resta de los " + N + " primeros números es " + resta);
        System.out.println("Soy "+nombre+" y he terminado");
    }
}
