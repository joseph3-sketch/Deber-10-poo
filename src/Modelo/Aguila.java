package Modelo;

import Contratos.Caminante;
import Contratos.Volador;

public class Aguila extends Ave implements Volador, Caminante {
    public Aguila(int id, String nombre, int edad, double peso, int energia, String habitat, double envergaduraAlas) {
        super(id, nombre, edad, peso, energia, habitat, envergaduraAlas);
    }

    @Override public void emitirSonido() {
        System.out.println("chillido agudo");
    }
    @Override public String obtenerTipoAnimal() { return "aguila"; }
    @Override public void volar() { consumirEnergia(15, "volar"); }
    @Override public void caminar() { consumirEnergia(5, "caminar"); }

    @Override public Aguila copia() {
        Aguila c = new Aguila(getId(), getNombre(), getEdad(), getPeso(), getEnergia(), getHabitat(), getEnvergaduraAlas());
        c.setCantidadAlimento(getCantidadAlimento());
        return c;
    }
}