package Modelo;

public abstract class Invertebrado extends Animal {
    private int numeroTentaculos;

    public Invertebrado(int id, String nombre, int edad, double peso, int energia, String habitat, int numeroTentaculos) {
        super(id, nombre, edad, peso, energia, habitat);
        setNumeroTentaculos(numeroTentaculos);
    }

    public int getNumeroTentaculos() {
        return numeroTentaculos;
    }

    public void setNumeroTentaculos(int numeroTentaculos) {
        if (numeroTentaculos < 0) {
            throw new IllegalArgumentException("El numero de tentaculos no puede ser negativo.");
        }
        this.numeroTentaculos = numeroTentaculos;
    }

    @Override
    public void mostrarInformacion() {
        super.mostrarInformacion();
        System.out.println(" | Tentaculos: " + numeroTentaculos);
    }
}