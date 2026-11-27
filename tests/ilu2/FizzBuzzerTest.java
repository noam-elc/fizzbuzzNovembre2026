package ilu2;

import static org.junit.jupiter.api.Assertions.*;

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

}
