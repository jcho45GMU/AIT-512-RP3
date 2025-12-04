/**
 * Module 2: Analysis of Algorithms
 * Section A3: Analysis of Algorithms
 * Program: Time Analysis Class
 */
package alg.analysis;

import ds.bag.FixedCapacityBag;
import java.util.Iterator;

/**
 * This class implements the time analysis. <br>
 * A time analysis class is a subclass of fixed capacity bag and inherits its data structure.
 * This class extends the functionality of fixed capacity bag by enabling statistical analysis on the items contained in it. <br>
 * The main intended function of this class is run an algorithm multiple times, add all the running times for all trials to the bag,
 * and perform statistical analysis on the running times for the algorithm. 
 * @author Daniel Cho
 */
public class TimeAnalysis extends FixedCapacityBag<Long> {
	
	/**
	 * The name of the method/algorithms tested.
	 */
	private String name;
	
	/**
	 * True if the statistics are already performed.
	 */
	private boolean statComputed = false;
	
	/**
	 * The minimum time taken to execute.
	 */
	private long min;
	
	
	/**
	 * The maximum time taken to execute.
	 */
	private long max;
	
	/**
	 * The sum of execution times as a double.
	 */
	private double sum;
	
	/**
	 * The average of executions times as a double.
	 */
	private double mean;
	
	/**
	 * The variance of execution times as a double.
	 */
	private double variance;
	
	/**
	 * The standard deviation of execution times as a double.
	 */
	private double standardDeviation;
	
	/**
	 * The minimum mean execution time with 99.9% confidence.
	 */
	private double minMean999Confidence;
	
	/**
	 * The maximum mean execution time with 99.9% confidence.
	 */
	private double maxMean999Confidence;
	
	/**
	 * This is a constructor method that creates a blank time analysis bag with a specified maximum capacity.
	 * A name must be given to the method or algorithm being tested.
	 * @param name - the name of the algorithm being tested, as a String
	 * @param numberOfExecutions - the number of times the algorithm will be executed (number of trials), as an int
	 * @throws RuntimeException If the number of executions is less than 1
	 */
	public TimeAnalysis(String name, int numberOfExecutions) {
		// Invoke the constructor of the superclass with the number of trials as the maximum capacity of the bag.
		super(numberOfExecutions);
		
		if (numberOfExecutions < 1)
			throw new RuntimeException("At least one execution expected.");
		this.name = name;
	}
	
	/**
	 * This is a constructor method that creates a bag filled with the provided running times for an algorithm. <br>
	 * The running times must be provided as an array. The times must be long data type. <br>
	 * This constructor also performs the statistical analysis upon creation.
	 * @param name - the name of the algorithm being tested, as a String
	 * @param executionTimes - the array of longs that contain the execution times for an algorithm
	 */
	public TimeAnalysis(String name, long[] executionTimes) {
		// Invoke the constructor of the superclass with the number of trials as the maximum capacity of the bag.
		this(name, executionTimes.length);
		// Add each running time in the array to the bag.
		for (long v: executionTimes)
			add(v);
		// Automatically compute the statistics.
		computeStatistics();
	}
	
	/**
	 * Check if the execution has ended. Prevent premature calculation of statistics.
	 * If all the executions are performed according to the specified number of executions, 
	 * the bag must be full.
	 * @throws RuntimeException If the bag has not reached its maximum capacity.
	 */
	private void checkExecutionEnded() {
		// If the bag is not full (meaning that not all the executions are completed)
		if (size() < getCapacity())
			// Throw an error.
			throw new RuntimeException(
					"Not all experiments performed (only " + size() + " out of " + getCapacity() + ").");
		// Otherwise, do nothing. Good to compute statistics.
	}
	
	/**
	 * Compute the statistics of the items in this Time Analysis bag (Most likely the running times for an algorithm).
	 * If the statistics are already calculated, use the values obtained from the previous test instead. <br>
	 * <br>
	 * Obtains: <ul>
	 * <li>Minimum execution time</li>
	 * <li>Maximum execution time</li>
	 * <li>Mean execution time</li>
	 * <li>Standard deviation of execution times</li>
	 * <li>99.9% confidence interval</li>
	 */
	private void computeStatistics() {
		// Check if all the executions are complete. If not, throw an error.
		checkExecutionEnded();
		// If the statistics are already computed once, no need to do it again.
		if (statComputed)
			return;
		// Create an iterator for this time analysis bag to iterator over each item (each running time).
		Iterator<Long> iterator = iterator();
		// Obtain the first value, so that the min, max, and sum can be initialized to it.
		long firstValue = iterator.next();
		// Initialize min, max, and sum.
		min = firstValue;
		max = firstValue;
		sum = firstValue;
		// Manually iterate through the items (running times), and update the values as necessary. 
		while (iterator.hasNext()) {
			long value = iterator.next();
			if (min > value)
				min = value;
			if (max < value)
				max = value;
			sum += value;
		}
		// Calculate the mean using the sum.
		mean = sum / getCapacity();
		
		// Calculate the variance.
		variance = 0;
		for (long value: this) {
			variance += (value - mean) * (value - mean);
		}
		variance = variance / (getCapacity()-1);
		// Calculate the standard deviation.
		standardDeviation = Math.sqrt(variance);
		
		// Calculate the minimum and maximum means with 99.9% CI.
		double e = tValue999(getCapacity() -1) * standardDeviation / Math.sqrt(getCapacity());
		minMean999Confidence = mean - e;
		maxMean999Confidence = mean + e;
		
		// If the statistics were calculated, flag it as done so that it does not need to be repeated.
		statComputed = true;
	}
	
