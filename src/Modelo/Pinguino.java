package Modelo;
import Contratos.Caminante;
import Contratos.Nadador;
import Contratos.Volador;
public class Pinguino extends Ave implements Nadador,Volador,Caminante{
    public Pinguino(int id, String nombre, int edad, double peso, int energia, String habitat, double envergaduraAlas) {
        super(id, nombre, edad, peso, energia, habitat,  envergaduraAlas);
    }

    @Override public void emitirSonido(){
        System.out.println("grazni");
    }
    @Override public String obtenerTipoAnimal(){return "pato";}
    @Override public void nadar(){consumirEnergia(10,"nadar");}
    @Override public void caminar(){consumirEnergia(5,"caminar");}
    @Override public void volar(){consumirEnergia(10,"volar");}

    @Override public Pinguino copia(){
        Pinguino c = new Pinguino(getId(),getNombre(),getEdad(),getPeso(),getEnergia(),getHabitat(),getEnvergaduraAlas());
        c.setCantidadAlimento(getCantidadAlimento());
        return c;
    }
}
