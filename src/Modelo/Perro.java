package Modelo;

import Contratos.Caminante;
import Contratos.Corredor;
import Contratos.Nadador;

public class Perro extends Mamifero implements Caminante, Corredor, Nadador {
    public Perro(int id, String nombre, int edad, double peso, int energia, String habitat,  String tipoPelaje) {
        super(id, nombre, edad, peso, energia, habitat, tipoPelaje);
    }

    @Override public void emitirSonido() { System.out.println(getNombre() + ": ¡Guau, guau!"); }
    @Override public String obtenerTipoAnimal() { return "Perro"; }
    @Override public void caminar() { consumirEnergia(5, "caminar"); }
    @Override public void correr() { consumirEnergia(20, "correr"); }
    @Override public void nadar() { consumirEnergia(10, "nadar"); }

    @Override public Perro copia(){
        Perro c = new Perro(getId(),getNombre(),getEdad(),getPeso(),getEnergia(),getHabitat(),getTipoPelaje());
        c.setCantidadAlimento(getCantidadAlimento());
        return c;
    }
}
