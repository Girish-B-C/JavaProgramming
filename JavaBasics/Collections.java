package JavaBasics;

import java.util.*;

public class Collections {
    public static void main(String[] args) {
        
        // ===== LIST =====
        // Ordered, allows duplicates, index-based access
        List<String> arrayList = new ArrayList<>();
        arrayList.add("Chrome");
        arrayList.add("Firefox");
        arrayList.add("Chrome"); // duplicates allowed
        System.out.println("ArrayList: " + arrayList);

        List<String> linkedList = new LinkedList<>();
        linkedList.add("Edge");
        linkedList.add("Safari");
        System.out.println("LinkedList: " + linkedList);

        Vector<String> vector = new Vector<>(); // Thread-safe, legacy
        vector.add("Opera");
        vector.add("Brave");
        System.out.println("Vector: " + vector);

        Stack<String> stack = new Stack<>(); // LIFO stack
        stack.push("First");
        stack.push("Second");
        stack.pop(); // removes "Second"
        System.out.println("Stack: " + stack);

        
        // ===== SET =====
        // Unordered (except LinkedHashSet), no duplicates allowed
        Set<Integer> hashSet = new HashSet<>();
        hashSet.add(3);
        hashSet.add(1);
        hashSet.add(3); // duplicate ignored
        System.out.println("HashSet: " + hashSet);

        Set<Integer> linkedHashSet = new LinkedHashSet<>();
        linkedHashSet.add(10);
        linkedHashSet.add(20);
        linkedHashSet.add(10); // duplicate ignored
        System.out.println("LinkedHashSet: " + linkedHashSet);

        Set<Integer> treeSet = new TreeSet<>(); // Sorted order
        treeSet.add(5);
        treeSet.add(2);
        treeSet.add(8);
        System.out.println("TreeSet (Sorted): " + treeSet);

        
        // ===== QUEUE =====
        // Follows FIFO (except PriorityQueue which orders by priority)
        Queue<String> priorityQueue = new PriorityQueue<>();
        priorityQueue.add("B");
        priorityQueue.add("A");
        priorityQueue.add("C");
        System.out.println("PriorityQueue (Sorted): " + priorityQueue);

        Queue<String> queueLinkedList = new LinkedList<>(); // FIFO queue
        queueLinkedList.add("Task1");
        queueLinkedList.add("Task2");
        queueLinkedList.poll(); // removes "Task1"
        System.out.println("Queue (LinkedList): " + queueLinkedList);

        
        // ===== MAP =====
        // Key-Value pairs, keys unique, values can be duplicate
        Map<Integer, String> hashMap = new HashMap<>();
        hashMap.put(1, "One");
        hashMap.put(2, "Two");
        hashMap.put(1, "One Updated"); // replaces value for key=1
        System.out.println("HashMap: " + hashMap);

        Map<Integer, String> linkedHashMap = new LinkedHashMap<>(); // Maintains insertion order
        linkedHashMap.put(3, "Three");
        linkedHashMap.put(4, "Four");
        System.out.println("LinkedHashMap: " + linkedHashMap);

        Map<Integer, String> treeMap = new TreeMap<>(); // Sorted by key
        treeMap.put(2, "Two");
        treeMap.put(1, "One");
        System.out.println("TreeMap (Sorted by Key): " + treeMap);
    }
}
