package com.stock.dao;

import com.stock.entity.Stock;
import org.apache.ibatis.annotations.Param;
import java.util.List;

// DAO层：负责和数据库交互，定义查询/修改股票数据的方法
public interface StockMapper {
    // 1. 按股票代码模糊查询（比如输入“600”，能查到所有以600开头的股票）
    List<Stock> selectByCodeLike(@Param("stockCode") String stockCode);

    // 2. 查询所有股票（用于页面初始加载）
    List<Stock> selectAll();
}
