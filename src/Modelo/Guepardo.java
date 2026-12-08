package Modelo;
import Contratos.Caminante;
import Contratos.Corredor;

public class Guepardo extends Mamifero implements Caminante, Corredor {
    public Guepardo(int id, String nombre, int edad, double peso, int energia, String habitat,  String tipoPelaje) {
        super(id, nombre, edad, peso, energia, habitat,  tipoPelaje);
    }
    @Override public void emitirSonido() { System.out.println("Chirrio agudo"); }
    @Override public String obtenerTipoAnimal() { return "Guepardo"; }
    @Override public void caminar() { consumirEnergia(5, "caminar"); }
    @Override public void correr() { consumirEnergia(20, "correr"); }
    @Override public Guepardo copia() {
        Guepardo c = new Guepardo(getId(), getNombre(), getEdad(), getPeso(), getEnergia(), getHabitat(), getTipoPelaje());
        c.setCantidadAlimento(getCantidadAlimento());
        return c;
    }
}