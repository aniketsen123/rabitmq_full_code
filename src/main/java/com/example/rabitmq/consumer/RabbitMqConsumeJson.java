package com.example.rabitmq.consumer;


import com.example.rabitmq.Dto.User;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.stereotype.Service;


@Service
public class RabbitMqConsumeJson {

    private static final Logger LOGGER=  LoggerFactory.getLogger(RabbitMqConsumeJson.class.getName());


    @RabbitListener(queues = {"${rabbitmq.queue.json.name}"})
    public void receiveMessage(User user) {
        LOGGER.info("Received Message : " + user.toString());
    }
}
