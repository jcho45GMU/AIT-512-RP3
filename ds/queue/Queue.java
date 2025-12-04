/**
 * Module 1: Bags, Stacks, and Queues
 * Section A2: Stacks and Queues
 * Program: Queue Interface
 */
package ds.queue;

/**
 * This is the interface for a queue, a collection of items. <br>
 * In a queue, an item is added to the end of the queue. 
 * Removing items is allowed, and items are removed from the beginning of the queue. <br>
 * Iteration through the queue starts from the beginning of the queue (first added) 
 * and works towards the end of the queue (most recently added). <br>
 * This is also known as a First In First Out (FIFO) queue.
 * @author Daniel Cho
 * @param <Item> the data type of the item which we wish to add to the queue
 */
public interface Queue<Item> extends Iterable<Item> {

	/**
	 * Adds an item to the end of the queue.
	 * @param item - the item to be added to the end of the queue
	 */
	public void enqueue(Item item);
		
	/**
	 * Removes an item from the beginning of the queue and returns that item.
	 * @return the item that has been removed from the queue
	 */
	public Item dequeue();
	
	/**
	 * Obtain the size of the queue , which is the number of items in the queue.
	 * @return the size of the queue as an int
	 */
	public int size();
	
	/**
	 * Checks if the queue is empty and has zero elements.
	 * @return true if the queue is empty
	 */
	default public boolean isEmpty() {
		return this.size() == 0;
	}
	
	/**
	 * Creates a String representation of the queue. 
	 * The queue will display first the beginning of the queue (first added) and end with the end of the queue (last added). <br>
	 * This representation has a start string, an end string, and a separator between each element.
	 * @param start - the string that starts the string representation of the queue
	 * @param end - the string that ends the string representation of the queue
	 * @param separator - the string the separates each elements in the string representation of the queue 
	 * @return the string representation of the queue with the specified start, end, and separators
	 */
	default public String toString(String start, String end,String separator) {
		// Begin the String with the string fragment specified as an argument.
		String result = start;
		// The first item does not need the separator before it.
		boolean needSeparator = false;
		// Iterate through each item in the queue
		for (Item item: this) {
			// If separator is needed, append the separator specified as an argument.
			if (needSeparator) {
				result += separator;
			// If separator is not needed, that means that we are iterating over the first item. Toggle the need for separator for the future items.
			} else {
				needSeparator = true;
			}
			// Append the current item to the string representation.
			result += item.toString();
		}
		// After all the items are added to the string representation, add the end string.
		result += end;
		// Return the string representation.
		return result;
	}
}
