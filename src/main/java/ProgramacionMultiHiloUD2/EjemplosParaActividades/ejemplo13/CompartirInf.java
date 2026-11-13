package ProgramacionMultiHiloUD2.EjemplosParaActividades.ejemplo13;

import ProgramacionMultiHiloUD2.EjemplosParaActividades.ejemplo13.Contador;
import ProgramacionMultiHiloUD2.EjemplosParaActividades.ejemplo13.HiloA;
import ProgramacionMultiHiloUD2.EjemplosParaActividades.ejemplo13.HiloB;

public class CompartirInf {
    public static void main(String[] args) {
	Contador cont = new Contador(100);
	HiloA a = new HiloA("HiloA", cont);
    HiloB b = new HiloB("HiloB", cont);
	//a.start();
	b.start();
	a.start();
    }
}
