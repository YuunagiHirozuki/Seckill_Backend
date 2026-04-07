//package com.hirozuki.seckill_back.repo;
//
//import com.hirozuki.seckill_back.entity.Items;
//import org.springframework.data.jpa.repository.JpaRepository;
//import org.springframework.data.jpa.repository.Modifying;
//import org.springframework.data.jpa.repository.Query;
//import org.springframework.data.repository.query.Param;
//import org.springframework.stereotype.Repository;
//
//
//@Repository
//public interface ItemRepo extends JpaRepository<Items, Long> {
//    //在数据库中判断 stock >= quantity并扣库存
//    @Modifying(clearAutomatically = true)
//    @Query("""
//                UPDATE Items p
//                SET p.stock = p.stock - :quantity
//                WHERE p.id = :itemId AND p.stock >= :quantity
//            """)
//    int decreaseStock(@Param("itemId") Long itemId,
//                      @Param("quantity") int quantity);
//}