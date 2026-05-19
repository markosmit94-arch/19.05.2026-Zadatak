public class Krug {

    private String naziv;
    private double radius;

    public Krug(String naziv, double radius) {
        this.naziv = naziv;
        this.radius = radius;
    }

    public String getNaziv() {
        return naziv;
    }

    public double getRadius() {
        return radius;
    }

    public void setNaziv(String naziv) {
        this.naziv = naziv;
    }

    public void setRadius(double radius) {
        this.radius = radius;
    }

    public void Opseg(double radius){
        this.radius = radius;
        System.out.println("Opseg kruga je: "+2*radius*Math.PI);
    }

    public void Povrsina(double radius){
        this.radius = radius;
        System.out.println("Povrsina kruga je: "+Math.pow(radius, 2)*Math.PI);
    }
}
