public class Bas extends Medlemskap {
    //Konstruktor som blir anropad med super.
    public Bas(String namn, int antalPass) {
        super(namn, antalPass);
    }
    // Skriver över abstract method visa från Medlemskap
    @Override
    public void visa() {
        System.out.println("Medlem: " + getNamn() + " Antal pass: " + getAntalPass() + " " + formaner());
    }
    // Skriver över abstract method getPris från Medlemskap
    @Override
    public double getPris() {
        double pris = 199;
        return pris;
    }
    // Skriver över abstract method formaner från Medlemskap
    @Override
    public String formaner() {
        return "Förmån: Gruppträning";
    }
}