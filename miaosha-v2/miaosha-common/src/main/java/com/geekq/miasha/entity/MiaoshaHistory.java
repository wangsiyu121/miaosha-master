package com.geekq.miasha.entity;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.apache.ibatis.type.Alias;

import java.util.Date;

@Setter
@Getter
@AllArgsConstructor
@NoArgsConstructor
@Alias("MiaoshaHistory")
public class MiaoshaHistory {
    private Long id;
    private Long userId;
    private Long goodsId;
    private String goodsName;
    private Double goodsPrice;
    private Double miaoshaPrice;
    private Integer status;
    private Date miaoshaTime;
    private Date createTime;
    private Date updateTime;
}
