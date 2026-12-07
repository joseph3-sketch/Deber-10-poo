package Modelo;
import Contratos.Trepador;
import Contratos.Volador;

public class Tucan extends Ave implements Volador, Trepador {
    public Tucan(int id, String nombre, int edad, double peso, int energia, String habitat, double envergaduraAlas) {
        super(id, nombre, edad, peso, energia, habitat,  envergaduraAlas);
    }

    @Override public void emitirSonido() {
        System.out.println("Cric crac");
    }
    @Override public String obtenerTipoAnimal() { return "Tucan"; }
    @Override public void volar() { consumirEnergia(15, "volar"); }
    @Override public void trepar() { consumirEnergia(12, "trepar"); }

    @Override public Tucan copia() {
        Tucan c = new Tucan(getId(), getNombre(), getEdad(), getPeso(), getEnergia(), getHabitat(), getEnvergaduraAlas());
        c.setCantidadAlimento(getCantidadAlimento());
        return c;
    }
}