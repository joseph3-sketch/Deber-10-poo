package Modelo;
import Contratos.Caminante;
import Contratos.Corredor;
import Contratos.Trepador;

public class Mono extends Mamifero implements Caminante, Trepador, Corredor {
    public Mono(int id, String nombre, int edad, double peso, int energia, String habitat,  String tipoPelaje) {
        super(id, nombre, edad, peso, energia, habitat,  tipoPelaje);
    }
    @Override public void emitirSonido() { System.out.println("Uh uh ah ah"); }
    @Override public String obtenerTipoAnimal() { return "Mono"; }
    @Override public void caminar() { consumirEnergia(5, "caminar"); }
    @Override public void trepar() { consumirEnergia(12, "trepar"); }
    @Override public void correr() { consumirEnergia(20, "correr"); }
    @Override public Mono copia() {
        Mono c = new Mono(getId(), getNombre(), getEdad(), getPeso(), getEnergia(), getHabitat(),  getTipoPelaje());
        c.setCantidadAlimento(getCantidadAlimento());
        return c;
    }
}