package com.geekq.miaosha.service;

import com.geekq.miaosha.mapper.MiaoshaHistoryMapper;
import com.geekq.miasha.entity.MiaoshaHistory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Date;
import java.util.List;

@Service
public class MiaoshaHistoryService {

    @Autowired
    private MiaoshaHistoryMapper miaoshaHistoryMapper;

    public int createHistory(MiaoshaHistory history) {
        history.setCreateTime(new Date());
        history.setUpdateTime(new Date());
        return miaoshaHistoryMapper.insert(history);
    }

    public int deleteHistory(Long id) {
        return miaoshaHistoryMapper.deleteById(id);
    }

    public int updateHistory(MiaoshaHistory history) {
        history.setUpdateTime(new Date());
        return miaoshaHistoryMapper.update(history);
    }

    public MiaoshaHistory getHistoryById(Long id) {
        return miaoshaHistoryMapper.selectById(id);
    }

    public List<MiaoshaHistory> getHistoryByUserId(Long userId) {
        return miaoshaHistoryMapper.selectByUserId(userId);
    }

    public List<MiaoshaHistory> getHistoryByGoodsId(Long goodsId) {
        return miaoshaHistoryMapper.selectByGoodsId(goodsId);
    }

    public List<MiaoshaHistory> getAllHistory() {
        return miaoshaHistoryMapper.selectAll();
    }

    public List<MiaoshaHistory> getHistoryByCondition(Long userId, Long goodsId, Integer status) {
        return miaoshaHistoryMapper.selectByCondition(userId, goodsId, status);
    }
}
