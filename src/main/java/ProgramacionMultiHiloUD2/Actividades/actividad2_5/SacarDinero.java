package ProgramacionMultiHiloUD2.Actividades.actividad2_5;

/* Llegado a este punto, modifica las clases del ejemplo de Retirar Dinero para que sacar dinero acepte
la cantidad a retirar, haya una operación de consulta de saldo y otra de añadir dinero. Añadir sleep()
a los distintos métodos tal y como hay en Cuenta – RetirarDinero, y en el ejecutable realizar todas
las operaciones. Elegid bien qué métodos deben ser sincronizados. */

public class SacarDinero extends Thread{
	private Cuenta c;
	String nom;
	
	public SacarDinero(String n, Cuenta c) {
		super(n);
		this.c=c;
	}
	
	public void run() {
		for (int x=1; x<=4;x++) {
			c.RetirarDinero(10, getName());
		}
	}

}
