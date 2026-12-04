package ProgramacionMultiHiloUD2.Actividades.actividad2_5;

/* Llegado a este punto, modifica las clases del ejemplo de Retirar Dinero para que sacar dinero acepte
la cantidad a retirar, haya una operación de consulta de saldo y otra de añadir dinero. Añadir sleep()
a los distintos métodos tal y como hay en Cuenta – RetirarDinero, y en el ejecutable realizar todas
las operaciones. Elegid bien qué métodos deben ser sincronizados. */

public class Cuenta {
	
	private int saldo;

	Cuenta(int s){
		saldo = s;
	}
	
	int getSaldo() {
		return saldo;
	}
	
	void restar(int cantidad) {
		saldo = saldo - cantidad;
	}
	
	synchronized void RetirarDinero(int cant, String nom) {
		if (getSaldo()>=cant) {
			System.out.println(nom + " : va a retirar saldo (el actual es: "+getSaldo()+" )");
			try {
				Thread.sleep(500);
			}catch (InterruptedException e) {}
			
			restar(cant);
			System.out.println("\t"+nom+" retira => "+cant+" Saldo Actual ( "+getSaldo()+" )");
		}else {
			System.out.println(nom + " No puede retirar la cantidad "+cant+"porque el saldo es: "+getSaldo() +" ");
		}
		if (getSaldo()<0) {
			System.out.println("SALDO NEGATIVO: "+getSaldo());
		}
		
	}

}
