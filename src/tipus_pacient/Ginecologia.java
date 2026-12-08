package tipus_pacient;

public class Ginecologia extends Pacient {

    private boolean primerFill, diabetisGestacional;

    /**
     * Constructor de Ginecologia.
     * Inicialitza els atributs comuns mitjançant i els atributs específics d'aquesta classe.
     */
    public Ginecologia(int codi, String nom, int edat, boolean alergia,
                       boolean primerFill, boolean diabetisGestacional) {

        super(codi, nom, edat, alergia);

        this.primerFill = primerFill;
        this.diabetisGestacional = diabetisGestacional;
    }

    // Getters dels atributs específics
    public boolean getPrimerFill() {
        return primerFill;
    }

    public boolean getDiabetisGestacional() {
        return diabetisGestacional;
    }
    
    // Setters dels atributs específics
    public void setPrimerFill(boolean primerFill) {
        this.primerFill = primerFill;
    }

    public void setDiabetisGestacional(boolean diabetisGestacional) {
        this.diabetisGestacional = diabetisGestacional;
    }

    // toString: cadena amb la informació comuna del pacient i els atriburs específics de ginecologia
    @Override 
    public String toString() {
        return (super.toString() +
               ", Primer fill: " + primerFill +
               ", Diabetis gestacional: " + diabetisGestacional);
    }

    /**
     * Crea una còpia del pacient amb tots els seus atributs.
     * També conserva el grau d'urgència que ja tenia calculat.
     * @return copia del pacient 
     */
    @Override 
    public Pacient copia() {
        Ginecologia copia = new Ginecologia(codi, nom, edat, alergia, primerFill, diabetisGestacional);
        copia.grau = this.grau;
        return copia;
    }

    /**
     * Sobreescriu el càlcul de la classe pare.
     * Suma 0.3 si és el primer fill i 0.5 si hi ha diabetis gestacional.
     * El grau d'urgència final no pot superar 5.
     * @return grau d'urgència 
     */
    @Override
    public double grauUrgencia() {

        grau = super.grauUrgencia();

        if (primerFill) {
            grau = grau + 0.3;
        }
        if (diabetisGestacional) {
            grau = grau + 0.5;
        }
        if (grau > 5) {
            grau = 5;
        }

        return grau;
    }
}