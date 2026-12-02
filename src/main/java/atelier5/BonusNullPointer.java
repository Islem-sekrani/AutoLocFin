package atelier5;

public class BonusNullPointer {

    public int calculerLongueur() {
        String texte = null;
        return texte.length();
    }
}