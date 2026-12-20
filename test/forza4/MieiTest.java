// Scritto con l'aiuto di un assistente IA: Claude Sonnet 5.5 (Anthropic)
// Forza 4 — Programmazione Orientata agli Oggetti e Laboratorio, Udine, a.a. 2026-27
package forza4;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

/**
 * I vostri test: almeno cinque, scritti da voi PRIMA del codice di Forza4, partendo dal contratto
 * nei commenti di Forza4 (prepara, chiama, controlla).
 *
 * Sopra ogni test, una riga di commento, da sola, che comincia con «// Perché:» e dice quale errore
 * troverebbe nel codice di Forza4. La forma:
 *
 *     // Perché: un codice che … farebbe … invece di …
 *     @Test
 *     void unNomeCheDiceIlCaso() {
 *         Forza4 p = new Forza4();          // prepara
 *         …                                 // chiama
 *         assertEquals(…, …);               // controlla
 *     }
 *
 * Non copiate i test di Forza4Test: scrivete i vostri.
 *
 * Questo file è vostro: i test ufficiali non lo toccano. ConsegnaTest controlla che qui dentro ci
 * siano almeno cinque test, ognuno con il suo «Perché:».
 */
class MieiTest {

    /**
     * Un aiuto, se vi serve: gioca le colonne date, una dopo l'altra (comincia ROSSO), in una
     * partita nuova. Per esempio: Forza4 p = giocaTutte(new int[] {0, 0, 1});
     */
    private static Forza4 giocaTutte(int[] colonne) {
        Forza4 p = new Forza4();
        for (int c : colonne) {
            p.gioca(c);
        }
        return p;
    }

    // Perché: un codice che non dà il primo turno a ROSSO sbaglia la regola 1.
    @Test
    void cominciaRosso() {
        Forza4 p = new Forza4();
        assertEquals(Disco.ROSSO, p.getTurno());
    }

    // Perché: un codice che riempie le righe dall'alto invece che dal basso restituirebbe 5 invece di 0 per il primo disco.
    @Test
    void ilPrimoDiscoSiFermaInRigaZero() {
        Forza4 p = new Forza4();
        assertEquals(0, p.gioca(3));
        assertEquals(Disco.ROSSO, p.get(0, 3));
        assertEquals(1, p.gioca(3));
        assertEquals(Disco.GIALLO, p.get(1, 3));
    }

    // Perché: un codice che cambia il turno prima di controllare la mossa, o che lascia l'eccezione dopo aver messo il disco, altera la partita con una mossa non valida.
    @Test
    void unaMossaNonValidaNonCambiaNiente() {
        Forza4 p = new Forza4();
        assertThrows(IllegalArgumentException.class, () -> p.gioca(7));
        assertEquals(Disco.ROSSO, p.getTurno());
        assertFalse(p.isValida(-1));
        assertFalse(p.isValida(7));
        for (int c = 0; c < Forza4.COLONNE; c++) {
            assertNull(p.get(0, c));
        }
    }

    // Perché: un codice che non conta la colonna piena come non valida farebbe uscire il settimo disco dalla griglia.
    @Test
    void unaColonnaPienaNonSiPuoGiocare() {
        Forza4 p = giocaTutte(new int[] {0, 0, 0, 0, 0});
        assertTrue(p.isValida(0));
        p.gioca(0);   // il sesto disco riempie la colonna
        assertFalse(p.isValida(0));
        assertThrows(IllegalArgumentException.class, () -> p.gioca(0));
        assertTrue(p.isValida(1));
    }

    // Perché: un codice che non riconosce il quattro in fila in verticale non fa vincere ROSSO e non ferma la partita.
    @Test
    void quattroInVerticaleFannoVincere() {
        Forza4 p = giocaTutte(new int[] {0, 1, 0, 1, 0, 1, 0});
        assertEquals(Disco.ROSSO, p.getVincitore());
        assertTrue(p.isFinita());
        assertNull(p.getTurno());
    }

    // Perché: un codice che non ferma la partita dopo la vittoria lascerebbe giocare ancora e non darebbe null come turno.
    @Test
    void dopoLaVittoriaNonSiGiocaPiu() {
        Forza4 p = giocaTutte(new int[] {0, 1, 0, 1, 0, 1, 0});
        assertFalse(p.isValida(2));
        assertThrows(IllegalArgumentException.class, () -> p.gioca(2));
        assertEquals(Disco.ROSSO, p.getVincitore());
    }

    // Perché: un codice che confonde le righe con le colonne in get lancia o restituisce null per una casella che esiste, e non rifiuta quelle che non esistono.
    @Test
    void getRifiutaLeCaselleCheNonEsistono() {
        Forza4 p = new Forza4();
        assertNull(p.get(5, 6));
        assertThrows(IllegalArgumentException.class, () -> p.get(6, 0));
        assertThrows(IllegalArgumentException.class, () -> p.get(0, 7));
        assertThrows(IllegalArgumentException.class, () -> p.get(-1, 0));
    }

}
