/**
 * Module 1: Bags, Stacks, and Queues
 * Section A2: Stacks and Queues
 * Program: Dynamic Capacity Queue Class
 */
package ds.queue;

import java.util.Iterator;

/**
 * A dynamic capacity queue has a specified initial capacity that may be changed later as needed. <br>
 * Attempting to add an item when the queue is full automatically double its capacity. <br>
 * It may also decrease its capacity as needed in order to free memory. <br>
 * The queue is iterable.
 * @author Daniel Cho
 * @param <Item> the data type of items to the added to the queue
 */
public class DynamicCapacityQueue<Item> implements Queue<Item> {

	/**
	 * The dynamic array of elements that will represent the queue.
	 * The size will change as needed as the number of items increase and decrease.
	 * The array is circular, meaning that once the last index is occupied and the indices at the beginning are open,
	 * the item enqueued will be placed at the beginning of the array.
	 * The subsequent items added will take the second index, then third index, so on and so forth, as long those indices are open.
	 */
	private Item[] elements;
	
	/**
	 * This is the number of items that the queue is currently holding.
	 * This is also known as the size of the queue.
	 */
	private int numberOfElements;
	
	/**
	 * This is the index of the first item in the queue. <br>
	 * If empty: {@code startIndex} is -1. <br>
	 * When reaching the end of the array: reset back to zero, implementing the circular nature of the array.
	 */
	private int startIndex;
	
	/**
	 * This is the index of the last item in the queue. <br>
	 * If empty: {@code endIndex} is -1. <br>
	 * When reaching the end of the array: reset back to zero, implementing the circular nature of the array.
	 */
	private int endIndex;
	
	/**
	 * Constructor method to create a dynamic capacity queue with a specified initial capacity.
	 * @param capacity - the initial capacity of the queue, an int
	 */
	@SuppressWarnings("unchecked")
	public DynamicCapacityQueue(int initialCapacity) {
		elements = (Item[]) new Object[initialCapacity];
		numberOfElements = 0;
		startIndex = -1;
		endIndex = -1;
	}
	
	/**
	 * Constructor method to create a dynamic capacity queue with a default initial capacity of 10. <br>
	 * Takes no arguments.
	 */
	public DynamicCapacityQueue() {
		this(10);
	}
	
	/**
	 * Doubles the capacity of the current queue.
	 */
	public void doubleCapacity() {
		// Make a new array with double the original capacity.
		@SuppressWarnings("unchecked")
		Item[] newElements = (Item[]) new Object[elements.length * 2];
		// We will reset the position of the start of the queue to zero, for ease of implementation.
		int oldIndex = startIndex;
		int newIndex = 0;
		// Iterate through the former array and copy the items to the new array.
		for (int i=1; i<=elements.length; i++) {
			newElements[newIndex++] = elements[oldIndex++];
			if (oldIndex == elements.length)
				oldIndex = 0;
		}
		// Update the start index (to zero).
		startIndex = 0;
		// Update the end index (to one less than the number of items).
		endIndex = numberOfElements - 1;
		// Set the new array as the queue.
		elements = newElements;
	}
	
	/**
	 * Halves the capacity of the current queue.
	 * @throws RuntimeException If the queue is more than half full
	 */
	public void halfCapacity() {
		// If the queue is too big to be halved in size, throw an error.
		if (numberOfElements >= elements.length/2)
			throw new RuntimeException("Queue is more than half full.");
		// Make a new array with half the original capacity.
		@SuppressWarnings("unchecked")
		Item[] newElements = (Item[]) new Object[elements.length / 2];
		// We will reset the position of the start of the queue to zero, for ease of implementation.
		int oldIndex = startIndex;
		int newIndex = 0;
		// Iterate through the former array and copy the items to the new array.
		for (int i=1; i<=numberOfElements; i++) {
			newElements[newIndex++] = elements[oldIndex++];
			if (oldIndex == elements.length)
				oldIndex = 0;
		}
		// Update the start index (to zero).
		startIndex = 0;
		// Update the end index (to one less than the number of items).
		endIndex = numberOfElements - 1;
		// Set the new array as the queue.
		elements = newElements;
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
				// Return the item
				return item;
			}
		};
	}

	/**
	 * Add an item to the end of the queue. 
	 * If adding to a full queue, double the queue capacity.
	 * @param item - the item that we wish to add to the queue
	 */
	@Override
	public void enqueue(Item item) {
		// If the queue is full, double its capacity.
		if (numberOfElements == elements.length)
			doubleCapacity();
		// If this item is the very first item, set the start and end index as zero.
		if (numberOfElements == 0) {
			startIndex = 0;
			endIndex = 0;
			// If not, update the position of the last item in the queue.
		} else {
			endIndex++;
			// If the last item reaches the end of the array, reset its position back to zero.
			if (endIndex == elements.length)
				endIndex = 0;
		}
		// Insert the new item in its appropriate position in the array.
		elements[endIndex] = item;
		// Update the number of items.
		numberOfElements++;
	}

	/**
	 * Remove and return the item from the beginning of the queue.
	 * If removing an item from a quarter-full queue,
	 * halve the queue capacity, as long as the queue size is not already below 10. <br>
	 * We choose a quarter of the current capacity as the threshold because
	 * it will still be about half full after the halving,
	 * and can accommodate a lot of enqueues and dequeues before we need to resize the array.
	 * This is important because resizing is a costly operation.
	 * @return the item that has been removed from the queue.
	 * @throws RuntimeException If attempting to remove from the queue that is already empty
	 */
	@Override
	public Item dequeue() {
		// If the queue is empty, throw an exception.
		if (numberOfElements == 0)
			throw new RuntimeException("Queue is empty.");
		// If the queue is quarter full with more than ten items, half its capacity to converse memory.
		if (numberOfElements == elements.length / 4 && numberOfElements > 10) {
			halfCapacity();
		}
		// Store the item to the dequeued to return it later.
		Item item = elements[startIndex];
		// Clear the position of the dequeued item by setting it to null.
		elements[startIndex] = null;
		// Finish dequeuing the item from the beginning of the queue by decrementing the number of elements.
		numberOfElements--;
		// If the dequeue empties the queue, set the start and end indices to their empty values (-1).
		if (numberOfElements == 0) {
			startIndex = -1;
			endIndex = -1;
			// If not, update the start index appropriately
		} else {
			startIndex++;
			// If the start index reaches the end of the array, reset it back to zero.
			if (startIndex == elements.length) {
				startIndex = 0;
			}
		}
		// Return the dequeued item.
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
