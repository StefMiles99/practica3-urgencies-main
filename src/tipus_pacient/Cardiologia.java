package tipus_pacient;

public class Cardiologia extends Pacient {

    private int minutsSimptomes;

    /**
     * Constructor de Cardiologia.
     * Inicialitza els atributs comuns i el atribut específic d'aquesta classe.
     */
    public Cardiologia(int codi, String nom, int edat, boolean alergia,
                       int minutsSimptomes) {

        super(codi, nom, edat, alergia);

        this.minutsSimptomes = minutsSimptomes;
    }
    
    // Getters del atribut específic
    public int getMinutsSimptomes() {
        return minutsSimptomes;
    }
    
    // Setters del atribut específic
    public void setMinutsSimptomes(int minutsSimptomes) {
        this.minutsSimptomes = minutsSimptomes;
    }

    // toString: cadena amb la informació comuna del pacient i els atriburs específics de cardiologia
    @Override 
    public String toString() {
        return (super.toString() +
               ", Minuts des de l'inici dels símptomes: " + minutsSimptomes);
    }
    
    /**
     * Crea una còpia del pacient amb tots els seus atributs.
     * També conserva el grau d'urgència que ja tenia calculat.
     * @return copia del pacient 
     */
    @Override 
    public Pacient copia() {
        Cardiologia copia = new Cardiologia(codi, nom, edat, alergia, minutsSimptomes);
        copia.grau = this.grau;
        return copia;
        }
    
     /**
     * Sobreescriu el càlcul de la classe pare.
     * Suma 0.1 per cada bloc complet de 5 minuts des de l'inici
     * dels símptomes. El grau final no pot superar 5.
     * @return grau d'urgència 
     */
    @Override
    public double grauUrgencia() {

        grau = super.grauUrgencia();

        grau = grau + (minutsSimptomes / 5) * 0.1;
        if (grau > 5) {
            grau = 5;
        }

        return grau;
    }
}
