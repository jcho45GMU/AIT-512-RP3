/**
 * Module 1: Bags, Stacks, and Queues
 * Section A1: Bags
 * Program: Test Class for Bags
 */
package ds.bag;

/**
 * This program tests different types of bags
 * @author Daniel Cho
 */
public class TestBags {
	
	/**
	 * Obtains the frequency of an item that occurs the most in a bag. <br>
	 * For a bag that has items ["apple", "apple", "banana", "banana", "apple"], the maximum frequency is 3.
	 * @param bag - the bag to be evaluated for maximum frequency
	 * @return the maximum frequency of the bag as an integer
	 */
	public static int maxFreq(Bag<String> bag) {
		// Create a counter for how many items each item occurs in a bag and initialize each index to zero.
		int[] counter = new int[bag.size()];
		for (int i=0; i<counter.length; i++) counter[i] = 0;
		// Create the itemIndex, a variable that links the index of the item in the bag to its position in the counter array.
		// The very first item will have the index of zero in the counter array, so initialize it to zero.
		int itemIndex = 0;
		// Iterate through the bag: for each item,
		for (String item: bag) {
			// check it against all the items in the bag, and
			for (String otherItem: bag) {
				// if there is a match, tick the counter for that item by 1.
				if (item.equals(otherItem)) counter[itemIndex]++;
			}
			// At the end of the current iteration, update the index so that the next iteration can tick up the correct index position in the counter for the next item.
			itemIndex++;
		}
		// Initialize the maximum frequency as zero.
		int maxFreq = 0;
		// Loop through the counter array to find the maximum value in the array.
		for (int i=0; i<counter.length; i++) {
			if (counter[i]>maxFreq) maxFreq = counter[i];
		}
		// Return the maximum frequency.
		return maxFreq;
	}
	
	/**
	 * This method implements a basic test for a bag.
	 */
	public static void testBag(Bag<String> bag, String item1, String item2, String item3, String item4, String item5, String item6) {
		System.out.println("Bag: " + bag.toString());
		// Check if the bag is empty, a singleton, or has a double
		System.out.println("It is " + bag.isEmpty() + " that the bag is empty.");
		System.out.println("It is " + bag.isSingleton() + " that the bag is a singleton.");
		System.out.println("It is " + bag.hasDouble() + " that the bag has a double.");
		System.out.println("The bag has the maximum frequency of " + maxFreq(bag));		
		// Add a single item into the bag
		System.out.println("-----\nAdd the item: " + item1);
		bag.add("book");
		System.out.println("Bag: " + bag.toString());
		// Check if the bag is empty, a singleton, or has a double
		System.out.println("It is " + bag.isEmpty() + " that the bag is empty.");
		System.out.println("It is " + bag.isSingleton() + " that the bag is a singleton.");
		System.out.println("It is " + bag.hasDouble() + " that the bag has a double.");	
		System.out.println("The bag has the maximum frequency of " + maxFreq(bag));		
		// Add four more items into the bag
		System.out.printf("-----\nAdd the items: %s, %s, %s, %s\n", item2, item3, item4, item5);
		bag.add(item2);
		bag.add(item3);
		bag.add(item4);
		bag.add(item5);
		System.out.println("Bag: " + bag.toString());
		// Check if the bag is empty, a singleton, or has a double
		System.out.println("It is " + bag.isEmpty() + " that the bag is empty.");
		System.out.println("It is " + bag.isSingleton() + " that the bag is a singleton.");
		System.out.println("It is " + bag.hasDouble() + " that the bag has a double.");	
		System.out.println("The bag has the maximum frequency of " + maxFreq(bag));		
		try {
			// Add one more item into the bag
			System.out.println("-----\nAdd the sixth item: "+item6);
			bag.add(item6);
			System.out.println("Bag: " + bag.toString());
			// Check if the bag is empty, a singleton, or has a double
			System.out.println("It is " + bag.isEmpty() + " that the bag is empty.");
			System.out.println("It is " + bag.isSingleton() + " that the bag is a singleton.");
			System.out.println("It is " + bag.hasDouble() + " that the bag has a double.");	
			System.out.println("The bag has the maximum frequency of " + maxFreq(bag));		
		} catch (Exception e) {
			System.out.println("Error trying to add the sixth item: " + e.getMessage());
		}
		// Check if the iterator works: How many items start with b?
		System.out.println("-----\nHow many items start with b?");
		int count = 0;
		for (String item: bag) {
			if (item.charAt(0)=='b') count++;
		}
		System.out.printf("There are %d items that start with b.\n-----\n", count);
	}
	
	/**
	 * The main method used to perform the tests
	 * @param args - not used
	 */
	public static void main(String[] args) {
		// print signature
		System.out.printf("%s - Task %d - by Daniel Cho\n\n", "Linked-list Bag", 2);
		
		// Perform the test
		Bag<String> b1 = new FixedCapacityBag<>(5);
		Bag<String> b2 = new DynamicCapacityBag<>(5);
		Bag<String> b3 = new LinkedListBag<>();
		System.out.println("Fixed Capacity Bag Test");
		testBag(b1, "book", "computer", "book", "computer", "key", "book");
		System.out.println("Dynamic Capacity Bag Test");
		testBag(b2, "book", "computer", "book", "computer", "key", "book");
		System.out.println("Linked-List Bag Test");
		testBag(b3, "book", "computer", "book", "computer", "key", "book");
		
	}
}