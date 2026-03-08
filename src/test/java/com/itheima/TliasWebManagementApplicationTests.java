package com.itheima;

import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;
import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;

import java.util.Date;
import java.util.HashMap;
import java.util.Map;

@SpringBootTest
class TliasWebManagementApplicationTests {

	@Test
	void contextLoads() {
	}
	@Test
	public void genJwt(){
		Map<String, Object> claims = new HashMap<>();
		claims.put("id", 10);
		claims.put("username", "itheima");

		String jwt = Jwts.builder().signWith(SignatureAlgorithm.HS256, "aXRjYXN0")
				.addClaims(claims)
				.setExpiration(new Date(System.currentTimeMillis() + 60 * 1000)) //有效期60s
				.compact();
		System.out.println(jwt);
	}
}
