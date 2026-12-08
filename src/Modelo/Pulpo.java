package Modelo;
import Contratos.Buceador;
import Contratos.Nadador;

public class Pulpo extends Invertebrado implements Nadador, Buceador {
    public Pulpo(int id, String nombre, int edad, double peso, int energia, String habitat,  int numeroTentaculos) {
        super(id, nombre, edad, peso, energia, habitat,  numeroTentaculos);
    }
    @Override public void emitirSonido() { System.out.println("Propulsion a chorro de agua"); }
    @Override public String obtenerTipoAnimal() { return "Pulpo"; }
    @Override public void nadar() { consumirEnergia(10, "nadar"); }
    @Override public void bucear() { consumirEnergia(18, "bucear"); }
    @Override public Pulpo copia() {
        Pulpo c = new Pulpo(getId(), getNombre(), getEdad(), getPeso(), getEnergia(), getHabitat(),  getNumeroTentaculos());
        c.setCantidadAlimento(getCantidadAlimento());
        return c;
    }
}