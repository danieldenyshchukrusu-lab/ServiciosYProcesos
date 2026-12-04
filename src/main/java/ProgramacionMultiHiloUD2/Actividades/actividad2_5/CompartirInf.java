package ProgramacionMultiHiloUD2.Actividades.actividad2_5;

/* Llegado a este punto, modifica las clases del ejemplo de Retirar Dinero para que sacar dinero acepte
la cantidad a retirar, haya una operación de consulta de saldo y otra de añadir dinero. Añadir sleep()
a los distintos métodos tal y como hay en Cuenta – RetirarDinero, y en el ejecutable realizar todas
las operaciones. Elegid bien qué métodos deben ser sincronizados. */

public class CompartirInf {
	public static void main (String[] args) {
		Cuenta c = new Cuenta(40);
		SacarDinero h1 = new SacarDinero("Ana",c);
		SacarDinero h2 = new SacarDinero("Juan", c);
		h1.start();
		h2.start();
	}
}
