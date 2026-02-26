package com.example.rabitmq.config;

import org.springframework.amqp.core.*;
import org.springframework.amqp.rabbit.connection.ConnectionFactory;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.amqp.support.converter.JacksonJsonMessageConverter;
import org.springframework.amqp.support.converter.MessageConverter;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class RabitmQConfig {


    @Value("${rabbitmq.queue.name}")
    private String queue;

    @Value("${rabbitmq.queue.json.name}")
    private String json_queue;


    @Value("${rabbitmq.exchange.name}")
    private String exchange;

    @Value("${rabbitmq.routingKey.name}")
    private String routingKey;

    @Value("${rabbitmq.routingKey.json.name}")
    private String json_routingKey;



    @Bean
    public Queue queue()
    {
        return new Queue(queue);
    }

    @Bean
    public Queue jsonQueue()
    {
        return new Queue(json_queue);
    }

    @Bean
    public TopicExchange exchange()
    {
        return new TopicExchange(exchange);
    }

    @Bean
    public Binding  binding()
    {
        return BindingBuilder.bind(queue()).to(exchange()).with(routingKey);
    }

    @Bean
    public Binding  json_binding()
    {
        return BindingBuilder.bind(jsonQueue()).to(exchange()).with(json_routingKey);
    }


    //Default it is String but u have to configure for message convergter
    @Bean
    public MessageConverter messageConverter()
    {
        return new JacksonJsonMessageConverter();
    }

    @Bean
    public AmqpTemplate amqpTemplate(ConnectionFactory connectionFactory)
    {
        RabbitTemplate rabbitTemplate = new RabbitTemplate(connectionFactory);
        rabbitTemplate.setMessageConverter(messageConverter());
        return rabbitTemplate;
    }
}
