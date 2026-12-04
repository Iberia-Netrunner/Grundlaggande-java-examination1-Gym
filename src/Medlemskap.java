//Abstract class, funkar som en mall som andra klasser endast ärver från
//Går inte skapa new i klassen.
public abstract class Medlemskap {
        private final String namn;
        private int antalPass;
        private static int antalMedlemskap = 0;
        private boolean harRabatt;

        //Konstruktor med parametrar som tar emot argument från värden man skriver i objekt
        public Medlemskap (String namn, int antalPass) {
            this.namn = namn;
            this.antalPass = antalPass;
            antalMedlemskap = antalMedlemskap + 1;

        }
        // Abstrakt metod som tvingar varje subclass att skriva sin egen version av visa()
        public abstract void visa ();
        // Abstract metod som tvingar bas att ha en metod med typ double som returnerar
        public abstract double getPris ();

        public abstract String formaner();

        public String getNamn (){
            return namn;
        }

        public int getAntalPass () {
            return antalPass;
        }
        public void setAntalPass (int antalPass) {
            if (antalPass <= 0){
                System.out.println("Ogiltigt värde: Kan inte sätta antal pass till 0");
            } else {
                this.antalPass = antalPass;
            }
        }

        //Static-metod tillhör klassen, kan utföra saker oberoende utav objekt.
        //Läser av och bearbetar static variabel, använder klassens gemensamma data istället från ett objekt.
        //String istället för int, String tar emot siffror, int tar inte emot text.
        public static String getAntalMedlemskap () {
            return "Antal medlemmar på Gymmet: " + antalMedlemskap;
        }
        //Setter låter värdet ändras utifrån när den blir anropad.
        //Tar emot värde och uppdaterar this.harRabatt med et värdet
        //Därför har man parametrar för den ska ta emot värden (argument)
        public void setHarRabatt(boolean harRabatt) {
            this.harRabatt = harRabatt;
        }
        //Getter som läser och skickar värdet när den blir anropad, return "lämnar över svar"
        public boolean getHarRabatt() {
           return harRabatt;
        }

        public void trana () {
            if (antalPass > 0) {
                antalPass = antalPass - 1;
                System.out.println(namn + " tränar" + " Har " + antalPass + " pass kvar");
            } else {
                System.out.println(antalPass + " pass kvar, " + "skaffa ett liv");
            }
        }
}