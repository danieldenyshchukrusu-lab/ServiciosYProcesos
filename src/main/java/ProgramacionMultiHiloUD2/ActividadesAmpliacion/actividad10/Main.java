package ProgramacionMultiHiloUD2.ActividadesAmpliacion.actividad10;

public class Main {
    public static void main(String[] args) {
        ColaNumeros cola = new ColaNumeros();

        new GeneradorNumeros(cola).start();
        new CalculadoraFactorial(cola, 1).start();
        new CalculadoraFactorial(cola, 2).start();
        new CalculadoraFactorial(cola, 3).start();
    }
}