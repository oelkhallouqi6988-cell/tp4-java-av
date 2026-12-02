
package ex5;
public class Gare {

    private boolean trainPresent = false;
    private int capacite = 0;

    // Méthode utilisée par les passagers
    public synchronized void attendreTrain(String nomPassager)
            throws InterruptedException {

        System.out.println(nomPassager + " : j'attends le train.");

        // Attendre tant qu'il n'y a pas de train
        // ou qu'il n'y a plus de places
        while (!trainPresent || capacite == 0) {
            wait();
        }

        // Une place est disponible
        capacite--;

        System.out.println(
            nomPassager
            + " : j'embarque (places restantes = "
            + capacite
            + ")."
        );
    }

    // Méthode appelée par le train lorsqu'il arrive
    public synchronized void arriveeTrain(int places) {

        trainPresent = true;
        capacite = places;

        System.out.println(
            "Le train arrive avec "
            + places
            + " places."
        );

        // Réveiller tous les passagers en attente
        notifyAll();
    }

    // Méthode appelée par le train lorsqu'il repart
    public synchronized void departTrain() {

        trainPresent = false;

        System.out.println("Le train est reparti.");
    }
}