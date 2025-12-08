package com.example.Practice_spring.Controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.example.Practice_spring.repository.UserRepository;

import jakarta.servlet.http.HttpSession;
import lombok.RequiredArgsConstructor;

@Controller
@RequiredArgsConstructor
public class LoginController {

	private final UserRepository userRepository;

	@GetMapping("/login")
	public String loginForm() {
		return "login";
	}

	@PostMapping("/login")
	public String login(@RequestParam String username, @RequestParam String password, HttpSession session) {
		return userRepository.findByUsername(username).filter(user -> user.getPassword().equals(password)).map(user -> {
			session.setAttribute("user", user);
			return "redirect:/mypage";
		})
				.orElse("redirect:/login?error");
	}

	@GetMapping("mypage")
	public String mypage(HttpSession session) {
		if (session.getAttribute("user") == null) {
			return "redirect:/login";
		}
		return "mypage";
	}
}
