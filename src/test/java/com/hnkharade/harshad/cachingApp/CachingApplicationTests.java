package com.hnkharade.harshad.cachingApp;

import jakarta.persistence.EntityManagerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest
class CachingApplicationTests {
    @Autowired
    private EntityManagerFactory entityManagerFactory;

//	@Test
//	void contextLoads() {
//	}

}
