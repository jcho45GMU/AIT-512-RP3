/**
 * Module 1: Bags, Stacks, and Queues
 * Section A2: Stacks and Queues
 * Program: Stack Interface
 */
package ds.stack;

/**
 * This is the interface for a stack, a collection of items. <br>
 * In a stack, an item is added to the top of the stack. 
 * Removing items is allowed, and items are removed also from the top of the stack. <br>
 * Iteration through the stack starts from the bottom of the stack (first added) 
 * and works towards the top of the stack (most recently added). <br>
 * This is also known as a Last In First Out (LIFO) queue.
 * @author Daniel Cho
 * @param <Item> the data type of the item which we wish to add to the stack
 */
public interface Stack<Item> extends Iterable<Item> {
	
	/**
	 * Add the item to the top of the stack.
	 * @param item - the item that we wish to add to the stack
	 */
	public void push(Item item);
	
	/**
	 * Removes the item that is on the top of the stack
	 * @return the item from the top that has been removed
	 */
	public Item pop();
	
	/**
	 * Checks if the stack is empty and has zero elements.
	 * @return true if the stack is empty
	 */
	default public boolean isEmpty() {
		return this.size() == 0;
	}
	
	/**
	 * Obtain the size of the stack , which is the number of items in the stack.
	 * @return the size of the stack as an int
	 */
	public int size();
	
	/**
	 * Creates a String representation of the stack. The stack will display the bottom of the stack first and the top of the stack last. <br>
	 * This representation has a start string, an end string, and a separator between each element.
	 * @param start - the string that starts the string representation of the stack
	 * @param end - the string that ends the string representation of the stack
	 * @param separator - the string the separates each elements in the string representation of the stack 
	 * @return the string representation of the stack with the specified start, end, and separators
	 */
	default public String toString(String start, String end,String separator) {
		// Begin the String with the string fragment specified as an argument.
		String result = start;
		// The first item does not need the separator before it.
		boolean needSeparator = false;
		// Iterate through each item in the stack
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
