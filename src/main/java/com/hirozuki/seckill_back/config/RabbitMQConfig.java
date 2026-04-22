package com.hirozuki.seckill_back.config;

import org.springframework.amqp.core.*;
import org.springframework.amqp.rabbit.connection.ConnectionFactory;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.amqp.support.converter.JacksonJsonMessageConverter;
import org.springframework.amqp.support.converter.MessageConverter;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class RabbitMQConfig {

    // 队列
    public static final String SECKILL_QUEUE = "seckill.queue";

    // 交换机
    public static final String SECKILL_EXCHANGE = "seckill.exchange";

    // 路由key
    public static final String SECKILL_ROUTING_KEY = "seckill.key";

    // 死信队列（用于失败处理）
    public static final String DEAD_QUEUE = "seckill.dead.queue";

    @Bean
    public Queue seckillQueue() {
        return QueueBuilder.durable(SECKILL_QUEUE)
                .withArgument("x-dead-letter-exchange", SECKILL_EXCHANGE)
                .withArgument("x-dead-letter-routing-key", "dead.key")
                .build();
    }

    @Bean
    public Binding deadBinding() {
        return BindingBuilder.bind(deadQueue())
                .to(exchange())
                .with("dead.key");
    }
    
    @Bean
    public DirectExchange exchange() {
        return new DirectExchange(SECKILL_EXCHANGE);
    }

    @Bean
    public Binding binding() {
        return BindingBuilder.bind(seckillQueue())
                .to(exchange())
                .with(SECKILL_ROUTING_KEY);
    }

    // 死信队列
    @Bean
    public Queue deadQueue() {
        return new Queue(DEAD_QUEUE);
    }

    @Bean
    public MessageConverter messageConverter() {
        return new JacksonJsonMessageConverter();
    }

    @Bean
    public RabbitTemplate rabbitTemplate(ConnectionFactory connectionFactory,
                                         MessageConverter converter) {
        RabbitTemplate template = new RabbitTemplate(connectionFactory);
        template.setMessageConverter(converter);
        return template;
    }
}