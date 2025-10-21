import { createRouter, createWebHistory } from 'vue-router'
// 导入组件（注意路径：components下的StockList）
import StockList from '../components/StockList.vue'

const routes = [
    {
        path: '/stock-list',  // 访问路径，如 http://localhost:8080/stock-list
        name: 'StockList',
        component: StockList  // 关联到components下的StockList.vue
    }
]

const router = createRouter({
    history: createWebHistory(),
    routes
})

export default router