package Modelo;
import Contratos.Caminante;
import Contratos.Nadador;
import Contratos.Volador;

public class Pato extends Ave implements Volador, Nadador, Caminante {
    public Pato(int id, String nombre, int edad, double peso, int energia, String habitat,  double envergaduraAlas) {
        super(id, nombre, edad, peso, energia, habitat,  envergaduraAlas);
    }

    @Override public void emitirSonido() {
        System.out.println("cuac");
    }
    @Override public String obtenerTipoAnimal() { return "pato"; }
    @Override public void volar() { consumirEnergia(15, "volar"); }
    @Override public void nadar() { consumirEnergia(10, "nadar"); }
    @Override public void caminar() { consumirEnergia(5, "caminar"); }

    @Override public Pato copia() {
        Pato c = new Pato(getId(), getNombre(), getEdad(), getPeso(), getEnergia(), getHabitat(), getEnvergaduraAlas());
        c.setCantidadAlimento(getCantidadAlimento());
        return c;
    }
}