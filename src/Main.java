public class Main {
    public static void main (String[] args){
        Medlemskap b1 = new Bas("Markus Javasson",5);
        Medlemskap p1 = new Premium ("Gym Pythonsson", 10);
        b1.visa();
        for (int i = 0; i <= 5; i++) {
            b1.trana();
        }
        System.out.println(Medlemskap.getAntalMedlemskap());
        System.out.println("Pris Bas: " + b1.getPris() + " kr");
        System.out.println("Pris Premium: " + p1.getPris() + " kr");
        skrivUt(b1);
        skrivUt(p1);
    }
    //Metod som tar typen Medlemskap (objekten) och lagrar i m.
    //Sedan hittar java rätt version visa i objektet och kör
    public static void skrivUt (Medlemskap m) {
        m.visa();
    }

}