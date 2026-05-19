public class Main {
    public static void main(String[] args) {

        Trokut trokut1=new Trokut("Trokut",5.4,4.8,7.2);
        Trokut trokut2=new Trokut("Trokut",2.4,3.5,5.3);

        Krug krug1=new Krug("Krug", 3.6);
        Krug krug2=new Krug("Krug", 6.1);

        Pravokutnik pravokutnik1=new Pravokutnik("Pravokutnik",5.6,8.2);
        Pravokutnik pravokutnik2=new Pravokutnik("Pravokutnik",1.9,3.3);

        trokut1.Opseg(5.4,4.8,7.2);
        trokut2.Povrsina(2.4,3.5,5.3);

        krug1.Opseg(3.6);
        krug2.Povrsina(6.1);

        pravokutnik1.Opseg(5.6,8.2);
        pravokutnik2.Povrsina(1.9,3.3);
    }
}
