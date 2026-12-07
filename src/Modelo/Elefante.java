package Modelo;
import Contratos.Caminante;
import Contratos.Nadador;
public class Elefante extends Mamifero implements Nadador,Caminante{
    public Elefante(int id, String nombre, int edad, double peso, int energia, String habitat,  String tipoPelaje) {
        super(id, nombre, edad, peso, energia, habitat, tipoPelaje);
    }

    @Override public void emitirSonido(){
        System.out.println("Prrr");
    }
    @Override public String obtenerTipoAnimal(){return "Elefante";}
    @Override public void nadar(){consumirEnergia(5,"nadar");}
    @Override public void caminar(){consumirEnergia(10,"nadar");}
    @Override public Elefante copia(){
        Elefante c = new Elefante(getId(),getNombre(),getEdad(),getPeso(),getEnergia(),getHabitat(),getTipoPelaje());
        c.setCantidadAlimento(getCantidadAlimento());
        return c;
    }
}

