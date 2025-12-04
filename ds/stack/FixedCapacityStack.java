/**
 * Module 1: Bags, Stacks, and Queues
 * Section A2: Stacks and Queues
 * Program: Fixed Capacity Stack Class
 */
package ds.stack;

import java.util.Iterator;

/**
 * A fixed capacity stack has a specified maximum capacity that may not be changed later. <br>
 * Attempting to add an item when the stack is full will be unsuccessful and will throw an error.
 * @author Daniel Cho
 * @param <Item> the data type of the item which we wish to add to the stack
 */
public class FixedCapacityStack<Item> implements Stack<Item> {
	
	/**
	 * The array of items that the stack holds. 
	 * This must be final, as adjustment of size is not allowed.
	 */
	private final Item[] elements;
	
	/**
	 * This is the number of items that the stack is currently holding.
	 * This is also known as the size of the stack.
	 */
	private int numberOfElements;

	/**
	 * Constructor method to create a fixed capacity stack with a specified maximum capacity.
	 * @param capacity - the maximum capacity of the stack, an int
	 */
	@SuppressWarnings("unchecked")
	public FixedCapacityStack(int capacity) {
		elements = (Item[]) new Object[capacity];
		numberOfElements = 0;
	}
	
	/**
	 * Implements an iterator that will iterate through each element in the stack.
	 * @return an iterator as an instance of Iterator<Item>
	 */
	@Override
	public Iterator<Item> iterator() {
		return new Iterator<Item>() {

			/**
			 * The index of the item that the iterator is processing currently. <br>
			 * Must start at the top of the stack.
			 */
			int index = numberOfElements - 1;
			
			/**
			 * Checks if there is a next element.
			 * @return true if there are more elements to iterate through and has not reached the end of the stack.
			 */
			@Override
			public boolean hasNext() {
				return index >= 0;
			}

			/**
			 * Return the next element if there is a next element.
			 * Will throw a runtime exception if there are no more elements left.
			 * @return the item at the next index
			 * @throws RuntimeException If the method is invoked after the iterator reached the end of the stack
			 */
			@Override
			public Item next() {
				if (hasNext()) {
					return elements[index--];
				} else {
					throw new RuntimeException("No more elements in the stack");
				}
			}
			
		};
	}

	/**
	 * Add the item to the top of the stack.
	 * @param item - the item that we wish to add to the stack
	 */
	@Override
	public void push(Item item) {
		// Check for availability of space in the stack
		if (numberOfElements==elements.length)
			throw new RuntimeException("The stack is full.");
		elements[numberOfElements++] = item;
	}

	/**
	 * Removes the item that is on the top of the stack
	 * @return the item from the top that has been removed
	 */
	@Override
	public Item pop() {
		// If the stack is empty, there is nothing to remove. Throw an exception.
		if (numberOfElements==0)
			throw new RuntimeException("The stack is empty.");
		// Decrement the number of elements by one.
		numberOfElements--;
		// Save the item to be removed from the stack to a new variable, so that it can be returned later.
		Item top = elements[numberOfElements];
		// Remove the item from the stack by setting the previously occupied position in the array as null.
		// This is essential for the garbage collector to free up the memory that the removed item used to occupy.
		elements[numberOfElements] = null;
		// Return the removed item to the user.
		return top;
	}

	/**
	 * Obtain the size of the stack , which is the number of items in the stack.
	 * @return the size of the stack as an int
	 */
	@Override
	public int size() {
		return numberOfElements;
	}

}
