package ProgramacionMultiHiloUD2.Actividades.actividad2_3;

/* Partiendo del ejemplo HiloEjemploDead, desarrollar un hilo que pueda ser suspendido
temporalmente en el momento que nos convenga, es decir, que sólo cuando haya terminado
operaciones que creamos necesarias (que serán ficticias como en dicho ejemplo). También deberá
poder ser rearrancado. Para ello, basándonos en el ejemplo dado, nos hará falta alguna variable y
deberemos evitar utilizar métodos como suspend().*/

public class HiloDead extends Thread {
  private boolean stopHilo= false;

  public void pararHilo()  {
    stopHilo = true;
  }  
  
  
  //metodo run
  public void run() {
	while (!stopHilo) {

	  System.out.println("Inicio del bucle del hilo y hago mis cositas");
          
          //en este bloque de código es donde estarían las acciones que no pueden ser interrumpidas
          try {
              sleep(3000);
          } catch (Exception e) {}

          System.out.println("Hilo rearrancado");
          
          System.out.println("Fin del bucle del hilo... aquí ya habríamos terminado de hacer lo necesario y podríamos parar");
	}
  }

  //h.start(): el hilo arranca, imprime “Inicio…” y se duerme 3 s.
  //Mientras tanto, el main hace el for y luego h.pararHilo(), que pone stopHilo = true.
  //El hilo se despierta e imprime “Fin del bucle…”.
  //Vuelve a comprobar while (!stopHilo). Ahora es false, así que sale y el hilo termina. No hay bucle infinito.
  
  public static void main(String[] args) {
	HiloDead h = new HiloDead();
    h.start();
	for(int i=0;i<2000000000; i++) ;//no hago nada*/
	h.pararHilo(); //Si comentamos esta parte de aqui, estaria entrando al bucle por siempre.
  }// main   
 }//fin clase hilo