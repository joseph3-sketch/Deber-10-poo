package Modelo;

import Contratos.Trepador;
import Contratos.Volador;
public class Murcielago extends Mamifero implements Volador, Trepador {
    public Murcielago(int id, String nombre, int edad, double peso, int energia, String habitat, String tipoPelaje) {
        super(id, nombre, edad, peso, energia, habitat, tipoPelaje);
    }

    @Override public void emitirSonido(){System.out.println("Barrito");}
    @Override public String obtenerTipoAnimal(){return "Murcielago";}
    @Override public void volar(){consumirEnergia(5,"volar");}
    @Override public void trepar(){consumirEnergia(5,"trepar");}

    @Override public Murcielago copia(){
        Murcielago c = new Murcielago(getId(),getNombre(),getEdad(),getPeso(),getEnergia(),getHabitat(),getTipoPelaje());
        c.setCantidadAlimento(getCantidadAlimento());
        return c;
    }
}
