import java.util.Random;

public class Filosof extends Thread {
    private final String nom;
    private Forquilla forquillaEsquerra;
    private Forquilla forquillaDreta;

    private long iniciGana;
    private long fiGana;
    private int gana;

    private final Random random = new Random();

    public Filosof(String nom) {
        super(nom);
        this.nom = nom;
        this.gana = 0;
    }

    public String getNom() {
        return nom;
    }

    public void setForquillaEsquerra(Forquilla forquillaEsquerra) {
        this.forquillaEsquerra = forquillaEsquerra;
    }

    public void setForquillaDreta(Forquilla forquillaDreta) {
        this.forquillaDreta = forquillaDreta;
    }

    public Forquilla getForquillaEsquerra() {
        return forquillaEsquerra;
    }

    public Forquilla getForquillaDreta() {
        return forquillaDreta;
    }

    public void agafarForquillaEsquerra() {
        forquillaEsquerra.agafar();
    }

    public void agafarForquillaDreta() {
        forquillaDreta.agafar();
    }

    public void agafarForquilles() {
        
        agafarForquillaEsquerra();
        agafarForquillaDreta();
        System.out.println(nom + " té forquilles esq (" + forquillaEsquerra.getNum()
                + ") dreta (" + forquillaDreta.getNum() + ")");
    }

    public void deixarForquilles() {
        
        forquillaDreta.deixar();
        forquillaEsquerra.deixar();
        System.out.println(nom + " deixa les forquilles");
    }

    public int calcularGana() {
        fiGana = System.currentTimeMillis();
        gana = (int) ((fiGana - iniciGana) / 1000);
        return gana;
    }

    public void resetGana() {
        iniciGana = System.currentTimeMillis();
        gana = 0;
    }

    public void pensar() {
        resetGana();
        System.out.println(nom + " pensant");
        dormirEntre1i2Segons();
    }

    public void menjar() {
        agafarForquilles();
        int ganaActual = calcularGana();
        System.out.println(nom + " menja amb gana " + ganaActual);

        dormirEntre1i2Segons();

        System.out.println(nom + " ha acabat de menjar");
        resetGana();
        deixarForquilles();
    }

    private void dormirEntre1i2Segons() {
        try {
            long ms = 1000L + random.nextInt(1001); 
            Thread.sleep(ms);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }

    @Override
    public void run() {
        while (!Thread.currentThread().isInterrupted()) {
            pensar();
            menjar();
        }
    }
}