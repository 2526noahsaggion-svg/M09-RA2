import java.util.Random;

public class Filosof extends Thread {
private Forquilla forquillaDreta;
    private Forquilla forquillaEsquerra;
    private int gana;
    private Random rnd = new Random();

    public Filosof(String nom) {
        super(nom);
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
    public void menjar(){
        boolean haMenjat = false;
        while (!haMenjat) {
            try {
                if (!forquillaEsquerra.isEnUs()) {
                    forquillaEsquerra.setEnUs(true);
                    System.out.println("Filòsof: " + getName() + " agafa la forquilla esquerra " + forquillaEsquerra.getNumero());

                    if (!forquillaDreta.isEnUs()) {
                        forquillaDreta.setEnUs(true);
                        System.out.println("Filòsof: " + getName() + " agafa la forquilla dreta " + forquillaDreta.getNumero());
                        System.out.println("Filòsof: " + getName() + " menja");

                        Thread.sleep(rnd.nextInt(1000) + 1000);

                        forquillaDreta.setEnUs(false);
                        forquillaEsquerra.setEnUs(false);
                        System.out.println("Filòsof: " + getName() + " ha acabat de menjar");
                        haMenjat = true;
                    } else {
                        forquillaEsquerra.setEnUs(false);
                        gana++;
                        System.out.println("Filòsof: " + getName() + " deixa l'esquerra (" + forquillaEsquerra.getNumero() + ") i espera (dreta ocupada)");
                        System.out.println("Filòsof: " + getName() + " gana = " + gana);
                        Thread.sleep(rnd.nextInt(500) + 500);
                    }
                } else {
                    gana++;
                    System.out.println("Filòsof: " + getName() + " espera (esquerra ocupada)");
                    System.out.println("Filòsof: " + getName() + " gana = " + gana);
                    Thread.sleep(rnd.nextInt(500) + 500);
                }
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }
    }
    public void pensar(){
        try {
            System.out.println("Filòsof: " + getName() + " pensant");
            Thread.sleep(rnd.nextInt(1000) + 1000);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
    }
    @Override
    public void run() {
        while (true) {
            menjar();
            pensar();
        }
    }
}