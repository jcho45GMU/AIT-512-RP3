/**
 * Module 2: Analysis of Algorithms
 * Section A3: Analysis of Algorithms
 * Program: Sum of First 100 Memory Class
 */
package alg.analysis.memory;

import ds.bag.FixedCapacityBag;
import ds.bag.DynamicCapacityBag;
import ds.bag.LinkedListBag;
import ds.queue.FixedCapacityQueue;
import ds.queue.LinkedListQueue;
import ds.stack.DynamicCapacityStack;


/**
 * This class analyzes the memory needs of an algorithm that adds first 100 integers.
 * @author Daniel Cho
 */
@SuppressWarnings("unused")
public class MemoryAnalysis {
	
	/**
	 * Implements the algorithm for adding the first 100 integers.
	 * Prints the signature.
	 */
	public static void task1a() {
		// Implement the algorithm.
		int sum = 0;
		for (int i=1; i<=100; i++) {
			sum += i;
		}
		
		// Print signature
		System.out.printf("%s - Task %s - by Daniel Cho\n\n", "Memory Analysis", "1a");
	}
	
	/**
	 * Implements the algorithm for finding the number of pairs adding to zero.
	 * Prints the signature.
	 */
	public static void task1b() {
		// Set up the array
		int[] a = new int[100];
		for (int index=0; index<a.length; index++) {
			a[index] = (int) (-100 + Math.random() * 200);
		}
		// Implement the algorithm.
		int count = 0;
		int n = a.length;
		for (int i=0; i<n; i++) {
			for (int j=i+1; j<n; j++) {
				if (a[i]+a[j]==0) count++;
			}
		}
		// Print signature
		System.out.printf("%s - Task %s - by Daniel Cho\n\n", "Memory Analysis", "1b");
	}

	/**
	 * Implements the algorithm for finding the number of groups of three adding to zero.
	 * Prints the signature.
	 */
	public static void task1c() {
		// Set up the array
		int[] a = new int[100];
		for (int index=0; index<a.length; index++) {
			a[index] = (int) (-100 + Math.random() * 200);
		}
		// Implement the algorithm.
		int count = 0;
		int n = a.length;
		for (int i=0; i<n; i++) {
			for (int j=i+1; j<n; j++) {
				for (int k=j+1; k<n; k++) {
					if (a[i]+a[j]+a[k]==0) count++;
				}
			}
		}
		// Print signature
		System.out.printf("%s - Task %s - by Daniel Cho\n\n", "Memory Analysis", "1c");
	}
	
	/**
	 * Implements the algorithm for creating a fixed capacity bag of Integers with initial capacity of 100.
	 * I will assume empty bag. There were no instructions on filling the bag with anything.
	 * Prints the signature.
	 */
	public static void task2a() {
		// Create bag. 
		// Assume empty bag: There were no instructions regarding filling the bag.
		FixedCapacityBag<Integer> fcb = new FixedCapacityBag<>(100);
		
		// Print signature.
		System.out.printf("%s - Task %s - by Daniel Cho\n\n", "Memory Analysis", "2a");
	}
	
	/**
	 * Implements the algorithm for creating a dynamic capacity bag of Longs with initial capacity of 10
	 * and adding 23 Longs.
	 * Prints the signature.
	 */
	public static void task2b() {
		// Create bag. 
		DynamicCapacityBag<Long> dcb = new DynamicCapacityBag<>(10);
		
		// Add 23 Longs.
		for (long i=1; i<=23; i++) dcb.add(i);
		
		// Print signature.
		System.out.printf("%s - Task %s - by Daniel Cho\n\n", "Memory Analysis", "2b");
	}
	
	/**
	 * Implements the algorithm for creating a linked list bag of Strings
	 * and adding 17 Strings.
	 * Prints the signature.
	 */
	public static void task2c() {
		// Create bag then add 17 strings.
		LinkedListBag<String> llb = new LinkedListBag<>();
		for (int i=1; i<=17; i++) llb.add("text");
		
		// Print signature.
		System.out.printf("%s - Task %s - by Daniel Cho\n\n", "Memory Analysis", "2c");
	}
	
	/**
	 * Implements the algorithm for creating a fixed capacity queue of Rectangles.
	 * I will assume empty queue. There were no instructions on filling the queue with anything.
	 * Prints the signature.
	 */
	public static void task3a() {
		// Create private class Rectangle.
		class Rectangle {
			int width;
			int length;
			public Rectangle(int width, int length) {
				this.width = width;
				this.length = length;
			}
		}
		
		// Create queue.
		FixedCapacityQueue<Rectangle> fcq = new FixedCapacityQueue<>(20);

		// Print signature.
		System.out.printf("%s - Task %s - by Daniel Cho\n\n", "Memory Analysis", "3a");
	}
	
	/**
	 * Implements the algorithm for creating a dynamic capacity stack of Doubles with initial capacity of 10,
	 * pushing 17 Doubles,
	 * popping 5 Doubles,
	 * then pushing 30 Doubles.
	 * Prints the signature.
	 */
	public static void task3b() {
		// Create dynamic capacity stack of Doubles with the initial capacity of 10.
		DynamicCapacityStack<Double> dcs = new DynamicCapacityStack<>(10);
		
		// Push 17 doubles
		for (double item=1; item<=17; item++) dcs.push(item);
		
		// Pop 5 doubles
		for (int pop=1; pop<=5; pop++) dcs.pop();
		
		// Push 30 doubles
		for (double item=101; item<=130; item++) dcs.push(item);
		
		// Print signature.
		System.out.printf("%s - Task %s - by Daniel Cho\n\n", "Memory Analysis", "3b");
	}
	
	/**
	 * Implements the algorithm for creating a linked list queue of Booleans,
	 * enqueue 5 Booleans,
	 * dequeue 2 Booleans,
	 * then enqueue 7 Booleans.
	 * Prints the signature.
	 */
	public static void task3c() {
		// Create linked list queue of Booleans.
		LinkedListQueue<Boolean> llq = new LinkedListQueue<>();
		
		// Enqueue 5 booleans.
		for (int enqueue=1; enqueue<=5; enqueue++) llq.enqueue(true);
		
		// Dequeue 2 booleans.
		for (int dequeue=1; dequeue<=2; dequeue++) llq.dequeue();
		
		// Enqueue 7 booleans.
		for (int enqueue=1; enqueue<=7; enqueue++) llq.enqueue(false);
		
		// Print signature.
		System.out.printf("%s - Task %s - by Daniel Cho\n\n", "Memory Analysis", "3c");
	}
	
	/**
	 * This is the main method for analyzing memory.
	 * @param args - not used
	 */
	public static void main(String[] args) {
		task2b();
	}
}
