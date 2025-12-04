/**
 * Module 7: Research Report
 * Program: Experiment Class
 */
package research;

import alg.analysis.TimeAnalysis;
import alg.analysis.StopWatch;

/**
 * This program implements the experiment for the Wagner-Fischer algorithm and the Damerau-Levenshtein algorithm.
 * @author Daniel Cho
 */
public class TestClass {
	
	/**
	 * The number of words per word length.
	 */
	private static final int SAMPLE_SIZE = 100000;
	
	/**
	 * The maximum word length.
	 */
	private static final int MAX_WORD_LENGTH = 15;
	
	/**
	 * The minimum word length.
	 */
	private static final int MIN_WORD_LENGTH = 4;
	
	/**
	 * A volatile variable to ensure that the compiler does not eliminate the computations as dead code.
	 */
	@SuppressWarnings("unused")
	private static volatile int SINK;
	
	/**
	 * This method fills the WF queue and the DL queue with random tokens.
	 * the words must be the same for both queues.
	 * @param wordLength - the word length
	 * @param wf - the empty WF queue
	 * @param dl - the empty DL queue
	 */
	private static void generateSamples(int wordLength, WagnerFischer wf, DamerauLevenshtein dl) {
		// Add random words according to the number of words.
		for (int i=1; i<=SAMPLE_SIZE; i++) {
			// Generate a random word.
			String token = generateToken(wordLength);
			// Add the same word to both queues.
			wf.enqueue(token);
			dl.enqueue(token);
		}
		// Once the primary array is filled, fill the second array for both queues.
		wf.fillSecondArray();
		dl.fillSecondArray();
	}
	
	/**
	 * Generate a random token.
	 * @param length - the length of the token
	 * @return the randomly generated token
	 */
	private static String generateToken(int length) {
		// Initiated the token.
		String token = "";
		// For each token, choose random lower case letters 'a' to 'z' according to the word length and append it to the token.
		for (int i=1; i<=length; i++) {
			token += (char)('a'+(int)(Math.random()*('z'-'a'+1)));
		}
		// Return the token.
		return token;
	}

	/**
	 * Obtain an array of TimeAnalysis bags that contain the running times of each algorithm for a given word length.
	 * @param numberOfExecutions - number of trials
	 * @param wordLength - word length
	 * @return the array of TimeAnalysis bags, one for each algorithm
	 */
	private static TimeAnalysis[] meanTimeComparison(int numberOfExecutions, int wordLength) {
		// Make an array that fits two TimeAnalysis bags, one for each algorithm.
		TimeAnalysis[] taBag = new TimeAnalysis[2];
		// Make an empty TimeAnalysis bag for each algorithm and insert them in the array.
		taBag[0] = new TimeAnalysis("Wagner-Fischer", numberOfExecutions);
		taBag[1] = new TimeAnalysis("Damerau-Levenshtein", numberOfExecutions);
		// Create a stop watch with which to measure the running times.
		StopWatch watch = new StopWatch();
		// For each trial:
		for (int trial=0; trial<numberOfExecutions; trial++) {
			// Make an algorithm queue for each algorithm.
			WagnerFischer wf = new WagnerFischer(SAMPLE_SIZE);
			DamerauLevenshtein dl = new DamerauLevenshtein(SAMPLE_SIZE);
			// Fill each queue with random words, according to the number of words.
			generateSamples(wordLength, wf, dl);
			
			// --- Run the experiment on WF ---
			
			// Start the watch.
			watch.startWatch();
			// Compute the edit distance using WF algorithm for each word in the WF queue.
			for (int i=1; i<=SAMPLE_SIZE; i++) {
				SINK ^= wf.distance();
			}
			// Record the time taken.
			long time = watch.elapsedTime();
			// Add the time to the TimeAnalysis bag.
			taBag[0].add(time);
			
			// --- Run the experiment on DL ---
			
			// Start the watch.
			watch.startWatch();
			// Compute the edit distance using DL algorithm for each word in the DL queue.
			for (int i=1; i<=SAMPLE_SIZE; i++) {
				SINK ^= dl.distance();
			}
			// Record the time taken.
			time = watch.elapsedTime();
			// Add the time to the TimeAnalysis bag.
			taBag[1].add(time);

		}
		// Return the filled TimeAnalysis bags.
		return taBag;
	}
	
	/**
	 * Print the results of the experiment.
	 * @param numberOfExecutions - number of trials
	 */
	private static void printAlgorithmTest(int numberOfExecutions) {
		// Insert new line.
		System.out.println();
		// Print header information.
		System.out.println("Mean execution time growth table for the two algorithms");
		System.out.println("  - Sample size for time estimation: " + numberOfExecutions);
		System.out.println("  - Number of words per trial: "+SAMPLE_SIZE);
		System.out.println("  - Compilation level: 4 (C2 Compiler)");
		System.out.println("  - Methods: WF = Wagner-Fischer, DL = Damerau-Levenshtein");
		System.out.println("  - % inc = percentage increase in running time from WF to DL");
		// Print table header.
		System.out.println("|-------------|-----------|-----------|-----------|");
		System.out.println("| Word Length |        WF |        DL |     % inc |");
		System.out.println("|-------------|-----------|-----------|-----------|");
		// Print the results of the test for each word length.
		for (int wordLength=MIN_WORD_LENGTH-1; wordLength<=MAX_WORD_LENGTH; wordLength++) {
			TimeAnalysis[] ta = meanTimeComparison(numberOfExecutions, wordLength);
			double timeWF = ta[0].getMeanTime();
			double timeDL = ta[1].getMeanTime();
			if (wordLength>=MIN_WORD_LENGTH)
				System.out.printf("| %11d | %9.1f | %9.1f | %9.2f |\n", wordLength, timeWF, timeDL, 100*(timeDL/timeWF-1));
		}
		// Print the footer.
		System.out.println("|-------------|-----------|-----------|-----------|");
	}

	/**
	 * The main method for executing the experiment.
	 * @param args - not used
	 */
	public static void main(String[] args) {
		// Print signature
		System.out.printf("Research Project by Daniel Cho\n");
		// Perform experiment.
		printAlgorithmTest(41);
	}

}
