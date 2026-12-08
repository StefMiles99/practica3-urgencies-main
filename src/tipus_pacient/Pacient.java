package tipus_pacient;

import java.io.Serializable;

public abstract class Pacient implements Serializable{

    protected int codi;
    protected String nom;
    protected int edat;
    protected boolean alergia;
    protected double grau; 

    /**
     * Constructor de la classe Pacient.
     * Inicialitza les dades comunes del pacient.
     * El grau d'urgència és 0 (no calculat).
     */
    public Pacient(int codi, String nom, int edat, boolean alergia) {
        this.codi = codi;
        this.nom = nom;
        this.edat = edat;
        this.alergia = alergia;
        this.grau=0; 
    }

    // Getters: consultar atributs
    public int getCodi() {
        return codi;
    }

    public String getNom() {
        return nom;
    }

    public int getEdat() {
        return edat;
    }

    public boolean getAlergia() {
        return alergia;
    }

    // Setters: modificar atributs
    public void setNom(String nom) {
        this.nom = nom;
    }

    public void setEdat(int edat) {
        this.edat = edat;
    }

    public void setAlergia(boolean alergia) {
        this.alergia = alergia;
    }


    // toString: cadena amb la informació comuna del pacient
    @Override 
    public String toString() {
        return("Codi: " + codi +
               ", Nom: " + nom +
               ", Edat: " + edat +
               ", Al·lèrgia: " + alergia);
    }
    
    //Mètode còpia per a que les classses filles també l'implementin
    public abstract Pacient copia(); 

    /**
    * Calcula el grau d'urgència inicial segons l'edat.
    * El resultat és l'edat dividida entre 20 i no pot superar 5.
    * @return grau d'urgència del pacient
    */
    public double grauUrgencia(){ 
        grau=edat/20.0; 
        
        if (grau > 5) {
            grau = 5;
        }    
        return grau; 
    }
    
    // Getter: Retorna el grau d'urgència actual del pacient.
    public double getGrauUrgencia(){
        return grau; 
    }

    /**
     * Incrementa el grau d'urgència del pacient en una quantitat determinada.
     * El grau màxim permès és 5.
     * @param increment Quantitat que s'ha de sumar al grau d'urgència.
     * @return grau d'urgència amb l'increment del pacient
     */
    public double incrementarUrgencia(double increment){
        grau = grau + increment;

        if (grau > 5) {
            grau = 5;
        }
        return (grau); 
    }

}