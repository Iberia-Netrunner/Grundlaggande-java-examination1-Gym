//Abstract class, funkar som en mall som andra klasser endast ärver från
//Går inte skapa new i klassen.
public abstract class Medlemskap {
        private final String namn;
        private int antalPass;
        private static int antalMedlemskap = 0;

        public Medlemskap (String namn, int antalPass) {
            this.namn = namn;
            this.antalPass = antalPass;
            antalMedlemskap = antalMedlemskap + 1;

        }
        // Abstrakt metod som tvingar varje subclass att skriva sin egen version av visa()
        public abstract void visa ();

}
