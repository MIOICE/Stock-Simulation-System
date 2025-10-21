package com.stock.service;

import com.stock.entity.Stock;
import java.util.List;

// Service层：处理业务逻辑（比如数据校验、调用DAO层）
public interface StockService {
    // 1. 模糊查询股票（调用DAO层的selectByCodeLike）
    List<Stock> searchStockByCode(String stockCode);

    // 2. 查询所有股票（调用DAO层的selectAll）
    List<Stock> getAllStocks();
}