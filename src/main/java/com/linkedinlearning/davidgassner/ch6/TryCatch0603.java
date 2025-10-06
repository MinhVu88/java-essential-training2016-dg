// handle exceptions with try-catch block
package main.java.com.linkedinlearning.davidgassner.ch6;

public class TryCatch0603 {
	public static void main(String[] args) {
		String welcome = "Welcome!";
		
		try {
			char[] chars = welcome.toCharArray();
			System.out.println("\nthe last character in the chars array: " + chars[chars.length]);
		} catch(ArrayIndexOutOfBoundsException e) {
			e.printStackTrace();
		}
	}
}
