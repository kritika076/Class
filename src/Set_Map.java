/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author pande
 */
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.Set;
import java.util.TreeMap;
import java.util.TreeSet;

public class Set_Map {

    public static void main(String[] args) {
        System.out.println("=== SETS DEMO ===\n");
        demonstrateSets();
        
        System.out.println("\n=== MAPS DEMO ===\n");
        demonstrateMaps();

    }

    public static void demonstrateSets() {
        Set<String> hashSet = new HashSet<>();
        hashSet.add("gloves");
        hashSet.add("scarf");
        hashSet.add("top");
        hashSet.add("warmer");
        hashSet.add("bottoms");

        System.out.println("HashSet contents (order not guaranteed): " + hashSet);
        System.out.println("hashSet.size(): " + hashSet.size());
        System.out.println("hashSet.contains(\"scarf\"): " + hashSet.contains("scarf"));
        System.out.println("hashSet.remove(\"top\"): " + hashSet.remove("top"));
        System.out.println("After remove(\"top\"): " + hashSet);
//2
        Set<String> linkedSet = new LinkedHashSet<>();
        linkedSet.add("apple");
        linkedSet.add("banana");
        linkedSet.add("cherry");

        System.out.println("\nLinkedHashSet contents (insertion order preserved): " + linkedSet);
//3
        Set<String> treeSet = new TreeSet<>();
        treeSet.add("top");
        treeSet.add("bag");
        treeSet.add("socks");

        System.out.println("\nTreeSet contents (sorted/natural order): " + treeSet);
        System.out.println("treeSet.first(): " + ((TreeSet<String>) treeSet).first());
        System.out.println("treeSet.last(): " + ((TreeSet<String>) treeSet).last());

    }
    private static void demonstrateMaps() {
    Map<Integer, String> hashMap = new HashMap<>();
        hashMap.put(101, "Alice");
        hashMap.put(102, "Bob");
        hashMap.put(103, "Charlie");

        System.out.println("HashMap: " + hashMap);
        System.out.println("Get key 102: " + hashMap.get(102));
        System.out.println("Contains key 101? " + hashMap.containsKey(101));
        hashMap.remove(103);
        System.out.println("After removing key 103: " + hashMap);


        
        Map<String, Integer> linkedHashMap2 = new LinkedHashMap<>();
        linkedHashMap2.put("Nepal", 1);
        linkedHashMap2.put("India", 2);
        linkedHashMap2.put("China", 3);

        System.out.println("\nLinkedHashMap (Ordered): " + linkedHashMap2);


        
        Map<String, Integer> treeMap = new TreeMap<>();
        treeMap.put("Zebra", 5);
        treeMap.put("Apple", 1);
        treeMap.put("Monkey", 3);

        System.out.println("\nTreeMap (Sorted by Keys): " + treeMap);
        System.out.println("First Key: " + ((TreeMap<String, Integer>) treeMap).firstKey());
        System.out.println("Last Key: " + ((TreeMap<String, Integer>) treeMap).lastKey());


        
        System.out.println("\nIterating TreeMap:");
        for (Map.Entry<String, Integer> entry : treeMap.entrySet()) {
            System.out.println(entry.getKey() + " → " + entry.getValue());
        }
        
     }

}
