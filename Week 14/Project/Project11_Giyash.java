import java.util.ArrayList;
import java.util.List;

class BST<E extends Comparable<E>> {

    private static class Node<E> {
        private E element;
        private Node<E> left;
        private Node<E> right;

        public Node(E element) {
            this.element = element;
        }
    }

    private Node<E> root;
    private int size = 0;

    public void insert(E e) {
        root = insert(root, e);
    }

    private Node<E> insert(Node<E> node, E e) {
        if (node == null) {
            size++;
            return new Node<>(e);
        }

        int comparison = e.compareTo(node.element);
        if (comparison < 0) {
            node.left = insert(node.left, e);
        } else if (comparison > 0) {
            node.right = insert(node.right, e);
        }
        return node;
    }

    public boolean search(E e) {
        return search(root, e);
    }

    private boolean search(Node<E> node, E e) {
        if (node == null) {
            return false;
        }

        int comparison = e.compareTo(node.element);
        if (comparison < 0) {
            return search(node.left, e);
        } else if (comparison > 0) {
            return search(node.right, e);
        }
        return true;
    }

    public boolean delete(E e) {
        int oldSize = size;
        root = delete(root, e);
        return size < oldSize;
    }

    private Node<E> delete(Node<E> node, E e) {
        if (node == null) {
            return null;
        }

        int comparison = e.compareTo(node.element);
        if (comparison < 0) {
            node.left = delete(node.left, e);
        } else if (comparison > 0) {
            node.right = delete(node.right, e);
        } else if (node.left == null && node.right == null) {
            size--;
            return null;
        } else if (node.left == null) {
            size--;
            return node.right;
        } else if (node.right == null) {
            size--;
            return node.left;
        } else {
            E successor = findMin(node.right);
            node.element = successor;
            node.right = delete(node.right, successor);
        }
        return node;
    }

    private E findMin(Node<E> node) {
        while (node.left != null) {
            node = node.left;
        }
        return node.element;
    }

    public List<E> inorder() {
        List<E> result = new ArrayList<>();
        inorder(root, result);
        return result;
    }

    private void inorder(Node<E> node, List<E> result) {
        if (node == null) {
            return;
        }
        inorder(node.left, result);
        result.add(node.element);
        inorder(node.right, result);
    }

    public List<E> preorder() {
        List<E> result = new ArrayList<>();
        preorder(root, result);
        return result;
    }

    private void preorder(Node<E> node, List<E> result) {
        if (node == null) {
            return;
        }
        result.add(node.element);
        preorder(node.left, result);
        preorder(node.right, result);
    }

    public List<E> postorder() {
        List<E> result = new ArrayList<>();
        postorder(root, result);
        return result;
    }

    private void postorder(Node<E> node, List<E> result) {
        if (node == null) {
            return;
        }
        postorder(node.left, result);
        postorder(node.right, result);
        result.add(node.element);
    }

    public int height() {
        return height(root);
    }

    private int height(Node<E> node) {
        if (node == null) {
            return -1;
        }
        return 1 + Math.max(height(node.left), height(node.right));
    }

    public int size() {
        return size;
    }
}

public class Project11_Giyash {
    public static void main(String[] args) {
        int[] sortedValues = { 1, 2, 3, 4, 5, 6, 7 };
        int[] mixedValues = { 4, 2, 6, 1, 3, 5, 7 };

        BST<Integer> sorted = new BST<>();
        for (int value : sortedValues) {
            sorted.insert(value);
        }

        BST<Integer> balanced = new BST<>();
        for (int value : mixedValues) {
            balanced.insert(value);
        }

        System.out.println("Sorted order height: " + sorted.height());
        System.out.println("Mixed order height: " + balanced.height());

        System.out.println("Inorder: " + balanced.inorder());
        System.out.println("Preorder: " + balanced.preorder());
        System.out.println("Postorder: " + balanced.postorder());
        System.out.println("Search 3: " + balanced.search(3));

        balanced.delete(4);
        System.out.println("After deleting 4: " + balanced.inorder());
        System.out.println("Size: " + balanced.size());

        // Both trees hold the same 7 values, but the insertion order changes the
        // shape. In sorted order every value is biger than the last, so it always
        // goes to the right. The tree becomes a chain like a linked list with
        // height n - 1 = 6, and a search can take 7 comparisons(which is O(n)).
        //
        // Starting with the middle value (4) it splits the rest evenly on both sides.
        // Every level fills up so the height is only 2 and a search takes at most 3
        // comparisons (which is O(log n)).
        //
    }
}
