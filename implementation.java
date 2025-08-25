package collections;
import java.util.*;

public class implementation<T> {

	    private Object[] elements; // Array to store the elements
	    private int size; // Current number of elements in the ArrayList
	    private static final int DEFAULT_CAPACITY = 10; // Default capacity

	    // Constructor
	    public void ArrayList() {
	        elements = new Object[DEFAULT_CAPACITY];
	        size = 0;
	    }

	    // Method to add an element
	    public void add(T element) {
	        ensureCapacity(); // Ensure there is enough capacity
	        elements[size] = element;
	        size++;                       // Add element and increment size
	    }

	    // Method to get an element by index
	    public T get(int index) {
	        checkIndex(index); // Check if index is valid
	        return (T) elements[index]; // Cast to T and return
	    }

	    // Method to set an element at a specific index
	    public void set(int index, T element) {
	        checkIndex(index); // Check if index is valid
	        elements[index] = element; // Set the element at the index
	    }

	    // Method to remove an element by index
	    public T remove(int index) {
	        checkIndex(index); // Check if index is valid
	        T removedElement = (T) elements[index]; // Get the element to be removed
	        // Shift elements to the left
	        for (int i = index; i < size - 1; i++) {
	            elements[i] = elements[i + 1];
	        }
	        elements[--size] = null; // Clear the last element
	        return removedElement; // Return the removed element
	    }

	    // Method to get the current size of the ArrayList
	    public int size() {
	        return size; // Return the current size
	    }

	    // Method to ensure there is enough capacity
	    private void ensureCapacity() {
	        if (size == elements.length) {
	            elements = Arrays.copyOf(elements, elements.length * 2); // Double the size
	      
	      }
	    }

	    // Method to check if the index is valid
	    private void checkIndex(int index) {
	        if (index < 0 || index >= size) {
	            throw new IndexOutOfBoundsException("Index: " + index + ", Size: " + size);
	        }
	    }

	    // Override toString to print elements like a collection
	    @Override
	    public String toString() {
	        if (size == 0) {
	            return "[]";
	        }
	        StringBuilder sb = new StringBuilder();
	        sb.append("[");
	        for (int i = 0; i < size; i++) {
	            sb.append(elements[i]);
	            if (i < size - 1) {
	                sb.append(", ");
	            }
	        }
	        sb.append("]");
	        return sb.toString();
	    }

	    // Main method to test the MyArrayList with toString
	    public static void main(String[] args) {
	        ArrayList<String> myList = new ArrayList();
	        myList.add("Apple");
	        myList.add("Banana");
	        myList.add("Cherry");

	        System.out.println(myList.toString());

	        myList.set(1, "Blueberry");
	        System.out.println(myList); // Output: [Apple, Blueberry, Cherry]

	        System.out.println("Removed Object: " + myList.remove(0));
	        System.out.println(myList); // Output: [Blueberry, Cherry]
	    }
	}

