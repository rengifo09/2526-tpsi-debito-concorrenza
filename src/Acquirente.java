import java.util.Random;

public class Acquirente extends Thread {

    private final BancoBiglietti banco;
    private final Random rnd = new Random();

    public Acquirente(String name, BancoBiglietti banco) {
        super(name);
        this.banco = banco;
    }

    @Override
    public void run() {
        try {

            System.out.println(getName() + " si sta connettendo al sito");
            sleep(500 + rnd.nextInt(1500)); // 0.5–2 sec

            banco.acquistaPosto(this);

        } catch (InterruptedException e) {
            interrupt();
        }
    }
}