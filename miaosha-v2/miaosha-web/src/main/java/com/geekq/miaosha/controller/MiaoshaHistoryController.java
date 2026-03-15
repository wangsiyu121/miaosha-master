package com.geekq.miaosha.controller;

import com.geekq.miaosha.interceptor.RequireLogin;
import com.geekq.miaosha.service.MiaoshaHistoryService;
import com.geekq.miasha.entity.MiaoshaHistory;
import com.geekq.miasha.entity.MiaoshaUser;
import com.geekq.miasha.enums.resultbean.ResultGeekQ;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

import java.util.Date;
import java.util.List;

import static com.geekq.miasha.enums.enums.ResultStatus.*;

@Controller
@RequestMapping("/history")
public class MiaoshaHistoryController {

    @Autowired
    MiaoshaHistoryService miaoshaHistoryService;

    @RequireLogin(seconds = 5, maxCount = 5, needLogin = true)
    @RequestMapping(value = "/add", method = RequestMethod.POST)
    @ResponseBody
    public ResultGeekQ<Long> addHistory(MiaoshaUser user, @RequestBody MiaoshaHistory history) {
        ResultGeekQ<Long> result = ResultGeekQ.build();
        if (user == null) {
            result.withError(SESSION_ERROR.getCode(), SESSION_ERROR.getMessage());
            return result;
        }
        history.setUserId(Long.valueOf(user.getNickname()));
        history.setCreateTime(new Date());
        int rows = miaoshaHistoryService.addHistory(history);
        if (rows <= 0) {
            result.withError(HISTORY_ADD_FAIL.getCode(), HISTORY_ADD_FAIL.getMessage());
            return result;
        }
        result.setData(history.getId());
        return result;
    }

    @RequireLogin(seconds = 5, maxCount = 5, needLogin = true)
    @RequestMapping(value = "/delete/{id}", method = RequestMethod.POST)
    @ResponseBody
    public ResultGeekQ<Boolean> deleteHistory(MiaoshaUser user, @PathVariable("id") Long id) {
        ResultGeekQ<Boolean> result = ResultGeekQ.build();
        if (user == null) {
            result.withError(SESSION_ERROR.getCode(), SESSION_ERROR.getMessage());
            return result;
        }
        MiaoshaHistory history = miaoshaHistoryService.getHistoryById(id);
        if (history == null) {
            result.withError(HISTORY_NOT_EXIST.getCode(), HISTORY_NOT_EXIST.getMessage());
            return result;
        }
        int rows = miaoshaHistoryService.deleteHistory(id);
        if (rows <= 0) {
            result.withError(HISTORY_DELETE_FAIL.getCode(), HISTORY_DELETE_FAIL.getMessage());
            return result;
        }
        result.setData(true);
        return result;
    }

    @RequireLogin(seconds = 5, maxCount = 5, needLogin = true)
    @RequestMapping(value = "/update", method = RequestMethod.POST)
    @ResponseBody
    public ResultGeekQ<Boolean> updateHistory(MiaoshaUser user, @RequestBody MiaoshaHistory history) {
        ResultGeekQ<Boolean> result = ResultGeekQ.build();
        if (user == null) {
            result.withError(SESSION_ERROR.getCode(), SESSION_ERROR.getMessage());
            return result;
        }
        MiaoshaHistory existHistory = miaoshaHistoryService.getHistoryById(history.getId());
        if (existHistory == null) {
            result.withError(HISTORY_NOT_EXIST.getCode(), HISTORY_NOT_EXIST.getMessage());
            return result;
        }
        int rows = miaoshaHistoryService.updateHistory(history);
        if (rows <= 0) {
            result.withError(HISTORY_UPDATE_FAIL.getCode(), HISTORY_UPDATE_FAIL.getMessage());
            return result;
        }
        result.setData(true);
        return result;
    }

    @RequireLogin(seconds = 5, maxCount = 5, needLogin = true)
    @RequestMapping(value = "/get/{id}", method = RequestMethod.GET)
    @ResponseBody
    public ResultGeekQ<MiaoshaHistory> getHistory(MiaoshaUser user, @PathVariable("id") Long id) {
        ResultGeekQ<MiaoshaHistory> result = ResultGeekQ.build();
        if (user == null) {
            result.withError(SESSION_ERROR.getCode(), SESSION_ERROR.getMessage());
            return result;
        }
        MiaoshaHistory history = miaoshaHistoryService.getHistoryById(id);
        if (history == null) {
            result.withError(HISTORY_NOT_EXIST.getCode(), HISTORY_NOT_EXIST.getMessage());
            return result;
        }
        result.setData(history);
        return result;
    }

    @RequireLogin(seconds = 5, maxCount = 5, needLogin = true)
    @RequestMapping(value = "/list", method = RequestMethod.GET)
    @ResponseBody
    public ResultGeekQ<List<MiaoshaHistory>> listHistory(MiaoshaUser user) {
        ResultGeekQ<List<MiaoshaHistory>> result = ResultGeekQ.build();
        if (user == null) {
            result.withError(SESSION_ERROR.getCode(), SESSION_ERROR.getMessage());
            return result;
        }
        List<MiaoshaHistory> historyList = miaoshaHistoryService.listHistoryByUserId(Long.valueOf(user.getNickname()));
        result.setData(historyList);
        return result;
    }

    @RequireLogin(seconds = 5, maxCount = 5, needLogin = true)
    @RequestMapping(value = "/listAll", method = RequestMethod.GET)
    @ResponseBody
    public ResultGeekQ<List<MiaoshaHistory>> listAllHistory(MiaoshaUser user) {
        ResultGeekQ<List<MiaoshaHistory>> result = ResultGeekQ.build();
        if (user == null) {
            result.withError(SESSION_ERROR.getCode(), SESSION_ERROR.getMessage());
            return result;
        }
        List<MiaoshaHistory> historyList = miaoshaHistoryService.listAllHistory();
        result.setData(historyList);
        return result;
    }

    @RequireLogin(seconds = 5, maxCount = 5, needLogin = true)
    @RequestMapping(value = "/count", method = RequestMethod.GET)
    @ResponseBody
    public ResultGeekQ<Integer> countHistory(MiaoshaUser user) {
        ResultGeekQ<Integer> result = ResultGeekQ.build();
        if (user == null) {
            result.withError(SESSION_ERROR.getCode(), SESSION_ERROR.getMessage());
            return result;
        }
        int count = miaoshaHistoryService.countByUserId(Long.valueOf(user.getNickname()));
        result.setData(count);
        return result;
    }
}
