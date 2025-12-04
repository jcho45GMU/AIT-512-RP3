/**
 * Module 2: Analysis of Algorithms
 * Section A3: Analysis of Algorithms
 * Program: Two Sum Faster Analysis Class
 */
package alg.analysis.quadratic;

import java.util.Arrays;

import alg.analysis.StopWatch;
import alg.analysis.TimeAnalysis;

/**
 * This class serves to analyze the time growth of a linearithmic algorithm.
 * @author Daniel Cho
 */
public class TwoSumFasterAnalysis {
		
	/**
	 * This method creates a time analysis bag that stores running times for the algorithm 
	 * that finds the number of pairs that sum to zero.
	 * This algorithm is a linearithmic algorithm and is an improvement on the naive quadratic implementation.
	 * This method then performs the algorithm according to the number of executions and stores all the running times.
	 * The number of trials (which would determine the number of running times in the bag) is specified.
	 * @param name - the name of the algorithm to be tested, as a String
	 * @param numberOfExecutions - the number of executions that will be performed
	 * @param a - the array of integers
	 * @return the time analysis bag as an instance TimeAnalysis class
	 */
	public static TimeAnalysis testTwoSumFaster(String name, int numberOfExecutions, int[] a) {
		// Create the stop watch first.
		StopWatch w = new StopWatch();
		// Create the time analysis bag with the name of the algorithm and number of trials.
		TimeAnalysis ta = new TimeAnalysis(name, numberOfExecutions);
		// For each trial
		for (int trial=1; trial<=numberOfExecutions; trial++) {
			// Start the clock
			w.startWatch();
			// Run the program
			Arrays.sort(a);
			if (containsDuplicates(a)) throw new IllegalArgumentException("array contains duplicate integers");
			@SuppressWarnings("unused")
			int count = 0;
			// Improved implementation: binary search within a loop. This is linearithmic.
			for (int i = 0; i < a.length; i++) {
				int j = Arrays.binarySearch(a, -a[i]);
			    if (j > i) count++;
			}
			// Stop the clock and log the elapsed time
			long time = w.elapsedTime();
			// Add the time to the time analysis bag
			ta.add(time);
		}
		return ta;
	}
	
	/**
	 * Returns true if the sorted array a[] contains any duplicated integers.
	 * A binary search can search through arrays with duplicate integers, 
	 * but the use of binary search in the TwoSumFaster implementation requires no duplicates.
	 * @param a - the sorted array
	 * @return true if the sorted array a[] contains any duplicated integers
	 */
	private static boolean containsDuplicates(int[] a) {
    	for (int i = 1; i < a.length; i++)
    		if (a[i] == a[i-1]) return true;
    	return false;
	}
	
	/**
	 * Creates a table with computed statistics (maximum, minimum, mean, and 99% confidence interval).
	 * The different rows run the same of executions, but each has different last integer, resulting in different sums.
	 * @param numberOfExecutions - the number of executions to be run
	 * @param minValueAdded - the minimum of the last integers
	 * @param increment - the increment between the last integers
	 * @param maxValueAdded - the maximum of the last integers
	 */
	public static void printMeanExecutionTimeGrowthTable(int numberOfExecutions, int minProblemSize, int increment, int maxProblemSize, int[] fullArray) {
		// Print header information
		System.out.println("Mean execution time growth table");
		System.out.println("  - Method: Count of Pairs that Add to Zero");
		System.out.println("  - Sample size for time estimation: " + numberOfExecutions);
		// Print table header
		System.out.println("|------------|--------|------|------|--------------------|");
		System.out.println("|          N |   Mean |  Min |  Max |           CI 99.9% |");
		System.out.println("|------------|--------|------|------|--------------------|");
		// Print the result of the test for each last integer.
		for (int n=minProblemSize; n<=maxProblemSize; n+=increment) {
			// Get the name for the algorithm
			String name = "Find how many pairs add up to zero in an array of " + n + " random integers";
			// Get the array of integers
			int[] testArray = new int[n];
			for (int i=0; i<n; i++) testArray[i] = fullArray[i];
			// Create a time analysis bag for trial using testTwoSumFaster(). The arguments are: name, number of trials, problem size.
			TimeAnalysis ta = testTwoSumFaster(name, numberOfExecutions, testArray);
			// Print out the results of statistical analyses.
			System.out.printf("| %10d | %6.1f | %4d | %4d | (%7.1f, %7.1f) |\n", n, ta.getMeanTime(),
					ta.getMinTime(), ta.getMaxTime(), ta.getMinMean999Confidence(), ta.getMaxMean999Confidence());
		}
		// Print footer
		System.out.println("|------------|--------|------|------|--------------------|");
	}
	
	/**
	 * The main method for performing time growth analysis.
	 * @param args - not used
	 */
	public static void main(String[] args)  {
		System.out.printf("%s - Task %s - by Daniel Cho\n\n", "Quadratic Growth", "2c");
		In in = new In("https://algs4.cs.princeton.edu/14analysis/1Mints.txt");
		int[] a = in.readAllInts();
		printMeanExecutionTimeGrowthTable(41, 100000, 100000, 1000000, a);
	}

}
