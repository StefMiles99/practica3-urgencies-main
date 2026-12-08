package tipus_pacient;

public class Altres extends Pacient {

    private String explicacio;

    /**
     * Constructor d'Altres.
     * Inicialitza els atributs comuns i l'atribut específic d'aquesta classe.
     */
    public Altres(int codi, String nom, int edat, boolean alergia,
                  String explicacio) {

        super(codi, nom, edat, alergia);

        this.explicacio = explicacio;
    }
    
    // Getter del atribut específic
    public String getExplicacio() {
        return explicacio;
    }
        
    // Setter del atribut específic
    public void setExplicacio(String explicacio) {
        this.explicacio = explicacio;
    }

    /**
     * Crea una còpia del pacient amb tots els seus atributs.
     * També conserva el grau d'urgència que ja tenia calculat.
     * @return copia del pacient 
     */
    @Override 
    public Pacient copia() {
        Altres copia = new Altres(codi, nom, edat, alergia, explicacio);
        copia.grau = this.grau;
        return copia;
    }
    // toString: cadena amb la informació comuna del pacient i els atriburs específics d'altres.
    @Override 
    public String toString() {
        return (super.toString() +
               ", Explicació: " + explicacio);
    }
}
