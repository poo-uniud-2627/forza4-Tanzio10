// Scritto con l'aiuto di un assistente IA: Claude Sonnet 5.5 (Anthropic)
// Forza 4 — Programmazione Orientata agli Oggetti e Laboratorio, Udine, a.a. 2026-27
package forza4;

import java.util.Random;

/**
 * Un computer «distratto» (decorator): gioca come il computer che gli si passa, ma una volta su
 * cinque sceglie una colonna valida a caso.
 */
public class ComputerDistratto implements Computer {

    private final Computer base;
    private final Computer acaso;
    private final Random caso;

    public ComputerDistratto(Computer base) {
        this(base, new Random());
    }

    public ComputerDistratto(Computer base, Random caso) {
        this.base = base;
        this.acaso = new ComputerACaso(caso);
        this.caso = caso;
    }

    @Override
    public int scegli(Forza4 partita) {
        return caso.nextInt(5) == 0 ? acaso.scegli(partita) : base.scegli(partita);
    }
}
