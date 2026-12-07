package Modelo;

import Contratos.Caminante;
import Contratos.Corredor;

public class Avestruz extends Ave implements Caminante, Corredor {
    public Avestruz(int id, String nombre, int edad, double peso, int energia, String habitat, double envergaduraAlas) {
        super(id, nombre, edad, peso, energia, habitat,  envergaduraAlas);
    }

    @Override public void emitirSonido() {
        System.out.println("bramido profundo");
    }
    @Override public String obtenerTipoAnimal() { return "avestruz"; }
    @Override public void caminar() { consumirEnergia(5, "caminar"); }
    @Override public void correr() { consumirEnergia(20, "correr"); }

    @Override public Avestruz copia() {
        Avestruz c = new Avestruz(getId(), getNombre(), getEdad(), getPeso(), getEnergia(), getHabitat(), getEnvergaduraAlas());
        c.setCantidadAlimento(getCantidadAlimento());
        return c;
    }
}