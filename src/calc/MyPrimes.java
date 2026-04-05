package calc;
import java.util.ArrayList;
import java.util.List;
public class MyPrimes {
	
	private List<Long> primes = new ArrayList<Long>();

	public static void main(String[] args) {
		Long limit = Long.parseLong(args[0]);
	    new MyPrimes(limit);
	}

	public MyPrimes(long limit) {
		addPrime(2);
		addPrime(3);
		addPrime(5);
	    go(limit);
	    System.out.println("Number of primes: " + primes.size());
	}

	private void go(long limit) {
	  	int start_num = 6;
	  	// use "6k +- 1" logic to selectively test candidates
	    for (int i=start_num; i<=limit; i=i+6 ) {
	    	if (i+1 > limit) return;
	    	testCandidate(i+1);
	    	if (i+5 > limit) return;
	    	testCandidate(i+5);    	
	    }
	}

	private void testCandidate(long candidate) {
		// skip divide by 2 or 3, we know from the 6k +- 1 logic that it isn't divisible
		// i.e. primes[2] == 5
		double sqrt = Math.sqrt(candidate);
	    for (int i=2; i<primes.size(); i++) { 
	      long test = primes.get(i);
	      if (((double)test) > sqrt) {
	    	addPrime(candidate);
	        return;
	      } else if ((candidate % test) == 0) {
			return;
	      }
	    }
	    // can we exhaust known primes before we reach the sqrt(candidate)
	    addPrime(candidate);
	}
	
	private void addPrime(long candidate) {
		System.out.println("Prime: " + candidate);
		primes.add(candidate);
	}
}
