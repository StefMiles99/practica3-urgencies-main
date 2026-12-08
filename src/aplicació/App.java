package aplicació;

import java.util.Scanner;
import java.io.*;

import tipus_pacient.*;
import Excepcions.*;

public class App {
static Scanner teclat = new Scanner(System.in);

    public static void main(String[] args) throws Exception {
        LlistaPacients salaEspera = new LlistaPacients(); 
        
        mostraMenu();
		int opcio = Integer.parseInt(teclat.nextLine());
		while (opcio !=11) {
			switch (opcio) {
				case 1:
					opcio1(salaEspera);
					break;
				case 2:
					opcio2(salaEspera);
					break;
				case 3:
					opcio3(salaEspera);
					break;
				case 4:
					opcio4(salaEspera);
					break;
				case 5:
					opcio5(salaEspera);
					break;
				case 6:
					opcio6(salaEspera);
					break;
				case 7: 
					opcio7(salaEspera);
					break;
                case 8: 
					opcio8(salaEspera);
					break;
                case 9: 
					opcio9(salaEspera);
					break;
                case 10: 
					opcio10(salaEspera);
					break;
			}
			esperarEnter(); // Espera que l'usuari premi ENTER

			mostraMenu();
			opcio = Integer.parseInt(teclat.nextLine());
		}
    }
    
/**MENU OPCIONS */ 
    public static void mostraMenu() {
		System.out.print("\n\t\t\tIndica opcio:\n");
        System.out.println("\n\nOpcions del menu:");
		System.out.println("\n\t1. Afegir un nou pacient a la sala d'espera d'urgències");
		System.out.println("\t2. Assignar un grau d'urgència a un pacient (cribratge)");
		System.out.println("\t3. Incrementar el grau d'urgència a tots els pacients de la llista");
		System.out.println("\t4. Treure el pacient més urgent de la llista d'espera");
		System.out.println("\t5. Guardar i carregar la informació dels pacients amb un fitxer serialitzat");
		System.out.println("\t6. Carregar pacients des d'un fitxer de text");
		System.out.println("\t7. Mostrar totes les dades de tots els pacients");
        System.out.println("\t8. Consultes");
		System.out.println("\t9. Sortir");
		System.out.print("\n\t\t\tIndica opcio:\n");
	}
    private static void esperarEnter() {
        System.out.println("\nPrem ENTER per continuar...");
        teclat.nextLine();
	}
/*************************************************************************************************************************************************/

/** OPCIO 1: afegir un nou pacient que arriba a la sala de espera */
private static void opcio1 (LlistaPacients salaEspera){
	System.out.println("diga'm un nou pacient");
	int codi = Integer.parseInt(teclat.nextLine());
	int edat = Integer.parseInt (teclat.nextLine());
	String nom = teclat.nextLine();
	System.out.println ("te alergia");
	String teAlergia = teclat.nextLine();
	boolean alergia = teAlergia.equals("si");
	
	System.out.println("diga'm el tipus de pacient");
	System.out.println("1. Cardiologia");
	
	int tipusPacient = Integer.parseInt(teclat.nextLine());
	
	switch (tipusPacient){
		case 1 : 
			System.out.println ("diga m els minuts simptomes" );
			int minutsSimptomes = Integer.parseInt(teclat.nextLine());
		    Cardiologia pacientCardiologia = new Cardiologia(codi, nom, edat, alergia, minutsSimptomes);
	}

	
	

	Pacient nouPacient = new Pacient (codi, nom, edat, alergia);

}

/** OPCIÓ 2: Assignar un grau d'urgència a un pacient (cribratge) */
private static void opcio2(LlistaPacients salaEspera) {

    System.out.print("Introdueix el codi del pacient: ");
    int codi = Integer.parseInt(teclat.nextLine());

    boolean trobat = salaEspera.assignarUrgencia(codi);

    if (trobat) {
        Pacient p = salaEspera.cercarPacient(codi);
        System.out.println("S'ha assignat correctament el grau d'urgència.");
        System.out.println(p.toString());
    
	} else {
        System.out.println("No existeix cap pacient amb aquest codi.");
    }
}
/*************************************************************************************************************************************************/

/**OPCIÓ 3: Incrementar el grau d'urgència a tots els pacients de la llista*/
	private static void opcio3(LlistaPacients salaEspera){
		System.out.print("Quants punts vols incrementar? ");
    	double increment = Double.parseDouble(teclat.nextLine());

    	salaEspera.incrementarUrgenciaTots(increment);
    	System.out.println("S'ha incrementat el grau d'urgència en " + increment + " als pacients.");
	}
/*************************************************************************************************************************************************/

/**OPCIÓ 5:Guardar i carregar la informació dels pacients d'un fitxer serialitzat*/	
	private static void opcio5(LlistaPacients salaEspera){
		System.out.println("Guardant ...");
			storeData(salaEspera);
		
		System.out.println("Carregant ...");
			salaEspera=readData();
	}

