package aplicació;

import tipus_pacient.*;
import java.io.Serializable;
import Excepcions.*;
/**
 * classe que gestiona la LlistaPacients
 */
public class LlistaPacients implements Serializable {

    private static final int MAX_PACIENTS = 30;
    private Pacient[] llista;
    private int numPacients;

    /**
     * constructor, inicialitza la sala buida 
     */
    public LlistaPacients() {
        this.llista = new Pacient[MAX_PACIENTS];
        this.numPacients = 0;
    }

    /**
     * Afegeix una copia d'un nou pacient al final de la llista d'espera.
     * @param p Pacient a afegir.
     * @throws SalaPlenaException Si la sala ja té 30 pacients.
     */
    public void afegirPacient(Pacient p) throws SalaPlenaException {
        if (numPacients >= MAX_PACIENTS) {
            throw new SalaPlenaException("La sala d'espera és plena (màxim " + MAX_PACIENTS + " pacients).");
        }
        llista[numPacients] = p.copia();
        numPacients++;
    }

    /**
     * Cerca un pacient pel seu codi identificador i en retorna una còpia.
     * @param codi Codi identificador del pacient.
     * @return Una còpia del pacient trobat, o null si no existeix.
     */
    public Pacient cercarPacient(int codi) {
        for (int i = 0; i < numPacients; i++) {
            if (llista[i].getCodi() == codi) {
                return llista[i].copia();
            }
        }
        return null;
    }

    /**
     * calcula i asigna el grau d'ugència 
     * @param codi Codi identificador del pacient.
     * @return true si s'ha trobat el pacient i s'ha assignat el grau, false si no existeix.
     */
    public boolean assignarUrgencia(int codi) {
        for (int i = 0; i < numPacients; i++) {
            if (llista[i].getCodi()==codi) {
                llista[i].grauUrgencia();
                return true;
            }
        }
        return false;
    }

    /**
     * incrementa el grau d'urgència de tots els pacients de la sala en x punts.
     * @param increment Punts a sumar a cada pacient.
     */
    public void incrementarUrgenciaTots(double increment) {
        for (int i = 0; i < numPacients; i++) {
            llista[i].incrementarUrgencia(increment);
        }
    }

    /**
     * Extreu i retorna el pacient amb el grau d'urgència més alt de la sala,
     * compactant la llista posteriorment.
     * @return El pacient més urgent, o null si la sala és buida.
     */
    public Pacient treureMesUrgent() {
        if (numPacients == 0) {
            return null;
        }

        int posMax = 0;
        for (int i = 1; i < numPacients; i++) {
            if (llista[i].getGrauUrgencia() > llista[posMax].getGrauUrgencia()) {
                posMax = i;
            }
        }

        Pacient mesUrgent = llista[posMax];

        // desplacem els elements cap a l'esquerra per no deixar forats
        for (int i = posMax; i < numPacients - 1; i++) {
            llista[i] = llista[i + 1];
        }
        llista[numPacients - 1] = null;
        numPacients--;

        return mesUrgent;
    }

    /**
     * Retorna una còpia de l'array amb còpies dels pacients actuals per poder mostrar-los
     * des del programa principal sense trencar l'encapsulament.
     * @return Array de còpies dels pacients actualment a la sala.
     */
    public Pacient[] getPacientsActuals() {
        Pacient[] copia = new Pacient[numPacients];
        for (int i = 0; i < numPacients; i++) {
            copia[i] = llista[i].copia();
        }
        return copia;
    }

    /**
     * Retorna el nombre de pacients que hi ha actualment a la sala d'espera.
     * @return Nombre actual de pacients.
     */
    public int getNumPacients() {
        return numPacients;
    }
}