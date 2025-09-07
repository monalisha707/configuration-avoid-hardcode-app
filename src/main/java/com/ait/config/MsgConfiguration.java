package com.ait.config;

import java.util.HashMap;
import java.util.Map;

import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.boot.context.properties.EnableConfigurationProperties;
import org.springframework.context.annotation.Configuration;

import lombok.Data;

@Data
@Configuration
@EnableConfigurationProperties
@ConfigurationProperties(prefix  = "app")
public class MsgConfiguration {
	
	//variable name should same as yml file map name like "message"
	private Map<String,String> message=new HashMap<>();
	//create setter and getter -> @Data
	

}
