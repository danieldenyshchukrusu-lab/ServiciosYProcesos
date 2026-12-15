package ProgramacionMultiHiloUD2.ActividadesAmpliacion.actividad10;

public class GeneradorNumeros extends Thread {
    private ColaNumeros cola;

    public GeneradorNumeros(ColaNumeros cola) {
        this.cola = cola;
    }

    public void run() {
        try {
            while (true) {
                cola.Aniadir((int) (Math.random() * 11));
                Thread.sleep(500);
            }
        } catch (InterruptedException e) {
        }
    }
}
