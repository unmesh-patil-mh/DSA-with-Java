package largeValues;

import java.math.BigDecimal;

public class BigDecimalJava {
	public static void main(String[] args) {
		/*float and double are the floating point number so they give the small error 
		 while performing the calculations let's understand it with a example*/
		double x = 0.03;
		double y = 0.04;
		double res = y - x; // This gives error of 10^-19
		System.out.println(res);
		
		BigDecimal X = new BigDecimal("0.03");
		BigDecimal Y = new BigDecimal("0.04");
		BigDecimal RES = Y.subtract(X);
		System.out.println(RES);
		
		// Operations on BigDecimal
		BigDecimal sum = X.add(Y);
		BigDecimal sub = X.subtract(Y);
		BigDecimal div = X.divide(Y);
		
		System.out.println("Addition is: " + sum);
		System.out.println("Substracction is: " + sub);
		System.out.println("Division is: " + div);
	}
}
