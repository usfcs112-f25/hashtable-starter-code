/**
*  HashTableTest.java - Test Cases for the HashTable class
*
* This class contains 5 test cases for the HashTable class. 
* Each test is clearly documented and should be examined carefully.
*
* @author [Alark Joshi]
* @github [alark]
* @version [11/12/2025]
 */


public class HashTableTest {

    public static void main(String[] args) {
        System.out.println("Testing Linear Probing HashTable\n");
        
        // Test 1: Basic String-Integer pairs
        testBasicOperations();
        
        // Test 2: Update existing key
        testUpdateValue();
        
        // Test 3: containsKey
        testContainsKey();
        
        // Test 4: Remove operation
        testRemove();
        
        // Test 5: Mixed data types
        testIntegerStringPairs();
        
        System.out.println("\nAll tests completed!");
    }

    /**
     * Test 1: Add and retrieve basic string-integer pairs
     */
    public static void testBasicOperations() {
        System.out.println("TEST 1: Basic Operations (String -> Integer)");
        System.out.println("-------------------------------------------");
        
        HashTable<String, Integer> table = new HashTable<>();
        
        // Add fruit-number pairs
        String[] fruits = {"apple", "banana", "cherry", "date", "elderberry", 
                          "fig", "grape", "honeydew"};
        int[] numbers = {1, 2, 3, 4, 5, 6, 7, 8};
        
        System.out.println("Adding 8 fruit-number pairs...");
        for (int i = 0; i < fruits.length; i++) {
            table.put(fruits[i], numbers[i]);
            System.out.println("  Put: " + fruits[i] + " -> " + numbers[i]);
        }
        
        System.out.println("\nTable size: " + table.size() + " (expected: 8)");
        table.printTable();
        
        System.out.println("Retrieving values...");
        boolean allCorrect = true;
        for (int i = 0; i < fruits.length; i++) {
            Integer retrieved = table.get(fruits[i]);
            boolean correct = retrieved != null && retrieved.equals(numbers[i]);
            System.out.println("  Get: " + fruits[i] + " -> " + retrieved + 
                             " (expected: " + numbers[i] + ") " + 
                             (correct ? "✓" : "✗"));
            if (!correct) allCorrect = false;
        }
        
        System.out.println("\nTest 1 Result: " + (allCorrect ? "PASSED" : "FAILED") + "\n");
    }

    /**
     * Test 2: Update existing key with new value
     */
    public static void testUpdateValue() {
        System.out.println("TEST 2: Update Existing Keys");
        System.out.println("----------------------------");
        
        HashTable<String, Integer> table = new HashTable<>();
        
        System.out.println("Adding apple -> 1");
        table.put("apple", 1);
        System.out.println("Value: " + table.get("apple"));
        
        System.out.println("Updating apple -> 100");
        table.put("apple", 100);
        Integer updated = table.get("apple");
        System.out.println("Value: " + updated);
        
        System.out.println("Table size: " + table.size() + " (expected: 1)");
        table.printTable();
        
        boolean correct = updated != null && updated.equals(100) && table.size() == 1;
        System.out.println("Test 2 Result: " + (correct ? "PASSED" : "FAILED") + "\n");
    }

    /**
     * Test 3: containsKey method
     */
    public static void testContainsKey() {
        System.out.println("TEST 3: Contains Key");
        System.out.println("--------------------");
        
        HashTable<String, Integer> table = new HashTable<>();
        
        table.put("apple", 1);
        table.put("banana", 2);
        table.put("cherry", 3);
        
        System.out.println("Added: apple, banana, cherry");
        System.out.println("containsKey(\"apple\"): " + table.containsKey("apple") + 
                         " (expected: true)");
        System.out.println("containsKey(\"banana\"): " + table.containsKey("banana") + 
                         " (expected: true)");
        System.out.println("containsKey(\"grape\"): " + table.containsKey("grape") + 
                         " (expected: false)");
        System.out.println("containsKey(\"kiwi\"): " + table.containsKey("kiwi") + 
                         " (expected: false)");
        
        boolean correct = table.containsKey("apple") && table.containsKey("banana") &&
                         !table.containsKey("grape") && !table.containsKey("kiwi");
        System.out.println("Test 3 Result: " + (correct ? "PASSED" : "FAILED") + "\n");
    }

    /**
     * Test 4: Remove operation
     */
    public static void testRemove() {
        System.out.println("TEST 4: Remove Keys");
        System.out.println("-------------------");
        
        HashTable<String, Integer> table = new HashTable<>();
        
        table.put("apple", 1);
        table.put("banana", 2);
        table.put("cherry", 3);
        System.out.println("Added: apple, banana, cherry");
        System.out.println("Table size: " + table.size());
        
        System.out.println("\nRemoving banana...");
        Integer removed = table.remove("banana");
        System.out.println("Removed value: " + removed + " (expected: 2)");
        System.out.println("Table size: " + table.size() + " (expected: 2)");
        System.out.println("containsKey(\"banana\"): " + table.containsKey("banana") + 
                         " (expected: false)");
        
        table.printTable();
        
        boolean correct = removed != null && removed.equals(2) && table.size() == 2 &&
                         !table.containsKey("banana") && table.containsKey("apple");
        System.out.println("Test 4 Result: " + (correct ? "PASSED" : "FAILED") + "\n");
    }

    /**
     * Test 5: Integer keys with String values
     */
    public static void testIntegerStringPairs() {
        System.out.println("TEST 5: Integer Keys with String Values");
        System.out.println("----------------------------------------");
        
        HashTable<Integer, String> table = new HashTable<>();
        
        int[] codes = {101, 102, 103, 104, 105};
        String[] subjects = {"Math", "Science", "English", "History", "Art"};
        
        System.out.println("Adding course codes and subjects...");
        for (int i = 0; i < codes.length; i++) {
            table.put(codes[i], subjects[i]);
            System.out.println("  Put: " + codes[i] + " -> " + subjects[i]);
        }
        
        System.out.println("\nTable size: " + table.size() + " (expected: 5)");
        table.printTable();
        
        System.out.println("Retrieving values...");
        boolean allCorrect = true;
        for (int i = 0; i < codes.length; i++) {
            String retrieved = table.get(codes[i]);
            boolean correct = retrieved != null && retrieved.equals(subjects[i]);
            System.out.println("  Get: " + codes[i] + " -> " + retrieved + 
                             " (expected: " + subjects[i] + ") " + 
                             (correct ? "✓" : "✗"));
            if (!correct) allCorrect = false;
        }
        
        System.out.println("Test 5 Result: " + (allCorrect ? "PASSED" : "FAILED") + "\n");
    }
}