import java.util.HashMap;
public class hashmap {
    public static void main(String[] args) {
        HashMap<String, Integer> map = new HashMap<>();

        // Adding key-value pairs to the HashMap
        map.put("apple", 1);
        map.put("banana", 2);
        map.put("orange", 3);

        // Accessing values using keys
        System.out.println("Value for key 'apple': " + map.get("apple"));
        System.out.println("Value for key 'banana': " + map.get("banana"));

        // Checking if a key exists
        if (map.containsKey("orange")) {
            System.out.println("Key 'orange' exists in the HashMap.");
        }

        // Removing a key-value pair
        map.remove("banana");

        // Iterating over the HashMap
        System.out.println("Iterating over the HashMap:");
        for (String key : map.keySet()) {
            System.out.println(key + ": " + map.get(key));
        }
    }
}