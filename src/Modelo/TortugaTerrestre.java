package Modelo;
import Contratos.Caminante;

public class TortugaTerrestre extends Reptil implements Caminante{
    public TortugaTerrestre(int id, String nombre, int edad, double peso, int energia, String habitat,  int temperaturaCorporal) {
        super(id, nombre, edad, peso, energia, habitat,temperaturaCorporal);
    }

    @Override public void emitirSonido() {
        System.out.println("Soplid");
    }
    @Override public String obtenerTipoAnimal() { return "Tortuga Terrestre"; }
    @Override public void caminar() { consumirEnergia(5, "caminar"); }

    @Override public TortugaTerrestre copia() {
        TortugaTerrestre c = new TortugaTerrestre(getId(), getNombre(), getEdad(), getPeso(), getEnergia(), getHabitat(), getTemperaturaCorporal());
        c.setCantidadAlimento(getCantidadAlimento());
        return c;
    }
}
