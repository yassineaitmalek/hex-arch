package com.yatmk.test.ports;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;
import org.springframework.boot.SpringBootConfiguration;
import org.springframework.boot.autoconfigure.EnableAutoConfiguration;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest
@SpringBootConfiguration
@EnableAutoConfiguration
public class PortsApplicationTests {

	@Test
	void contextLoads() {
		// This is an empty test that only verifies if the Spring application context
		// loads successfully.
		assertTrue(true);
	}

}
