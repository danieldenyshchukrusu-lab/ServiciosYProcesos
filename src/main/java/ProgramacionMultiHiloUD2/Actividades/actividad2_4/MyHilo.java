/**Para suspender de forma segura el hilo se debe introducir en el hilo una vble, por ej, suspender
*y comprobar su valor dentro del método run(), es lo que se hace en la llamada al
*método esperandoParaReanudar() de este código.
*El método Suspende del hilo da valor true a la variable para suspender el hilo.
*El método Reanuda da el valor false para que detenga la suspensión y continue
*ejecutándose el hilo.
**/

package ProgramacionMultiHiloUD2.Actividades.actividad2_4;

import ProgramacionMultiHiloUD2.EjemplosParaActividades.ejemplo7.SolicitaSuspender;

public class MyHilo extends Thread {

    private int contador = 0;
	private ProgramacionMultiHiloUD2.EjemplosParaActividades.ejemplo7.SolicitaSuspender suspender = new SolicitaSuspender();
	
	public void Suspende() {
		suspender.set(true);//petición de suspender hilo
	}

	public void Reanuda() {
		suspender.set(false);//petición de continuar
	}

    //EJEMPLO COMPLETADO

    public void run (){
        try {
            // "lo que hay que hacer": aquí, contar del 1 al 10
            while (contador < 10) {
                suspender.esperandoParaReanudar();//comprobar: si me han pedido suspender, me quedo aquí parado

                contador++;
                System.out.println("   [hilo] trabajando... contador = " + contador);
                sleep(500);
            }
            System.out.println("   [hilo] He terminado mi trabajo");
        }catch (InterruptedException exception) {}
    }

    public static void main(String[] args) throws InterruptedException {
        MyHilo h = new MyHilo();
        h.start(); //Tanto h.start como Thread.sleep empiezan a la vez

        Thread.sleep(1600);              // dejo que el hilo h trabaje mientras main duerme (0, 0.5, 1, 1.5)
        System.out.println("[main] Suspendo el hilo");
        h.Suspende(); //Mientras h duerme, y main esta despierto, el main hace que h se suspenda. Y este dentro de su while vaya al metodo esperandoAReanudar, y hace un wait(). hasta que se vuelva a cambiar a false y haga un NotifyAll

        Thread.sleep(3000);              // 3 segundos: el hilo NO debería imprimir nada
        System.out.println("[main] Reanudo el hilo");
        h.Reanuda(); //El main vuelve a reanudar el h, y el h deberia seguir ejecutando los contadores.

        h.join();                        // espero a que el hilo h termine para luego poder enseñarnos el main el fin del programa
        System.out.println("[main] Fin del programa");

        //Mira explicación en Claude


    }
}
