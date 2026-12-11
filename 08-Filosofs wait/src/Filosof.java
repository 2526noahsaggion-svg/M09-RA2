import java.util.Random;

public class Filosof extends Thread {
    private int numComensal;
    private Forquilla forquillaDreta;
    private Forquilla forquillaEsquerra;
    private int gana;
    private Random rnd = new Random();

    public Filosof(int numComensal) {
        super("Fil" + numComensal);
        this.numComensal = numComensal;
        this.gana = 0;
    }

    public void setForquillaDreta(Forquilla forquillaDreta) {
        this.forquillaDreta = forquillaDreta;
    }

    public void setForquillaEsquerra(Forquilla forquillaEsquerra) {
        this.forquillaEsquerra = forquillaEsquerra;
    }

    public Forquilla getForquillaDreta() {
        return forquillaDreta;
    }

    public Forquilla getForquillaEsquerra() {
        return forquillaEsquerra;
    }
    public void pensar() {
        try {
            System.out.println(getName() + " pensant");
            Thread.sleep(rnd.nextInt(1000) + 1000);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
    }
    public void agafarForquillaEsquerra() {
    
    }

    public void agafarForquillaDreta() {
        
    }

    public void agafarForquilles() {
        
    }

    public void deixarForquilles() {
        
    }

    public void menjar() {
        
    }
    @Override
    public void run() {
        while (true) {
            menjar();
            pensar();
        }
    }
}