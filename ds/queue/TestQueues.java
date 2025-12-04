/**
 * Module 1: Bags, Stacks, and Queues
 * Section A2: Stacks and Queues
 * Program: Test Queues Class
 */
package ds.queue;

/**
 * This class tests the different implementations of queues.
 * @author Daniel Cho
 */
public class TestQueues {
	
	/**
	 * Print the queue information in a specific format.
	 * @param <Item> the data type of the items in the queue
	 * @param queue - the queue
	 * @param name - the name of the queue
	 */
	private static <Item> void printQueue(Queue<Item> queue, String name) {
		System.out.println("Queue: " + name);
		System.out.println("  - elements = " + queue.toString("<< "," <<",", "));
		System.out.println("  - size = " + queue.size());
		System.out.println("  - isEmpty = " + queue.isEmpty());
	}

	/**
	 * Print the detailed operation of enqueue.
	 * @param <Item> the data type of the item to be added
	 * @param queue - the queue in which to add the item
	 * @param name - the name of the queue (String)
	 * @param item - the item to be added to the queue
	 */
	private static <Item> void testEnqueueItem(Queue<Item> queue, String name, Item item) {
		// ----- NEW FOR TASK 1: Add an empty line before any message.
		System.out.println();
		// Print the instructions for the operation.
		System.out.println("Enqueue (add) an item to a queue");
		System.out.println("  - queue = " + name);
		System.out.println("  - item = " + item);
		// If the queue is not full, add the item to the queue.
		try {
			queue.enqueue(item);
			System.out.println("  - add successful");
			// If it is full, catch the exception and print error message.
		} catch (Exception e) {
			System.out.println("  - runtime exception: " + e.getMessage());
		}
		printQueue(queue, name);
	}
	
	/**
	 * Print the detailed operation of dequeue.
	 * @param <Item> the data type of the item to be removed
	 * @param queue - the queue from which to remove the item
	 * @param name - the name of the queue (String)
	 */
	private static <Item> void testDequeueItem(Queue<Item> queue, String name) {
		// ----- NEW FOR TASK 1: Add an empty line before any message.
		System.out.println();
		// Print the instructions for the operation.
		System.out.println("Dequeue (remove and return) the next item from a queue");
		System.out.println("  - queue = " + name);
		// If the queue is not empty, dequeue the next item and print the removed item.
		try {
			Item item = queue.dequeue();
			System.out.println("  - dequeue successful");
			System.out.println("  - item = " + item.toString());
			// If the queue is empty, catch the exception and print error message.
		} catch (Exception e) {
			System.out.println("  - runtime exception: " + e.getMessage());
		}
		printQueue(queue, name);
	}
	
	// ----- NEW FOR A22-2 TASK 1: No longer in use due to implementation of generic test methods.
//	// ----- NEW FOR A22-1 TASK 2: Refactor the previous test with Strings to a new static method.
//	/**
//	 * Performs the test with Strings.
//	 */
//	private static void testWithStrings() {
//		Queue<String> fcq3 = new DynamicCapacityQueue<>(3);
//		String fcq3Name = "fixed capacity queue of 3 elements";
//		printQueue(fcq3, fcq3Name);
//		testEnqueueItem(fcq3, fcq3Name, "my first item");
//		testEnqueueItem(fcq3, fcq3Name, "my second item");
//		testEnqueueItem(fcq3, fcq3Name, "my third item");
//		testEnqueueItem(fcq3, fcq3Name, "my fourth item");
//		testDequeueItem(fcq3, fcq3Name);
//		testDequeueItem(fcq3, fcq3Name);
//		testEnqueueItem(fcq3, fcq3Name, "my fourth item");
//		testEnqueueItem(fcq3, fcq3Name, "my fifth item");
//		testDequeueItem(fcq3, fcq3Name);
//		testDequeueItem(fcq3, fcq3Name);
//		testDequeueItem(fcq3, fcq3Name);
//		testDequeueItem(fcq3, fcq3Name);
//	}
	
