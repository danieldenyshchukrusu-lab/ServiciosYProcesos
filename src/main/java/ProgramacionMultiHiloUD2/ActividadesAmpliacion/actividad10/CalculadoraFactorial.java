package ProgramacionMultiHiloUD2.ActividadesAmpliacion.actividad10;

public class CalculadoraFactorial extends Thread {
    private ColaNumeros cola;
    private int id;

    public CalculadoraFactorial(ColaNumeros cola, int id) {
        this.cola = cola;
        this.id = id;
    }

    public void run() {
        try {
            while (true) {
                int n = cola.Obtener();
                long f = 1;
                for (int i = 2; i <= n; i++) {
                    f *= i;
                }
                System.out.println("Calculadora " + id + ". El factorial de " + n + " es " + f + ".");
                Thread.sleep(1000);
            }
        } catch (InterruptedException e) {
        }
    }
}
