package com.hirozuki.seckill_back.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.hirozuki.seckill_back.entity.Orders;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;

@Mapper
public interface OrderMapper extends BaseMapper<Orders> {
    @Select("SELECT * FROM orders WHERE user_id = #{userId} AND item_id = #{itemId} LIMIT 1")
    Orders selectByUserId(@Param("userId") Long userId,
                          @Param("itemId") Long itemId);

}
