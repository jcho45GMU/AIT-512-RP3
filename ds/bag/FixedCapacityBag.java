/**
 * Module 1: Bags, Stacks, and Queues
 * Section A1: Bags
 * Subsection A11: Fixed Capacity Bags
 * Program: Fixed Capacity Bag Class
 */
package ds.bag;

import java.util.Iterator;

/**
 * This program implements a fixed capacity bag. <br>
 * The fixed capacity bag is specified with a specific size. <size>
 * This size may not be modified once the bag is created.
 * @author Daniel Cho
 * @param <Item> the data type of the element to be added in the bag
 */
public class FixedCapacityBag<Item> implements Bag<Item> {
	
	/**
	 * The array of elements that are stored in the fixed capacity bag.
	 */
	private final Item[] elements;
	
	/**
	 * The number of elements that the bag has stored currently.
	 */
	private int numberOfElements;
	
	/**
	 * Constructor method to create a fixed capacity bag with a specified maximum capacity.
	 * @param capacity - the maximum capacity of the bag, an int
	 */
	@SuppressWarnings("unchecked")
	public FixedCapacityBag(int capacity) {
		elements = (Item[]) new Object[capacity];
		numberOfElements = 0;
	}
	
	/**
	 * Returns the capacity of the bag. <br>
	 * This method is protected, which means that it is accessible to its subclasses and to class within the same package,
	 * but not by any other class.
	 * @return the capacity of the bag as an int
	 */
	protected int getCapacity() {
		return elements.length;
	}
	
	/**
	 * Takes a specified item as an argument and adds it to the bag.
	 * Duplicate elements are allowed (not a set).
	 * @param item - An item of a specified type to be added to the bag
	 * @throws RuntimeException If attempting to add to a bag that has reached its maximum capacity
	 */
	public void add(Item item) {
		if (numberOfElements==elements.length)
			throw new RuntimeException("Bag is full");
		elements[numberOfElements++] = item;
	}
	
	/**
	 * Obtains the size of the bag, which is the number of elements that the bag is currently holding.
	 * @return the size of the bag as an integer
	 */
	public int size() {
		return numberOfElements;
	}
	
	/**
	 * Implements an iterator that will iterate through each element in the fixed capacity bag.
	 * @return an iterator as an instance of Iterator<Item>
	 */
	public Iterator<Item> iterator() {
		return new Iterator<Item>() {
			
			/**
			 * The index of the element that the iterator is currently processing. <br>
			 * Always starts at 0.
			 */
			int index = 0;
			
			/**
			 * Checks if there are more elements to iterate through.
			 * @return true if there are more elements to iterate through and has not reached the end of the bag.
			 */
			public boolean hasNext() {
				return index < numberOfElements;
			}
			
			/**
			 * Obtains the element at the next index. <br>
			 * Will throw a runtime exception if there are no more elements left.
			 * @return the item at the next index
			 * @throws RuntimeException If the method is invoked after the iterator reached the end of the bag
			 */
			public Item next() {
				if (hasNext()) return elements[index++];
				throw new RuntimeException("No more elements");
			}
		};
	}
	
	/**
	 * Displays the bag in the format "[item1, item2, ... , itemLast]". <br>
	 * Each item is separated by a comma and a space.
	 * @return the fixed capacity bag as a String in the format "[item1, item2, ... , itemLast]"
	 */
	@Override
	public String toString() {
		return this.toString("[", "]", ", ");
	}
	
}