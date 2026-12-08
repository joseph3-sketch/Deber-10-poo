# Tabla de Pruebas de Funcionamiento - ParqueFauna

| N.º | Caso de Prueba | Entrada / Acción | Resultado Esperado | Resultado Obtenido | Estado |
| :--- | :--- | :--- | :--- | :--- | :--- |
| 1 | Registrar animal válido | Pato, ID 1, "Lucas", 2 años, 1.5 kg, Energía 100 | Registro exitoso | `¡Registro exitoso!` | Aprobado |
| 2 | ID existente | Registrar otro animal con ID 1 | Rechazado | `Error: El ID 1 ya existe en el parque.` | Aprobado |
| 3 | Edad negativa | Registrar animal con edad -3 | Rechazada | `Registro rechazado: La edad no puede ser negativa.` | Aprobado |
| 4 | Peso negativo | Registrar animal con peso -2.5 | Rechazado | `Registro rechazado: El peso debe ser mayor que cero.` | Aprobado |
| 5 | Buscar animal inexistente | Buscar ID 999 | Mensaje informativo | `Animal con ID 999 no encontrado.` | Aprobado |
| 6 | Pato vuela con energía 100 | Ejecutar actividad Volar en Pato (ID 1) | 85 | `Energía restante: 85` | Aprobado |
| 7 | Elefante intenta volar | Ejecutar actividad Volar en Elefante | Capacidad no soportada | `Capacidad no soportada: Elefante no puede volar.` | Aprobado |
| 8 | Delfín nada con energía 5 | Ejecutar actividad Nadar en Delfín con energía 5 | Energía insuficiente | `Energía insuficiente para que ... realice: nadar` | Aprobado |
| 9 | Alimentar sin parámetros con energía 90 | Alimentar estándar a animal con energía 90 | 100 | `Energía: 100` (tope máximo respetado) | Aprobado |
| 10 | Descansar 30 min con energía 80 | Descansar 30 minutos a animal con energía 80 | 100 | `Energía actual: 100` (tope máximo respetado) | Aprobado |
| 11 | Duplicar animal | Duplicar ID 1 asignando nuevo ID 2 | Objeto independiente | `Animal duplicado con éxito: Lucas (ID: 2)` | Aprobado |
| 12 | Modificar copia | Cambiar nombre de ID 2 a "Lucas Jr" | Original sin cambios | ID 1 conserva nombre "Lucas"; ID 2 muestra "Lucas Jr" | Aprobado |
| 13 | Eliminar animal | Eliminar ID 2 | Colecciones actualizadas | Eliminado de `HashMap`, `animales` y listas de interfaz | Aprobado |
| 14 | Clasificar varias capacidades | Opción 14 con Pato registrado | Listas correspondientes | Muestra Pato (Volador, Nadador, Caminante) | Aprobado |
| 15 | Estadísticas sin animales | Opción 15 con parque vacío | Sin errores | `Total de animales registrados: 0` sin división por cero | Aprobado |
| 16 | Opción inválida | Ingresar opción 99 en el menú | Mensaje y retorno al menú | `Opción inválida. Intente nuevamente.` | Aprobado |