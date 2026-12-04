public class Student extends Medlemskap{
    public Student(String namn, int antalPass){
        super(namn, antalPass);
    }
    @Override
    public void visa () {
        System.out.println("Medlem: " + getNamn() + " Antal pass: " + getAntalPass() + " " + formaner());
    }
    @Override
    //Metod som ger pris värde 299, sedan anropar setter
    //Ändrar värdet på harRabatt till true och kör villkor.
    //Return skickar tillbaka pris oavsett om det sker en rabatt eller ej
    public double getPris() {
        double pris = 299;
        setHarRabatt(true);
        if (getHarRabatt()) {
            pris = 299 - (299 * STUDENT_RABATT);
        }
        return pris;
    }
    //Konstant som hör till klassen, används för uträkning (25%)
    private static final double STUDENT_RABATT = 0.25;
    public String formaner() {
        return "Förmån: Gruppträning & Spa";
    }
}
