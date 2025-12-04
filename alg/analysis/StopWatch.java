/**
 * Module 2: Analysis of Algorithms
 * Section A3: Analysis of Algorithms
 * Program: Stop Watch Class
 */
package alg.analysis;

/**
 * This class implements a StopWatch object that measures the time it takes for a code to execute.
 * @author Daniel Cho
 */
public class StopWatch {
	
	/**
	 * This is the system's time in milliseconds when the stop watch starts.
	 */
	private long startTime;
	
	/**
	 * This is the constructor method that creates a stop watch and starts the clock.
	 */
	public StopWatch() {
		startWatch();
	}
	
	/**
	 * Start the watch by setting the start time as the system's current time.
	 */
	public void startWatch() {
		startTime = System.currentTimeMillis();
	}
	
	/**
	 * Compute and return the time since the watch was started.
	 * @return the time in milliseconds between the watch start and the method call.
	 */
	public long elapsedTime() {
		return System.currentTimeMillis() - startTime;
	}
	
}
