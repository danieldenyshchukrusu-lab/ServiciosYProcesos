package ProgramacionMultiHiloUD2.ActividadesAmpliacion.actividad05;

class HiloSumador extends Thread {
    @Override
    public void run() {
        for (int i = 0; i < 10; i++) {
            Contador.suma++;   // suma = suma + 1
        }
    }
}
