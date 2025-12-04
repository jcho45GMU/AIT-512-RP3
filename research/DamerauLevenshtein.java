/**
 * Module 7: Research Report
 * Program: Damerau-Levenshtein Algorithm Class
 */
package research;

import ds.queue.FixedCapacityQueue;

/**
 * This class implements the Damerau-Levenshtein algorithm.
 * This class extends the fixed capacity queue.
 * Each instance of this class maintain two arrays: for for words to be checked,
 * and one for the "correct" spelling of words. The two arrays are linked.
 * The object then can dequeue a word from each array and compute the distance between the two strings.
 * @author Daniel Cho
 */
public class DamerauLevenshtein extends FixedCapacityQueue<String> {
	
	// The first array with its elements are stored in instance variables inherited from the fixed capacity queue.
	
	/**
	 * The second array with its elements.
	 */
	private final String[] elements;
	
	/**
	 * Start index of the second array.
	 */
	private int startIndex;
	
	/**
	 * End index of the second array.
	 */
	private int endIndex;
		
	/**
	 * The constructor for the queue implementing DL algorithm.
	 * @param sampleSize - how many words
	 */
	public DamerauLevenshtein(int sampleSize) {
		super(sampleSize);
		elements = new String[sampleSize];
	}
	
	/**
	 * Once the primary array is filled, fill the second array with the "correctly spelled" words.
	 */
	public void fillSecondArray() {
		int i=0;
		for (String word: this) {
			// The correctly spelled words have last two characters swapped.
			String newWord = word.substring(0,word.length()-2);
			newWord += word.charAt(word.length()-2);
			newWord += word.charAt(word.length()-1);
			elements[i++] = newWord;
		}
		// Update the start and end indices.
		startIndex = 0;
		endIndex = i-1;
	}

	public String dequeue2() {
		// If empty, throw error.
		if (endIndex<startIndex)
			throw new RuntimeException("dequeue2() invoked on an empty reference array");
		// Store the item to be dequeued so it can be returned later.
		String word = elements[startIndex];
		// Clear the dequeued item's position in the array by setting it to null. This is essential to avoid loitering and have the garbage collector free up space in memory.
		elements[startIndex++] = null;
		// return the dequeued item.
		return word;
	}
	
	public int distance() {
		// Take one word from each array.
		String word1 = this.dequeue();
		String word2 = this.dequeue2();
		// Create a table with the size of each dimension equal to the size of each String plus one
		// Plus one is needed to include the distance from a blank String
		int[][] distance = new int[word1.length()+1][word2.length()+1];
		// On the first row, enter in each column 0, 1, 2, 3, ... sequentially. This counts the number of modifications needed to get from blank to first "i" characters of the answer String.
		for (int i=0; i<distance.length; i++) {
			distance[i][0] = i;
		}
		// On the first column, enter in each row 0, 1, 2, 3, ... sequentially. This counts the number of modifications needed to get from blank to first "j" characters of the response String.
		for (int j=0; j<distance[0].length; j++) {
			distance[0][j] = j;
		}
		// For any given cell in the table
		for (int i=1; i<distance.length; i++) {
			for (int j=1; j<distance[0].length; j++) {
				// Unless proven otherwise, assume that the cost is one.
				int cost = 1;
				// If the character on the answer string and the response string match on that cell.
				if (word1.charAt(i-1)==word2.charAt(j-1)) {
					// There is no change to the number of modifications needed. Just inherit the number in the cell from the previous row and column.
					distance[i][j] = distance[i-1][j-1];
					// In this case, the cost is zero.
					cost = 0;
				}
				// If the character on the answer string and the response string do not match
				else {
					// There was a change, so add 1. To minimize this number, add to 1 the minimum of either the number from the top cell, left cell, or the cell from the previous row and column.
					distance [i][j] = 1 + Math.min(Math.min(distance[i-1][j], distance[i][j-1]), distance[i-1][j-1]);
				}
				// Check for transposition as well.
				if (i > 1 && j > 1 && word1.charAt(i - 1) == word2.charAt(j - 2) && word1.charAt(i - 2) == word2.charAt(j - 1)) {
					distance[i][j] = Math.min(distance[i][j], distance[i - 2][j - 2] + cost);
				}
			}
		}
		// This algorithm ensures that the number at the right-bottom corner of the table is the minimum number of modifications needed to transform the response string to the answer string.
		return distance[word1.length()][word2.length()];
	}

}
