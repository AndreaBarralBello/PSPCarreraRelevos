
public class Testigo extends Thread {

    // Atributos
    private int id;
    private Orden orden;

    // Constructor
    public Testigo(int id, Orden orden) {
        this.id = id;
        this.orden = orden;
    }

    @Override
    public void run() {

        // El hilo espera su turno
        orden.esperarTurno(id);

        System.out.println("[HILO]: Soy el thread " + id + ", corriendo");

        try {
            // Corre durante 1 sg
            Thread.sleep(1000);

            if (id == 4) {
                System.out.println("\t Terminé!");
            } else {
                System.out.println("\t Terminé. Paso el testigo al hijo " + (id + 1));
                // Cuando termina pasa el turno
                orden.pasarTurno(id);
            }

        } catch (InterruptedException e) {

            e.printStackTrace();
        }
    }

}
