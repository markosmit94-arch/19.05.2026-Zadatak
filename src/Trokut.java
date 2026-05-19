public class Trokut {

    private String naziv;
    private double a, b, c;

    public Trokut(String naziv, double a, double b, double c) {
        this.naziv = naziv;
        this.a = a;
        this.b = b;
        this.c = c;
    }

    public String getNaziv() {
        return naziv;
    }

    public void setNaziv(String naziv) {
        this.naziv = naziv;
    }

    public double getA() {
        return a;
    }

    public double getB() {
        return b;
    }

    public double getC() {
        return c;
    }

    public void setA(double a) {
        this.a = a;
    }

    public void setB(double b) {
        this.b = b;
    }

    public void setC(double c) {
        this.c = c;
    }

    public void Opseg(double a, double b, double c) {
        this.a = a;
        this.b = b;
        this.c = c;
        System.out.println("Opseg trokuta je: "+(a+b+c));
    }

    public void Povrsina(double a, double b, double c) {
        this.a = a;
        this.b = b;
        this.c = c;
        System.out.println("Povrsina trokuta je: "+(0.5*a*b));
    }
}
