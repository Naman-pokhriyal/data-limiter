package com.example.rate_limiter;

import java.util.HashMap;

import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.oauth2.core.user.OAuth2User;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class MockController {
	@GetMapping("/api/mock")
	public HashMap<String, Object> getMockData(@AuthenticationPrincipal OAuth2User principal){
		HashMap<String, Object> res = new HashMap<>();
		res.put("username", principal.getAttribute("preferred_username"));
		res.put("message", "This is the protected route");
		System.out.println("LOG: "+principal.getAttributes());
		return res;
	}
}
