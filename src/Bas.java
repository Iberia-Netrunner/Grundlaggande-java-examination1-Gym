public class Bas extends Medlemskap {

    public Bas (String namn, int antalPass) {
        super(namn, antalPass);
    }

    @Override
    public void visa() {
        System.out.println("Medlem: " + getNamn() + " Antal pass: " + getAntalPass() + " " + getAntalMedlemskap());
    }
    public double getPris() {
        double pris = 199;
        return pris;
    }
}