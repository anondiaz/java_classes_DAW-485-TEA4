public class GestorVehicles {

    // Atributs
    private Vehicle[] vehicles;
    private int totalVehicles; 

    // Constants per identificar el tipus
    public static final int BEV = 1;
    public static final int PHEV = 2;

    // Constructor
    public GestorVehicles (int capacitat) {
        // PENDENT
        this.vehicles = new Vehicle[capacitat];        
    }

    // Cerca el vehicle per matrícula i en cas de no trobar-lo retornat null
    public Vehicle getVehicle (String matricula) {
        // PENDENT
        Vehicle vehicle = null;
        int i = 0;
        while(i < totalVehicles && !vehicles[i].getMatricula().equals(matricula)){
			i++;
		}
		if (i < totalVehicles){
			vehicle = vehicles[i];
		}
		return vehicle;	        
    }

    // Afegeix un vehicle al gestor si hi ha espai. Retorna cert si l'ha afegit i fals en cas contrari.                     
    public boolean afegir(Vehicle vehicle) {
		// PENDENT
		boolean nouVehicleAfegit = false;
		if (hiHaEspaiDisponible()) {
			vehicles[totalVehicles] = vehicle;
			nouVehicleAfegit = true;
			totalVehicles++;
		}
		return nouVehicleAfegit;
    }

    // Retorna un cadena de caràcters amb la informació de tots els vehicles
    public String obtenirLlistat() {
  	// PENDENT
		String llistat = "";
		for (int i = 0; i < totalVehicles; i++){
			llistat = llistat + vehicles[i].toString() + "\n";
		}
		return llistat;
    }

    // Retorna un cadena de caràcters amb la informació de tots els vehicles d'un determinat tipus 
    // Si no hi ha vehicles d'un tipus retorna: No hi ha vehicles del tipus especificat.
    public String obtenirLlistatPerTipus(int tipus) {
       // PENDENT
		String llistatTipus = "";
		for (int i = 0; i < totalVehicles; i++){
			if(tipus == BEV && vehicles[i] instanceof VehicleBEV) {
				llistatTipus = llistatTipus + vehicles[i].toString() + "\n";
			} else if(tipus == PHEV && vehicles[i] instanceof VehiclePHEV)  {
				llistatTipus = llistatTipus + vehicles[i].toString() + "\n";
			} 
		}
		if(llistatTipus.isEmpty()){
			llistatTipus = "No hi ha vehicles del tipus especificat";
		}
		return llistatTipus;
    }

    // Retorna cert si el vehicle existeix i en cas contrari retorna false
    public boolean vehicleExisteix(String matricula) {
        // PENDENT
		boolean existeix = false;
		if(getVehicle(matricula) != null){
			existeix = true;
		}
		return existeix;
	}

    // Retorna cert si hi ha espai per emmagatzemar més vehicle. Si el gestor està ple retorna false
    public boolean hiHaEspaiDisponible() {
        // PENDENT
        boolean espaiDisponible = false;
        if (totalVehicles < vehicles.length){
			espaiDisponible = true;
		}
		return espaiDisponible;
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
		String[] marques = new String[totalVehicles];
		String llistat = "Marca\tBEV\tPHEV\n";
		int bev = 0;
		int phev = 0;
		for (int i = 0; i < totalVehicles; i++){
			marques[i] = vehicles[i].getMarca();
		}
		
		String[] marquesNetes = eliminaDuplicats(marques);
		
		for (int i = 0; i < marquesNetes.length; i++){
			bev = 0;
			phev = 0;
			for (int j = 0; j < totalVehicles; j++){
				if(vehicles[j].getMarca().equals(marquesNetes[i])) {
					if(vehicles[j] instanceof VehicleBEV) {
						bev++;
					} else if(vehicles[j] instanceof VehiclePHEV)  {
						phev++;
					}
				}
				
			}
			llistat = llistat + marquesNetes[i] + "\t" + bev + "\t" + phev + "\n";
		}
		return llistat;
    }

}
