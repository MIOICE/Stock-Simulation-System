const { defineConfig } = require('@vue/cli-service')
module.exports = defineConfig({
  transpileDependencies: true,
  // 新增代理配置
  devServer: {
    proxy: {
      // 匹配以 /api 开头的请求（可自定义前缀）
      '/api': {
        target: 'http://localhost:8081/Sample_war', // 后端服务地址
        changeOrigin: true, // 开启跨域
        pathRewrite: {
          '^/api': '' // 去掉请求中的 /api 前缀（如果后端接口没有该前缀）
        }
      }
    }
  }
})