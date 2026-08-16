public class BancoBiglietti {

    private int postiDisponibili;

    public BancoBiglietti(int postiDisponibili) {
        this.postiDisponibili = postiDisponibili;
    }

    public synchronized boolean acquistaPosto(Acquirente a) {
        System.out.println(a.getName() + " tenta di acquistare un biglietto...");

        if (this.postiDisponibili > 0) {
            this.postiDisponibili--;
            System.out.println(a.getName() + "  Acquisto riuscito (Posti rimasti: " + this.postiDisponibili + ")");
            return true;
        } else {
            System.out.println(a.getName() + "  Posto non disponibile ");
            return false;
        }
    }

    public synchronized int getPostiDisponibili() {
        return this.postiDisponibili;
    }
}