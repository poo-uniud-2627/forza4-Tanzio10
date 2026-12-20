// Scritto con l'aiuto di un assistente IA: Claude Sonnet 5.5 (Anthropic)
// Forza 4 — Programmazione Orientata agli Oggetti e Laboratorio, Udine, a.a. 2026-27
package forza4;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

/**
 * Forza 4 nel terminale: una persona (ROSSO, comincia) contro il computer. All'inizio si sceglie
 * il computer; dopo ogni mossa si vede la griglia; alla fine, la cronaca della partita.
 */
public class Forza4ControComputer {

    public static void main(String[] args) {
        Scanner tastiera = new Scanner(System.in);
        Computer computer = scegliComputer(tastiera);
        Forza4 partita = new Forza4();
        List<String> cronaca = new ArrayList<>();

        while (!partita.isFinita()) {
            stampa(partita);
            Disco chi = partita.getTurno();
            int colonna;
            if (chi == Disco.ROSSO) {
                colonna = chiediColonna(tastiera, partita);
            } else {
                colonna = computer.scegli(partita);
                System.out.println("Il computer gioca nella colonna " + colonna + ".");
            }
            partita.gioca(colonna);
            cronaca.add(chi + " nella colonna " + colonna);
        }

        stampa(partita);
        System.out.println(partita.getVincitore() == null ? "Pari." : "Ha vinto " + partita.getVincitore() + ".");
        System.out.println();
        System.out.println("Cronaca:");
        for (int i = 0; i < cronaca.size(); i++) {
            System.out.println((i + 1) + ". " + cronaca.get(i));
        }
    }

    /** Chiede contro quale computer giocare, finché la risposta non è valida. */
    private static Computer scegliComputer(Scanner tastiera) {
        System.out.println("Contro quale computer vuoi giocare?");
        System.out.println("  1. Prima colonna valida da sinistra");
        System.out.println("  2. Colonna valida a caso");
        System.out.println("  3. Distratto (prima colonna valida, ma una volta su cinque a caso)");
        while (true) {
            System.out.print("Scelta (1-3): ");
            String riga = tastiera.nextLine().strip();
            switch (riga) {
                case "1": return new ComputerPrimaColonna();
                case "2": return new ComputerACaso();
                case "3": return new ComputerDistratto(new ComputerPrimaColonna());
                default: System.out.println("Scrivi 1, 2 o 3.");
            }
        }
    }

    /** Chiede una colonna valida alla persona, finché non la scrive. */
    private static int chiediColonna(Scanner tastiera, Forza4 partita) {
        while (true) {
            System.out.print("Tocca a te (ROSSO): colonna da 0 a 6: ");
            String riga = tastiera.nextLine().strip();
            try {
                int colonna = Integer.parseInt(riga);
                if (partita.isValida(colonna)) {
                    return colonna;
                }
                System.out.println("Non si può giocare in quella colonna: di nuovo.");
            } catch (NumberFormatException e) {
                System.out.println("Scrivi un numero da 0 a 6.");
            }
        }
    }

    /** La griglia, con la riga in alto per prima (la riga 0 è quella in basso). */
    private static void stampa(Forza4 partita) {
        System.out.println();
        for (int r = Forza4.RIGHE - 1; r >= 0; r--) {
            StringBuilder riga = new StringBuilder("|");
            for (int c = 0; c < Forza4.COLONNE; c++) {
                Disco d = partita.get(r, c);
                riga.append(d == null ? " . " : d == Disco.ROSSO ? " R " : " G ");
            }
            System.out.println(riga.append("|"));
        }
        System.out.println("  0  1  2  3  4  5  6");
    }
}
