package ProgramacionMultiHiloUD2.ActividadesAmpliacion.actividad04;

public class HiloUno extends Thread {

    String nombre;
    int numeroVecesMostrarMensaje;
    int milisegundosMensaje;

    public HiloUno(String nombre, int numeroVecesMostrarMensaje, int milisegundosMensaje) {
        this.nombre = nombre;
        this.numeroVecesMostrarMensaje = numeroVecesMostrarMensaje;
        this.milisegundosMensaje = milisegundosMensaje;
    }

    String mensaje = "Mensaje de HiloUno";

    @Override
    public void run() {
        for (int i = 0; i < numeroVecesMostrarMensaje; i++) {
            System.out.println(mensaje);
            try {
                Thread.sleep(milisegundosMensaje);
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
        }
    }
}
