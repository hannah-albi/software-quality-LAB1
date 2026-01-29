package com.ontariotechu.sofe3980U;

import static org.junit.Assert.assertTrue;

import org.junit.Test;

/**
 * Unit test for Binary class.
 */
public class BinaryTest 
{
    /**
     * Test The constructor with a valid binary vallue
     */
    @Test
    public void normalConstructor()
    {
		Binary binary=new Binary("1001001");
        assertTrue( binary.getValue().equals("1001001"));
    }
    /**
     * Test The constructor with an invalid binary value of out-of-range digits
     */
    @Test
    public void constructorWithInvalidDigits()
    {
		Binary binary=new Binary("1001001211");
        assertTrue( binary.getValue().equals("0"));
    }
    /**
     * Test The constructor with an invalid binary value of alphabetic characters
     */
    @Test
    public void constructorWithInvalidChars()
    {
		Binary binary=new Binary("1001001A");
        assertTrue( binary.getValue().equals("0"));
    }
    /**
     * Test The constructor with an invalid binary value that has a sign
     */
    @Test
    public void constructorWithNegativeSign()
    {
		Binary binary=new Binary("-1001001");
        assertTrue( binary.getValue().equals("0"));
    }
    /**
     * T	est The constructor with a zero tailing valid binary value
     */
    @Test
    public void constructorWithZeroTailing()
    {
		Binary binary=new Binary("00001001");
        assertTrue( binary.getValue().equals("1001"));
    }
    /**
     * Test The constructor with an empty string
     */
    @Test
    public void constructorEmptyString()
    {
		Binary binary=new Binary("");
        assertTrue( binary.getValue().equals("0"));
    }
	/**
     * Test The add functions with two binary numbers of the same length
     */
    @Test
    public void add()
    {
		Binary binary1=new Binary("1000");
		Binary binary2=new Binary("1111");
		Binary binary3=Binary.add(binary1,binary2);
        assertTrue( binary3.getValue().equals("10111"));
    }
	/**
     * Test The add functions with two binary numbers, the length of the first argument is less than the second
     */
    @Test
    public void add2()
    {
		Binary binary1=new Binary("1010");
		Binary binary2=new Binary("11");
		Binary binary3=Binary.add(binary1,binary2);
        assertTrue( binary3.getValue().equals("1101"));
    }
	/**
     * Test The add functions with two binary numbers, the length of the first argument is greater than the second
     */
    @Test
    public void add3()
    {
		Binary binary1=new Binary("11");
		Binary binary2=new Binary("1010");
		Binary binary3=Binary.add(binary1,binary2);
        assertTrue( binary3.getValue().equals("1101"));
    }
	/**
     * Test The add functions with a binary numbers with zero
     */
    @Test
    public void add4()
    {
		Binary binary1=new Binary("0");
		Binary binary2=new Binary("1010");
		Binary binary3=Binary.add(binary1,binary2);
        assertTrue( binary3.getValue().equals("1010"));
    }
	/**
     * Test The add functions with two zeros
     */
    @Test
    public void add5()
    {
		Binary binary1=new Binary("0");
		Binary binary2=new Binary("0");
		Binary binary3=Binary.add(binary1,binary2);
        assertTrue( binary3.getValue().equals("0"));
    }

    //ADDING TESTS FOR THREE NEW METHODS (OR, AND, MULTIPLY)

    //Tests for the bitwise OR method
    //Test the or method with 'opposite' binary values
    @Test
    public void or1(){
        Binary binary1 = new Binary("1000");
        Binary binary2 = new Binary("0111");
        Binary binary3 = Binary.or(binary1, binary2);
        System.out.println("or1 result = " + binary3.getValue());
        assertTrue(binary3.getValue().equals("1111"));
    }

    //Testing the or method with binary values of different lengths 
    @Test
    public void or2(){
        Binary binary1 = new Binary("1");
        Binary binary2 = new Binary("1010");
        Binary binary3 = Binary.or(binary1, binary2);
        assertTrue(binary3.getValue().equals("1011"));
    }

    //Testing the method with both binary values set to zero (0)
    @Test
    public void or3(){
        Binary binary1 = new Binary("0000");
        Binary binary2 = new Binary("0000");
        Binary binary3 = Binary.or(binary1, binary2);
        assertTrue(binary3.getValue().equals("0"));
    }

    //Tests for the bitwise AND method
    //Test the or method with 'opposite' binary values -- resulting in zero
    @Test
    public void and1(){
        Binary binary1 = new Binary("1010");
        Binary binary2 = new Binary("0101");
        Binary binary3 = Binary.and(binary1, binary2);
        assertTrue(binary3.getValue().equals("0"));
    }

    //Testing the method with a value that will trim the leading zero
    @Test
    public void and2(){
        Binary binary1 = new Binary("0111");
        Binary binary2 = new Binary("1111");
        Binary binary3 = Binary.and(binary1, binary2);
        assertTrue(binary3.getValue().equals("111"));
    }

    //Testing the method with binary values of different lengths
    @Test
    public void and3(){
        Binary binary1 = new Binary("10");
        Binary binary2 = new Binary("0111");
        Binary binary3 = Binary.and(binary1, binary2);
        assertTrue(binary3.getValue().equals("10"));
    }

    //Tests for the bitwise multiplication method
    //Test the method with a multiple equal to zero
    @Test
    public void multiply1(){
        Binary binary1 = new Binary("0");
        Binary binary2 = new Binary("11");
        Binary binary3 = Binary.multiply(binary1, binary2);
        assertTrue(binary3.getValue().equals("0"));
    }
    
    //Tests the method with binary values of different lengths
    @Test
    public void multiply2(){
        Binary binary1 = new Binary("11");
        Binary binary2 = new Binary("0110");
        Binary binary3 = Binary.multiply(binary1, binary2);
        assertTrue(binary3.getValue().equals("10010"));
    }

    //Tests the method with a multiple equal to 1
    @Test
    public void multiply3(){
        Binary binary1 = new Binary("1");
        Binary binary2 = new Binary("101");
        Binary binary3 = Binary.multiply(binary1, binary2);
        assertTrue(binary3.getValue().equals("101"));
    }


}
