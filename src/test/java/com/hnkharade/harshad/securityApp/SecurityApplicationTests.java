package com.hnkharade.harshad.securityApp;


import com.hnkharade.harshad.securityApp.entities.User;
import com.hnkharade.harshad.securityApp.entities.enums.Role;
import com.hnkharade.harshad.securityApp.services.JwtService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.util.Set;

@SpringBootTest
class SecurityApplicationTests {

    @Autowired
    private JwtService jwtService;

	@Test
	void testJwt() {
        User user = new User(4L, "jhon doe", Set.of(Role.ADMIN, Role.CREATOR), "johondoe@gmail.com", "133");
        String token = jwtService.generateAccessToken(user);

        System.out.println(token);

        Long id = jwtService.getUserIdFromToken(token);
        System.out.println(id);
	}
}
