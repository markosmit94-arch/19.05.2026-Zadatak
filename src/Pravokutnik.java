public class Pravokutnik {

    private String naziv;
    private double a, b;

    public Pravokutnik(String naziv, double a, double b) {
        this.naziv = naziv;
        this.a = a;
        this.b = b;
    }

    public String getNaziv() {
        return naziv;
    }

    public double getA() {
        return a;
    }

    public double getB() {
        return b;
    }

    public void setNaziv(String naziv) {
        this.naziv = naziv;
    }

    public void setA(double a) {
        this.a = a;
    }

    public void setB(double b) {
        this.b = b;
    }

    public void Opseg(double a, double b) {
        this.a = a;
        this.b = b;
        System.out.println("Opseg pravokutnika je: "+2*(a+b));
    }

    public void Povrsina(double a, double b) {
        this.a = a;
        this.b = b;
        System.out.println("Povrsina pravokutnika je: "+a*b);
    }
}
