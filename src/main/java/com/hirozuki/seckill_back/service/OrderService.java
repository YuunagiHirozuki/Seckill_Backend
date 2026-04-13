package com.hirozuki.seckill_back.service;

import com.hirozuki.seckill_back.entity.Items;
import com.hirozuki.seckill_back.entity.Orders;
import com.hirozuki.seckill_back.mapper.ItemMapper;
import com.hirozuki.seckill_back.mapper.OrderMapper;
import com.hirozuki.seckill_back.util.OrderIdGenerator;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.dao.DuplicateKeyException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;

@Service
public class OrderService {

    private static final Logger log = LoggerFactory.getLogger(MQOrderConsumer.class);
    private final ItemMapper itemMapper;
    private final OrderMapper orderMapper;

    //构造器注入
    public OrderService(ItemMapper itemMapper, OrderMapper orderMapper) {
        this.itemMapper = itemMapper;
        this.orderMapper = orderMapper;
    }

    @Transactional
    public Orders createOrder(Long userId, Long itemId, int quantity, String orderNo) {
        try {
            int rows = itemMapper.decreaseStock(itemId, quantity);

            if (rows == 0) {
                throw new RuntimeException("库存不足");
            }

            Items item = itemMapper.selectById(itemId);
            if (item == null) {
                throw new RuntimeException("商品不存在");
            }

            Orders order = new Orders();
            order.setId(OrderIdGenerator.generate());
            order.setOrderNo(orderNo);
            order.setUserId(userId);
            order.setItemId(itemId);
            order.setQuantity(quantity);
            order.setTotalPrice(quantity * item.getPrice());
            order.setStatus("SUCCESS");
            order.setCreateTime(LocalDateTime.now());

            orderMapper.insert(order);
            log.info("createOrder finished");
            return order;
        } catch (DuplicateKeyException e) {
            // 幂等：重复消息
            return null;
        }
    }
}