package ProgramacionMultiHiloUD2.EjemplosParaActividades.ejemplo6;


public class HiloEjemploDead extends Thread {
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
          
          
          System.out.println("Fin del bucle del hilo... aquí ya habríamos terminado de hacer lo necesario y podríamos parar");
	}
  }

  //h.start(): el hilo arranca, imprime “Inicio…” y se duerme 3 s.
  //Mientras tanto, el main hace el for y luego h.pararHilo(), que pone stopHilo = true.
  //El hilo se despierta e imprime “Fin del bucle…”.
  //Vuelve a comprobar while (!stopHilo). Ahora es false, así que sale y el hilo termina. No hay bucle infinito.
  
  public static void main(String[] args) {
	HiloEjemploDead h = new HiloEjemploDead ();
    h.start();
	for(int i=0;i<2000000000; i++) ;//no hago nada*/
	h.pararHilo();
  }// main   
 }//fin clase hilo