/**
 * Module 1: Bags, Stacks, and Queues
 * Section A1: Bags
 * Subsection A12: Dynamic Capacity Bags
 * Program: Dynamic Capacity Bag Class
 */
package ds.bag;

import java.util.Iterator;

/**
 * This program implements a dynamic capacity bag. <br>
 * The dynamic capacity bag has default initial capacity of 10. It may also be specified as an argument. <size>
 * This size may be modified as needed as more items are added to the bag. Duplicates are allowed.
 * @author Daniel Cho
 * @param <Item> the data type of the element to be added in the bag
 */
public class DynamicCapacityBag<Item> implements Bag<Item> {

	/**
	 * The array of elements that are stored in the dynamic capacity bag.
	 */
	private Item[] elements;
	
	/**
	 * The number of elements that the bag has stored currently.
	 */
	private int numberOfElements;
	
	/**
	 * Constructor method to create a dynamic capacity bag with an adjustable maximum capacity.
	 * The initial capacity is specified.
	 * @param initialCapacity - the initial capacity of the bag, an int
	 */
	@SuppressWarnings("unchecked")
	public DynamicCapacityBag(int initialCapacity) {
		elements = (Item[]) new Object[initialCapacity];
		numberOfElements = 0;
	}

	/**
	 * Constructor method to create a dynamic capacity bag with an adjustable maximum capacity.
	 * The initial capacity is unspecified and will be 10 by default.
	 */
	public DynamicCapacityBag() {
		this(10);
	}
	
	/**
	 * Doubles the capacity of the current dynamic bag. <br>
	 * This is achieved by making a new array with double the size of the former one,
	 * and copying every single item into the new array one by one.
	 */
	private void doubleCapacity() {
		@SuppressWarnings("unchecked")
		// Make a new element that is twice the size of the old array.
		Item[] newElements = (Item[]) new Object[elements.length*2];
		// Copy each item in the former array into the new array.
		for (int i=0; i<elements.length; i++) {
			newElements[i] = elements[i];
		}
		// Make the new array our current array.
		elements = newElements;
	}
	
	/**
	 * Takes a specified item as an argument and adds it to the bag.
	 * Duplicate elements are allowed (not a set). <br>
	 * Adjusts the capacity of the bag as necessary to accommodate any number of items being added.
	 */
	@Override
	public void add(Item item) {
		// If the bag is all filled up, double the capacity of the bag.
		if (numberOfElements == elements.length)
			doubleCapacity();
		elements[numberOfElements++] = item;
	}

	/**
	 * Obtains the size of the bag, which is the number of elements that the bag is currently holding.
	 * @return the size of the bag as an integer
	 */
	@Override
	public int size() {
		return numberOfElements;
	}
	
	/**
	 * Implements an iterator that will iterate through each element in the fixed capacity bag.
	 * @return an iterator as an instance of Iterator<Item>
	 */
	@Override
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
			@Override
			public boolean hasNext() {
				return index < numberOfElements;
			}
			/**
			 * Obtains the element at the next index. <br>
			 * Will throw a runtime exception if there are no more elements left.
			 * @return the item at the next index
			 * @throws RuntimeException If the method is invoked after the iterator reached the end of the bag
			 */
			@Override
			public Item next() {
				if (hasNext()) return elements[index++];
				throw new RuntimeException("No more elements.");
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
