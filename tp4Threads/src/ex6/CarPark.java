package ex6;

import java.util.Random;

public class CarPark {

    private int capacity;

    public CarPark(int capacity) {
        this.capacity = capacity;
    }

    // Une voiture arrive
    public synchronized void arrive() {

        System.out.println(
            Thread.currentThread().getName() + " arrive"
        );

        // Si le parking est plein, attendre
        while (capacity == 0) {

            System.out.println(
                Thread.currentThread().getName() + " attend..."
            );

            try {
                wait();
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                return;
            }
        }

        // Une place est disponible
        capacity--;

        System.out.println(
            Thread.currentThread().getName()
            + " entre dans le parking [il reste "
            + capacity + " place(s)]"
        );
    }

    // Une voiture quitte le parking
    public synchronized void depart() {

        System.out.println(
            Thread.currentThread().getName() + " repart"
        );

        // Libérer une place
        capacity++;

        System.out.println(
            "Une place s'est libérée [il reste "
            + capacity + " place(s)]"
        );

        // Réveiller les voitures en attente
        notifyAll();
    }

    public static void main(String args[]) {

        // Création d'un parking de 4 places
        CarPark carpark = new CarPark(4);

        Random r = new Random();

        // Création de 100 voitures
        for (int i = 0; i < 100; i++) {

            try {
                Thread.sleep(r.nextInt(5) * 1000);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                return;
            }

            new Thread(
                new Cars("voiture" + i, carpark)
            ).start();
        }
    }
}