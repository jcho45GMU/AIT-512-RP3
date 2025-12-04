/**
 * Module 1: Bags, Stacks, and Queues
 * Section A2: Stacks and Queues
 * Program: Linked List Stack Class
 */
package ds.stack;

import java.util.Iterator;

/**
 * This program implements a linked list stack. <br>
 * Compared to the previous implementations, linked list bags use more efficient use of the space
 * due to its capacity always being big enough to just accommodate the size of the bag. <br>
 * Duplicates are allowed. Removes items from the top of the stack. <br>
 * Iterates from the top of the stack.
 * @author Daniel Cho
 * @param <Item> the data type of the element to be added in the bag
 */
public class LinkedListStack<Item> implements Stack<Item> {
	
	/**
	 * This private nested class implements a node, which is linked to the next node. <br>
	 * Each node contains an item in the stack as well as the address of the next node, 
	 * which contains the next item.
	 * @author Daniel Cho
	 */
	private class Node {
		
		/**
		 * The node below the current node.
		 * Null if there is none.
		 */
		Node belowNode;
		
		/**
		 * The item that the current node is storing.
		 */
		Item item;
	}
	
	/**
	 * The top node in the stack.
	 * Always the most recently added node.
	 */
	private Node topNode;
	
	/**
	 * The number of elements in the stack.
	 */
	private int numberOfElements;
	
	/**
	 * This is the constructor method for creating an empty linked list stack.
	 */
	public LinkedListStack() {
		topNode = null;
		numberOfElements = 0;
	}
	
	/**
	 * This is the iterator for the linked list stack.
	 * Iterates from the top of the stack down to the bottom.
	 * @return the iterator as an instance of Iterator.
	 */
	@Override
	public Iterator<Item> iterator() {
		// TODO Auto-generated method stub
		return new Iterator<Item>() {
			
			/**
			 * The current node being iterated through. 
			 * Always starts with the top of the stack.
			 */
			private Node currentNode = topNode;
			
			/**
			 * Checks if the current node is not null.
			 */
			@Override
			public boolean hasNext() {
				return currentNode != null;
			}

			/**
			 * Return the item in the current node for the processing.
			 * Also update the current node to the next next.
			 */
			@Override
			public Item next() {
				Item item = currentNode.item;
				currentNode = currentNode.belowNode;
				return item;
			}
		};
	}

	/**
	 * Pushes a new item to the top of the linked list stack.
	 * @param item = the item to be added to the stack.
	 */
	@Override
	public void push(Item item) {
		// Create the node for the added item.
		Node itemNode = new Node();
		// By default, set its next node as null.
		itemNode.belowNode = null;
		// Store the item in the node.
		itemNode.item = item;
		// Update the number of items in the stack.
		numberOfElements++;
		// If there was nothing in the stack, set this node as the top node, initializing the stack.
		if (topNode == null)
			topNode = itemNode;
		// If the stack was not empty, the new node's next node is the former top node.
		else {
			// Set the recently added node's next node as the former top node.
			itemNode.belowNode = topNode;
			// Update the top node to be the newly added node.
			topNode = itemNode;
		}
	}

	/**
	 * Pops and returns the item from the top of the stack.
	 * @return the item popped from the top of the stack
	 */
	@Override
	public Item pop() {
		// If the stack is empty, throw an error.
		if (topNode == null)
			throw new RuntimeException("Stack is empty.");
		// Update the number of items.
		numberOfElements--;
		// Store the item on the top node to return later.
		Item top = topNode.item;
		// Update the top node to the one below the popped node.
		topNode = topNode.belowNode;
		// Return the popped item
		return top;
	}

	/**
	 * Returns the number of items in the stack (the size) as an integer.
	 * @return the size of the stack as an integer.
	 */
	@Override
	public int size() {
		return numberOfElements;
	}

}
