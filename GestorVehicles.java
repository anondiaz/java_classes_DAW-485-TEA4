public class GestorVehicles {

    // Atributs
    private //PENDENT vehicles;
    private int totalVehicles; 

    // Constants per identificar el tipus
    public static final int BEV = 1;
    public static final int PHEV = 2;

    // Constructor
    public GestorVehicles (int capacitat) {
        // PENDENT
    }

    // Cerca el vehicle per matrícula i en cas de no trobar-lo retornat null
    public Vehicle getVehicle (String matricula) {
        // PENDENT
    }

    // Afegeix un vehicle al gestor si hi ha espai. Retorna cert si l'ha afegit i fals en cas contrari.                     
    public boolean afegir(Vehicle vehicle) {
	// PENDENT       
    }

    // Retorna un cadena de caràcters amb la informació de tots els vehicles
    public String obtenirLlistat() {
  	// PENDENT
    }

    // Retorna un cadena de caràcters amb la informació de tots els vehicles d'un determinat tipus 
    // Si no hi ha vehicles d'un tipus retorna: No hi ha vehicles del tipus especificat.
    public String obtenirLlistatPerTipus(int tipus) {
       // PENDENT
    }

    // Retorna cert si el vehicle existeix i en cas contrari retorna false
    public boolean vehicleExisteix(String matricula) {
       // PENDENT
    }

    // Retorna cert si hi ha espai per emmagatzemar més vehicle. Si el gestor està ple retorna false
    public boolean hiHaEspaiDisponible() {
        // PENDENT
    }

    // Mètode auxiliar per eliminar duplicats en un array de Strings
    // Aquest mètode us ajudarà a obtenir la quantitat de vehicles per marca
    public String[] eliminaDuplicats(String[] entrada) {
        String[] temp = new String[entrada.length];
        int unics = 0;

        for (int i = 0; i < entrada.length; i++) {
            boolean esDuplicat = false;
            for (int j = 0; j < unics; j++) {
                if (entrada[i].equals(temp[j])) {
                    esDuplicat = true;
                }
            }
            if (!esDuplicat) {
                temp[unics] = entrada[i];
                unics++;
            }
        }
        String[] result = new String[unics];
        for (int i = 0; i < unics; i++) {
            result[i] = temp[i];
        }
        return result;
    }

    // Obtenir un llistat on informem de la quantitat de vehicles que hi ha de cada marca a cada tipus
    public String obtenirLlistatPerMarques() {
	// PENDENT
    }

}