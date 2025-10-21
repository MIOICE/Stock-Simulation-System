<template>
  <!-- 页面结构：搜索框 + 股票列表表格 -->
  <div class="stock-page">
    <!-- 1. 搜索框：输入股票代码查询 -->
    <!-- 绑定输入框的值到searchCode变量 -->
    <!-- 按回车键触发查询 -->
    <div class="search-box">
      <input
          type="text"
          v-model="searchCode"
      placeholder="输入股票代码搜索（如600）"
      @keyup.enter="searchStock"
      >
      <button @click="searchStock">搜索</button>  <!-- 点击按钮触发查询 -->
    </div>

    <!-- 2. 股票列表表格 -->
    <table class="stock-table">
      <thead>
      <tr>
        <th>股票代码</th>
        <th>股票名称</th>
        <th>当前价格（元）</th>
        <th>开盘价（元）</th>
        <th>收盘价（元）</th>
        <th>成交量</th>
      </tr>
      </thead>
      <tbody>
      <!-- v-for：循环展示股票列表，key是唯一标识 -->
      <tr v-for="stock in stockList" :key="stock.id">
        <td>{{ stock.stockCode }}</td>
        <td>{{ stock.stockName }}</td>
        <td>{{ stock.currentPrice }}</td>
        <td>{{ stock.openPrice }}</td>
        <td>{{ stock.closePrice }}</td>
        <td>{{ stock.volume }}</td>
      </tr>
      </tbody>
    </table>
  </div>
</template>

<script setup>
// 导入Vue相关工具：ref（定义变量）、onMounted（页面加载完成后执行）
import { ref, onMounted } from 'vue';
// 导入axios：用于调用后端接口（发送HTTP请求）
import axios from 'axios';

// 1. 定义变量：searchCode（搜索框输入的代码）、stockList（股票列表数据）
const searchCode = ref('');  // 初始值为空
const stockList = ref([]);   // 初始值为空数组

// 2. 页面加载完成后，自动查询所有股票
onMounted(() => {
  getAllStocks();
});

// 3. 方法1：查询所有股票（调用后端的/stock/getAll接口）
const getAllStocks = () => {
  // axios.get：发送GET请求到后端接口
  axios.get('/api/stock/getAll')
      .then(res => {
        // 请求成功：把后端返回的股票数据赋值给stockList
        stockList.value = res.data;
      })
      .catch(err => {
        // 请求失败：在控制台打印错误（方便调试）
        console.error('获取股票列表失败：', err);
      });
};

// 4. 方法2：模糊查询股票（调用后端的/stock/search接口）
const searchStock = () => {
  // 如果没输入搜索内容，就查询所有股票
  if (!searchCode.value.trim()) {
    getAllStocks();
    return;
  }
  // 发送带参数的GET请求：参数是stockCode（搜索框的值）
  axios.get('/api/stock/search', {
    params: { stockCode: searchCode.value }
  })
      .then(res => {
        stockList.value = res.data;
      })
      .catch(err => {
        console.error('搜索股票失败：', err);
      });
};
</script>

<style scoped>
/* 简单样式：让页面更美观（初学者可直接用） */
.stock-page {
  width: 90%;
  margin: 20px auto;  /* 让页面居中 */
}
.search-box {
  margin-bottom: 20px;
}
.search-box input {
  width: 300px;
  padding: 8px;
  margin-right: 10px;
  border: 1px solid #ccc;
  border-radius: 4px;
}
.search-box button {
  padding: 8px 16px;
  background-color: #42b983;  /* 绿色按钮 */
  color: white;
  border: none;
  border-radius: 4px;
  cursor: pointer;  /* 鼠标放上去显示“手”形状 */
}
.stock-table {
  width: 100%;
  border-collapse: collapse;  /* 合并表格边框 */
}
.stock-table th, .stock-table td {
  border: 1px solid #ccc;
  padding: 10px;
  text-align: center;
}
.stock-table th {
  background-color: #f5f5f5;  /* 表头灰色背景 */
}
</style>