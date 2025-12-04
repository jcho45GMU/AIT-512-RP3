/**
 * Module 1: Bags, Stacks, and Queues
 * Section A1: Bags
 * Subsection A11: Fixed Capacity Bags
 * Program: Bag Interface
 */
package ds.bag;

/**
 * This program is an interface for a bag data type, which allows the user to add items of any data type.
 * The user may iterate over the items in a bag.
 * However, the user may not remove an element once added.
 * @author Daniel Cho
 * @param <Item> the data type of the element to be added in the bag
 */
public interface Bag<Item> extends Iterable<Item> {
	
	/**
	 * Takes a specified item as an argument and adds it to the bag.
	 * Duplicate elements are allowed (not a set).
	 * @param item - An item of a specified type to be added to the bag
	 */
	public void add(Item item);
	
	/**
	 * Obtains the size of the bag, which is the number of elements that the bag is currently holding.
	 * @return - the size of the bag as an integer
	 */
	public int size();
	
	/**
	 * Check if the bag is empty and contains no elements.
	 * @return true if the bag is empty
	 */
	default public boolean isEmpty() {
		return this.size() == 0;
	}
	
	/**
	 * Check if the bag has exactly one element.
	 * @return true if the bag has exactly one element
	 */
	default public boolean isSingleton() {
		return this.size() == 1;
	}
	
	/**
	 * Check if there is an element that is repeated in the bag.
	 * @return true if an element appears in the bag more than once.
	 */
	default public boolean hasDouble() {
		// For each item in the bag
		for (Item item: this) {
			// Every time the outer loop begins, reset the counter to zero.
			int count = 0;
			// Check that item against all the items in the bag, including itself.
			for (Item otherItem: this) {
				// If the item in the bag encounters an element that is identical to itself, tick the counter up by 1.
				if (item.equals(otherItem)) count++;
				// The counter is at least 2, that means that a double has been found. End the loop. Return true.
				if (count>=2) return true;
			}
		}
		// If no double has been found by the end of the nested loop, return false.
		return false;
	}
	
	/**
	 * Creates a String representation of the bag. <br>
	 * This representation has a start string, an end string, and a separator between each element.
	 * @param start - the string that starts the string representation of the bag
	 * @param end - the string that ends the string representation of the bag
	 * @param separator - the string the separates each elements in the string representation of the bag 
	 * @return the string representation of the bag with the specified start, end, and separators
	 */
	default public String toString(String start, String end,String separator) {
		// Begin the String with the string fragment specified as an argument.
		String result = start;
		// The first item does not need the separator before it.
		boolean needSeparator = false;
		// Iterate through each item in the bag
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