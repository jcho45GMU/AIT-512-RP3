/**
 * Module 2: Analysis of Algorithms
 * Section A3: Analysis of Algorithms
 * Program: Stop Watch Test Class
 */
package alg.analysis;

/**
 * Test the StopWatch class.
 * @author Daniel Cho
 */
public class StopWatchTest {

	/**
	 * This is the main method that tests the StopWatch class with customizable scenarios.
	 * @param args - not used
	 */
	public static void main(String[] args) {
		// print signature
		System.out.printf("%s - Task %s - by Daniel Cho\n\n", "Stop Watch", "1c");
		
		/*********************************************
		 * The following test will calculate the time
		 * to add one billion integers.
		 *********************************************/
		
		// Create the stop watch and start the clock.
		StopWatch w = new StopWatch();
		// Initialize the sum.
		double sum = 0;
		// Use a single for loop to add a billion numbers.
		for (int i=1; i<=1000000000; i++) {
			sum += i;
		}
		// Stop the clock and record the elapsed time.
		long t = w.elapsedTime();
		// Print out the results.
		System.out.println("Computes the sum of the first one billion integers as a double.");
		System.out.println("Sum  (double) = " + sum);
		System.out.println("Time (mili-s) = " + t);
		
		/*********************************************
		 * The following test will calculate the time
		 * to add two billion integers.
		 *********************************************/
		
		// Start the clock.
		w.startWatch();
		// Initialize the sum.
		sum = 0;
		// Use a single for loop to add two billion numbers.
		for (int i=1; i<=2000000000; i++) {
			sum += i;
		}
		// Stop the clock and record the elapsed time.
		t = w.elapsedTime();
		// Print out the results.
		System.out.println("Computes the sum of the first two billion integers as a double.");
		System.out.println("Sum  (double) = " + sum);
		System.out.println("Time (mili-s) = " + t);
		
		/*********************************************
		 * The following test will calculate the time
		 * to add Integer.MAX_VALUE integers.
		 *********************************************/
		
		// Start the clock.
		w.startWatch();
		// Initialize the sum.
		sum = 0;
		// Use a single for loop to add Integer.MAX_VALUE numbers.
		for (int i=1; i<Integer.MAX_VALUE; i++) {
			sum += i;
		}
		sum += Integer.MAX_VALUE;
		// Stop the clock and record the elapsed time.
		t = w.elapsedTime();
		// Print out the results.
		System.out.println("Computes the sum of the first Integer.MAX_VALUE integers as a double.");
		System.out.println("Sum  (double) = " + sum);
		System.out.println("Time (mili-s) = " + t);
	}
}
