package il.ac.tau.cs.software1.polynomial;

/*
 * A polynomial with real coefficients: p(x) = a0 + a1*x + a2*x^2 + ... + an*x^n
 */
public class Polynomial {

	// TODO (Question 1): add the field(s) that represent the polynomial. Use arrays only.

	/*
	 * Creates the zero polynomial: p(x) = 0 for every x.
	 */
	private int deg ;
	private double[] co_arr ;

	public Polynomial() {
		deg = 0 ;
		co_arr = new double[]{0.0} ;
	}

	/*
	 * Creates a new polynomial with the given coefficients:
	 * coefficients[i] is the coefficient of x^i.
	 *
	 * @pre: coefficients != null && coefficients.length >= 1
	 * @post: later changes to the given array do not change this polynomial
	 */
	public Polynomial(double[] coefficients) {
		deg = coefficients.length - 1 ;

		while (deg > 0 && coefficients[deg] == 0.0) {
			deg -= 1 ;
		}

		co_arr = new double[deg + 1] ;

		for (int j = 0 ; j <= deg ; j++) {co_arr[j] = coefficients[j] ;}
	}

	/*
	 * Returns the degree of this polynomial: the largest exponent whose coefficient is not 0.
	 * The degree of the zero polynomial is 0.
	 */
	public int getDegree() {
		return deg ;
	}

	/*
	 * Returns the coefficient of x^n in this polynomial
	 * (which is 0 if n is larger than the degree).
	 *
	 * @pre: n >= 0
	 */
	public double getCoefficient(int n) {
		if (n > deg) {return 0.0 ;} 
		return co_arr[n] ;
	}

	/*
	 * Sets the coefficient of x^n in this polynomial to c.
	 * n may be larger than the degree: until now that coefficient was 0, and now it is c.
	 *
	 * @pre: n >= 0
	 */
	public void setCoefficient(int n, double c) {
		if (n > deg) {
			if (c == 0.0) {return ;}

			int oldDeg = deg ;
			deg = n ;

			double[] co_arr_2 = new double[n + 1] ;

			for (int j = 0 ; j <= oldDeg ; j++) {
				co_arr_2[j] = co_arr[j] ;
			}

			co_arr_2[n] = c ;
			co_arr = co_arr_2 ;
		} else {
			co_arr[n] = c ;

			deg = co_arr.length - 1 ;

			while (deg > 0 && co_arr[deg] == 0.0) {
				deg -= 1 ;
			}
		}
	}

	/*
	 * Adds the given polynomial to this polynomial, and returns the sum as a new polynomial.
	 *
	 * @post: this polynomial and the given polynomial are not changed
	 */
	public Polynomial adds(Polynomial polynomial) {
		int deg1 = deg ;
		int deg2 = polynomial.deg ;
		int max = Integer.max(deg1, deg2) ;
		
		double[] co_arr2 = new double[max + 1] ;

		for (int i = 0 ; i <= max ; i++) {
			if (i <= deg1) {
				co_arr2[i] += co_arr[i] ;
			}
			if (i <= deg2) {
				co_arr2[i] += polynomial.co_arr[i] ;
			}
		}

		return new Polynomial(co_arr2) ;
	}

	/*
	 * Multiplies this polynomial by the number a, and returns the result as a new polynomial.
	 *
	 * @post: this polynomial is not changed
	 */
	public Polynomial multiply(double a) {
		double[] co_arr2 = new double[deg + 1] ;

		for (int i = 0 ; i <= deg ; i++) {
			co_arr2[i] = co_arr[i] * a ;
		}

		return new Polynomial(co_arr2) ;
	}

	/*
	 * Returns the value of this polynomial for the given x.
	 */
	public double computePolynomial(double x) {
		double sum = 0 ;

		for (int i = 0 ; i <= deg ; i++) {
			sum += Math.pow(x, i) * co_arr[i] ;
		}

		return sum ;
	}

	/*
	 * Returns the first derivative of this polynomial, as a new polynomial.
	 * The first derivative of a0 + a1*x + a2*x^2 + ... + an*x^n
	 * is a1 + 2*a2*x + ... + n*an*x^(n-1).
	 *
	 * @post: this polynomial is not changed
	 */
	public Polynomial getFirstDerivation() {
		double[] co_arr2 = new double[deg] ;

		if (deg == 0) {return new Polynomial() ;}

		for (int i = 1 ; i <= deg ; i++) {
			co_arr2[i-1] = i * (co_arr[i]) ;
		}

		return new Polynomial(co_arr2) ;
	}

	/*
	 * Returns true if and only if x is an extremum point (a local minimum or a local maximum)
	 * of this polynomial, according to this test: the value of the first derivative at x
	 * is 0, and the value of the second derivative at x is not 0.
	 */
	public boolean isExtrema(double x) {
		Polynomial first_dev = getFirstDerivation() ;

		return first_dev.computePolynomial(x) == 0 && first_dev.getFirstDerivation().computePolynomial(x) != 0 ;
	}
}
