// Abstract class, funkar som en mall som andra klasser endast ärver från
// Går inte skapa new i klassen.
public abstract class Medlemskap {
    private final String namn;
    private int antalPass;
    private static int antalMedlemskap = 0;
    private boolean harRabatt;

    // Konstruktor med parametrar som tar emot argument från värden man skriver i objekt
    public Medlemskap(String namn, int antalPass) {
        this.namn = namn;
        this.antalPass = antalPass;
        antalMedlemskap = antalMedlemskap + 1;
    }

    // Abstrakt metod som tvingar varje subclass att skriva sin egen version av metoderna och returnera värde.
    public abstract void visa();

    public abstract double getPris();

    public abstract String formaner();

    // Getters som gör det möjligt för andra klasser att läsa och se värden när de anropas, return "lämnar över svar"
    public String getNamn() {
        return namn;
    }

    public int getAntalPass() {
        return antalPass;
    }

    public boolean getHarRabatt() {
        return harRabatt;
    }

    // setter som tar emot argument (siffror) och kör villkor.
    public void setAntalPass(int antalPass) {
        if (antalPass <= 0) {
            System.out.println("Ogiltigt värde: Kan inte sätta antal pass till 0 eller mindre. Antal pass är: " + getAntalPass());
        } else {
            this.antalPass = antalPass;
        }
    }

    // Static-metod tillhör klassen, kan utföra saker oberoende utav objekt.
    // Läser av och bearbetar static variabel, använder klassens gemensamma data istället från ett objekt.
    // String istället för int, String tar emot siffror, int tar inte emot text.
    public static String getAntalMedlemskap() {
        return "Antal medlemmar på Gymmet: " + antalMedlemskap;
    }

    // Setter låter värdet ändras utifrån när den blir anropad.
    // Tar emot värde och uppdaterar this.harRabatt med nytt värdet
    // Därför har man parametrar för den ska ta emot värden (argument)
    public void setHarRabatt(boolean harRabatt) {
        this.harRabatt = harRabatt;
    }

    // Metod som körs med villkor och ger olika utfall
    public void trana() {
        if (antalPass > 0) {
            antalPass = antalPass - 1;
            System.out.println(namn + " tränar" + " Har " + antalPass + " pass kvar");
        } else {
            System.out.println(antalPass + " pass kvar, " + "skaffa ett liv");
        }
    }
}