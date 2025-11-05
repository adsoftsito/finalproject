// Clase que representa un nodo de la lista
class Node {
    int data;       // valor guardado
//    int semestre;       // valor guardado
//    String nombre;       // valor guardado
//    String campus;       // valor guardado

    Node next;      // referencia al siguiente nodo

    Node(int data) {
        this.data = data;
        this.next = null;
    }
}

// Clase que representa la lista ligada
class LinkedList {
    Node head; // primer nodo (inicio de la lista)

    // Agregar un elemento al final
    public void add(int data) {
        Node newNode = new Node(data);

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
    public void remove(int data) {
        if (head == null) {
            System.out.println("La lista está vacía.");
            return;
        }

        if (head.data == data) {
            head = head.next;
            return;
        }

        Node current = head;
        while (current.next != null && current.next.data != data) {
            current = current.next;
        }

        if (current.next == null) {
            System.out.println("Elemento no encontrado: " + data);
        } else {
            current.next = current.next.next;
        }
    }

    // Mostrar todos los elementos de la lista
    public void display() {
        Node current = head;
        System.out.print("Lista: ");
        while (current != null) {
            System.out.print(current.data + " -> ");
            current = current.next;
        }
        System.out.println("null");
    }
}

// Programa principal para probar la lista
public class LinkedListExample {
    public static void main(String[] args) {
        LinkedList list = new LinkedList();

        list.add(1);
        list.add(2);
        list.add(3);
        list.display();

        list.remove(2);
        list.display();

        list.add(4);
        list.display();
    }
}
