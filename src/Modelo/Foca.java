package Modelo;
import Contratos.Buceador;
import Contratos.Caminante;
import Contratos.Nadador;
public class Foca extends Mamifero implements Nadador, Buceador,Caminante {
    public Foca(int id, String nombre, int edad, double peso, int energia, String habitat, String tipoPelaje) {
        super(id, nombre, edad, peso, energia, habitat, tipoPelaje);
    }
    @Override
    public void emitirSonido() {
        System.out.println("Arf");
    }

    @Override
    public String obtenerTipoAnimal() {
        return "Foca";
    }

    @Override
    public void nadar() {
        consumirEnergia(5, "nadar");
    }

    @Override
    public void caminar() {
        consumirEnergia(10, "nadar");

    }
    @Override
    public void bucear() {
        consumirEnergia(18, "ducear");
    }

    @Override public Foca copia(){
        Foca c = new Foca(getId(),getNombre(),getEdad(),getPeso(),getEnergia(),getHabitat(),getTipoPelaje());
        c.setCantidadAlimento(getCantidadAlimento());
        return c;
    }
}

