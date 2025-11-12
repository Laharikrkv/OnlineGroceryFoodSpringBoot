package com.example.user_service.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/sample")
public class SampleController {
			
			@GetMapping("/get")
			public String yesAuthorized(@RequestBody String word) {
				return "Yes!" + "You are" + word;
			}
}
