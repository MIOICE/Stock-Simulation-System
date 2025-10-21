package com.stock.controller;

import com.stock.entity.Stock;
import com.stock.service.StockService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseBody;
import java.util.List;

// @Controller：告诉Spring这是控制层组件，处理前端请求
@Controller
@RequestMapping("/stock")  // 所有股票相关的请求，都以“/stock”开头（比如/stock/search）
public class StockController {

    // 注入Service层对象
    @Autowired
    private StockService stockService;

    // 1. 模糊查询股票：前端访问“/stock/search?stockCode=600”调用这个方法
    @RequestMapping("/search")
    @ResponseBody  // 告诉Spring：返回的是JSON数据（给前端用），不是页面
    public List<Stock> searchStock(String stockCode) {
        // 调用Service层方法，返回股票列表（自动转成JSON）
        return stockService.searchStockByCode(stockCode);
    }

    // 2. 查询所有股票：前端访问“/stock/getAll”调用
    @RequestMapping("/getAll")
    @ResponseBody
    public List<Stock> getAllStocks() {
        return stockService.getAllStocks();
    }
}