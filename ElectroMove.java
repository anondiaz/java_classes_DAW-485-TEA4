public class ElectroMove {
	private static final int MAX_V = 20;
	private static final int MAX_PC = 10;

	public static void main(String[] args) {

		int opcio;

		// Creació del gestor de vehicles amb capacitat per a MAX_V elements
		GestorVehicles gestorV = new GestorVehicles(MAX_V); // PENDENT

		// Creació del gestor de vehicles amb capacitat per a MAX_PC elements
		GestorPuntsCarrega gestorPC = new GestorPuntsCarrega(MAX_PC); // PENDENT
		// inicialitzar les dades
		// PENDENT
		inicialitzar(gestorV, gestorPC);

		do {
			opcio = menu();
			switch (opcio) {
				case 1:
					// PENDENT
					System.out.println("Llista de tots els vehicles:\n");
					System.out.println(gestorV.obtenirLlistat());
					break;
				case 2:
					// PENDENT
					System.out.println("Llista de vehicles 100% elèctrics:\n");
					System.out.println(gestorV.obtenirLlistatPerTipus(GestorVehicles.BEV));
					System.out.println("Llista de vehicles híbrids endollables:\n");
					System.out.println(gestorV.obtenirLlistatPerTipus(GestorVehicles.PHEV));
					break;
				case 3:
					// PENDENT
					System.out.println(gestorV.obtenirLlistatPerMarques());
					break;
				case 4:
					// PENDENT
					break;
				case 5:
					// PENDENT
					break;
				case 6:
					// PENDENT
					break;
				case 7:
					System.out.println("\nSortint del programa...");
					break;
			}
		} while (opcio != 7);
		InputUtils.close();
	}

	public static void inicialitzar(GestorVehicles gestorV, GestorPuntsCarrega gestorPC) {

		// Creació dels 5 vehicles 100% elèctrics (BEV)
		VehicleBEV bev1 = new VehicleBEV("1234BBB", "BMW", "i4", 590, new Coordenades(41.3879, 2.1699),
				0.5, PuntCarrega.CCS);
		VehicleBEV bev2 = new VehicleBEV("5678CCC", "Hyundai", "Ioniq 5", 480, new Coordenades(41.3902, 2.1540),
				0.3, PuntCarrega.TYPE2);
		VehicleBEV bev3 = new VehicleBEV("9012DDD", "Kia", "EV6", 528, new Coordenades(41.4036, 2.1744),
				0.3, PuntCarrega.CCS);
		VehicleBEV bev4 = new VehicleBEV("3456EEE", "Volvo", "EX30", 475, new Coordenades(41.3809, 2.1228),
				0.4, PuntCarrega.CHADEMO);
		VehicleBEV bev5 = new VehicleBEV("7890FFF", "Nissan", "Leaf", 270, new Coordenades(41.3985, 2.1911),
				1.2, PuntCarrega.CHADEMO);

		// Creació dels 5 vehicles híbrids endollables (PHEV)
		VehiclePHEV phev1 = new VehiclePHEV("1111GGG", "BMW", "X5 xDrive50e", 100,
				new Coordenades(41.3701, 2.1400),
				25.7, 1.2);
		VehiclePHEV phev2 = new VehiclePHEV("2222HHH", "Hyundai", "Tucson PHEV", 62,
				new Coordenades(41.3650, 2.1310),
				13.8, 1.4);
		VehiclePHEV phev3 = new VehiclePHEV("3333III", "Kia", "Sportage PHEV", 70,
				new Coordenades(41.4110, 2.1600),
				13.8, 1.1);
		VehiclePHEV phev4 = new VehiclePHEV("4444JJJ", "Volvo", "XC60 Recharge", 78,
				new Coordenades(41.3820, 2.1780),
				18.8, 1.0);
		VehiclePHEV phev5 = new VehiclePHEV("5555KKK", "Kia", "Niro PHEV", 65, new Coordenades(41.3990, 0.6330),
				11.1,
				1.3);

		// Afegir els 10 vehicles al gestor
                // PENDENT
		Vehicle[] vehiclesInicials = {
			bev1, bev2, bev3, bev4, bev5,
			phev1, phev2, phev3, phev4, phev5
		};

		for (int i = 0; i < vehiclesInicials.length; i++) {
			gestorV.afegir(vehiclesInicials[i]);
		}


		// Creació dels 5 punts de càrrega
		PuntCarrega pc1 = new PuntCarrega("BCN-001", new Coordenades(41.4750, 2.1800),
				150.0, PuntCarrega.TYPE2);
		PuntCarrega pc2 = new PuntCarrega("BCN-002", new Coordenades(41.3000, 2.0500),
				150.0, PuntCarrega.CHADEMO);
		PuntCarrega pc3 = new PuntCarrega("GIR-001", new Coordenades(41.9900, 2.8000),
				100.0, PuntCarrega.CHADEMO);
		PuntCarrega pc4 = new PuntCarrega("TAR-001", new Coordenades(41.1200, 1.2200),
				100.0, PuntCarrega.CCS);
		PuntCarrega pc5 = new PuntCarrega("LLE-001", new Coordenades(41.6300, 0.6500),
				50.0, PuntCarrega.TYPE2);

		// Afegir els 5 punts de càrrega al gestor
                // PENDENT
		PuntCarrega[] puntsCarregaInicials = {
			pc1, pc2, pc3, pc4, pc5
		};

		for (int i = 0; i < puntsCarregaInicials.length; i++) {
			gestorPC.afegir(puntsCarregaInicials[i]);
		}
	}

	public static int menu() {
		// Mostrar le menú per pantalla
		System.out.println("\n\n\t\t GESTIÓ MOBILITAT ELÈCTRICA");
		System.out.println("\n\n\t1. Mostrar vehicles");
		System.out.println("\t2. Mostrar vehicles per tipus");
		System.out.println("\t3. Mostrar vehicles per marca");
		System.out.println("\t4. Mostrar punts de càrrega");
		System.out.println("\t5. Posar en càrrega vehicle");
		System.out.println("\t6. Donar d'alta vehicle");
		System.out.println("\t7. Sortir");
		System.out.print("\n\t\tEscull una opció: ");
		// Llegir l'opció
		int opcio = InputUtils.readInt(1, 7);
		System.out.println();
		// Retornar l'opció
		return opcio;
	}


	public static void posarEnCarrega(GestorVehicles gestorV, GestorPuntsCarrega gestorPC) {
	        // PENDENT
	}

	public static void altaVehicle(GestorVehicles gestorV) {
		// PENDENT
	}

}
