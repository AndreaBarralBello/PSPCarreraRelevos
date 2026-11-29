public class Orden {

    // Atributo
    private int turnoActual = 0;

    // Recurso compartido

    // Inicio la carrera
    public synchronized void iniciarCarrera() {
        turnoActual = 1;
        // se lo notifico a todos
        notifyAll();
    }

    // El testigo espera a que llegue su turno
    public synchronized void esperarTurno(int id) {

        while (turnoActual != id) {
            try {
                wait();
            } catch (InterruptedException e) {

                e.printStackTrace();
            }
        }
    }

    // Pasar el testigo
    public synchronized void pasarTurno(int id) {

        turnoActual = id + 1;
        // se lo notifico a todos
        notifyAll();
    }

}
