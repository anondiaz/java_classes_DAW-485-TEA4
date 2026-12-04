public class GestorPuntsCarrega {
    private PuntCarrega[] puntsCarrega;
    private int totalPuntsCarrega;

    // Constructor
    public GestorPuntsCarrega(int capacitat) {
		// Marquem la capacitat máxima del array 
		this.puntsCarrega = new PuntCarrega[capacitat];
		this.totalPuntsCarrega = 0;
    }

    // Afegeix un punt de càrrega al gestor si hi ha espai. Retorna cert si l'ha afegit i fals en cas contrari. 
    public boolean afegir(PuntCarrega puntCarrega) {
		// Posem la variable que retornarem a false
		boolean nouPuntCarregaAfegit = false;
		// Si el total dels punts de càrrega es més petit que el tamany del array
		if (totalPuntsCarrega < puntsCarrega.length) {
			// L'introduim a l'ultim lloc lliure
			// En aquesta aplicació no es poden eliminar punts de carrega, per això ho fem aixì
			puntsCarrega[totalPuntsCarrega] = puntCarrega;
			// Posem la variable que retornarem a true
			nouPuntCarregaAfegit = true;
			// Incrementem el total dels punts de càrrega
			totalPuntsCarrega++;
		}
		// Retornem la variable en funció del resultat
		return nouPuntCarregaAfegit;
    }

    // Retorna un cadena de caràcters amb la informació de tots els vehicles
    public String obtenirLlistat() {
        // Creem un llistat buit
		String llistat = "";
		// Recorrem el array y omplim el llistat
		for (int i = 0; i < totalPuntsCarrega; i++){
			llistat = llistat + puntsCarrega[i].toString() + "\n";
		}
		// Retornem el llistat
		return llistat;
    }

    // Retorna el punt de càrrega lliure més pròxim a lea coordenades passades per
    // paràmetre. Si no hi ha cap punt lliure retornar null
    public PuntCarrega getPuntCarregaLliureMesProxim(Coordenades c) {
        // Establim que no hi ha punts de càrrega lliures
		PuntCarrega puntLliureMesProper = null;
		// Comencem pel valor màxim d'un double
		double minimDistancia = Double.MAX_VALUE;
		// Recorrem l'array de punts de càrrega
		for (int i = 0; i < totalPuntsCarrega; i++) {
			PuntCarrega puntActual = puntsCarrega[i];
			// Comprovem si el punt de càrrega està lliure
			if (puntActual.getEstat() == PuntCarrega.DISPONIBLE) {
				// Calculem la distància entre el punt de càrrega i el vehicle
				double distancia = puntActual.getUbicacio().distancia(c);
				// Si trobem una distància menor que la mínima actual, la guardem
				if (distancia < minimDistancia) {
					minimDistancia = distancia;
					puntLliureMesProper = puntActual;
				}
			}
		}
		// Retornem la variable
		return puntLliureMesProper;
    }

}
