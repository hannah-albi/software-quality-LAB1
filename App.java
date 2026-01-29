package com.ontariotechu.sofe3980U;

import org.joda.time.LocalTime;
import java.util.*;

/**
 * Hello world!
 *
 */
public class App 
{
	/**
	* Main program:  The entry point of the program. The local time will be printed first,
	*      Then it will create two binary variables, add them and print the result.
	*
	* @param args: not used
	*/
    public static void main( String[] args )
    {
		System.out.println("---------------------------------");
		System.out.println("Welcome to the Binary Calculator!");
		System.out.println("---------------------------------");

		LocalTime currentTime = new LocalTime();
		System.out.println("The current local time is: " + currentTime);

		System.out.println("---------------------------------");

		Scanner scan = new Scanner(System.in);
		System.out.print("Enter the first binary value: ");
		String value1 = scan.nextLine().trim();

		System.out.print("Enter the second binary value: ");
		String value2 = scan.nextLine().trim();

		System.out.println("---------------------------------");

		Binary binary1 = new Binary(value1);
		Binary binary2 = new Binary(value2);

		scan.close();

		Binary sum= Binary.add(binary1,binary2);
		System.out.println( "Their summation is "+sum.getValue());

		System.out.println("---------------------------------");

		Binary orValue = Binary.or(binary1, binary2);
		System.out.println("The result of the bitwise OR is " + orValue.getValue());

		System.out.println("---------------------------------");

		Binary andValue = Binary.and(binary1, binary2);
		System.out.println("The result of the bitwise AND is " + andValue.getValue());

		System.out.println("---------------------------------");

		Binary multiplyValue = Binary.multiply(binary1, binary2);
		System.out.println("The result of the bitwise MULTIPLICATION is " + multiplyValue.getValue());

		System.out.println("---------------------------------");

		System.out.println("Calculator closing...\n\n");


    }
}
