// Clase que representa un nodo de la lista
class Node {
    int id;       // valor guardado
    String nombre;       // valor guardado
    String carrera;       // valor guardado
    int semestre;       // valor guardado

    Node next;      // referencia al siguiente nodo

    Node(int data, String nombre, String carrera, int semestre) {
        this.id = data;
        this.nombre = nombre;
        this.carrera = carrera;
        this.semestre = semestre;
        this.next = null;
    }
}

// Clase que representa la lista ligada
class LinkedList {
    Node head; // primer nodo (inicio de la lista)

    // Agregar un elemento al final
    public void add(int id, String nombre, String carrera, int semestre) {
        Node newNode = new Node(id, nombre, carrera, semestre);

        if (head == null) {   // si la lista está vacía
            head = newNode;
            return;
        }

        Node current = head;
        while (current.next != null) {
            current = current.next;
        }
        current.next = newNode;
    }

    // Eliminar el primer elemento que coincida con el valor
    public void remove(int id) {
        if (head == null) {
            System.out.println("La lista está vacía.");
            return;
        }

        if (head.id == id) {
            head = head.next;
            return;
        }

        Node current = head;
        while (current.next != null && current.next.id != id) {
            current = current.next;
        }

        if (current.next == null) {
            System.out.println("Elemento no encontrado: " + id);
        } else {
            current.next = current.next.next;
        }
    }

    // Mostrar todos los elementos de la lista
    public void display() {
        Node current = head;
        System.out.print("Lista: ");
        while (current != null) {
            System.out.print( "(" +
                              current.id + "|" + 
                              current.nombre + "|" + 
                              current.carrera + "|" +
                              current.semestre + 
                              ")" +
                              " -> ");
            current = current.next;
        }
        System.out.println("null");
    }
}

// Programa principal para probar la lista
public class LinkedListStudent {
    public static void main(String[] args) {
        LinkedList list = new LinkedList();

        list.add(1, "adsoft", "IT", 9);
        list.add(2, "alexis", "IT", 3);
        list.add(3, "mariam", "IT",3);
        list.display();

        list.remove(2);
        list.display();

        list.add(4, "luis", "IT", 3);
        list.display();
    }
}
