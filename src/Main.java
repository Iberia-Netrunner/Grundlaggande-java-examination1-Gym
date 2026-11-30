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
        p1.visa();
    }
}