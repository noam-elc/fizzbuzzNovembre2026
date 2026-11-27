package ilu2;

import static org.junit.jupiter.api.Assertions.*;

import java.util.Iterator;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;


class FizzBuzzerTest {

	private FizzBuzzer fb;


	@BeforeEach
	public void setup() {
		fb = new FizzBuzzer();
	}

	@Test
	void testPremierJoueur() {
		assertEquals("1", fb.play());
	}
	
	@Test
	void testSecondJoueur() {
		fb.play();
		assertEquals("2", fb.play());
	}
	
	@Test
	void testTroisiemeJoueur() {
		preshot(2);
		assertEquals("Fizz", fb.play());
	}
	
	@Test
	void testQuatriemeJoueur() {
	preshot(3);
	assertEquals("4", fb.play());
	}
	
	@Test
	void testCinquiemeJoueur() {
		preshot(4);
		assertEquals("Buzz", fb.play());
	}

	
	@Test
	void testSixiemeJoueur() {
		preshot(5);
		assertEquals("Fizz", fb.play());
	}
	
	
	@Test
	void testDixiemeJoueur() {
		preshot(9);
		assertEquals("Buzz", fb.play());
	}
	
	@Test
	void testQuinziemeJoueur() {
		preshot(14);
		assertEquals("FizzBuzz", fb.play());
	}
	
	private void preshot(int nbTurn) {
		for (int i = 0; i < nbTurn; i++) {
			fb.play();
		}
	}
}