	// ----- NEW FOR A22-2 TASK 1: No longer in use due to implementation of generic test methods.
//	// ----- NEW FOR A21-2 TASK 2: Create a similar method with Integers.
//	/**
//	 * Performs the test with Integers.
//	 */
//	private static void testWithIntegers() {
//		Queue<Integer> fcq3 = new DynamicCapacityQueue<>(3);
//		String fcq3Name = "fixed capacity queue of 3 elements";
//		printQueue(fcq3, fcq3Name);
//		testEnqueueItem(fcq3, fcq3Name, 101);
//		testEnqueueItem(fcq3, fcq3Name, 102);
//		testEnqueueItem(fcq3, fcq3Name, 103);
//		testEnqueueItem(fcq3, fcq3Name, 104);
//		testDequeueItem(fcq3, fcq3Name);
//		testDequeueItem(fcq3, fcq3Name);
//		testEnqueueItem(fcq3, fcq3Name, 104);
//		testEnqueueItem(fcq3, fcq3Name, 105);
//		testDequeueItem(fcq3, fcq3Name);
//		testDequeueItem(fcq3, fcq3Name);
//		testDequeueItem(fcq3, fcq3Name);
//		testDequeueItem(fcq3, fcq3Name);
//	}
	
	// ----- NEW FOR A22-2 TASK 1: Implement a generic test method.
	/**
	 * Performs the test with any data type.
	 * @param <Item> the data type of the items in the queue
	 * @param queue - the queue
	 * @param name - the name of the queue as a String
	 * @param itemsFirst - the first group of items to add to the queue. An array of items.
	 * @param dequeuesFirst - how many items to dequeue after adding the first group of items.
	 * @param itemsSecond - the second group of items to add to the queue. An array of items.
	 * @param dequeuesSecond - how many items to dequeue after adding the first group of items.
	 */
	private static <Item> void testQueue(Queue<Item> queue, String name, Item[] itemsFirst, int dequeuesFirst, Item[] itemsSecond, int dequeuesSecond) {
		System.out.println("----------------------------------");
		printQueue(queue, name);
		for (int i=0; i<itemsFirst.length; i++)
			testEnqueueItem(queue, name, itemsFirst[i]);
		for (int i=1; i<=dequeuesFirst; i++)
			testDequeueItem(queue, name);
		for (int i=0; i<itemsSecond.length; i++)
			testEnqueueItem(queue, name, itemsSecond[i]);
		for (int i=1; i<=dequeuesSecond; i++)
			testDequeueItem(queue, name);
	}
	
	/**
	 * This is the main method for testing different implementations of stacks.
	 * @param args - not used
	 */
	public static void main(String[] args) {
		// Print signature
		System.out.printf("%s - Task %d - by Daniel Cho\n\n", "Linked List Queue", 1);
		
		// Perform tests
//		DynamicCapacityQueue<String> stringQueue = new DynamicCapacityQueue<>(3);
//		DynamicCapacityQueue<Integer> integerQueue = new DynamicCapacityQueue<>(3);
//		String[] stringFirstItems = {"my first item", "my second item", "my third item", "my fourth item"};
//		Integer[] integerFirstItems = {101, 102, 103, 104};
//		String[] stringSecondItems = {"my fifth item", "my sixth item"};
//		Integer[] integerSecondItems = {105, 106};
//
//		testQueue(stringQueue, "Queue of Strings", stringFirstItems, 3, stringSecondItems, 4);
//		testQueue(integerQueue, "Queue of Integers", integerFirstItems, 3, integerSecondItems, 4);
		
		// Perform tests with linked list queues
		LinkedListQueue<String> stringQueue = new LinkedListQueue<>();
		LinkedListQueue<Integer> integerQueue = new LinkedListQueue<>();
		String[] stringFirstItems = {"my first item", "my second item", "my third item", "my fourth item"};
		Integer[] integerFirstItems = {101, 102, 103, 104};
		String[] stringSecondItems = {"my fifth item", "my sixth item"};
		Integer[] integerSecondItems = {105, 106};

		testQueue(stringQueue, "Linked List Queue of Strings", stringFirstItems, 3, stringSecondItems, 4);
		testQueue(integerQueue, "Linked List Queue of Integers", integerFirstItems, 3, integerSecondItems, 4);
		
	}

}
