package com.geekq.miaosha.service;

import com.geekq.miaosha.mapper.MiaoshaHistoryMapper;
import com.geekq.miasha.entity.MiaoshaHistory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class MiaoshaHistoryService {

    @Autowired
    MiaoshaHistoryMapper miaoshaHistoryMapper;

    public int addHistory(MiaoshaHistory history) {
        return miaoshaHistoryMapper.insert(history);
    }

    public int deleteHistory(Long id) {
        return miaoshaHistoryMapper.deleteById(id);
    }

    public int updateHistory(MiaoshaHistory history) {
        return miaoshaHistoryMapper.update(history);
    }

    public MiaoshaHistory getHistoryById(Long id) {
        return miaoshaHistoryMapper.getById(id);
    }

    public List<MiaoshaHistory> listHistoryByUserId(Long userId) {
        return miaoshaHistoryMapper.listByUserId(userId);
    }

    public List<MiaoshaHistory> listAllHistory() {
        return miaoshaHistoryMapper.listAll();
    }

    public int countByUserId(Long userId) {
        return miaoshaHistoryMapper.countByUserId(userId);
    }
}
