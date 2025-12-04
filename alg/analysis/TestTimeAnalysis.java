/**
 * Module 2: Analysis of Algorithms
 * Section A3: Analysis of Algorithms
 * Program: Test Time Analysis Class
 */
package alg.analysis;

/**
 * This class tests the Time Analysis Class.
 * @author Daniel Cho
 */
public class TestTimeAnalysis {
	
	/**
	 * This method creates a time analysis bag that stores running times for the algorithm that sums the first specified number of integers.
	 * This method then performs the algorithm according to the number of executions and stores all the running times.
	 * The number of trials (which would determine the number of running times in the bag) is specified.
	 * The number of integers to sum is also specified.
	 * @param name - the name of the algorithm, as a String
	 * @param numberOfExecutions - the number of trials.
	 * @param maxValueAdded - the maximum integer that the algorithm will add to the sum.
	 * @return the time analysis bag with all the running times, as an instance of TimeAnalysis class.
	 */
	public static TimeAnalysis testAddition(String name, int numberOfExecutions, int maxValueAdded) {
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
			for (int i=1; i<=maxValueAdded; i++) {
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
	 * Prints a table with all the results of the statistical calculations.
	 * @param executions - the array of ints containing the number of executions for each row of the table
	 * @param maxValueAdded - the problem size of the algorithm, the number of positive values to add up
	 */
	public static void printMeanExecutionTimeTable(int[] executions, int maxValueAdded) {
		String name = "Add the first " + maxValueAdded + " integers";
		System.out.println("|------|------|------|--------|------------------|");
		System.out.println("| Exec |  Min |  Max |  Mean  |        CI        |");
		System.out.println("|------|------|------|--------|------------------|");
		for (int i=0; i<executions.length; i++) {
			TimeAnalysis ta = testAddition(name, executions[i], maxValueAdded);
			System.out.printf("| %4d | %4d | %4d | %4.1f | (%4.1f, %4.1f) |\n", 
					(long)ta.size(), ta.getMinTime(), ta.getMaxTime(), ta.getMeanTime(),
					ta.getMinMean999Confidence(), ta.getMaxMean999Confidence());
		}
		System.out.println("|------|------|------|--------|------------------|");
	}

	/**
	 * This is the main method that tests the time analysis.
	 * @param args - not used
	 */
	public static void main(String[] args) {
		// Print signature
		System.out.printf("%s - Task %s - by Daniel Cho\n\n", "Mean Execution Time Table", "3c");

		// Perform test
		printMeanExecutionTimeTable(new int[] {11, 21, 31, 41, 51, 61, 71, 81, 91, 101}, 1000000000);
	}

}
