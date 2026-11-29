
public class Relevos {

    public static void main(String[] args) {

        Orden orden = new Orden();

        // Instancio los hilos
        Testigo t1 = new Testigo(1, orden);
        Testigo t2 = new Testigo(2, orden);
        Testigo t3 = new Testigo(3, orden);
        Testigo t4 = new Testigo(4, orden);

        // Inicio los hilos
        t1.start();
        t2.start();
        t3.start();
        t4.start();

        orden.iniciarCarrera();

        System.out.println("[PADRE]: Todos los hilos creados!" +
                "\n \t Doy la salida!");

        // El main espera a que los hilos terminen

        try {
            t1.join();
            t2.join();
            t3.join();
            t4.join();
        } catch (InterruptedException e) {

            e.printStackTrace();
        }

        System.out.println("[PADRE]: Todos los hilos terminaron");

    }

}
