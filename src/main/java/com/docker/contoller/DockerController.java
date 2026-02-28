package com.docker.contoller;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class DockerController {

	@RequestMapping(value = "/docker", method = RequestMethod.GET)
	public String hi() {
		return "Welcome to Docker";
	}
	
}
