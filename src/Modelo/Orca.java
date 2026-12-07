package Modelo;
import Contratos.Buceador;
import Contratos.Nadador;
public class Orca extends Mamifero implements Nadador, Buceador {
    public Orca(int id, String nombre, int edad, double peso, int energia, String habitat, String tipoPelaje) {
        super(id, nombre, edad, peso, energia, habitat,  tipoPelaje);
    }

    @Override public void emitirSonido() { System.out.println(getNombre() + ": ¡Canto marino!"); }
    @Override public String obtenerTipoAnimal() { return "Orca"; }
    @Override public void nadar() { consumirEnergia(10, "nadar"); }
    @Override public void bucear() { consumirEnergia(18, "bucear"); }

    @Override public Orca copia(){
        Orca c = new Orca(getId(),getNombre(),getEdad(),getPeso(),getEnergia(),getHabitat(),getTipoPelaje());
        c.setCantidadAlimento(getCantidadAlimento());
        return c;
    }
}
