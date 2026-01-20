package com.example.app;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.web.client.TestRestTemplate;

import static org.junit.jupiter.api.Assertions.assertEquals;

@SpringBootTest(webEnvironment=SpringBootTest.WebEnvironment.RANDOM_PORT)
class AdvanceTaxCalculatorControllerTests {

	@Autowired
	private TestRestTemplate restTemplate;

	@Test
	public void testGetNetSalary() {
		double response = restTemplate.getForObject("/forskudd/nettoloenn?bruttoloenn=500000", Double.class);
		assertEquals(340_000, response, 0.00001);
	}

}


