package com.hirozuki.seckill_back.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.hirozuki.seckill_back.entity.Orders;
import org.apache.ibatis.annotations.Mapper;

@Mapper
public interface OrderMapper extends BaseMapper<Orders> {
}
