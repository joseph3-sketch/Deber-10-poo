package Modelo;

public abstract class Reptil extends Animal{
    private int temperaturaCorporal;


    public int getTemperaturaCorporal() {
        return temperaturaCorporal;
    }

    public void setTemperaturaCorporal(int temperaturaCorporal) {
        if(temperaturaCorporal <=0) throw new IllegalArgumentException("la temperatura no puede ser negativa");
        this.temperaturaCorporal = temperaturaCorporal;
    }

    public Reptil(int id, String nombre, int edad, double peso, int energia, String habitat, int temperaturaCorporal) {
        super(id, nombre, edad, peso, energia, habitat);
        setTemperaturaCorporal(temperaturaCorporal);
    }
    @Override public void mostrarInformacion(){
        super.mostrarInformacion(); System.out.println("| temperatura: "+ this.temperaturaCorporal);
    }
}
