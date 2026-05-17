# Proyecto Final

## Descripción
Este proyecto implementa desde cero un Árbol Binario de Búsqueda (BST) en Java, cumpliendo con los requisitos del curso de Estructuras de Datos de la Universidad Da Vinci de Guatemala.  
El BST almacena números enteros y permite realizar operaciones de inserción, búsqueda, eliminación y recorridos.

---

## Funcionalidades Implementadas
- **Inserción (`insert`)**: Coloca el nodo en la posición correcta manteniendo las reglas del BST.
- **Búsqueda (`search`)**: Retorna `true` o `false` si un valor existe en el árbol.
- **Eliminación (`delete`)**: Contempla los tres casos críticos:
  1. Nodo sin hijos.
  2. Nodo con un hijo.
  3. Nodo con dos hijos (reemplazo por sucesor in-order).
- **Recorridos**:
  - In-Order
  - Pre-Order
  - Post-Order

---

## Estructura del Código
- `Main.java`: Clase principal para ejecutar pruebas.
    * `Node.java`: Clase que define la estructura de un nodo.
    * `BST.java`: Clase que implementa el Árbol Binario de Búsqueda.
Tanto `Node.java` como `BST.java` estan en el archivo principal `Main.java`
---

## Ejecución
1. Compilar el código:
   `bash`
   javac `Main.java`
2. ejecutar el codigo:
   Usar Visual studio code o java
   java `Main`
