package com.klef;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class ClientController {
		@GetMapping("/")
		public String home() {
			return "CI/CD and cloud DevOps";
		}
		@GetMapping("/test")
			public String test() {
				return "Deploy spring boot using jenkins";
			}
		@GetMapping("/demo")
		public String demo() {
			return "Deploy spring boot using jenkins";
		}
		}

