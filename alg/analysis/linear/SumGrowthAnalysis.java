/**
 * Module 2: Analysis of Algorithms
 * Section A3: Analysis of Algorithms
 * Program: Sum Growth Analysis Class
 */
package alg.analysis.linear;

import alg.analysis.StopWatch;
import alg.analysis.TimeAnalysis;

/**
 * This class analyzes the time it takes to obtain the sum of integers under the premise that: <br>
 * <ul>
 * <li>The number of executions is the same</li>
 * <li>The last integer to be added is different for each test</li>
 * </ul>
 * This class therefore serves to analyze the effect of increasing the problem size on the running time. <br>
 * @author Daniel Cho
 */
public class SumGrowthAnalysis {

	/**
	 * This method creates a time analysis bag that stores running times for the algorithm that sums the first specified number of integers.
	 * This method then performs the algorithm according to the number of executions and stores all the running times.
	 * The number of trials (which would determine the number of running times in the bag) is specified.
	 * The number of integers to sum is also specified.
	 * @param name - the name of the algorithm to be tested, as a String
	 * @param numberOfExecutions - the number of executions that will be performed
	 * @param lastValueAdded - the last integer that will be added to the sum
	 * @return the time analysis bag as an instance TimeAnalysis class
	 */
	public static TimeAnalysis testAddition(String name, int numberOfExecutions, int lastValueAdded) {
		// Create the stop watch.
		StopWatch watch = new StopWatch();
		// Create an empty time analysis bag with the specified name of the algorithm and the number of executions.
		TimeAnalysis ta = new TimeAnalysis(name, numberOfExecutions);
		// Run the trials according to the number of executions specified
		for (int trial=0; trial<numberOfExecutions; trial++) {
			// Start the clock.
			watch.startWatch();
			@SuppressWarnings("unused")
			
			// Add up all the numbers
			double sum = 0;
			for (int i=1; i<=lastValueAdded; i++) {
				sum += i;
			}
			
			// Stop the clock
			long time = watch.elapsedTime();
			// Add the elapsed time to the bag
			ta.add(time);
		}
		// Return the time analysis bag with all the running times.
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
	public static void printMeanExecutionTimeGrowthTable(int numberOfExecutions, int minValueAdded, int increment, int maxValueAdded) {
		// Print header information
		System.out.println("Mean execution time growth table");
		System.out.println("  - Method: Sum of first N integers");
		System.out.println("  - Sample size for time estimation: " + numberOfExecutions);
		// Print table header
		System.out.println("|------------|--------|------|------|--------------------|");
		System.out.println("|          N |   Mean |  Min |  Max |           CI 99.9% |");
		System.out.println("|------------|--------|------|------|--------------------|");
		// Print the result of the test for each last integer.
		for (int n=minValueAdded; n<=maxValueAdded; n+=increment) {
			String name = "Add the first " + n + " integers";
			TimeAnalysis ta = testAddition(name, numberOfExecutions, n);
			System.out.printf("| %10d | %6.1f | %4d | %4d | (%7.1f, %7.1f) |\n", n, ta.getMeanTime(),
					ta.getMinTime(), ta.getMaxTime(), ta.getMinMean999Confidence(), ta.getMaxMean999Confidence());
		}
		System.out.println("|------------|--------|------|------|--------------------|");
	}
	
	/**
	 * The main method for performing time growth analysis.
	 * @param args - not used
	 */
	public static void main(String[] args) {
		// Print signature
		System.out.printf("%s - Task %s - by Daniel Cho\n\n", "Linear Growth", "1c");
		// Perform test
		printMeanExecutionTimeGrowthTable(41, 10000000, 10000000, 100000000);
	}
	
}
