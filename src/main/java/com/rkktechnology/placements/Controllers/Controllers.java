package com.rkktechnology.placements.Controllers;


	import org.springframework.stereotype.Controller;
	import org.springframework.web.bind.annotation.GetMapping;
	import org.springframework.web.bind.annotation.RequestMapping;
	import org.springframework.web.bind.annotation.RestController;

	@RestController
	@RequestMapping("/")
	public class Controllers {

		@GetMapping("/get")
		public String get() {
			return "Hello World";
		}
	}

