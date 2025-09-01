package com.example.demo.com.example.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.com.example.model.MenuOrder;
import com.example.demo.com.example.service.RabbitMQSender;

@RestController
@RequestMapping()
public class RabbitMQController {
		
		@Autowired
		private RabbitMQSender rabbitMQSender;
		
		@GetMapping("/demo")
		public String demo() {
			return  "Welcome the my Kingdom!";
		}
		
		@PostMapping("/sender")
		public String producerAPI(@RequestBody MenuOrder menuOrder) {
			
			rabbitMQSender.send(menuOrder);
			return "Message sent to the RabbitMQ Queue Successfully";
		
		}
		
	}
