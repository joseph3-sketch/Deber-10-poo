package Servicios;

import Contratos.*;
import Modelo.Animal;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public class ParqueFauna {
    private HashMap<Integer, Animal> animalesPorId = new HashMap<>();
    private ArrayList<Animal> animales = new ArrayList<>();
    private ArrayList<Volador> voladores = new ArrayList<>();
    private ArrayList<Nadador> nadadores = new ArrayList<>();
    private ArrayList<Caminante> caminantes = new ArrayList<>();
    private ArrayList<Trepador> trepadores = new ArrayList<>();
    private ArrayList<Corredor> corredores = new ArrayList<>();
    private ArrayList<Buceador> buceadores = new ArrayList<>();

    public boolean existeId(int id) {
        return animalesPorId.containsKey(id);
    }

    public boolean registrarAnimal(Animal animal) {
        if (animal == null) {
            return false;
        }
        if (existeId(animal.getId())) {
            return false;
        }
        animalesPorId.put(animal.getId(), animal);
        animales.add(animal);
        clasificarEnCapacidades(animal);
        return true;
    }

    private void clasificarEnCapacidades(Animal a) {
        if (a instanceof Volador) {
            voladores.add((Volador) a);
        }
        if (a instanceof Nadador) {
            nadadores.add((Nadador) a);
        }
        if (a instanceof Caminante) {
            caminantes.add((Caminante) a);
        }
        if (a instanceof Trepador) {
            trepadores.add((Trepador) a);
        }
        if (a instanceof Corredor) {
            corredores.add((Corredor) a);
        }
        if (a instanceof Buceador) {
            buceadores.add((Buceador) a);
        }
    }

    public boolean eliminarAnimal(int id) {
        Animal a = animalesPorId.remove(id);
        if (a == null) {
            return false;
        }

        animales.remove(a);
        if (a instanceof Volador) {
            voladores.remove(a);
        }
        if (a instanceof Nadador) {
            nadadores.remove(a);
        }
        if (a instanceof Caminante) {
            caminantes.remove(a);
        }
        if (a instanceof Trepador) {
            trepadores.remove(a);
        }
        if (a instanceof Corredor) {
            corredores.remove(a);
        }
        if (a instanceof Buceador) {
            buceadores.remove(a);
        }
        return true;
    }

    public Animal duplicarAnimal(int idOriginal, int nuevoId) {
        Animal original = buscarPorId(idOriginal);
        if (original == null || existeId(nuevoId) || nuevoId <= 0) {
            return null;
        }
        Animal clon = original.copia();
        clon.setId(nuevoId);
        registrarAnimal(clon);
        return clon;
    }

    public Animal buscarPorId(int id) {
        return animalesPorId.get(id);
    }

    public List<Animal> buscarPorNombre(String nombre) {
        ArrayList<Animal> encontrados = new ArrayList<>();
        for (int i = 0; i < animales.size(); i++) {
            Animal a = animales.get(i);
            if (a.getNombre().equalsIgnoreCase(nombre.trim())) {
                encontrados.add(a);
            }
        }
        return encontrados;
    }

    public List<Animal> getAnimales() {
        return animales;
    }

    public List<Volador> getVoladores() {
        return voladores;
    }

    public List<Nadador> getNadadores() {
        return nadadores;
    }

    public List<Caminante> getCaminantes() {
        return caminantes;
    }

    public List<Trepador> getTrepadores() {
        return trepadores;
    }

    public List<Corredor> getCorredores() {
        return corredores;
    }

    public List<Buceador> getBuceadores() {
        return buceadores;
    }

    public int contarCapacidades(Animal a) {
        int contador = 0;
        if (a instanceof Volador) contador++;
        if (a instanceof Nadador) contador++;
        if (a instanceof Caminante) contador++;
        if (a instanceof Trepador) contador++;
        if (a instanceof Corredor) contador++;
        if (a instanceof Buceador) contador++;
        return contador;
    }

    public void ejecutarActividad(int id, int opcionActividad) {
        Animal a = buscarPorId(id);
        if (a == null) {
            System.out.println("No existe ningun animal con ID " + id + ".");
            return;
        }

        switch (opcionActividad) {
            case 1:
                if (a instanceof Volador) {
                    Volador v = (Volador) a;
                    v.volar();
                } else {
                    System.out.println("Capacidad no soportada: " + a.obtenerTipoAnimal() + " no puede volar.");
                }
                break;
            case 2:
                if (a instanceof Nadador) {
                    Nadador n = (Nadador) a;
                    n.nadar();
                } else {
                    System.out.println("Capacidad no soportada: " + a.obtenerTipoAnimal() + " no puede nadar.");
                }
                break;
            case 3:
                if (a instanceof Caminante) {
                    Caminante c = (Caminante) a;
                    c.caminar();
                } else {
                    System.out.println("Capacidad no soportada: " + a.obtenerTipoAnimal() + " no puede caminar.");
                }
                break;
            case 4:
                if (a instanceof Trepador) {
                    Trepador t = (Trepador) a;
                    t.trepar();
                } else {
                    System.out.println("Capacidad no soportada: " + a.obtenerTipoAnimal() + " no puede trepar.");
                }
                break;
            case 5:
                if (a instanceof Corredor) {
                    Corredor co = (Corredor) a;
                    co.correr();
                } else {
                    System.out.println("Capacidad no soportada: " + a.obtenerTipoAnimal() + " no puede correr.");
                }
                break;
            case 6:
                if (a instanceof Buceador) {
                    Buceador b = (Buceador) a;
                    b.bucear();
                } else {
                    System.out.println("Capacidad no soportada: " + a.obtenerTipoAnimal() + " no puede bucear.");
                }
                break;
            default:
                System.out.println("Actividad invalida.");
                break;
        }
    }

    public void mostrarEstadisticas() {
        System.out.println("\n=== ESTADISTICAS DEL PARQUE DE FAUNA ===");
        int total = animales.size();
        System.out.println("Total de animales registrados: " + total);

        if (total == 0) {
            System.out.println("No hay animales registrados para calcular promedios o extremos.");
            return;
        }

        int unaCap = 0;
        int dosCap = 0;
        int tresOMasCap = 0;
        double sumaEdad = 0;
        double sumaPeso = 0;
        double sumaEnergia = 0;
        int totalAlimentaciones = 0;

        Animal mayorPeso = animales.get(0);
        Animal mayorEdad = animales.get(0);
        ArrayList<Animal> energiaBaja = new ArrayList<>();
        ArrayList<String> tiposUnicos = new ArrayList<>();

        for (int i = 0; i < animales.size(); i++) {
            Animal a = animales.get(i);

            if (!tiposUnicos.contains(a.obtenerTipoAnimal())) {
                tiposUnicos.add(a.obtenerTipoAnimal());
            }

            int caps = contarCapacidades(a);
            if (caps == 1) {
                unaCap++;
            } else if (caps == 2) {
                dosCap++;
            } else if (caps >= 3) {
                tresOMasCap++;
            }

            sumaEdad = sumaEdad + a.getEdad();
            sumaPeso = sumaPeso + a.getPeso();
            sumaEnergia = sumaEnergia + a.getEnergia();
            totalAlimentaciones = totalAlimentaciones + a.getCantidadAlimento();

            if (a.getPeso() > mayorPeso.getPeso()) {
                mayorPeso = a;
            }
            if (a.getEdad() > mayorEdad.getEdad()) {
                mayorEdad = a;
            }
            if (a.getEnergia() < 20) {
                energiaBaja.add(a);
            }
        }

        System.out.println("\n--- Por Tipo de Animal ---");
        for (int i = 0; i < tiposUnicos.size(); i++) {
            String tipo = tiposUnicos.get(i);
            int cantidadTipo = 0;
            for (int j = 0; j < animales.size(); j++) {
                if (animales.get(j).obtenerTipoAnimal().equalsIgnoreCase(tipo)) {
                    cantidadTipo++;
                }
            }
            System.out.println("  - " + tipo + ": " + cantidadTipo);
        }

        System.out.println("\n--- Por Capacidad ---");
        System.out.println("  - Voladores: " + voladores.size() + " | Nadadores: " + nadadores.size()
                + " | Caminantes: " + caminantes.size());
        System.out.println("  - Trepadores: " + trepadores.size() + " | Corredores: " + corredores.size()
                + " | Buceadores: " + buceadores.size());

        System.out.println("\n--- Distribucion por Numero de Capacidades ---");
        System.out.println("  - 1 capacidad: " + unaCap + " | 2 capacidades: " + dosCap + " | 3 o mas: " + tresOMasCap);

        System.out.println("\n--- Promedios y Extremos ---");
        System.out.printf("  - Edad promedio: %.2f anos | Peso promedio: %.2f kg | Energia promedio: %.2f%n",
                (sumaEdad / total), (sumaPeso / total), (sumaEnergia / total));
        System.out.println("  - Mayor peso: " + mayorPeso.getNombre() + " (" + mayorPeso.getPeso() + " kg)");
        System.out.println("  - Mayor edad: " + mayorEdad.getNombre() + " (" + mayorEdad.getEdad() + " anos)");
        System.out.println("  - Total de alimentaciones realizadas: " + totalAlimentaciones);

        System.out.println("  - Animales con energia inferior a 20: " + energiaBaja.size());
        for (int i = 0; i < energiaBaja.size(); i++) {
            Animal a = energiaBaja.get(i);
            System.out.println("      * [ID " + a.getId() + "] " + a.getNombre() + " (Energia: " + a.getEnergia() + ")");
        }
    }
}