	/**
	 * Obtain the minimum value in the bag (the minimum time, if used as intended)
	 * @return the minimum time in milliseconds, as a long
	 */
	public long getMinTime() {
		computeStatistics();
		return min;
	}
	
	/**
	 * Obtain the maximum value in the bag (the maximum time, if used as intended)
	 * @return the maximum time in milliseconds, as a long
	 */
	public long getMaxTime() {
		computeStatistics();
		return max;
	}
	
	/**
	 * Obtain the mean value in the bag (the mean time, if used as intended)
	 * @return the mean time in milliseconds, as a double
	 */
	public double getMeanTime() {
		computeStatistics();
		return mean;
	}
	
	/**
	 * Obtain the standard deviation of the values in the bag (the standard deviation of times, if used as intended)
	 * @return the standard deviation of times in milliseconds, as a double
	 */
	public double getTimeStandardDeviation() {
		computeStatistics();
		return standardDeviation;
	}
	
	/**
	 * Obtain the minimum mean value with 99.9% confidence in the bag (value is for the running time, if used as intended)
	 * @return the minimum mean value with 99.9% confidence time in milliseconds, as a double
	 */
	public double getMinMean999Confidence() {
		computeStatistics();
		return minMean999Confidence;
	}
	
	/**
	 * Obtain the maximum mean value with 99.9% confidence in the bag (value is for the running time, if used as intended)
	 * @return the maximum mean value with 99.9% confidence time in milliseconds, as a double
	 */
	public double getMaxMean999Confidence() {
		computeStatistics();
		return maxMean999Confidence;
	}
	
	/**
	 * Print the results of the statistical test to the standard console.
	 */
	public void printStatistics() {
		computeStatistics();
		System.out.println("Execution Time Analysis for: " + name);
		System.out.println("  - Sample number of values       = " + size());
		System.out.println("  - Sample minimum execution time = " + min);
		System.out.println("  - Sample maximum execution time = " + max);
		System.out.println("  - Sample mean value             = " + mean);
		System.out.println("  - Sample standard deviation     = " + standardDeviation);
		System.out.println(
				"  - Mean 99.9% confidence interval: (" + minMean999Confidence + ", " + maxMean999Confidence + ")");
	}
	
	/**
	 * The array of t-values for two-tailed test for the first thirty degrees of freedom for 99.9% confidence interval.
	 */
	public static final double t999[] = {636.6, 31.60, 12.92, 8.610, 6.869, 5.959, 5.408, 5.041, 4.781, 4.587, 4.437, 4.318, 4.221, 4.140, 4.073, 4.015, 3.965, 3.922, 3.883, 3.850, 3.819, 3.792, 3.768, 3.745, 3.725, 3.707, 3.690, 3.674, 3.659, 3.646};

	/**
	 * Calculates the t-value for two-tailed test for 99.9% confidence interval given a degree of freedom.
	 * If the degree of freedoms is large (greater than or equal to 30), return a conservative estimate.
	 * If less than 30, get the exact t-value by accessing the array of t-values for df's less than 30.
	 * @param df - the degree of freedom, as an int
	 * @return the t-value for a two-tailed test with 99.9% confidence interval, as a double
	 * @throws RuntimeException If the degree of freedom is less than 1.
	 */
	private static double tValue999(int df) {
		// Throw an error if degree of freedom is less than 1.
		if (df < 1)
			throw new RuntimeException("Invalid degree of freedoms.");
		// If the degree of freedom is 1000 or greater, return the very conservative t-value (one for df 1000).
		if (df >= 1000)
			return 3.3;
		// If df is 100 or more, return conservative t-value (one for df 100).
		if (df >= 100)
			return 3.39;
		// If df is 80 or more, return conservative t-value (one for df 80).
		if (df >= 80)
			return 3.416;
		// If df is 60 or more, return conservative t-value (one for df 60).
		if (df >= 60)
			return 3.460;
		// If df is 50 or more, return conservative t-value (one for df 50).
		if (df >= 50)
			return 3.496;
		// If df is 40 or more, return conservative t-value (one for df 40).
		if (df >= 40)
			return 3.551;
		// If df is 30 or more, return conservative t-value (one for df 30).
		if (df >= 30)
			return 3.646;
		// If df is small (less than 30), return the exact t-value.
		return t999[df - 1];
	}
	
	/**
	 * Test with a list of execution times.
	 * @param args - not used
	 */
	public static void main(String[] args) {
		// Print signature
		
		// Perform tests
		long[] a = {1025, 1017, 1031, 1009, 1005, 1022};
		TimeAnalysis ta = new TimeAnalysis("test", a);
		ta.printStatistics();
	}

}
