package com.hirozuki.seckill_back.service;

import com.hirozuki.seckill_back.dto.OrderRequest;
import com.rabbitmq.client.Channel;
import jakarta.annotation.Resource;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.amqp.core.Message;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.messaging.handler.annotation.Payload;
import org.springframework.stereotype.Component;

import java.io.IOException;


@Component
public class MQOrderConsumer {
    private static final Logger log = LoggerFactory.getLogger(MQOrderConsumer.class);
    @Resource
    private OrderService orderService;

    @RabbitListener(queues = "seckill.queue")
    public void handle(@Payload OrderRequest request,
                       Message message,
                       Channel channel) throws IOException {
        try {

            orderService.createOrder(
                    request.getUserId(),
                    request.getItemId(),
                    request.getQuantity(),
                    request.getOrderNo()
            );

            log.info("MQ consumed: {}", request);

            channel.basicAck(message.getMessageProperties().getDeliveryTag(), false);

        } catch (Exception e) {

            log.error("consume failed", e);

            channel.basicNack(message.getMessageProperties().getDeliveryTag(), false, false);
        }
    }
}
