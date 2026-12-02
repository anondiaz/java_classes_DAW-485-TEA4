public class VehicleBEV extends Vehicle {

    // atributs
    private double tempsCarrega;
    private int tipusConnector;


    // constructor 
    public VehicleBEV(String matricula, String marca, String model, int autonomia, Coordenades ubicacio, double tempsCarrega, int tipusConnector){
        super(matricula, marca, model, autonomia, ubicacio);
        this.tempsCarrega = tempsCarrega;
        this.tipusConnector = tipusConnector;
    }


    // getters i setters
    public double getTempsCarrega(){
        return tempsCarrega;
    }
    
    public int getTipusConnector(){
        return tipusConnector;
    }

    public void setTempsCarrega(double tempsCarrega){
        this.tempsCarrega = tempsCarrega;
    }

    public void setTipusConnector(int tipusConnector){
        this.tipusConnector = tipusConnector;
    }    


    // mètode instància
    public String informacioConnector() {
        String connector;
        switch (this.tipusConnector) {
            case PuntCarrega.TYPE2:
                connector = "TYPE2";
                break;
            case PuntCarrega.CCS:
                connector = "CCS";
                break;
            default:
                connector = "CHADEMO";
        }
        return connector;
    }


    // toString
    @Override 
    public String toString(){
        String dades = super.toString();
        dades = dades.substring(0, dades.length() - 1);
        return dades + ", " + this.tempsCarrega + " hores, " + this.informacioConnector() + "}";
        
    }
}
