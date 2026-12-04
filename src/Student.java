public class Student extends Medlemskap {
    public Student(String namn, int antalPass) {
        super(namn, antalPass);
    }

    @Override
    public void visa() {
        System.out.println("Medlem: " + getNamn() + " Antal pass: " + getAntalPass() + " " + formaner());
    }

    //Metod som ger pris värde 299, sedan anropar setter
    //Ändrar värdet på setHarRabatt till true och kör villkor.
    //Return skickar tillbaka pris oavsett om det blir rabatt eller ej
    @Override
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
    @Override
    public String formaner() {
        return "Förmån: Gruppträning & Spa";
    }
}
