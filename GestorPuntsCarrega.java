public class GestorPuntsCarrega {
    private PuntCarrega[] puntsCarrega;
    private int totalPuntsCarrega;

    // Constructor
    public GestorPuntsCarrega(int capacitat) {
	// PENDENT
		this.puntsCarrega = new PuntCarrega[capacitat];
    }

    // Afegeix un punt de càrrega al gestor si hi ha espai. Retorna cert si l'ha afegit i fals en cas contrari. 
    public boolean afegir(PuntCarrega puntCarrega) {
	// PENDENT
		boolean nouPuntCarregaAfegit = false;
		if (totalPuntsCarrega < puntsCarrega.length) {
			puntsCarrega[totalPuntsCarrega] = puntCarrega;
			nouPuntCarregaAfegit = true;
			totalPuntsCarrega++;
		}
		return nouPuntCarregaAfegit;
    }

    // Retorna un cadena de caràcters amb la informació de tots els vehicles
    public String obtenirLlistat() {
        // PENDENT
		String llistat = "";
		for (int i = 0; i < totalPuntsCarrega; i++){
			llistat = llistat + puntsCarrega[i].toString() + "\n";
		}
		return llistat;
    }

    // Retorna el punt de càrrega lliure més pròxim a lea coordenades passades per
    // paràmetre. Si no hi ha cap punt lliure retornar null
    public PuntCarrega getPuntCarregaLliureMesProxim(Coordenades c) {
        // PENDENT
    }

}
