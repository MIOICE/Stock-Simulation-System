package com.stock.service.impl;

import com.stock.dao.StockMapper;
import com.stock.entity.Stock;
import com.stock.service.StockService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;

// @Service：告诉Spring这是业务层组件，会自动创建对象
@Service
public class StockServiceImpl implements StockService {

    // @Autowired：自动注入DAO层对象（不用自己new）
    @Autowired
    private StockMapper stockMapper;

    // 实现“模糊查询股票”方法
    @Override
    public List<Stock> searchStockByCode(String stockCode) {
        // 直接调用DAO层方法，初学者暂时不用加复杂逻辑
        return stockMapper.selectByCodeLike(stockCode);
    }

    // 实现“查询所有股票”方法
    @Override
    public List<Stock> getAllStocks() {
        return stockMapper.selectAll();
    }
}