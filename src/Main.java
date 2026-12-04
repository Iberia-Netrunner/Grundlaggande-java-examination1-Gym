public class Main {
    public static void main (String[] args){
        Medlemskap b1 = new Bas("Markus Javasson",5);
        Medlemskap p1 = new Premium ("Gym Pythonsson", 10);
        Medlemskap s1 = new Student ("Göran Helmenryd", 15);
        System.out.println("===Welcome to PowerGym===");
        System.out.println(Medlemskap.getAntalMedlemskap());
        skrivUt(b1);
        skrivUt(p1);
        skrivUt(s1);
        for (int i = 0; i <= 5; i++) {
            b1.trana();
        }
        p1.trana();
        s1.setAntalPass(0);
        s1.trana();
        System.out.println("===Medlemskaps priser===");
        System.out.println("Pris Bas: " + b1.getPris() + " kr");
        System.out.println("Pris Premium: " + p1.getPris() + " kr");
        System.out.println("Pris Student: " + s1.getPris() + " kr");
    }
    //Metod som tar typen Medlemskap (objekten) och lagrar i m.
    //Sedan hittar java rätt version visa i objektet och kör
    public static void skrivUt (Medlemskap m) {
        m.visa();
    }

}