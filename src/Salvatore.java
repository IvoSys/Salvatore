import java.util.Scanner;
import java.util.Random;

public class Salvatore {

    public static void main(String[] args){

        Scanner scannerName = new Scanner(System.in);
        Random zuf = new Random();

        int konto = 100;        // Guthaben des Spielers, anfangs 100
        int einsatz;            // Einsatz des Spielers
        int cup;                // kennzeichnet den richtigen Becher (1, 2, 3)
        int guess;              // kennzeichnet den geratenen Becher (1, 2, 3)
        int count = 0;          // Spielrundenzähler, um bei weiteren Spielrunden verkürzte Einleitung wiederzugeben
        String nochmal;         // wird für neue Spielrunde abgeglichen

        System.out.println();           // Volle Einleitung und Spielregeln nur bei erstem Durchlauf
        System.out.println("===== SALVATORE DER HÜTCHENSPIELER =====");
        System.out.println();
        System.out.println("He, Sie kann man nicht so leicht hinters Licht führen, nicht wahr? Treten Sie doch näher!");
        System.out.println("Hier sehen Sie drei gewöhnliche Becher.");
        System.out.println("Und hier eine ganz normale Kugel.");
        System.out.println("Ab mit ihr unter einen der Becher, und schon wird gedreht, getauscht und durchgemischt. Behalten Sie den richtigen Becher im Auge! Rum und rumherum …");
        System.out.println("… und wo ist nun die Kugel?");
        System.out.println();
        System.out.println("Sie haben sicher genau aufgepasst. Jetzt können Sie Geld verdienen!");
        System.out.println("Setzen Sie einen Betrag und wählen Sie den richtigen Becher, um Ihren Einsatz zu verdoppeln.");
        System.out.println("Wählen Sie den falschen Becher, ist der Einsatz weg – aber jemandem wie Ihnen wird das kaum passieren!");

        do {                            // Einstieg für weitere Spielrunden
            cup = zuf.nextInt(3) + 1;
            if (count > 0) {            // Verkürzte Einleitung nur in Spielrunden nach der ersten
                System.out.println("Neue Runde, neues Glück.");
                System.out.println("Die Kugel unter den Becher und drehen, drehen, drehen … wo ist sie jetzt?");
            }
            count ++;

            System.out.println();
            System.out.println("Sie haben " + konto + " EUR. Geben Sie Ihren Einsatz ein:");

            do {                        // Ungültige Einsätze abfangen
                einsatz = scannerName.nextInt();
                if (einsatz > konto)
                    System.out.println("So viel Geld haben Sie nicht! Geben Sie Ihren Einsatz ein:");
                else if (einsatz == 0)
                    System.out.println("Ohne Einsatz? Wo ist denn da der Reiz? Geben Sie Ihren Einsatz ein:");
                else if (einsatz < 0)
                    System.out.println("Seien Sie nicht albern! Geben Sie Ihren Einsatz ein:");
            }
            while ((einsatz > konto) || (einsatz <= 0));

            System.out.println("Sehr gut, und unter welchem Becher ist die Kugel? Wählen Sie '1', '2' oder '3'.");

            do {                        // Ungültige Becher abfangen
                guess = scannerName.nextInt();
                if ((guess > 3) || (guess < 1))
                    System.out.println("Seien Sie nicht albern! Wählen Sie '1', '2' oder '3'.");
            }
            while ((guess > 3) || (guess < 1));

            if (guess == cup) {
                System.out.println("Richtig!");
                konto = konto + einsatz;
                System.out.println("Sie gewinnen " + einsatz + " EUR und haben jetzt " + konto + " EUR.");
                System.out.println();
                System.out.println("Wollen Sie noch mal spielen, wo Sie gerade so viel Glück haben?");
            }
            else {
                System.out.println("Wie schade, keine Kugel zu sehen!");
                System.out.println("Hier, die Kugel war unter Becher Nr. " + cup + ".");
                konto = konto - einsatz;
                System.out.println("Sie verlieren " + einsatz + " EUR und haben noch " + konto + " EUR.");
                System.out.println();
                if (konto > 0)
                    System.out.println("Wollen Sie noch mal spielen, um den Verlust wieder wettzumachen?");
            }

            if (konto <= 0) {
                System.out.println("Oh, nein! Sie sind pleite.");
                nochmal = "n";
            }
            else {
                System.out.println("Neues Spiel? (j/n)");
                scannerName.nextLine();
                nochmal = scannerName.nextLine();
            }
        }
        while(nochmal.equals("j"));

        System.out.println("Auf Wiedersehen!");
    }

}
