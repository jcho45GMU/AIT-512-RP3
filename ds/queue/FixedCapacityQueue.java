/**
 * Module 1: Bags, Stacks, and Queues
 * Section A2: Stacks and Queues
 * Program: Fixed Capacity Queue Class
 */
package ds.queue;

import java.util.Iterator;

/**
 * A fixed capacity queue has a specified maximum capacity that may not be changed later. <br>
 * Attempting to add an item when the queue is full will be unsuccessful and will throw an error.
 * @author Daniel Cho
 * @param <Item> the data type of the item which we wish to add to the queue
 */
public class FixedCapacityQueue<Item> implements Queue<Item> {
	
	/**
	 * The fixed-size array of elements that will represent the queue.
	 * It is final, as the size will not be changed once the queue is created.
	 * The array is circular, meaning that once the last index is occupied and the indices at the beginning are open,
	 * the item enqueued will be placed at the beginning of the array.
	 * The subsequent items added will take the second index, then third index, so on and so forth, as long those indices are open.
	 */
	private final Item[] elements;
	
	/**
	 * This is the number of items that the queue is currently holding.
	 * This is also known as the size of the queue.
	 */
	private int numberOfElements;
	
	/**
	 * This is the index of the first item in the queue. <br>
	 * If empty: {@code startIndex} is -1. <br>
	 * When reaching the end of the array: reset back to zero, 
	 * implementing the circular nature of the array.
	 */
	private int startIndex;
	
	/**
	 * This is the index of the last item in the queue. <br>
	 * If empty: {@code endIndex} is -1. <br>
	 * When reaching the end of the array: reset back to zero, 
	 * implementing the circular nature of the array.
	 */
	private int endIndex;
	
	/**
	 * Constructor method to create a fixed capacity queue with a specified maximum capacity.
	 * @param capacity - the maximum capacity of the stack, an int
	 */
	@SuppressWarnings("unchecked")
	public FixedCapacityQueue(int capacity) {
		elements = (Item[]) new Object[capacity];
		numberOfElements = 0;
		startIndex = -1;
		endIndex = -1;
	}
	
	/**
	 * Obtain the size of the stack , which is the number of items in the stack.
	 * @return the size of the stack as an int
	 */
	@Override
	public int size() {
		return numberOfElements;
	}
	
	/**
	 * Add an item to the end of the queue. 
	 * @param item - the item that we wish to add to the queue
	 * @throws RuntimeException If attempting to add to the queue that is already full
	 */
	@Override
	public void enqueue(Item item) {
		// If the queue is full, throw a runtime exception.
		if (numberOfElements == elements.length)
			throw new RuntimeException("Queue is full.");
		// If the queue is empty, both the start and end index is zero.
		if (numberOfElements == 0) {
			startIndex = 0;
			endIndex = 0;
			// If the queue is not empty, the index of the enqueued item is the new end index.
		} else {
			// Update the end index by simply incrementing {@code endIndex} first.
			endIndex++;
			// However, if the end index extends past last index of the array, we need to reset it back to zero.
			if (endIndex == elements.length)
				endIndex = 0;
		}
		// Add the enqueued item to the updated end index.
		elements[endIndex] = item;
		// Update the number of elements.
		numberOfElements++;
	}
	
	/**
	 * Remove an item from the beginning of the queue.
	 * @return the item that has been removed from the queue.
	 * @throws RuntimeException If attempting to remove from the queue that is already empty
	 */
	@Override
	public Item dequeue() {
		// If the queue is empty, throw a runtime exception.
		if (numberOfElements == 0)
			throw new RuntimeException("Queue is empty.");
		// Store the item to be dequeued so it can be returned later.
		Item item = elements[startIndex];
		// Clear the dequeued item's position in the array by setting it to null. This is essential to avoid loitering and have the garbage collector free up space in memory.
		elements[startIndex] = null;
		// Update the number of elements by decrementing it.
		numberOfElements--;
		// If the queue is now empty, reset the start and end indices to -1.
		if (numberOfElements == 0) {
			startIndex = -1;
			endIndex = -1;
			// Else, update the start index to be one greater: the item that was to the right of the dequeued item is now the first in line.
		} else {
			startIndex++;
			// However, if the start index extends past the last index of the array, we need to reset it back to zero.
			if (startIndex == elements.length)
				startIndex = 0;
		}
		// return the dequeued item.
		return item;
	}
	
	/**
	 * Implements an iterator that will iterate through each element in the queue.
	 * @return an iterator as an instance of Iterator<Item>
	 */
	@Override
	public Iterator<Item> iterator() {
		return new Iterator<Item>() {
			
			/**
			 * The index position of the next item in the array.
			 * Begin with the start of the index.
			 */
			private int nextItem = startIndex;

			/**
			 * Checks if there is another item to iterate through.
			 * Index of -1 means that there are no more elements to go through.
			 * @return true if the next item's index is not -1
			 */
			@Override
			public boolean hasNext() {
				return nextItem != -1;
			}

			/**
			 * Return the next item to be iterated through.
			 * @return the item to be iterated through next
			 * @throws RuntimeException If there is no more element to iterate through
			 */
			@Override
			public Item next() {
				// If there are no more elements to iterate through, throw a runtime exception.
				if (nextItem == -1)
					throw new RuntimeException("No more elements.");
				// Store the item to be iterated so that we can return it later.
				Item item = elements[nextItem];
				// If the iterator reaches the last element in the queue, set the next index as -1 to indicate there no more elements.
				if (nextItem == endIndex)
					nextItem = -1;
				// Else, update the item index so that the iterator will iterate through the next item.
				else {
					nextItem++;
					// If the iterator has reached the end of the circular array implementing the queue, the next item has circled back to the beginning of the array. Set the next item's index to zero.
					if (nextItem == elements.length)
						nextItem = 0;
				}
				// Return the item to process.
				return item;
			}
		};
	}
}
