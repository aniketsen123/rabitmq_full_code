package com.example.rabitmq.publisher;


import com.example.rabitmq.Dto.User;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

@Service
public class RabbitMqProducerJson {


    private static final Logger LOG = LoggerFactory.getLogger(RabbitMqProducerJson.class);
    @Value("${rabbitmq.exchange.name}")
    private String exchange;

    @Value("${rabbitmq.routingKey.json.name}")
    private String routingKey;

    private RabbitTemplate rabbitTemplate;


    public RabbitMqProducerJson(RabbitTemplate rabbitTemplate) {
        this.rabbitTemplate = rabbitTemplate;
    }

    public void sendJsonMessage(User user) {
        LOG.info("Sending message: " + user);
        rabbitTemplate.convertAndSend(exchange, routingKey, user);
    }
}
