// Scritto con l'aiuto di un assistente IA: Claude Sonnet 5.5 (Anthropic)
// Forza 4 — Programmazione Orientata agli Oggetti e Laboratorio, Udine, a.a. 2026-27
package forza4;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

/** Sceglie una colonna valida a caso. */
public class ComputerACaso implements Computer {

    private final Random caso;

    public ComputerACaso() {
        this(new Random());
    }

    /** Per avere partite ripetibili: il generatore si passa da fuori. */
    public ComputerACaso(Random caso) {
        this.caso = caso;
    }

    @Override
    public int scegli(Forza4 partita) {
        List<Integer> valide = new ArrayList<>();
        for (int c = 0; c < Forza4.COLONNE; c++) {
            if (partita.isValida(c)) {
                valide.add(c);
            }
        }
        if (valide.isEmpty()) {
            throw new IllegalArgumentException("Nessuna colonna valida: la partita è finita");
        }
        return valide.get(caso.nextInt(valide.size()));
    }
}
