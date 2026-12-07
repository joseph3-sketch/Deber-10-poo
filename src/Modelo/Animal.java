package Modelo;

public abstract class Animal {
    private String nombre;
    private int id;
    private int edad;
    private double peso;
    private int energia;
    private String habitat;
    private int cantidadAlimento;

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        if(nombre.trim().isEmpty() || nombre == null) throw new IllegalArgumentException("el nombre no puede estar vacio");
        this.nombre = nombre;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        if (id <=0) throw new IllegalArgumentException("El id debe ser positivo");
        this.id = id;
    }

    public int getEdad() {
        return edad;
    }

    public void setEdad(int edad) {
        if(edad <0) throw new IllegalArgumentException("edad no puede ser negativa");
        this.edad = edad;
    }

    public double getPeso() {
        return peso;
    }

    public void setPeso(double peso) {
        if(peso <=0) throw new IllegalArgumentException("El peso no puede ser negativo ");
        this.peso = peso;
    }

    public int getEnergia() {
        return energia;
    }

    public void setEnergia(int energia) {
        if( energia<0 || energia >100) throw  new IllegalArgumentException("la energia debe esatr entre 0 y 100");
        this.energia = energia;
    }

    public String getHabitat() {
        return habitat;
    }

    public void setHabitat(String habitat) {
        if(habitat.trim().isEmpty() || habitat == null) throw new IllegalArgumentException("El habitat debe que estar asignado");
        this.habitat = habitat;
    }

    public int getCantidadAlimento() {
        return cantidadAlimento;
    }

    public void setCantidadAlimento(int cantidadAlimento) {
        if(cantidadAlimento <=0) throw new IllegalArgumentException("no puede ser negativo");
    }

    public Animal(int id, String nombre, int edad, double peso, int energia, String habitat) {
        setId(id);
        setNombre(nombre);
        setEdad(edad);
        setPeso(peso);
        setEnergia(energia);
        setHabitat(habitat);
        this.cantidadAlimento =0;
    }


    protected boolean consumirEnergia(int costo, String actividad) {
        if (this.energia < costo) {
            System.out.println("Energía insuficiente para que " + nombre + " realice: " + actividad
                    + " (Actual: " + energia + ", Requerida: " + costo + ").");
            return false;
        }
        this.energia -= costo;
        System.out.println(nombre + " (" + obtenerTipoAnimal() + ") realizó: " + actividad
                + ". Energía restante: " + this.energia);
        return true;
    }

    public abstract void emitirSonido();
    public abstract String obtenerTipoAnimal();
    public abstract Animal copia();

    public void alimentar(){
        this.energia = Math.min(100, this.energia +20);
        this.cantidadAlimento = this.cantidadAlimento +1;
        System.out.println("El animal: "+ this.nombre+" recibio alimento "+ " Su energia es de: "+ this.energia);

    };

    public void alimentar(int cantidad){
        if(cantidad <= 0) throw new IllegalArgumentException("la cantidad no puede ser negativa");
        this.energia = Math.min(100,this.energia + (cantidad * 5));
        this.cantidadAlimento ++;
        System.out.println("El animal: "+ this.nombre+" recibio: "+cantidad + " Su energia es de: "+ this.energia);
    }

    public void descansar(){
        this.energia = Math.min(100, this.energia +10);
        System.out.println("El animal: "+ this.nombre+" descanso " + " Su energia es de: "+ this.energia);
    }
    public void descansar(int tiempo){
        if (tiempo <=0) throw new IllegalArgumentException("el tiempo de descanso no puede ser negativo");
        this.energia = Math.min(100, this.energia + tiempo);
        System.out.println("El animal: "+ this.nombre+" descanso "+ tiempo + " minutos "+" Su energia es de: "+ this.energia);
    }

    public void mostrarInformacion() {
        System.out.printf("ID: %d | Tipo: %s | Nombre: %s | Edad: %d | Peso: %.2f kg | Energía: %d | Hábitat: %s | Alimentaciones: %d",
                id, obtenerTipoAnimal(), this.nombre,this.edad,this.peso, this.energia, this.habitat, this.cantidadAlimento);
    }

}

