package com.example.demo.com.example.settings;

import java.io.IOException;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.springframework.amqp.rabbit.annotation.RabbitHandler;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.stereotype.Component;

import com.example.demo.com.example.model.MenuOrder;
import com.fasterxml.jackson.core.exc.StreamReadException;
import com.fasterxml.jackson.databind.DatabindException;
import com.fasterxml.jackson.databind.ObjectMapper;

@Component
@RabbitListener(queues = "test" , id= "listener")
public class MessageListener {
	
	private static Logger logger = LogManager.getLogger(MessageListener.class.toString());
	  
	  @RabbitHandler
	  public void listen(byte[] message) throws StreamReadException, DatabindException, IOException {
		  ObjectMapper mapper = new ObjectMapper();
		  MenuOrder menuOrder = mapper.readValue(message, MenuOrder.class);
		  logger.info("MenuOrder listener invoked - Consuming Message with MenuOrder Identifier : " + menuOrder.getOrderIdentifier());
	  } 
}
