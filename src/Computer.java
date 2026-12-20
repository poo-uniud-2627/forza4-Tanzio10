// Scritto con l'aiuto di un assistente IA: Claude Sonnet 5.5 (Anthropic)
// Forza 4 — Programmazione Orientata agli Oggetti e Laboratorio, Udine, a.a. 2026-27
package forza4;

/** Un avversario del computer: sceglie la colonna e basta, la mossa la fa chi chiama con gioca. */
public interface Computer {

    /**
     * La colonna in cui vuole giocare.
     * requires: la partita non è finita.
     * ensures: una colonna per cui partita.isValida è vera. Non cambia la partita.
     */
    int scegli(Forza4 partita);
}
