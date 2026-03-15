package com.geekq.miaosha.controller;

import com.geekq.miaosha.service.MiaoshaHistoryService;
import com.geekq.miasha.entity.MiaoshaHistory;
import com.geekq.miasha.entity.MiaoshaUser;
import com.geekq.miasha.enums.resultbean.ResultGeekQ;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

import java.util.List;

import static com.geekq.miasha.enums.enums.ResultStatus.*;

@Controller
@RequestMapping("/miaosha/history")
public class MiaoshaHistoryController {

    @Autowired
    private MiaoshaHistoryService miaoshaHistoryService;

    @RequestMapping(value = "/create", method = RequestMethod.POST)
    @ResponseBody
    public ResultGeekQ<String> create(MiaoshaUser user, @RequestBody MiaoshaHistory history) {
        ResultGeekQ<String> result = ResultGeekQ.build();
        if (user == null) {
            result.withError(SESSION_ERROR.getCode(), SESSION_ERROR.getMessage());
            return result;
        }
        history.setUserId(Long.valueOf(user.getNickname()));
        int count = miaoshaHistoryService.createHistory(history);
        if (count > 0) {
            result.setData("创建成功");
        } else {
            result.withError(MIAOSHA_FAIL.getCode(), "创建失败");
        }
        return result;
    }

    @RequestMapping(value = "/delete/{id}", method = RequestMethod.POST)
    @ResponseBody
    public ResultGeekQ<String> delete(MiaoshaUser user, @PathVariable("id") Long id) {
        ResultGeekQ<String> result = ResultGeekQ.build();
        if (user == null) {
            result.withError(SESSION_ERROR.getCode(), SESSION_ERROR.getMessage());
            return result;
        }
        int count = miaoshaHistoryService.deleteHistory(id);
        if (count > 0) {
            result.setData("删除成功");
        } else {
            result.withError(MIAOSHA_FAIL.getCode(), "删除失败");
        }
        return result;
    }

    @RequestMapping(value = "/update", method = RequestMethod.POST)
    @ResponseBody
    public ResultGeekQ<String> update(MiaoshaUser user, @RequestBody MiaoshaHistory history) {
        ResultGeekQ<String> result = ResultGeekQ.build();
        if (user == null) {
            result.withError(SESSION_ERROR.getCode(), SESSION_ERROR.getMessage());
            return result;
        }
        int count = miaoshaHistoryService.updateHistory(history);
        if (count > 0) {
            result.setData("更新成功");
        } else {
            result.withError(MIAOSHA_FAIL.getCode(), "更新失败");
        }
        return result;
    }

    @RequestMapping(value = "/detail/{id}", method = RequestMethod.GET)
    @ResponseBody
    public ResultGeekQ<MiaoshaHistory> detail(MiaoshaUser user, @PathVariable("id") Long id) {
        ResultGeekQ<MiaoshaHistory> result = ResultGeekQ.build();
        if (user == null) {
            result.withError(SESSION_ERROR.getCode(), SESSION_ERROR.getMessage());
            return result;
        }
        MiaoshaHistory history = miaoshaHistoryService.getHistoryById(id);
        if (history == null) {
            result.withError(ORDER_NOT_EXIST.getCode(), ORDER_NOT_EXIST.getMessage());
            return result;
        }
        result.setData(history);
        return result;
    }

    @RequestMapping(value = "/list", method = RequestMethod.GET)
    @ResponseBody
    public ResultGeekQ<List<MiaoshaHistory>> list(MiaoshaUser user) {
        ResultGeekQ<List<MiaoshaHistory>> result = ResultGeekQ.build();
        if (user == null) {
            result.withError(SESSION_ERROR.getCode(), SESSION_ERROR.getMessage());
            return result;
        }
        List<MiaoshaHistory> list = miaoshaHistoryService.getHistoryByUserId(Long.valueOf(user.getNickname()));
        result.setData(list);
        return result;
    }

    @RequestMapping(value = "/listAll", method = RequestMethod.GET)
    @ResponseBody
    public ResultGeekQ<List<MiaoshaHistory>> listAll(MiaoshaUser user) {
        ResultGeekQ<List<MiaoshaHistory>> result = ResultGeekQ.build();
        if (user == null) {
            result.withError(SESSION_ERROR.getCode(), SESSION_ERROR.getMessage());
            return result;
        }
        List<MiaoshaHistory> list = miaoshaHistoryService.getAllHistory();
        result.setData(list);
        return result;
    }

    @RequestMapping(value = "/listByGoods/{goodsId}", method = RequestMethod.GET)
    @ResponseBody
    public ResultGeekQ<List<MiaoshaHistory>> listByGoods(MiaoshaUser user, @PathVariable("goodsId") Long goodsId) {
        ResultGeekQ<List<MiaoshaHistory>> result = ResultGeekQ.build();
        if (user == null) {
            result.withError(SESSION_ERROR.getCode(), SESSION_ERROR.getMessage());
            return result;
        }
        List<MiaoshaHistory> list = miaoshaHistoryService.getHistoryByGoodsId(goodsId);
        result.setData(list);
        return result;
    }

    @RequestMapping(value = "/search", method = RequestMethod.GET)
    @ResponseBody
    public ResultGeekQ<List<MiaoshaHistory>> search(MiaoshaUser user,
                                                     @RequestParam(value = "userId", required = false) Long searchUserId,
                                                     @RequestParam(value = "goodsId", required = false) Long goodsId,
                                                     @RequestParam(value = "status", required = false) Integer status) {
        ResultGeekQ<List<MiaoshaHistory>> result = ResultGeekQ.build();
        if (user == null) {
            result.withError(SESSION_ERROR.getCode(), SESSION_ERROR.getMessage());
            return result;
        }
        List<MiaoshaHistory> list = miaoshaHistoryService.getHistoryByCondition(searchUserId, goodsId, status);
        result.setData(list);
        return result;
    }
}
