package Modelo;

import Contratos.Caminante;
import Contratos.Nadador;
import Contratos.Volador;

public class Pelicano extends Ave implements Volador, Nadador, Caminante {
    public Pelicano(int id, String nombre, int edad, double peso, int energia, String habitat,  double envergaduraAlas) {
        super(id, nombre, edad, peso, energia, habitat,  envergaduraAlas);
    }

    @Override public void emitirSonido() {
        System.out.println("grunido gutural");
    }
    @Override public String obtenerTipoAnimal() { return "pelicano"; }
    @Override public void volar() { consumirEnergia(15, "volar"); }
    @Override public void nadar() { consumirEnergia(10, "nadar"); }
    @Override public void caminar() { consumirEnergia(5, "caminar"); }

    @Override public Pelicano copia() {
        Pelicano c = new Pelicano(getId(), getNombre(), getEdad(), getPeso(), getEnergia(), getHabitat(), getEnvergaduraAlas());
        c.setCantidadAlimento(getCantidadAlimento());
        return c;
    }
}