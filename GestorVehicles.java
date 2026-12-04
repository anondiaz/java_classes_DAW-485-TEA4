public class GestorVehicles {

    // Atributs
    // Creem l'array de vehicles
    private Vehicle[] vehicles;
    private int totalVehicles; 

    // Constants per identificar el tipus
    public static final int BEV = 1;
    public static final int PHEV = 2;

    // Constructor
    public GestorVehicles (int capacitat) {
        // Marquem la capacitat máxima del array
        this.vehicles = new Vehicle[capacitat];
        this.totalVehicles = 0;     
    }

    // Cerca el vehicle per matrícula i en cas de no trobar-lo retornat null
    public Vehicle getVehicle (String matricula) {
        // Establim que no hi ha cap vehicle amb aquesta matricula
        Vehicle vehicle = null;
        int i = 0;
        // Cerquem la matricula i sortim en quant la trobem o quan arribem al final i no l'hagim trobat
        while(i < totalVehicles && !vehicles[i].getMatricula().equals(matricula)){
			i++;
		}
		// Si l'index retornat está dins l'array vol dir que es veritat i assignem el vehicle
		if (i < totalVehicles){
			vehicle = vehicles[i];
		}
		// Retornem la variable amb el valor obtingut
		return vehicle;	        
    }

    // Afegeix un vehicle al gestor si hi ha espai. Retorna cert si l'ha afegit i fals en cas contrari.                     
    public boolean afegir(Vehicle vehicle) {
		// D'entrada indiquem que no s'ha afegit el vehicle
		boolean nouVehicleAfegit = false;
		// Comprovem si hi ha espai disponible
		if (hiHaEspaiDisponible()) {
			// L'introduim a l'ultim lloc lliure
			// En aquesta aplicació no es poden eliminar vehicles, per això ho fem aixi
			vehicles[totalVehicles] = vehicle;
			// Posem la variable que retornarem a true
			nouVehicleAfegit = true;
			// Incrementem el total dels vehicles
			totalVehicles++;
		}
		// Retornem la variable en funció del resultat
		return nouVehicleAfegit;
    }

    // Retorna un cadena de caràcters amb la informació de tots els vehicles
    public String obtenirLlistat() {
		// Creem un llistat 
		String llistat = "";
		// Recorrem l'array
		for (int i = 0; i < totalVehicles; i++){
			// Afegim cada vehicle al llistat amb un slat de linia
			llistat = llistat + vehicles[i].toString() + "\n";
		}
		// Retornem el contingut
		return llistat;
    }

    // Retorna un cadena de caràcters amb la informació de tots els vehicles d'un determinat tipus 
    // Si no hi ha vehicles d'un tipus retorna: No hi ha vehicles del tipus especificat.
    public String obtenirLlistatPerTipus(int tipus) {
        // Creem un llistat
		String llistatTipus = "";
		// Recorrem l'array
		for (int i = 0; i < totalVehicles; i++){
			// Si el tipus coincideix l'afegim al llistat amb un salt de linia
			if(tipus == BEV && vehicles[i] instanceof VehicleBEV) {
				llistatTipus = llistatTipus + vehicles[i].toString() + "\n";
			} else if(tipus == PHEV && vehicles[i] instanceof VehiclePHEV)  {
				llistatTipus = llistatTipus + vehicles[i].toString() + "\n";
			} 
		}
		// Si no hi ha vehicles del tipus especificat, mostrem el missatge
		if(llistatTipus.isEmpty()){
			llistatTipus = "No hi ha vehicles del tipus especificat";
		}
		// Retornem el contingut
		return llistatTipus;
    }

    // Retorna cert si el vehicle existeix i en cas contrari retorna false
    public boolean vehicleExisteix(String matricula) {
        // D'entrada el vehicle assumim que no existeix
		boolean existeix = false;
		// Comproven amb el getVehicle si existeix la matricula
		if(getVehicle(matricula) != null){
			// Si existeix, cambiem a true
			existeix = true;
		}
		// Retornem l'estat
		return existeix;
	}

    // Retorna cert si hi ha espai per emmagatzemar més vehicle. Si el gestor està ple retorna false
    public boolean hiHaEspaiDisponible() {
        // D'entrada assumim que no hi ha espai
        boolean espaiDisponible = false;
        // Si el totalVehicles es mes petit que l'array vol dir que hi ha espai
        if (totalVehicles < vehicles.length){
			// Cambiem a true si es mes petit
			espaiDisponible = true;
		}
		// Retornem el boolea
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
		// Aquest es l'exercici per fer amb el company, pero no dona per que cadascu faci una part del codi
		// Hem intercanviat opinions i valorat la solucio individual
		// Cadascu ha fet la que li ha semblat mes coherent
		// Crearem un array per les marques
		String[] marques = new String[totalVehicles];
		// Crearem un llistat i afegirem la capçalera
		String llistat = "\nMarca\tBEV\tPHEV\n";
		//Primer omplirem l'array de marques amb totes les que hi ha al array de vehicles
		for (int i = 0; i < totalVehicles; i++){
			marques[i] = vehicles[i].getMarca();
		}
		// Crearem l'array de marques sense duplicats i l'omplirem amb el metode subministrat
		String[] marquesNetes = eliminaDuplicats(marques);
		// Recorrerem l'array de marquesNetes
		for (int i = 0; i < marquesNetes.length; i++){
			// Necessitarem unes variables per als comptadors dels tipus de vehicles
			int bev = 0;
			int phev = 0;
			// Farem una comprobacio de cada linia del array de vehicles
			for (int j = 0; j < totalVehicles; j++){
				// Si la marca coincideix entre els dos arrays
				if(vehicles[j].getMarca().equals(marquesNetes[i])) {
					// I si coincideix el tipus incrementarem el comptador corresponent
					if(vehicles[j] instanceof VehicleBEV) {
						bev++;
					} else if(vehicles[j] instanceof VehiclePHEV)  {
						phev++;
					}
				}
			}
			// Afegim al llistat la marca amb els comptadors per tipus, les tabulacions i salts de linia necessaris
			llistat = llistat + marquesNetes[i] + "\t" + bev + "\t" + phev + "\n";
		}
		// Retornem el llistat
		return llistat;
    }

}
