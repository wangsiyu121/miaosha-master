package com.geekq.miaosha.mapper;

import com.geekq.miasha.entity.MiaoshaHistory;
import org.apache.ibatis.annotations.Param;

import java.util.List;

public interface MiaoshaHistoryMapper {

    int insert(MiaoshaHistory miaoshaHistory);

    int deleteById(@Param("id") Long id);

    int update(MiaoshaHistory miaoshaHistory);

    MiaoshaHistory selectById(@Param("id") Long id);

    List<MiaoshaHistory> selectByUserId(@Param("userId") Long userId);

    List<MiaoshaHistory> selectByGoodsId(@Param("goodsId") Long goodsId);

    List<MiaoshaHistory> selectAll();

    List<MiaoshaHistory> selectByCondition(@Param("userId") Long userId, @Param("goodsId") Long goodsId, @Param("status") Integer status);
}
