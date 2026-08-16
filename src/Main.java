public class Main {
    public static void main(String[] args) throws InterruptedException {

        final int NUM_POSTI = 10;
        final int NUM_ACQUIRENTI = 15;

        BancoBiglietti banco = new BancoBiglietti(NUM_POSTI);

        Thread[] acquirenti = new Thread[NUM_ACQUIRENTI];

        for (int i = 0; i < NUM_ACQUIRENTI; i++)
            acquirenti[i] = new Acquirente("Acquirente-" + (i + 1), banco);

        for (Thread a : acquirenti) a.start();
        for (Thread a : acquirenti) a.join();

        System.out.println("Simulazione terminata. Posti rimasti: " + banco.getPostiDisponibili());
    }
}