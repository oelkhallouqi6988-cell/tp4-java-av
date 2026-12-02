package ex5;

public class Train extends Thread {

    private final Gare gare;
    private final long delaiArrivee;
    private final long delaiStation;
    private final int places;

    public Train(
            Gare gare,
            int places,
            long arriveeMs,
            long stationMs) {

        this.gare = gare;
        this.places = places;
        this.delaiArrivee = arriveeMs;
        this.delaiStation = stationMs;
    }

    @Override
    public void run() {

        try {

            // Attendre avant l'arrivée du train
            Thread.sleep(delaiArrivee);

            // Signaler l'arrivée du train
            gare.arriveeTrain(places);

            // Le train reste en gare
            Thread.sleep(delaiStation);

            // Signaler le départ
            gare.departTrain();

        } catch (InterruptedException e) {

            Thread.currentThread().interrupt();

            System.out.println(
                "Le train a été interrompu."
            );
        }
    }
}