	public static void storeData (LlistaPacients salaEspera) {
		ObjectOutputStream outputFile;
		try {
			outputFile = new ObjectOutputStream(new FileOutputStream("pacients.ser"));
			outputFile.writeObject(salaEspera);
			outputFile.close();
			
			System.out.println("Pacients guardats correctament.");
		}
		catch (IOException e) {
			System.out.println("Error en l'arxiu de sortida.");
		}
	}
	
	public static LlistaPacients readData () {
		ObjectInputStream inputFile;
		LlistaPacients novaLlista = null;
		
		try {
			inputFile = new ObjectInputStream(new FileInputStream("pacients.ser"));
			novaLlista =(LlistaPacients) inputFile.readObject();
			
			inputFile.close();

		}
		catch (IOException e) {
			System.out.println("Error en l'arxiu d'entrada.");
		}
		catch (ClassNotFoundException e) {
			System.out.println("Error, no es troba la classe pacient."+e);
		}
		catch (ClassCastException e){
			System.out.println("Error, el format de l'arxiu no és correcte per la definició actual de la classe Vehicle."+e);
		}

		return novaLlista; 
	}
/*************************************************************************************************************************************************/

/**OPCIÓ 6: Carregar pacients des d'un fitxer de text */
	private static void opcio6(LlistaPacients salaEspera) throws IOException{
		Scanner f = new Scanner(new File("Urgencies.txt"));
        String frase = "";
        
		while (f.hasNextLine()) {
            frase = f.nextLine();
            
			try{
			tractar_frase_split(frase, salaEspera);
			}catch(SalaPlenaException e){
				System.out.println(e.toString());
			}
        }
        
		f.close();
    }
    
	private static void tractar_frase_split(String frase, LlistaPacients salaEspera) throws SalaPlenaException{
        String[] trossos = frase.split(";");
		
		int codi = Integer.parseInt(trossos[1]);
    	String nom = trossos[2];
    	int edat = Integer.parseInt(trossos[3]);
    	boolean alergia = Boolean.parseBoolean(trossos[4]);
		Pacient p = null;

		if(trossos[0].equalsIgnoreCase("Ginecologia")){
			boolean primerFill = Boolean.parseBoolean(trossos[5]);
			boolean diabetis = Boolean.parseBoolean(trossos[6]);
			p = new Ginecologia(codi, nom, edat, alergia, primerFill, diabetis);
	
		} else if(trossos[0].equalsIgnoreCase("Cardiologia")){
			int minuts = Integer.parseInt(trossos[5]);
			p = new Cardiologia(codi, nom, edat, alergia, minuts);
		
		}else if(trossos[0].equalsIgnoreCase("Traumatologia")){
			String zona = trossos[5]; 
			p = new Traumatologia(codi, nom, edat, alergia, zona);
		
		}else if(trossos[0].equals("Altres")){
			String explicació = trossos[5]; 
			p = new Altres(codi, nom, edat, alergia, explicació);
		}
		salaEspera.afegirPacient(p);
	}
/*************************************************************************************************************************************************/

/**OPCIÓ 7: Mostrar totes les dades de tots els pacients */
	private static void opcio7(LlistaPacients salaEspera){

    Pacient[] pacients = salaEspera.getPacientsActuals();
        System.out.println("LLISTAT DE PACIENTS:");

        for (int i = 0; i < pacients.length; i++) {
            System.out.println(pacients[i].toString());
        }
	}
/*************************************************************************************************************************************************/
}

