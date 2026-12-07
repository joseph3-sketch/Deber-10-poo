package Modelo;
import Contratos.Buceador;
import Contratos.Nadador;

public class Tiburon extends Pez implements Nadador, Buceador {
    public Tiburon(int id, String nombre, int edad, double peso, int energia, String habitat,  String tipoAgua) {
        super(id, nombre, edad, peso, energia, habitat,  tipoAgua);
    }
    @Override public void emitirSonido() {
        System.out.println("Movimiento silencioso en el agua");
    }
    @Override public String obtenerTipoAnimal() { return "Tiburon"; }
    @Override public void nadar() { consumirEnergia(10, "nadar"); }
    @Override public void bucear() { consumirEnergia(18, "bucear"); }

    @Override public Tiburon copia() {
        Tiburon c = new Tiburon(getId(), getNombre(), getEdad(), getPeso(), getEnergia(), getHabitat(), getTipoAgua());
        c.setCantidadAlimento(getCantidadAlimento());
        return c;
    }
}