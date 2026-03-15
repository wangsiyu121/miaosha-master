package com.geekq.miaosha.mapper;

import com.geekq.miasha.entity.MiaoshaHistory;
import org.apache.ibatis.annotations.Param;

import java.util.List;

public interface MiaoshaHistoryMapper {

    int insert(MiaoshaHistory miaoshaHistory);

    int deleteById(@Param("id") Long id);

    int update(MiaoshaHistory miaoshaHistory);

    MiaoshaHistory getById(@Param("id") Long id);

    List<MiaoshaHistory> listByUserId(@Param("userId") Long userId);

    List<MiaoshaHistory> listAll();

    int countByUserId(@Param("userId") Long userId);
}
