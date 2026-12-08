package Excepcions;

/** excepció que s'utilitza quan s'intenta afegir a un pacient a una sala 
 * d'espera i ja hi ha la capacitat maxima **/
 
 public class SalaPlenaException extends Exception {

    public SalaPlenaException(String missatge) {
        super(missatge);
    }
}