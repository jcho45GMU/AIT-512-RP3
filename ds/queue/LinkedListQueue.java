/**
 * Module 1: Bags, Stacks, and Queues
 * Section A2: Stacks and Queues
 * Program: Linked List Queue Class
 */
package ds.queue;

import java.util.Iterator;

/**
 * This program implements a linked list queue. <br>
 * Compared to the previous implementations, linked list bags use more efficient use of the space
 * due to its capacity always being big enough to just accommodate the size of the bag. <br>
 * Duplicates are allowed. Removes items from the beginning of the queue. <br>
 * Iterates from the beginning of the queue.
 * @author Daniel Cho
 * @param <Item> the data type of the element to be added in the bag
 */
public class LinkedListQueue<Item> implements Queue<Item> {

	/**
	 * This private nested class implements a node, which is linked to the next node. <br>
	 * Each node contains an item in the queue as well as the address of the next node, 
	 * which contains the next item.
	 * @author Daniel Cho
	 */
	private class Node {
		
		/**
		 * The next node.
		 * Null if there is none.
		 */
		Node nextNode;
		
		/**
		 * The item that the current node is storing.
		 */
		Item item;
	}
	
	/**
	 * The first node in the queue.
	 * Always the least recently added node.
	 */
	private Node startNode;
	
	/**
	 * The last node in the queue.
	 * Always the most recently added node.
	 */
	private Node endNode;
	
	/**
	 * The number of elements in the queue.
	 */
	private int numberOfElements;
	
	/**
	 * This is the constructor method for creating an empty linked list queue.
	 */
	public LinkedListQueue() {
		startNode = null;
		endNode = null;
		numberOfElements = 0;
	}
	
	/**
	 * Return an iterator for the queue.
	 * Reads from the beginning of the queue to the end of the queue.
	 * @return the iterator as an instance of Iterator class
	 */
	@Override
	public Iterator<Item> iterator() {
		return new Iterator<Item>() {
			
			/**
			 * The current node. Always starts with the beginning of the queue.
			 */
			private Node currentNode = startNode;
			
			/**
			 * Checks if the current node stores an item (is not null).
			 * @return true if the current node stores an item (is not null)
			 */
			@Override
			public boolean hasNext() {
				return currentNode != null;
			}

			/**
			 * Returns the item in the current node for processing.
			 * @return the item in the current node
			 */
			@Override
			public Item next() {
				// Store the item to return.
				Item item = currentNode.item;
				// Update the current node to the next node.
				currentNode = currentNode.nextNode;
				// Return the item.
				return item;
			}
		};
	}

	/**
	 * Adds (enqueues) an item to the end of the queue.
	 * @param item - the item to be added to the end of the queue.
	 */
	public void enqueue(Item item) {
		// Make a new node to store this new item
		Node itemNode = new Node();
		itemNode.nextNode = null;
		itemNode.item = item;
		// Update the number of elements
		numberOfElements++;
		// If the queue is empty, set the new node as the start and end node.
		if (startNode == null) {
			startNode = itemNode;
			endNode = itemNode;
			// Else, set the new node as the end node. Be sure to update the link on the former end node first.
		} else {
			endNode.nextNode = itemNode;
			endNode = itemNode;
		}
	}

	/**
	 * Removes and returns (dequeues) the item from the beginning of the queue.
	 * @return the dequeued item
	 * @throws RuntimeException If the queue is empty
	 */
	@Override
	public Item dequeue() {
		// If the queue is empty, throw an error.
		if (startNode == null)
			throw new RuntimeException("Queue is empty.");
		// Update the number of items in the queue.
		numberOfElements--;
		// Store the item to return later
		Item item = startNode.item;
		// Update the start node (the node that was next to the former start node is the new start node).
		startNode = startNode.nextNode;
		// Return the dequeued item.
		return item;
	}

	/**
	 * Obtains the size of the queue (the number of items in the queue).
	 * @return the size of the queue as an int
	 */
	@Override
	public int size() {
		return numberOfElements;
	}
}
