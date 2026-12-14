package junitdemo;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

// Tests for factorial(n), valid inputs are 0 to 12
// anything below 0 or above 12 should throw an IllegalArgumentException
public class FactorialTest {

	// -10 is way below the range so it should throw
	@Test
	public void testFactorialNeg10() {
		try {
			Factorial.factorial(-10);
			fail();
		} catch (Exception e) {
			if (e instanceof IllegalArgumentException) {
				assertTrue(true);
			} else {
				fail();
			}
		}
	}

	// -1 is right under the lower boundary so it should throw
	@Test
	public void testFactorialNeg1() {
		try {
			Factorial.factorial(-1);
			fail();
		} catch (Exception e) {
			if (e instanceof IllegalArgumentException) {
				assertTrue(true);
			} else {
				fail();
			}
		}
	}

	// lower boundary
	@Test
	public void testFactorial0() {
		assertEquals(1, Factorial.factorial(0));
	}

	// right above the lower boundary
	@Test
	public void testFactorial1() {
		assertEquals(1, Factorial.factorial(1));
	}

	// normal case in the middle
	@Test
	public void testFactorial7() {
		assertEquals(5040, Factorial.factorial(7));
	}

	// right under the upper boundary
	@Test
	public void testFactorial11() {
		assertEquals(39916800, Factorial.factorial(11));
	}

	// upper boundary
	@Test
	public void testFactorial12() {
		assertEquals(479001600, Factorial.factorial(12));
	}

	// 13 is right over the upper boundary so it should throw
	@Test
	public void testFactorial13() {
		try {
			Factorial.factorial(13);
			fail();
		} catch (Exception e) {
			if (e instanceof IllegalArgumentException) {
				assertTrue(true);
			} else {
				fail();
			}
		}
	}

	// 58 is way above the range so it should throw
	@Test
	public void testFactorial58() {
		try {
			Factorial.factorial(58);
			fail();
		} catch (Exception e) {
			if (e instanceof IllegalArgumentException) {
				assertTrue(true);
			} else {
				fail();
			}
		}
	}
}

