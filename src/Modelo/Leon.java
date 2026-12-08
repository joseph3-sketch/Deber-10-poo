package Modelo;
import Contratos.Caminante;
import Contratos.Corredor;

public class Leon extends Mamifero implements Caminante, Corredor {
    public Leon(int id, String nombre, int edad, double peso, int energia, String habitat,  String tipoPelaje) {
        super(id, nombre, edad, peso, energia, habitat, tipoPelaje);
    }
    @Override public void emitirSonido() { System.out.println("Rugido"); }
    @Override public String obtenerTipoAnimal() { return "Leon"; }
    @Override public void caminar() { consumirEnergia(5, "caminar"); }
    @Override public void correr() { consumirEnergia(20, "correr"); }
    @Override public Leon copia() {
        Leon c = new Leon(getId(), getNombre(), getEdad(), getPeso(), getEnergia(), getHabitat(),  getTipoPelaje());
        c.setCantidadAlimento(getCantidadAlimento());
        return c;
    }
}