import java.util.Iterator;
import java.util.Stack;

public class BST<K extends Comparable<K>, V> implements Iterable<BST.KeyValue<K, V>> {

    /** Wrapper returned during iteration so both key and value are accessible. */
    public static class KeyValue<K, V> {
        private final K key;
        private final V value;

        KeyValue(K key, V value) {
            this.key = key;
            this.value = value;
        }

        public K getKey()   { return key; }
        public V getValue() { return value; }

        @Override
        public String toString() {
            return "{" + key + " -> " + value + "}";
        }
    }

    private Node root;
    private int size;

    private class Node {
        private K key;
        private V val;
        private Node left, right;

        public Node(K key, V val) {
            this.key = key;
            this.val = val;
        }
    }

    public int size() {
        return size;
    }

    // ------------------------------------------------------------------ put
    public void put(K key, V val) {
        root = put(root, key, val);
    }

    private Node put(Node node, K key, V val) {
        if (node == null) {
            size++;
            return new Node(key, val);
        }
        int cmp = key.compareTo(node.key);
        if      (cmp < 0) node.left  = put(node.left,  key, val);
        else if (cmp > 0) node.right = put(node.right, key, val);
        else              node.val   = val; // update existing key
        return node;
    }

    // ------------------------------------------------------------------ get
    public V get(K key) {
        Node node = root;
        while (node != null) {
            int cmp = key.compareTo(node.key);
            if      (cmp < 0) node = node.left;
            else if (cmp > 0) node = node.right;
            else              return node.val;
        }
        return null;
    }

    // ---------------------------------------------------------------- delete
    public void delete(K key) {
        int sizeBefore = size;
        root = delete(root, key);
        // size is decremented inside the recursive helper only on actual removal
    }

    private Node delete(Node node, K key) {
        if (node == null) return null;
        int cmp = key.compareTo(node.key);
        if      (cmp < 0) node.left  = delete(node.left,  key);
        else if (cmp > 0) node.right = delete(node.right, key);
        else {
            // Found the node to delete
            size--;
            if (node.right == null) return node.left;
            if (node.left  == null) return node.right;
            // Replace with in-order successor (smallest in right subtree)
            Node successor = min(node.right);
            node.key = successor.key;
            node.val = successor.val;
            node.right = deleteMin(node.right);
            size++; // deleteMin decrements size, compensate since we reused the node
        }
        return node;
    }

    private Node min(Node node) {
        while (node.left != null) node = node.left;
        return node;
    }

    private Node deleteMin(Node node) {
        if (node.left == null) { size--; return node.right; }
        node.left = deleteMin(node.left);
        return node;
    }

    // --------------------------------------------------------------- iterator
    /**
     * Returns an in-order iterator.
     * Each element exposes getKey() and getValue() via the KeyValue wrapper.
     *
     * Usage:
     *   for (var elem : tree) {
     *       System.out.println("key is " + elem.getKey() + " and value is " + elem.getValue());
     *   }
     */
    @Override
    public Iterator<KeyValue<K, V>> iterator() {
        return new InOrderIterator();
    }

    private class InOrderIterator implements Iterator<KeyValue<K, V>> {
        private final Stack<Node> stack = new Stack<>();

        InOrderIterator() {
            pushLeft(root);
        }

        private void pushLeft(Node node) {
            while (node != null) {
                stack.push(node);
                node = node.left;
            }
        }

        @Override
        public boolean hasNext() {
            return !stack.isEmpty();
        }

        @Override
        public KeyValue<K, V> next() {
            Node node = stack.pop();
            pushLeft(node.right);
            return new KeyValue<>(node.key, node.val);
        }
    }
}
