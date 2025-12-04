/**
 * Module 1: Bags, Stacks, and Queues
 * Section A2: Stacks and Queues
 * Program: Dynamic Capacity Stack Class
 */
package ds.stack;

import java.util.Iterator;

/**
 * A dynamic capacity stack has a specified initial capacity that may be expanded as necessary. <br>
 * Attempting to add an item when the stack is full automatically double its capacity. <br>
 * It may also decrease its capacity as needed in order to free memory. <br>
 * The stack is iterable.
 * @author Daniel Cho
 * @param <Item> the data type of the item which we wish to add to the stack
 */
public class DynamicCapacityStack<Item> implements Stack<Item> {

	
	/**
	 * The array of items that the stack holds. 
	 * This must be final, as adjustment of size is not allowed.
	 */
	private Item[] elements;
	
	/**
	 * This is the number of items that the stack is currently holding.
	 * This is also known as the size of the stack.
	 */
	private int numberOfElements;
	
	/**
	 * Constructor method to create a dynamic capacity stack with a specified initial capacity.
	 * @param capacity - the initial capacity of the stack, an int
	 */
	@SuppressWarnings("unchecked")
	public DynamicCapacityStack(int initialCapacity) {
		elements = (Item[]) new Object[initialCapacity];
		numberOfElements = 0;
	}
	
	/**
	 * Constructor method to create a dynamic capacity stack with a default initial capacity of 10.
	 */
	public DynamicCapacityStack() {
		this(10);
	}
	
	/**
	 * Doubles the capacity of the current stack.
	 */
	public void doubleCapacity() {
		// Make a new array with double capacity.
		@SuppressWarnings("unchecked")
		Item[] newElements = (Item[]) new Object[elements.length*2];
		// Copy each item into this new array.
		for (int i=0; i<elements.length; i++) {
			newElements[i] = elements[i];
		}
		// The new array is now our stack.
		elements = newElements;
	}
	
	/**
	 * Halves the capacity of the current stack.
	 * @throws RuntimeException If attempting to halve an array that is more than half full
	 */
	public void halfCapacity() {
		// Throw an error if the array is more than half full.
		if (numberOfElements >= elements.length/2)
			throw new RuntimeException("Stack is more than half full.");
		// Make a new array half the size of the current one.
		@SuppressWarnings("unchecked")
		Item[] newElements = (Item[]) new Object[elements.length/2];
		// Copy the items to the new array.
		for (int i=0; i<elements.length; i++) {
			newElements[i] = elements[i];
		}
		// The new array is now our stack.
		elements = newElements;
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
			private int index = numberOfElements - 1;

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
				if (hasNext())
					return elements[index--];
				throw new RuntimeException("No more elements.");
			}
		};
	}

	/**
	 * Add an item to the top of the stack. <br>
	 * If the stack is full: double the capacity and push the item.
	 * @param item - the item to be pushed to the stack
	 */
	@Override
	public void push(Item item) {
		// Increase capacity size if needed.
		if (numberOfElements==elements.length)
			doubleCapacity();
		// Push the item.
		elements[numberOfElements++] = item;
	}

	/**
	 * Removes an item from the top of the stack. <br>
	 * If the number of items in the stack drop below a quarter of current capacity,
	 * halve the size of the array,
	 * as long as the number of elements is not already below 10. <br>
	 * We choose a quarter of the current capacity as the threshold because
	 * it will still be about half full after the halving,
	 * and can accommodate a lot of pushes and pops before we need to resize the array.
	 * This is important because resizing is a costly operation.
	 * @return the item that was popped (removed) from the stack
	 * @throws RuntimeException If the stack is already empty
	 */
	@Override
	public Item pop() {
		// If the stack is empty, throw runtime error.
		if (numberOfElements == 0)
			throw new RuntimeException("Stack is empty.");
		// Decrement item count, popping the item.
		numberOfElements--;
		// Store the popped item, so that it can be returned later.
		Item item = elements[numberOfElements];
		// After popping the item, explicitly set the position to null to prevent loitering.
		elements[numberOfElements] = null;
		// Resize the array if needed.
		if (numberOfElements < elements.length/4 && numberOfElements > 10)
			halfCapacity();
		// Return the popped item.
		return item;
	}

	/**
	 * Obtain the size of the stack (number of items currently in the stack).
	 * @return the size of the stack as an int.
	 */
	@Override
	public int size() {
		return numberOfElements;
	}

}
