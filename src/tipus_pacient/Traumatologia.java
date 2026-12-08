package tipus_pacient;

public class Traumatologia extends Pacient {

    private String zonaLesio;

    /**
     * Constructor de Traumatologia.
     * Inicialitza els atributs comuns mitjançant i l'atribut específic d'aquesta classe.
     */
    public Traumatologia(int codi, String nom, int edat, boolean alergia,
                         String zonaLesio) {

        super(codi, nom, edat, alergia);

        this.zonaLesio = zonaLesio;
    }
    
    // Getters del atribut específic
    public String getZonaLesio() {
        return zonaLesio;
    }

    // Setters dels atribut específic
    public void setZonaLesio(String zonaLesio) {
        this.zonaLesio = zonaLesio;
    }

    /**
     * Crea una còpia del pacient amb tots els seus atributs.
     * També conserva el grau d'urgència que ja tenia calculat.
     * @return copia del pacient 
     */
    @Override 
    public Pacient copia() {
        Traumatologia copia = new Traumatologia(codi, nom, edat, alergia, zonaLesio);
        copia.grau = this.grau;
        return copia;
    }
    
    // toString: cadena amb la informació comuna del pacient i els atriburs específics de traumatologia.
    @Override 
    public String toString() {
        return (super.toString() +
               ", Zona de la lesió: " + zonaLesio);
    }
}
