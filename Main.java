import java.util.Random;

public class Main {

    public static void main(String[] args) {
        testHashTable();
        System.out.println("\n" + "=".repeat(50) + "\n");
        testBST();
    }

    // =====================================================================
    // Part 1.2 – HashTable testing
    // =====================================================================
    private static void testHashTable() {
        System.out.println("===== MyHashTable Test =====\n");

        MyHashTable<MyTestingClass, Student> table = new MyHashTable<>();

        Random rand = new Random(42);
        String[] names  = {"Alice","Bob","Charlie","Diana","Eve","Frank","Grace","Hank","Ivy","Jack"};
        String[] sNames = {"Smith","Jones","Brown","Taylor","Wilson","Davis","Clark","Lewis","Lee","Hall"};

        // Insert 10 000 random elements
        for (int i = 0; i < 10_000; i++) {
            int id      = rand.nextInt(100_000);
            String name = names[rand.nextInt(names.length)] + id;
            double gpa  = 2.0 + rand.nextDouble() * 2.0;
            int age     = 18 + rand.nextInt(10);
            String sn   = sNames[rand.nextInt(sNames.length)];

            table.put(new MyTestingClass(id, name),
                      new Student(sn, age, Math.round(gpa * 100.0) / 100.0));
        }

        System.out.println("Total elements inserted (unique keys): " + table.getSize());
        System.out.println("\nElements per bucket:");
        table.printBucketSizes();
    }

    // =====================================================================
    // Part 2.2 – BST testing
    // =====================================================================
    private static void testBST() {
        System.out.println("===== BST Test =====\n");

        BST<Integer, String> tree = new BST<>();

        // Insert some values
        tree.put(5,  "five");
        tree.put(3,  "three");
        tree.put(7,  "seven");
        tree.put(1,  "one");
        tree.put(4,  "four");
        tree.put(6,  "six");
        tree.put(9,  "nine");
        tree.put(2,  "two");
        tree.put(8,  "eight");

        System.out.println("Tree size: " + tree.size());

        System.out.println("\nIn-order traversal (should print keys 1-9 in order):");
        for (var elem : tree) {
            System.out.println("key is " + elem.getKey() + " and value is " + elem.getValue());
        }

        // Test get
        System.out.println("\nget(7) = " + tree.get(7));
        System.out.println("get(10) = " + tree.get(10)); // null

        // Test delete
        tree.delete(3);
        System.out.println("\nAfter deleting key 3, size = " + tree.size());
        System.out.println("In-order traversal after deletion:");
        for (var elem : tree) {
            System.out.print(elem.getKey() + " ");
        }
        System.out.println();
    }
}
