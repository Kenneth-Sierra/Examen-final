// Clase Nodo
class Node {
    int value;
    Node left, right;

    Node(int val) {
        value = val;
        left = right = null;
    }
}

// Clase BST
class BST {
    Node root;

    // Inserción
    void insert(int val) {
        root = insertRec(root, val);
    }

    Node insertRec(Node node, int val) {
        if (node == null) return new Node(val);
        if (val < node.value) node.left = insertRec(node.left, val);
        else if (val > node.value) node.right = insertRec(node.right, val);
        return node;
    }

    // Búsqueda
    boolean search(int val) {
        return searchRec(root, val);
    }

    boolean searchRec(Node node, int val) {
        if (node == null) return false;
        if (node.value == val) return true;
        return val < node.value ? searchRec(node.left, val) : searchRec(node.right, val);
    }

    // Eliminación
    void delete(int val) {
        root = deleteRec(root, val);
    }

    Node deleteRec(Node node, int val) {
        if (node == null) return null;

        if (val < node.value) {
            node.left = deleteRec(node.left, val);
        } else if (val > node.value) {
            node.right = deleteRec(node.right, val);
        } else {
            // Caso 1: nodo sin hijos
            if (node.left == null && node.right == null) return null;
            // Caso 2: nodo con un hijo
            else if (node.left == null) return node.right;
            else if (node.right == null) return node.left;
            // Caso 3: nodo con dos hijos
            else {
                Node successor = minValue(node.right);
                node.value = successor.value;
                node.right = deleteRec(node.right, successor.value);
            }
        }
        return node;
    }

    Node minValue(Node node) {
        Node current = node;
        while (current.left != null) current = current.left;
        return current;
    }

    // Recorridos
    void inOrder(Node node) {
        if (node != null) {
            inOrder(node.left);
            System.out.print(node.value + " ");
            inOrder(node.right);
        }
    }

    void preOrder(Node node) {
        if (node != null) {
            System.out.print(node.value + " ");
            preOrder(node.left);
            preOrder(node.right);
        }
    }

    void postOrder(Node node) {
        if (node != null) {
            postOrder(node.left);
            postOrder(node.right);
            System.out.print(node.value + " ");
        }
    }
}

// Clase principal para pruebas
public class Main {
    public static void main(String[] args) {
        BST tree = new BST();

        // Inserciones designadas
        tree.insert(90);
        tree.insert(30);
        tree.insert(120);
        tree.insert(130);
        tree.insert(70);
        tree.insert(60);
        tree.insert(100);

        System.out.println("Recorrido In-Order:");
        tree.inOrder(tree.root);

        // Búsqueda
        System.out.println("Buscar 40: " + tree.search(40));

        // Hace la Eliminación
        tree.delete(30);
        System.out.println("Recorrido In-Order después de eliminar 30:");
        tree.inOrder(tree.root);
    }
}
