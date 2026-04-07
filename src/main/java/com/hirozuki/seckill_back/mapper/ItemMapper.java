package com.hirozuki.seckill_back.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.hirozuki.seckill_back.entity.Items;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Update;

@Mapper
public interface ItemMapper extends BaseMapper<Items> {

    @Update("""
                UPDATE items
                SET stock = stock - #{quantity}
                WHERE id = #{itemId}
                  AND stock >= #{quantity}
            """)
    int decreaseStock(@Param("itemId") Long itemId,
                      @Param("quantity") int quantity);
}