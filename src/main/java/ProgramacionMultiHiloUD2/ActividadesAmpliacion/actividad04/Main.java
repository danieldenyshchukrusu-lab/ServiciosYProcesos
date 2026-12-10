package ProgramacionMultiHiloUD2.ActividadesAmpliacion.actividad04;

public class Main {
    public static void main(String[] args) {
        HiloDos hiloSuma = new HiloDos("Hilo1",10,3000);
        HiloUno hiloResta = new HiloUno("Hilo2",4,1500);

        hiloSuma.start();
        hiloResta.start();

        /*NO ENTENDI ESTO: El mensaje esperará a que termine sólo uno de los hilos, y en cuanto este
        haya terminado mostrará un mensaje indicando que también termina.*/
    }
}
