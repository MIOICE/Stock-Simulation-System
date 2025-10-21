package com.stock.entity;

import java.math.BigDecimal;
import java.util.Date;

// 股票实体类，对应数据库中的stock表
public class Stock {
    private Integer id;          // 股票ID（自增）
    private String stockCode;    // 股票代码（如600000）
    private String stockName;    // 股票名称（如浦发银行）
    private BigDecimal currentPrice; // 当前价格
    private BigDecimal openPrice;   // 开盘价
    private BigDecimal closePrice;  // 收盘价（前一日）
    private Long volume;         // 成交量
    private Date updateTime;     // 数据更新时间

    // 以下是getter和setter方法（用于获取/修改字段值）
    public Integer getId() { return id; }
    public void setId(Integer id) { this.id = id; }
    public String getStockCode() { return stockCode; }
    public void setStockCode(String stockCode) { this.stockCode = stockCode; }
    public String getStockName() { return stockName; }
    public void setStockName(String stockName) { this.stockName = stockName; }
    public BigDecimal getCurrentPrice() { return currentPrice; }
    public void setCurrentPrice(BigDecimal currentPrice) { this.currentPrice = currentPrice; }
    public BigDecimal getOpenPrice() { return openPrice; }
    public void setOpenPrice(BigDecimal openPrice) { this.openPrice = openPrice; }
    public BigDecimal getClosePrice() { return closePrice; }
    public void setClosePrice(BigDecimal closePrice) { this.closePrice = closePrice; }
    public Long getVolume() { return volume; }
    public void setVolume(Long volume) { this.volume = volume; }
    public Date getUpdateTime() { return updateTime; }
    public void setUpdateTime(Date updateTime) { this.updateTime = updateTime; }
}