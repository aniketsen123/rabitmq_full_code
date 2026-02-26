package com.example.rabitmq.consumer;


import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.stereotype.Service;



@Service
public class RabbitMqConsume {

    private static final Logger LOGGER=  LoggerFactory.getLogger(RabbitMqConsume.class.getName());


    @RabbitListener(queues = {"${rabbitmq.queue.name}"})
    public void receiveMessage(String message) {
        LOGGER.info("Received Message : " + message);
    }
}
