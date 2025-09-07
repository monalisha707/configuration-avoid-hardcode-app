package com.ait.rest;

import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import com.ait.config.MsgConfiguration;
import com.ait.constant.AppConstant;

@RestController
public class MsgRestController {

	@Autowired
	private MsgConfiguration config;



	@GetMapping("/welcome")
	public String welcomeMsg() {
		return config.getMessage().get(AppConstant.WELCOME_MSG_KEY);
	}

	@GetMapping("/greet")
	public String greetMsg() {
		return config.getMessage().get(AppConstant.GREET_MSG_KEY);
	}
}
