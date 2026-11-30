public class Main {
    public static void main (String[] args){
        Medlemskap b1 = new Bas("Markus Javasson",5);
        b1.visa();
        for (int i = 0; i <= 5; i++) {
            b1.trana();
        }
        System.out.println(Medlemskap.getAntalMedlemskap());
    }
}