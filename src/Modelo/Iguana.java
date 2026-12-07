package Modelo;
import Contratos.Caminante;
import Contratos.Nadador;
import Contratos.Trepador;

public class Iguana extends Reptil implements Caminante, Trepador, Nadador {
    public Iguana(int id, String nombre, int edad, double peso, int energia, String habitat, int temperaturaCorporal) {
        super(id, nombre, edad, peso, energia, habitat,  temperaturaCorporal);
    }

    @Override public void emitirSonido() {
        System.out.println("Siseo seco");
    }
    @Override public String obtenerTipoAnimal() { return "Iguana"; }
    @Override public void caminar() { consumirEnergia(5, "caminar"); }
    @Override public void trepar() { consumirEnergia(12, "trepar"); }
    @Override public void nadar() { consumirEnergia(10, "nadar"); }

    @Override public Iguana copia() {
        Iguana c = new Iguana(getId(), getNombre(), getEdad(), getPeso(), getEnergia(), getHabitat(), getTemperaturaCorporal());
        c.setCantidadAlimento(getCantidadAlimento());
        return c;
    }
}