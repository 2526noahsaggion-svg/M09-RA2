public class Filosof extends Thread {
private Forquilla forquillaDreta;
    private Forquilla forquillaEsquerra;
    private int gana;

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

    }
    public void pensar(){

    }
    @Override
    public void run() {
        
    }
}