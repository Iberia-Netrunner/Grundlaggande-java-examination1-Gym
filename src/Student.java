public class Student extends Medlemskap{
    public Student(String namn, int antalPass){
        super(namn, antalPass);
    }
    @Override
    public void visa () {
        System.out.println("Medlem: " + getNamn() + " Antal pass: " + getAntalPass() + " " + getAntalMedlemskap());
    }

    public double getPris() {
        return 0;
    }
}
