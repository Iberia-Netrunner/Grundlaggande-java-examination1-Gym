public class Premium extends Medlemskap {
    public Premium(String namn, int antalPass) {
        super(namn, antalPass);
    }

    @Override
    public void visa() {
        System.out.println("Medlem: " + getNamn() + " Antal pass: " + getAntalPass() + " " + formaner());
    }
    @Override
    public double getPris() {
        double pris = 299.95;
        return pris;
    }
    @Override
    public String formaner() {
        return "Förmån: Gruppträning & Spa";
    }

}