package Modelo;

public abstract class Ave extends Animal{
    private double envergaduraAlas;


    public double getEnvergaduraAlas() {
        return envergaduraAlas;
    }

    public void setEnvergaduraAlas(double envergaduraAlas) {
        this.envergaduraAlas = envergaduraAlas;
    }

    public Ave(int id, String nombre, int edad, double peso, int energia, String habitat, double envergaduraAlas) {
        super(id, nombre, edad, peso, energia, habitat);
        setEnvergaduraAlas(envergaduraAlas);
    }
    @Override public void mostrarInformacion(){
        super.mostrarInformacion(); System.out.println("| Envergadura de las alas: "+ envergaduraAlas);
    }
}
