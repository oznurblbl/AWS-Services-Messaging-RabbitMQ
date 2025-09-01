package com.example.demo.com.example.settings;

import java.security.KeyManagementException;
import java.security.NoSuchAlgorithmException;

import org.springframework.amqp.core.AmqpAdmin;
import org.springframework.amqp.core.AmqpTemplate;
import org.springframework.amqp.core.Binding;
import org.springframework.amqp.core.BindingBuilder;
import org.springframework.amqp.core.DirectExchange;
import org.springframework.amqp.core.Queue;
import org.springframework.amqp.rabbit.annotation.EnableRabbit;
import org.springframework.amqp.rabbit.config.SimpleRabbitListenerContainerFactory;
import org.springframework.amqp.rabbit.connection.CachingConnectionFactory;
import org.springframework.amqp.rabbit.connection.ConnectionFactory;
import org.springframework.amqp.rabbit.core.RabbitAdmin;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.amqp.rabbit.listener.SimpleMessageListenerContainer;
import org.springframework.amqp.support.converter.Jackson2JsonMessageConverter;
import org.springframework.amqp.support.converter.MessageConverter;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import com.fasterxml.jackson.databind.ObjectMapper;

@EnableRabbit
@Configuration
public class RabbitMQConfig {
	
	@Value("${spring.rabbitmq.host}")
	private String host;
	@Value("${spring.rabbitmq.username}")
	private String userName;
	@Value("${spring.rabbitmq.password}")
	private String password;
	@Value("${rabbitmq.queue}")
    private String queueName;
	@Value("${rabbitmq.exchange}")
	private String exchange;
	@Value("${rabbitmq.routingkey}")
	private String routingkey;
	@Value("${spring.rabbitmq.virtual-host}")
	private String virtualHost;
	@Value("${spring.rabbitmq.port}")
	private int port;
	
  
	@Bean
	public ConnectionFactory connectionFactory() {
		
	  CachingConnectionFactory factory = new CachingConnectionFactory();
	  
	  factory.setHost(host);
	  factory.setUsername(userName);
	  factory.setPassword(password);
	  factory.setPort(port);
	  factory.setVirtualHost(virtualHost);
	  try {
		factory.getRabbitConnectionFactory().useSslProtocol();
	} catch (KeyManagementException | NoSuchAlgorithmException e) {
		// TODO Auto-generated catch block
		e.printStackTrace();
	} // Enable SSL
	  	 
	  return factory;
	  
	  /*ConnectionFactory factory = new ConnectionFactory();
	  factory.setVirtualHost(virtualHost);
	  factory.setPort(port);
	  factory.setUsername(userName);
	  factory.setPassword(password);
	  
	  
		  try {
			Connection conn;
			conn = factory.newConnection();		
			Channel chan = conn.createChannel();
		  } catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		  }catch (TimeoutException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	   * 
	   * */
	}
	
	@Bean
	public AmqpTemplate rabbitTemplate(ConnectionFactory connectionFactory) {
		final RabbitTemplate rabbitTemp = new RabbitTemplate(connectionFactory);
		rabbitTemp.setDefaultReceiveQueue(queueName);
        rabbitTemp.setMessageConverter(jsonMessageConverter());
        rabbitTemp.setReplyAddress(myQueue().getName());
        rabbitTemp.setUseDirectReplyToContainer(false);
		return rabbitTemp;
	}
	
	@Bean
    public AmqpAdmin amqpAdmin() {
        return new RabbitAdmin(connectionFactory());
    }
  
	@Bean
	public SimpleRabbitListenerContainerFactory rabbitListenerContainerFactory() {
		SimpleRabbitListenerContainerFactory factory = new SimpleRabbitListenerContainerFactory();
		factory.setConnectionFactory(connectionFactory());
		return factory;
	}
	
	public SimpleMessageListenerContainer messageListenerContainer() {
		SimpleMessageListenerContainer container =  new SimpleMessageListenerContainer();
		container.setConnectionFactory(connectionFactory());
		container.setQueueNames(queueName);
		
		return container;
	}

	 @Bean 
	 public Queue myQueue() { 
		  return new Queue(queueName, true); 
	}
	 
	@Bean
	public DirectExchange exchange() {
	      return new DirectExchange(exchange);
	    }
  
	@Bean
	public Binding binding(Queue queue, DirectExchange exchange) {
	      return BindingBuilder.bind(queue).to(exchange).with(queueName);
	  }
 
	@Bean
    public MessageConverter jsonMessageConverter() {
		//ObjectMapper objectMapper = new ObjectMapper();
        return new Jackson2JsonMessageConverter();
    }

}
