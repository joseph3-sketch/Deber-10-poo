package Modelo;
import Contratos.Caminante;
import Contratos.Corredor;
import Contratos.Nadador;
import Contratos.Trepador;

public class Jaguar extends Mamifero implements Caminante, Corredor, Trepador, Nadador {
    public Jaguar(int id, String nombre, int edad, double peso, int energia, String habitat, String tipoPelaje) {
        super(id, nombre, edad, peso, energia, habitat,  tipoPelaje);
    }
    @Override public void emitirSonido() { System.out.println("Rugido grave"); }
    @Override public String obtenerTipoAnimal() { return "Jaguar"; }
    @Override public void caminar() { consumirEnergia(5, "caminar"); }
    @Override public void correr() { consumirEnergia(20, "correr"); }
    @Override public void trepar() { consumirEnergia(12, "trepar"); }
    @Override public void nadar() { consumirEnergia(10, "nadar"); }
    @Override public Jaguar copia() {
        Jaguar c = new Jaguar(getId(), getNombre(), getEdad(), getPeso(), getEnergia(), getHabitat(),  getTipoPelaje());
        c.setCantidadAlimento(getCantidadAlimento());
        return c;
    }
}