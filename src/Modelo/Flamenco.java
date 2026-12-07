package Modelo;

import Contratos.Caminante;
import Contratos.Nadador;
import Contratos.Volador;

public class Flamenco extends Ave implements Volador, Nadador, Caminante {
    public Flamenco(int id, String nombre, int edad, double peso, int energia, String habitat,  double envergaduraAlas) {
        super(id, nombre, edad, peso, energia, habitat, envergaduraAlas);
    }

    @Override public void emitirSonido() {
        System.out.println("graznido nasal");
    }
    @Override public String obtenerTipoAnimal() { return "flamenco"; }
    @Override public void volar() { consumirEnergia(15, "volar"); }
    @Override public void nadar() { consumirEnergia(10, "nadar"); }
    @Override public void caminar() { consumirEnergia(5, "caminar"); }

    @Override public Flamenco copia() {
        Flamenco c = new Flamenco(getId(), getNombre(), getEdad(), getPeso(), getEnergia(), getHabitat(),  getEnvergaduraAlas());
        c.setCantidadAlimento(getCantidadAlimento());
        return c;
    }
}