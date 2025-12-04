/**
 * Module 2: Analysis of Algorithms
 * Section A3: Analysis of Algorithms
 * Program: Two Sum Analysis Class
 */
package alg.analysis.quadratic;

import alg.analysis.StopWatch;
import alg.analysis.TimeAnalysis;

/**
 * This class performs the time growth analysis of a quadratic algorithm.
 * @author Daniel Cho
 */
public class TwoSumAnalysis {
	
	/**
	 * This method creates a time analysis bag that stores running times for the algorithm 
	 * that finds the number of pairs that sum to zero.
	 * This algorithm is a quadratic algorithm.
	 * This method then performs the algorithm according to the number of executions and stores all the running times.
	 * The number of trials (which would determine the number of running times in the bag) is specified.
	 * @param name - the name of the algorithm to be tested, as a String
	 * @param numberOfExecutions - the number of executions that will be performed
	 * @param problemSize - the number of integers that will be tested
	 * @return the time analysis bag as an instance TimeAnalysis class
	 */
	public static TimeAnalysis testTwoSum(String name, int numberOfExecutions, int problemSize) {
		// Create the stop watch first.
		StopWatch w = new StopWatch();
		// Create the time analysis bag with the name of the algorithm and number of trials.
		TimeAnalysis ta = new TimeAnalysis(name, numberOfExecutions);
		// For each trial
		for (int trial=1; trial<=numberOfExecutions; trial++) {
			// Create random array.
			int[] a = new int[problemSize];
			for (int i=0; i<a.length; i++) a[i] = (int)(-100000 + Math.random()*200000);
			// Start the clock
			w.startWatch();
			// Run the test
			@SuppressWarnings("unused")
			int count = 0;
			// Use a naive method: two nested loops. This is quadratic.
			for (int i=0; i<a.length; i++) {
				for (int j=i+1; j<a.length; j++) {
					if (a[i]+a[j]==0) count++;
				}
			}
			// Stop the clock and log the elapsed time
			long time = w.elapsedTime();
			// Add the time to the time analysis bag
			ta.add(time);
		}
		// return the time analysis bag
		return ta;
	}

	/**
	 * Creates a table with computed statistics (maximum, minimum, mean, and 99% confidence interval).
	 * The different rows run the same of executions, but each has different last integer, resulting in different sums.
	 * @param numberOfExecutions - the number of executions to be run
	 * @param minValueAdded - the minimum of the last integers
	 * @param increment - the increment between the last integers
	 * @param maxValueAdded - the maximum of the last integers
	 */
	public static void printMeanExecutionTimeGrowthTable(int numberOfExecutions, int minProblemSize, int increment, int maxProblemSize) {
		// Print header information
		System.out.println("Mean execution time growth table");
		System.out.println("  - Method: Count of Pairs that Add to Zero");
		System.out.println("  - Sample size for time estimation: " + numberOfExecutions);
		// Print table header
		System.out.println("|------------|--------|------|------|--------------------|");
		System.out.println("| N (5000's) |   Mean |  Min |  Max |           CI 99.9% |");
		System.out.println("|------------|--------|------|------|--------------------|");
		// Print the result of the test for each last integer.
		for (int n=minProblemSize; n<=maxProblemSize; n+=increment) {
			// Get the name for the algorithm
			String name = "Find how many pairs add up to zero in an array of " + n + " random integers";
			// Create a time analysis bag for trial using testTwoSum(). The arguments are: name, number of trials, problem size.
			TimeAnalysis ta = testTwoSum(name, numberOfExecutions, n);
			// Print out the results of statistical analyses.
			System.out.printf("| %10d | %6.1f | %4d | %4d | (%7.1f, %7.1f) |\n", n/5000, ta.getMeanTime(),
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
		System.out.printf("%s - Task %s - by Daniel Cho\n\n", "Quadratic Growth", "2b");
		//printMeanExecutionTimeGrowthTable(41, 2500, 2500, 25000);
		printMeanExecutionTimeGrowthTable(41, 5000, 5000, 50000);
	}

}
