package Modelo;
import Contratos.Buceador;
import Contratos.Nadador;
public class Delfin extends Mamifero implements Nadador, Buceador {

    public Delfin(int id, String nombre, int edad, double peso, int energia, String habitat, String tipoPelaje) {
        super(id, nombre, edad, peso, energia, habitat, tipoPelaje);
    }

    @Override public void emitirSonido(){
        System.out.println("Clic clic");
    }
    @Override public String obtenerTipoAnimal(){return "Delfin";}
    @Override public void nadar(){consumirEnergia(10,"nadar");}
    @Override public void bucear(){consumirEnergia(10,"bucear");}

    @Override public Delfin copia(){
        Delfin c = new Delfin(getId(),getNombre(),getEdad(),getPeso(),getEnergia(),getHabitat(),getTipoPelaje());
        c.setCantidadAlimento(getCantidadAlimento());
        return c;
    }

}

