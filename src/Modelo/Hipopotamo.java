package Modelo;
import Contratos.Buceador;
import Contratos.Caminante;
import Contratos.Nadador;
public class Hipopotamo extends Mamifero implements Caminante, Nadador, Buceador {
    public Hipopotamo(int id, String nombre, int edad, double peso, int energia, String habitat,  String tipoPelaje) {
        super(id, nombre, edad, peso, energia, habitat,  tipoPelaje);
    }
    @Override public void emitirSonido() { System.out.println(getNombre() + ": ¡Gruñido grave!"); }
    @Override public String obtenerTipoAnimal() { return "Hipopótamo"; }
    @Override public void caminar() { consumirEnergia(5, "caminar"); }
    @Override public void nadar() { consumirEnergia(10, "nadar"); }
    @Override public void bucear() { consumirEnergia(18, "bucear"); }

    @Override public Hipopotamo copia(){
        Hipopotamo c = new Hipopotamo(getId(),getNombre(),getEdad(),getPeso(),getEnergia(),getHabitat(),getTipoPelaje());
        c.setCantidadAlimento(getCantidadAlimento());
        return c;
    }
}
