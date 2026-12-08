package Modelo;
import Contratos.Buceador;
import Contratos.Caminante;
import Contratos.Nadador;

public class Nutria extends Mamifero implements Caminante, Nadador, Buceador {
    public Nutria(int id, String nombre, int edad, double peso, int energia, String habitat,  String tipoPelaje) {
        super(id, nombre, edad, peso, energia, habitat,  tipoPelaje);
    }
    @Override public void emitirSonido() { System.out.println("Chillido jugueton"); }
    @Override public String obtenerTipoAnimal() { return "Nutria"; }
    @Override public void caminar() { consumirEnergia(5, "caminar"); }
    @Override public void nadar() { consumirEnergia(10, "nadar"); }
    @Override public void bucear() { consumirEnergia(18, "bucear"); }
    @Override public Nutria copia() {
        Nutria c = new Nutria(getId(), getNombre(), getEdad(), getPeso(), getEnergia(), getHabitat(),  getTipoPelaje());
        c.setCantidadAlimento(getCantidadAlimento());
        return c;
    }
}