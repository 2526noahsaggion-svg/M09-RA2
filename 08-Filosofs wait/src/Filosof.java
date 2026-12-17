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
    public void agafarForquillaEsquerra() throws InterruptedException {
        synchronized (forquillaEsquerra) {
            while (forquillaEsquerra.getPropietari() != Forquilla.LLIURE) {
                System.out.println(getName() + " espera forquilla esq en mans de:" + forquillaEsquerra.getPropietari());
                forquillaEsquerra.wait();
            }
            forquillaEsquerra.setPropietari(numComensal);
        }
    }

    public boolean agafarForquillaDreta() {
        synchronized (forquillaDreta) {
            if (forquillaDreta.getPropietari() == Forquilla.LLIURE) {
                forquillaDreta.setPropietari(numComensal);
                return true;
            }
            return false;
        }
    }

    public void agafarForquilles() throws InterruptedException{
        boolean teLesDues = false;
        while (!teLesDues) {
            System.out.println(getName() + " intenta agafar forquilla esquerra");
            agafarForquillaEsquerra();

            if (agafarForquillaDreta()) {
                teLesDues = true;
                System.out.println(getName() + " té forquilles esq (" + forquillaEsquerra.getNumero() + 
                    ") dreta (" + forquillaDreta.getNumero() + ") i gana:" + gana);
            } else {
                synchronized (forquillaEsquerra) {
                    forquillaEsquerra.setPropietari(Forquilla.LLIURE);
                    forquillaEsquerra.notifyAll();
                }
                gana++;
                Thread.sleep(rnd.nextInt(500) + 500);
            }
        }
    }

    public void deixarForquilles() {
        synchronized (forquillaDreta) {
            forquillaDreta.setPropietari(Forquilla.LLIURE);
            forquillaDreta.notifyAll();
        }
        synchronized (forquillaEsquerra) {
            forquillaEsquerra.setPropietari(Forquilla.LLIURE);
            forquillaEsquerra.notifyAll();
        }
    }

    public void menjar() {
        try {
            agafarForquilles();
            System.out.println(getName() + " menja");
            Thread.sleep(rnd.nextInt(1000) + 1000);
            System.out.println(getName() + " ha acabat de menjar");
            deixarForquilles();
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