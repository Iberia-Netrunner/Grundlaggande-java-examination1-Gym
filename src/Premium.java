public class Premium extends Medlemskap{
    public Premium (String namn, int antalPass) {
        super(namn, antalPass);
    }

    @Override
    public void visa () {
        System.out.println("Medlem: " + getNamn() + " Antal pass: " + getAntalPass() + " " + "Antal medlemmar i Gymmet: " + getAntalMedlemskap());
    }
    public double getPris() {
        return 299.95;
    }

}