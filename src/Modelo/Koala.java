package Modelo;
import Contratos.Caminante;
import Contratos.Trepador;

public class Koala extends Mamifero implements Caminante, Trepador {
    public Koala(int id, String nombre, int edad, double peso, int energia, String habitat,  String tipoPelaje) {
        super(id, nombre, edad, peso, energia, habitat, tipoPelaje);
    }
    @Override public void emitirSonido() { System.out.println("Ronquido nasal"); }
    @Override public String obtenerTipoAnimal() { return "Koala"; }
    @Override public void caminar() { consumirEnergia(5, "caminar"); }
    @Override public void trepar() { consumirEnergia(12, "trepar"); }
    @Override public Koala copia() {
        Koala c = new Koala(getId(), getNombre(), getEdad(), getPeso(), getEnergia(), getHabitat(), getTipoPelaje());
        c.setCantidadAlimento(getCantidadAlimento());
        return c;
    }
}