/**
 * Module 1: Bags, Stacks, and Queues
 * Section A1: Bags
 * Subsection A13: Linked List Bags
 * Program: Linked List Bag Class
 */
package ds.bag;

import java.util.Iterator;

/**
 * This program implements a linked list bag. <br>
 * Compared to dynamic capacity bags, linked list bags use more efficient use of the space
 * due to its capacity always being big enough to just accommodate the size of the bag. <br>
 * Duplicates are allowed. Removal of items is not allowed.
 * @author Daniel Cho
 * @param <Item> the data type of the element to be added in the bag
 */
public class LinkedListBag<Item> implements Bag<Item> {

	/**
	 * This private nested class implements a node, which is linked to the next node. <br>
	 * Each node contains an item in the bag as well as the address of the next node, 
	 * which contains the next item.
	 * @author Daniel Cho
	 */
	private class Node {
		
		/**
		 * This node is the address to the next node, which stores the next item in the bag.
		 * If there is no next node, the value is null.
		 */
		Node nextNode;
		
		/**
		 * This is the item that the node holds.
		 */
		Item item;
	}
	
	/**
	 * This is the node that holds the very first item in the bag.
	 */
	private Node startNode;
	
	/**
	 * This is the node that holds the very last item in the bag.
	 */
	private Node endNode;
	
	/**
	 * The number of elements that the bag has stored currently.
	 */
	private int numberOfElements;
	
	/**
	 * Constructor method to create an empty linked list bag.
	 */
	public LinkedListBag() {
		// The list is empty, so there is no start node
		startNode = null;
		// The list is empty, so there is no end node
		endNode = null;
		// The list is empty, so there are no elements.
		numberOfElements = 0;
	}

	/**
	 * Adds an item to the linked list bag.
	 */
	public void add(Item item) {
		// Make a node that holds the new item
		Node itemNode = new Node();
		itemNode.nextNode = null;
		itemNode.item = item;
		numberOfElements++;
		// If this item is the very first item, make sure to set its node as the startNode.
		// Since there is only one item, this node is also the endNode.
		if (startNode==null) {
			startNode = itemNode;
			endNode = itemNode;
			// If this item adds to a pre-existing list, 
			// 1) Update the former endNode so that it has the new node as its next node
			// 2) The former endNode is no longer the last node. Make sure that the new node becomes the endNode.
		} else  {
			endNode.nextNode = itemNode;
			endNode = itemNode;
		}
	}

	/**
	 * Obtains the size of the bag, which is the number of elements that the bag is currently holding.
	 * @return the size of the bag as an integer
	 */
	public int size() {
		return numberOfElements;
	}
	
	/**
	 * Implements an iterator that will iterate through each element in the linked list bag.
	 * @return an iterator as an instance of Iterator<Item>
	 */
	public Iterator<Item> iterator() {
		return new Iterator<Item>() {
			
			/**
			 * This is the node that is being iterated through at a given time. <br>
			 * Always starts with the very first node, the startNode.
			 */
			private Node currentNode = startNode;
			
			/**
			 * Test if the current node contains an item in the bag, which we can test by checking if it is not null. <br>
			 */
			public boolean hasNext() {
				return currentNode != null;
			}

			/**
			 * Return the item that is currently stored in the current node. <br>
			 * Then, update the current node to the next node so that we can continue with the iteration.
			 */
			public Item next() {
				Item item = currentNode.item;
				currentNode = currentNode.nextNode;
				return item;
				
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
