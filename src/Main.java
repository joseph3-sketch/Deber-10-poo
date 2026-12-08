import Contratos.*;
import Modelo.*;
import Servicios.ParqueFauna;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Main {
    private static Scanner sc = new Scanner(System.in);
    private static ParqueFauna parque = new ParqueFauna();

    public static void main(String[] args) {
        int opcion = -1;

        while (opcion != 0) {
            mostrarMenuPrincipal();
            opcion = leerEntero("Seleccione una opción: ");

            switch (opcion) {
                case 1:
                    registrarNuevoAnimal();
                    break;
                case 2:
                    mostrarTodos();
                    break;
                case 3:
                    buscarPorId();
                    break;
                case 4:
                    buscarPorNombre();
                    break;
                case 5:
                    modificarAnimal();
                    break;
                case 6:
                    eliminarAnimal();
                    break;
                case 7:
                    escucharSonidos();
                    break;
                case 8:
                    clasificarPorTipo();
                    break;
                case 9:
                    submenuCapacidades();
                    break;
                case 10:
                    submenuActividades();
                    break;
                case 11:
                    alimentarAnimal();
                    break;
                case 12:
                    descansarAnimal();
                    break;
                case 13:
                    duplicarAnimal();
                    break;
                case 14:
                    mostrarVariasCapacidades();
                    break;
                case 15:
                    parque.mostrarEstadisticas();
                    break;
                case 0:
                    System.out.println("Saliendo del sistema ParqueFauna...");
                    break;
                default:
                    System.out.println("Opción inválida. Intente nuevamente.");
                    break;
            }
        }
    }

    private static void mostrarMenuPrincipal() {
        System.out.println("\n================ PARQUE DE FAUNA ================");
        System.out.println("1. Registrar animal");
        System.out.println("2. Mostrar todos los animales");
        System.out.println("3. Buscar animal por ID");
        System.out.println("4. Buscar animal por nombre");
        System.out.println("5. Modificar información de un animal");
        System.out.println("6. Eliminar animal");
        System.out.println("7. Escuchar sonidos");
        System.out.println("8. Clasificar animales por tipo");
        System.out.println("9. Clasificar animales por capacidad");
        System.out.println("10. Ejecutar actividad de un animal");
        System.out.println("11. Alimentar animal");
        System.out.println("12. Permitir descansar a un animal");
        System.out.println("13. Duplicar animal");
        System.out.println("14. Mostrar animales con varias capacidades");
        System.out.println("15. Mostrar estadísticas");
        System.out.println("0. Salir");
        System.out.println("=================================================");
    }

    private static void registrarNuevoAnimal() {
        System.out.println("\n--- SELECCIONE LA ESPECIE (1-27) ---");
        System.out.println("Mamíferos: 1.Delfín | 2.Foca | 3.Elefante | 4.Murciélago | 5.Hipopótamo | 6.Perro | 7.Orca | 8.León | 9.Mono | 10.Jaguar | 11.Guepardo | 12.Koala | 13.Nutria");
        System.out.println("Aves:      14.Pato | 15.Águila | 16.Pingüino | 17.Ganso | 18.Cisne | 19.Avestruz | 20.Flamenco | 21.Pelícano | 22.Tucán");
        System.out.println("Reptiles/Pez/Inv: 23.Tortuga terrestre | 24.Cocodrilo | 25.Iguana | 26.Tiburón | 27.Pulpo");

        int tipo = leerEntero("Número de especie: ");
        if (tipo < 1 || tipo > 27) {
            System.out.println("Especie no válida.");
            return;
        }

        int id = leerEntero("ID (positivo): ");
        if (parque.existeId(id)) {
            System.out.println("Error: El ID " + id + " ya existe en el parque.");
            return;
        }

        System.out.print("Nombre: ");
        String nombre = sc.nextLine();
        int edad = leerEntero("Edad: ");
        double peso = leerDouble("Peso (kg): ");
        int energia = leerEntero("Energía inicial (0-100): ");
        System.out.print("Hábitat: ");
        String habitat = sc.nextLine();
        int cantidadAlimento = 0;

        try {
            Animal nuevo = null;

            if (tipo >= 1 && tipo <= 13) {
                System.out.print("Tipo de pelaje: ");
                String pelaje = sc.nextLine();

                switch (tipo) {
                    case 1:
                        nuevo = new Delfin(id, nombre, edad, peso, energia, habitat,  pelaje);
                        break;
                    case 2:
                        nuevo = new Foca(id, nombre, edad, peso, energia, habitat, pelaje);
                        break;
                    case 3:
                        nuevo = new Elefante(id, nombre, edad, peso, energia, habitat,  pelaje);
                        break;
                    case 4:
                        nuevo = new Murcielago(id, nombre, edad, peso, energia, habitat,  pelaje);
                        break;
                    case 5:
                        nuevo = new Hipopotamo(id, nombre, edad, peso, energia, habitat,  pelaje);
                        break;
                    case 6:
                        nuevo = new Perro(id, nombre, edad, peso, energia, habitat,  pelaje);
                        break;
                    case 7:
                        nuevo = new Orca(id, nombre, edad, peso, energia, habitat,  pelaje);
                        break;
                    case 8:
                        nuevo = new Leon(id, nombre, edad, peso, energia, habitat,  pelaje);
                        break;
                    case 9:
                        nuevo = new Mono(id, nombre, edad, peso, energia, habitat, pelaje);
                        break;
                    case 10:
                        nuevo = new Jaguar(id, nombre, edad, peso, energia, habitat,  pelaje);
                        break;
                    case 11:
                        nuevo = new Guepardo(id, nombre, edad, peso, energia, habitat, pelaje);
                        break;
                    case 12:
                        nuevo = new Koala(id, nombre, edad, peso, energia, habitat,  pelaje);
                        break;
                    case 13:
                        nuevo = new Nutria(id, nombre, edad, peso, energia, habitat,  pelaje);
                        break;
                    default:
                        nuevo = null;
                        break;
                }
            } else if (tipo >= 14 && tipo <= 22) {
                double env = leerDouble("Envergadura de alas:");
                switch (tipo) {
                    case 14:
                        nuevo = new Pato(id, nombre, edad, peso, energia, habitat,  env);
                        break;
                    case 15:
                        nuevo = new Aguila(id, nombre, edad, peso, energia, habitat,  env);
                        break;
                    case 16:
                        nuevo = new Pinguino(id, nombre, edad, peso, energia, habitat,  env);
                        break;
                    case 17:
                        nuevo = new Ganso(id, nombre, edad, peso, energia, habitat, env);
                        break;
                    case 18:
                        nuevo = new Cisne(id, nombre, edad, peso, energia, habitat,  env);
                        break;
                    case 19:
                        nuevo = new Avestruz(id, nombre, edad, peso, energia, habitat,  env);
                        break;
                    case 20:
                        nuevo = new Flamenco(id, nombre, edad, peso, energia, habitat,  env);
                        break;
                    case 21:
                        nuevo = new Pelicano(id, nombre, edad, peso, energia, habitat,  env);
                        break;
                    case 22:
                        nuevo = new Tucan(id, nombre, edad, peso, energia, habitat,  env);
                        break;
                    default:
                        nuevo = null;
                        break;
                }
            } else if (tipo >= 23 && tipo <= 25) {
                int temp = leerEntero("Temperatura corporal (°C): ");

                switch (tipo) {
                    case 23:
                        nuevo = new TortugaTerrestre(id, nombre, edad, peso, energia, habitat,  temp);
                        break;
                    case 24:
                        nuevo = new Cocodrilo(id, nombre, edad, peso, energia, habitat,  temp);
                        break;
                    case 25:
                        nuevo = new Iguana(id, nombre, edad, peso, energia, habitat,  temp);
                        break;
                    default:
                        nuevo = null;
                        break;
                }
            } else if (tipo == 26) {
                System.out.print("Tipo de agua (Salada/Dulce): ");
                String agua = sc.nextLine();
                nuevo = new Tiburon(id, nombre, edad, peso, energia, habitat,  agua);
            } else if (tipo == 27) {
                int tentaculos = leerEntero("Número de tentáculos: ");
                nuevo = new Pulpo(id, nombre, edad, peso, energia, habitat,  tentaculos);
            }

            if (nuevo != null && parque.registrarAnimal(nuevo)) {
                System.out.println("¡Registro exitoso!");
            } else {
                System.out.println("No se pudo registrar el animal.");
            }
        } catch (IllegalArgumentException e) {
            System.out.println("Registro rechazado: " + e.getMessage());
        }
    }

    private static void mostrarTodos() {
        List<Animal> lista = parque.getAnimales();
        if (lista.isEmpty()) {
            System.out.println("No hay animales registrados.");
            return;
        }
        for (int i = 0; i < lista.size(); i++) {
            lista.get(i).mostrarInformacion();
        }
    }

    private static void buscarPorId() {
        int id = leerEntero("Ingrese ID a buscar: ");
        Animal a = parque.buscarPorId(id);
        if (a == null) {
            System.out.println("Animal con ID " + id + " no encontrado.");
        } else {
            a.mostrarInformacion();
        }
    }

    private static void buscarPorNombre() {
        System.out.print("Ingrese nombre a buscar: ");
        String nombre = sc.nextLine();
        List<Animal> lista = parque.buscarPorNombre(nombre);
        if (lista.isEmpty()) {
            System.out.println("No se encontraron animales con ese nombre.");
        } else {
            for (int i = 0; i < lista.size(); i++) {
                lista.get(i).mostrarInformacion();
            }
        }
    }

    private static void modificarAnimal() {
        int id = leerEntero("ID del animal a modificar: ");
        Animal a = parque.buscarPorId(id);
        if (a == null) {
            System.out.println("Animal no encontrado.");
            return;
        }
        try {
            System.out.print("Nuevo nombre (" + a.getNombre() + "): ");
            a.setNombre(sc.nextLine());
            a.setEdad(leerEntero("Nueva edad (" + a.getEdad() + "): "));
            a.setPeso(leerDouble("Nuevo peso (" + a.getPeso() + "): "));
            System.out.print("Nuevo hábitat (" + a.getHabitat() + "): ");
            a.setHabitat(sc.nextLine());
            System.out.println("Información actualizada correctamente.");
        } catch (IllegalArgumentException e) {
            System.out.println("Error al modificar: " + e.getMessage());
        }
    }

    private static void eliminarAnimal() {
        int id = leerEntero("ID del animal a eliminar: ");
        if (parque.eliminarAnimal(id)) {
            System.out.println("Animal eliminado y colecciones actualizadas.");
        } else {
            System.out.println("No existe un animal con ese ID.");
        }
    }

    private static void escucharSonidos() {
        List<Animal> lista = parque.getAnimales();
        if (lista.isEmpty()) {
            System.out.println("No hay animales en el parque.");
            return;
        }
        for (int i = 0; i < lista.size(); i++) {
            lista.get(i).emitirSonido();
        }
    }

    private static void clasificarPorTipo() {
        List<Animal> lista = parque.getAnimales();
        if (lista.isEmpty()) {
            System.out.println("No hay animales registrados.");
            return;
        }

        ArrayList<String> tipos = new ArrayList<>();
        for (int i = 0; i < lista.size(); i++) {
            String t = lista.get(i).obtenerTipoAnimal();
            if (!tipos.contains(t)) {
                tipos.add(t);
            }
        }

        for (int i = 0; i < tipos.size(); i++) {
            String tipoActual = tipos.get(i);
            int contador = 0;
            for (int j = 0; j < lista.size(); j++) {
                if (lista.get(j).obtenerTipoAnimal().equalsIgnoreCase(tipoActual)) {
                    contador++;
                }
            }
            System.out.println("\n>>> " + tipoActual.toUpperCase() + " (" + contador + ") <<<");
            for (int j = 0; j < lista.size(); j++) {
                if (lista.get(j).obtenerTipoAnimal().equalsIgnoreCase(tipoActual)) {
                    lista.get(j).mostrarInformacion();
                }
            }
        }
    }

    private static void submenuCapacidades() {
        int op = -1;
        while (op != 0) {
            System.out.println("\n--- SUBMENÚ CAPACIDADES ---");
            System.out.println("1. Voladores | 2. Nadadores | 3. Caminantes | 4. Trepadores | 5. Corredores | 6. Buceadores | 0. Regresar");
            op = leerEntero("Opción: ");
            switch (op) {
                case 1:
                    List<Volador> voladores = parque.getVoladores();
                    for (int i = 0; i < voladores.size(); i++) {
                        ((Animal) voladores.get(i)).mostrarInformacion();
                    }
                    break;
                case 2:
                    List<Nadador> nadadores = parque.getNadadores();
                    for (int i = 0; i < nadadores.size(); i++) {
                        ((Animal) nadadores.get(i)).mostrarInformacion();
                    }
                    break;
                case 3:
                    List<Caminante> caminantes = parque.getCaminantes();
                    for (int i = 0; i < caminantes.size(); i++) {
                        ((Animal) caminantes.get(i)).mostrarInformacion();
                    }
                    break;
                case 4:
                    List<Trepador> trepadores = parque.getTrepadores();
                    for (int i = 0; i < trepadores.size(); i++) {
                        ((Animal) trepadores.get(i)).mostrarInformacion();
                    }
                    break;
                case 5:
                    List<Corredor> corredores = parque.getCorredores();
                    for (int i = 0; i < corredores.size(); i++) {
                        ((Animal) corredores.get(i)).mostrarInformacion();
                    }
                    break;
                case 6:
                    List<Buceador> buceadores = parque.getBuceadores();
                    for (int i = 0; i < buceadores.size(); i++) {
                        ((Animal) buceadores.get(i)).mostrarInformacion();
                    }
                    break;
                case 0:
                    break;
                default:
                    System.out.println("Opción inválida.");
                    break;
            }
        }
    }

    private static void submenuActividades() {
        int op = -1;
        while (op != 0) {
            System.out.println("\n--- SUBMENÚ ACTIVIDADES ---");
            System.out.println("1. Volar (-15) | 2. Nadar (-10) | 3. Caminar (-5) | 4. Trepar (-12) | 5. Correr (-20) | 6. Bucear (-18) | 0. Regresar");
            op = leerEntero("Seleccione actividad: ");
            if (op >= 1 && op <= 6) {
                int id = leerEntero("ID del animal: ");
                parque.ejecutarActividad(id, op);
            } else if (op != 0) {
                System.out.println("Opción inválida.");
            }
        }
    }

    private static void alimentarAnimal() {
        int id = leerEntero("ID del animal: ");
        Animal a = parque.buscarPorId(id);
        if (a == null) {
            System.out.println("Animal no encontrado.");
            return;
        }
        int modo = leerEntero("1. Alimentar estándar (+20) | 2. Alimentar por cantidad (+5/unidad): ");
        if (modo == 1) {
            a.alimentar();
        } else if (modo == 2) {
            int cant = leerEntero("Cantidad de unidades: ");
            a.alimentar(cant);
        } else {
            System.out.println("Opción inválida.");
        }
    }

    private static void descansarAnimal() {
        int id = leerEntero("ID del animal: ");
        Animal a = parque.buscarPorId(id);
        if (a == null) {
            System.out.println("Animal no encontrado.");
            return;
        }
        int modo = leerEntero("1. Descanso estándar (+10) | 2. Descanso por minutos (+1/min): ");
        if (modo == 1) {
            a.descansar();
        } else if (modo == 2) {
            int min = leerEntero("Minutos: ");
            a.descansar(min);
        } else {
            System.out.println("Opción inválida.");
        }
    }

    private static void duplicarAnimal() {
        int idOrig = leerEntero("ID del animal a duplicar: ");
        int idNuevo = leerEntero("Nuevo ID único para la copia: ");
        Animal clon = parque.duplicarAnimal(idOrig, idNuevo);
        if (clon != null) {
            System.out.println("Animal duplicado con éxito: " + clon.getNombre() + " (ID: " + clon.getId() + ")");
        } else {
            System.out.println("No se pudo duplicar (ID original inexistente o nuevo ID repetido/inválido).");
        }
    }

    private static void mostrarVariasCapacidades() {
        boolean alguno = false;
        List<Animal> lista = parque.getAnimales();
        for (int i = 0; i < lista.size(); i++) {
            Animal a = lista.get(i);
            if (parque.contarCapacidades(a) > 1) {
                a.mostrarInformacion();
                alguno = true;
            }
        }
        if (!alguno) {
            System.out.println("No hay animales con múltiples capacidades registrados.");
        }
    }

    private static int leerEntero(String msg) {
        while (true) {
            try {
                System.out.print(msg);
                return Integer.parseInt(sc.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.println("Entrada inválida. Ingrese un número entero.");
            }
        }
    }

    private static double leerDouble(String msg) {
        while (true) {
            try {
                System.out.print(msg);
                return Double.parseDouble(sc.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.println("Entrada inválida. Ingrese un número decimal.");
            }
        }
    }
}