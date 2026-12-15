package ProgramacionMultiHiloUD2.ActividadesAmpliacion.actividad10;

import java.util.LinkedList;

public class ColaNumeros {

    private LinkedList<Integer> cola = new LinkedList<>();
    private int max = 5;

    public synchronized void Aniadir(int n) throws InterruptedException {
        while (cola.size() == max) {
            wait();
        }
        cola.add(n);
        notifyAll();
    }

    public synchronized int Obtener() throws InterruptedException {
        while (cola.isEmpty()) {
            wait();
        }
        int n = cola.removeFirst();
        notifyAll();
        return n;
    }
}
