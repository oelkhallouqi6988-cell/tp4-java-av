package ex5;

public class TestGare {

    public static void main(String[] args) {

        // Création de la gare partagée
        Gare gare = new Gare();

        // Création et lancement de 5 passagers
        for (int i = 1; i <= 5; i++) {

            Thread t = new Thread(
                new Passager("Passager-" + i, gare)
            );

            t.start();
        }

        // Création du train
        // 3 places
        // arrivée après 3 secondes
        // stationnement pendant 2 secondes
        Train train = new Train(
            gare,
            3,
            3000,
            2000
        );

        train.start();
    }
}
