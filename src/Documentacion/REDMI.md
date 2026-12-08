Preguntas
¿Qué ventajas proporciona la herencia multinivel?
Permite organizar las clases en jerarquías lógicas (Animal -> Mamifero/Ave/Reptil/Pez/Invertebrado -> Especie concreta), evitando la duplicación de atributos comunes por grupo taxonómico (como tipoPelaje o envergaduraAlas) y reutilizando validaciones mediante super().

¿Por qué las capacidades son interfaces?
Porque habilidades como nadar, volar o trepar son transversales a distintos grupos biológicos (un pato, un delfín y un cocodrilo nadan sin pertenecer a la misma clase intermedia). Java no soporta herencia múltiple de clases, pero sí permite implementar múltiples interfaces.

¿Qué diferencia existe entre extends e implements?
extends establece una relación de herencia "es-un" entre clases (heredando estado, atributos y código concreto), mientras que implements obliga a una clase a cumplir el contrato de métodos definidos en una o más interfaces.

¿Por qué un animal puede pertenecer a varias colecciones?
Gracias al polimorfismo: en Java las colecciones almacenan referencias al mismo objeto en memoria. Si Pato implementa Volador, Nadador y Caminante, la misma instancia puede ser referenciada simultáneamente desde ArrayList<Volador>, ArrayList<Nadador> y ArrayList<Caminante>.

¿Qué ventaja proporciona el retorno covariante?
Permite que al sobrescribir public Animal copia() en cada subclase (por ejemplo, public Pato copia()), el método devuelva directamente el tipo específico sin obligar al código cliente a realizar un casting explícito posterior.

¿Por qué usar instanceof antes de un casting?
Para verificar en tiempo de ejecución que el objeto realmente implementa la interfaz o pertenece a la clase destino, previniendo excepciones fatales ClassCastException.

¿Qué ventajas ofrece HashMap frente a ArrayList al buscar por ID?
HashMap<Integer, Animal> ofrece búsqueda directa en tiempo constante promedio O(1) mediante clave única, mientras que un ArrayList requiere recorrer secuencialmente los elementos en tiempo lineal O(n).

¿Cómo incorporar una nueva especie sin modificar las clases existentes?
Basta con crear una nueva clase concreta en el paquete modelo que extienda de la clase abstracta intermedia correspondiente (Mamifero, Ave, etc.), implemente las interfaces de capacidad aplicables y defina su método copia(). Gracias al polimorfismo, ParqueFauna la clasificará automáticamente.
