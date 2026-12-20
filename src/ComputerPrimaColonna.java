// Scritto con l'aiuto di un assistente IA: Claude Sonnet 5.5 (Anthropic)
// Forza 4 — Programmazione Orientata agli Oggetti e Laboratorio, Udine, a.a. 2026-27
package forza4;

/** Sceglie la prima colonna valida da sinistra. */
public class ComputerPrimaColonna implements Computer {

    @Override
    public int scegli(Forza4 partita) {
        for (int c = 0; c < Forza4.COLONNE; c++) {
            if (partita.isValida(c)) {
                return c;
            }
        }
        throw new IllegalArgumentException("Nessuna colonna valida: la partita è finita");
    }
}
