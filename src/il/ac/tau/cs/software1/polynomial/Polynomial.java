package il.ac.tau.cs.software1.polynomial;

/*
 * A polynomial with real coefficients: p(x) = a0 + a1*x + a2*x^2 + ... + an*x^n
 */
public class Polynomial {

	private double[] coefficients;

	/*
	 * Creates the zero polynomial: p(x) = 0 for every x.
	 */
	public Polynomial() {
		this.coefficients = new double[1];
	}

	/*
	 * Creates a new polynomial with the given coefficients:
	 * coefficients[i] is the coefficient of x^i.
	 *
	 * @pre: coefficients != null && coefficients.length >= 1
	 * @post: later changes to the given array do not change this polynomial
	 */
	public Polynomial(double[] coefficients) {
		this.coefficients = cutCoefficients(coefficients);
	}
	
	/*
	 * Returns the degree of this polynomial: the largest exponent whose coefficient is not 0.
	 * The degree of the zero polynomial is 0.
	 */
	public int getDegree() {
		return this.coefficients.length - 1;
	}

	/*
	 * Returns the coefficient of x^n in this polynomial
	 * (which is 0 if n is larger than the degree).
	 *
	 * @pre: n >= 0
	 */
	public double getCoefficient(int n) {
		if (n > this.getDegree()) {
			return 0.0;
		}
		return this.coefficients[n];
	}

	/*
	 * Sets the coefficient of x^n in this polynomial to c.
	 * n may be larger than the degree: until now that coefficient was 0, and now it is c.
	 *
	 * @pre: n >= 0
	 */
	public void setCoefficient(int n, double c) {
		if (n >= this.coefficients.length) {
			
			if (c != 0.0) {
				double[] newCoefficients = new double[n + 1];
				for (int j = 0; j < this.coefficients.length; j++) {
					newCoefficients[j] = this.coefficients[j];
				}
				newCoefficients[n] = c;
				this.coefficients = newCoefficients;
			}
			
		} else {
			
			this.coefficients[n] = c;
			if (this.coefficients[this.coefficients.length - 1] == 0.0) {
				this.coefficients = cutCoefficients(this.coefficients);
			}
		}
	}

	/*
	 * Adds the given polynomial to this polynomial, and returns the sum as a new polynomial.
	 *
	 * @post: this polynomial and the given polynomial are not changed
	 */
	public Polynomial adds(Polynomial polynomial) {
		int length = Math.max(this.coefficients.length, polynomial.coefficients.length);
		double[] newCoefficients = new double[length];
		for (int i = 0; i < length; i++) {
			newCoefficients[i] = this.getCoefficient(i) + polynomial.getCoefficient(i);
		}
		return new Polynomial(newCoefficients);
	}

	/*
	 * Multiplies this polynomial by the number a, and returns the result as a new polynomial.
	 *
	 * @post: this polynomial is not changed
	 */
	public Polynomial multiply(double a) {
		double[] newCoefficients = new double[this.coefficients.length];
		for (int i = 0; i < newCoefficients.length; i++) {
			newCoefficients[i] = a * this.coefficients[i];
		}
		return new Polynomial(newCoefficients);
	}

	/*
	 * Returns the value of this polynomial for the given x.
	 */
	public double computePolynomial(double x) {
		double currXPower = 1.0;
		double res = 0.0;
		for (int i = 0; i < this.coefficients.length; i++) {
			res += (this.coefficients[i] * currXPower);
			currXPower *= x;
		}
		return res;
	}

	/*
	 * Returns the first derivative of this polynomial, as a new polynomial.
	 * The first derivative of a0 + a1*x + a2*x^2 + ... + an*x^n
	 * is a1 + 2*a2*x + ... + n*an*x^(n-1).
	 *
	 * @post: this polynomial is not changed
	 */
	public Polynomial getFirstDerivation() {
		if (this.coefficients.length == 1){
			return new Polynomial();
		}
		double[] derivationCoefficients = new double[this.coefficients.length - 1];
		for (int i = 1; i < this.coefficients.length; i++) {
			derivationCoefficients[i-1] = i * this.coefficients[i];
		}
		return new Polynomial(derivationCoefficients);
	}

	/*
	 * Returns true if and only if x is an extremum point (a local minimum or a local maximum)
	 * of this polynomial, according to this test: the value of the first derivative at x
	 * is 0, and the value of the second derivative at x is not 0.
	 */
	public boolean isExtrema(double x) {
		Polynomial firstDerivation = this.getFirstDerivation();
		Polynomial secondDerivation = firstDerivation.getFirstDerivation();
		return (firstDerivation.computePolynomial(x) == 0.0 &&
				secondDerivation.computePolynomial(x) != 0.0);
	}

	private static double[] cutCoefficients(double[] coefficients){
		int i = coefficients.length - 1;
		while (i > 0 && coefficients[i] == 0.0) {
			i -= 1;
		}
		double[] result = new double[i+1];
		for (int j = 0; j < result.length; j++) {
			result[j] = coefficients[j];
		}
		return result;

	}


}

