package hn.practice.study.controllers;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class PublicController {

	@GetMapping("/version")
	public String version() {
		return "{ version: 0.1.0 }";
	}
}
