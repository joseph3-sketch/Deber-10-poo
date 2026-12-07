package Modelo;

import Contratos.Buceador;
import Contratos.Caminante;
import Contratos.Nadador;

public class Cocodrilo extends Reptil implements Caminante, Nadador, Buceador {
    public Cocodrilo(int id, String nombre, int edad, double peso, int energia, String habitat, int temperaturaCorporal) {
        super(id, nombre, edad, peso, energia, habitat,  temperaturaCorporal);
    }

    @Override public void emitirSonido() {
        System.out.println("Bramido gutural");
    }
    @Override public String obtenerTipoAnimal() { return "Cocodrilo"; }
    @Override public void caminar() { consumirEnergia(5, "caminar"); }
    @Override public void nadar() { consumirEnergia(10, "nadar"); }
    @Override public void bucear() { consumirEnergia(18, "bucear"); }

    @Override public Cocodrilo copia() {
        Cocodrilo c = new Cocodrilo(getId(), getNombre(), getEdad(), getPeso(), getEnergia(), getHabitat(), getTemperaturaCorporal());
        c.setCantidadAlimento(getCantidadAlimento());
        return c;
    }
}