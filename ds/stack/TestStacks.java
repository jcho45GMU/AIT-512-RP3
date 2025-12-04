/**
 * Module 1: Bags, Stacks, and Queues
 * Section A2: Stacks and Queues
 * Program: Test Stacks class
 */
package ds.stack;

/**
 * This class tests the different implementations of stacks.
 * @author Daniel Cho
 */
public class TestStacks {
	
	/**
	 * This method tests the push method for the stack. <br>
	 * Trace the operation by printing important steps and show the resulting stack. Catch all errors as needed.
	 * @param s - the stack of Strings to which we will push the item
	 * @param item - the item to be pushed to the stack
	 */
	private static <Item> void testPushItem(Stack<Item> s, String name, Item item) {
		// Add an empty line before any other message -----
		System.out.println();
		
		// ***** NEW FOR A23-1 TASK 1: ADD A NAME FOR THE STACK *****
		System.out.println("Stack name: " + name);
				
				
		// Display the instructions to push an item to the stack.
		System.out.println("Push item: " + item.toString());
		// Try to push an item into the stack. If failure, report the error.
		try {
			s.push(item);
		} catch (Exception e) {
			System.out.println("Error pushing an item in the stack: " + e.getMessage());
		}
		// Display the new updated stack. Use the angle bracket at the end (>) to show the side where the push/pop happens.
		System.out.println("Updated stack: " + s.toString("<", "]", ", "));
	}
	
	/**
	 * This method tests the pop method for the stack. <br>
	 * Trace the operation by printing important steps and show the resulting stack. Catch all errors as needed.
	 * @param s - the stack of Strings from which we will pop the item
	 * @return the String item popped from the stack
	 */
	private static <Item> void testPopItem(Stack<Item> s, String name) {
		// Add an empty line before any other message
		System.out.println();
		
		// ***** NEW FOR A23-1 TASK 1: ADD A NAME FOR THE STACK *****
		System.out.println("Stack name: " + name);
		
		// Display the instructions to pop an item from the stack
		System.out.println("Pop an item from the top of the stack.");
		// Try to pop an item from the stack. If failure, report the error.
		Item popped = null;
		try {
			popped = s.pop();
		} catch (Exception e) {
			System.out.println("Error popping an item from the stack: " + e.getMessage());
		}
		// Display which item was popped.
		System.out.println("Popped: " + popped);
		// Display the updated stack. Use the angle bracket at the end (>) to show the side where the push/pop happens.
		System.out.println("Updated stack: " + s.toString("<","]",", "));
	}
	
	/**
	 * Perform a series of tests on a stack of Strings.
	 * @param s - the stack of Strings to which we will push the items
	 */
	private static <Item> void testStack(Stack<Item> s, String name, Item[] items, int numberOfPops) {
		System.out.println("Stack name: " + name);
		System.out.println("Empty stack: " + s.toString("<", "]", ", "));
		for (int i=0; i<items.length; i++) {
			testPushItem(s, name, items[i]);
		}
		for (int i=1; i<=numberOfPops; i++) {
			testPopItem(s, name);
		}
		System.out.println("-----");
	}

	/**
	 * This is the main method for testing different implementations of stacks.
	 * @param args - not used
	 */
	public static void main(String[] args) {
		// Print signature
		System.out.printf("%s - Task %d - by Daniel Cho\n\n", "Linked List Stack", 1);

		// Perform tests for fixed capacity stack
		// FixedCapacityStack<String> fcs = new FixedCapacityStack<>(3);
		// testStringStack(fcs);
		
		// NEW FOR A22 TASK 1: Perform tests for dynamic capacity stack
		// DynamicCapacityStack<String> dcs = new DynamicCapacityStack<>(3);
		// testStringStack(dcs);
		
		// NEW FOR A22 TASK 2: In  the class TestStacks,  modify the main method to perform the previous test, but calling the new testStack()
		// System.out.println("String Stack Test");
		// DynamicCapacityStack<String> dcs = new DynamicCapacityStack<>(3);
		// String[] stringItems = {"first item", "second item", "third item", "fourth item"};
		// testStack(dcs, stringItems, 5);
		
		// NEW FOR A22 TASK 2: Add a new test for a stack of integers, with the values 1,4,7,9,2,4,3,5 and popping 9 values.
		// System.out.println("Integer Stack Test");
		// DynamicCapacityStack<Integer> dcsInt = new DynamicCapacityStack<>(3);
		// Integer[] integerItems = {1,4,7,9,2,4,3,5};
		// testStack(dcsInt, integerItems, 9);
		
		// ***** NEW FOR A23-1 TASK 1: CALL THE TEST FOR A LNNKED LIST STACK OF STRINGS AND FOR ONE OF INTEGERS.
		LinkedListStack<String> llsString = new LinkedListStack<>();
		String[] stringItems = {"first item", "second item", "third item", "fourth item"};
		testStack(llsString, "Linked List Stack of Strings", stringItems, 5);

		LinkedListStack<Integer> llsInt = new LinkedListStack<>();
		Integer[] integerItems = {1,4,7,9,2,4,3,5};
		testStack(llsInt, "Linked List Stack of Integers", integerItems, 9);
	}
}
