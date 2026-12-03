public class VehiclePHEV extends Vehicle {

    // atributs
    private double capacitatBateria;
    private double consumCombustible;

    // constructor 
    public VehiclePHEV(String matricula, String marca, String model, int autonomia, Coordenades ubicacio, double capacitatBateria, double consumCombustible){
        // Cridem la superclase per completar les dades
        super(matricula, marca, model, autonomia, ubicacio);
        this.capacitatBateria = capacitatBateria;
        this.consumCombustible = consumCombustible;
    }

    // getters i setters
    public double getCapacitatBateria() {
        return this.capacitatBateria;
    }

    public double getConsumCombustible() {
        return this.consumCombustible;
    }

    public void setCapacitatBateria(double capacitatBateria) {
        this.capacitatBateria = capacitatBateria;
    }

    public void setConsumCombustible(double consumCombustible) {
        this.consumCombustible = consumCombustible;
    }



    // toString
    @Override 
    public String toString(){
		// Cridem el toString de la superclasse
        String dades = super.toString();
        dades = dades.substring(0, dades.length() - 1);
        return dades + ", " + this.capacitatBateria + " kWh, " + this.consumCombustible + " l/100km}";
    }

}
