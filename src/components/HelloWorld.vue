<template>
  <div class="hello">
    <h1>{{ msg }}</h1>
    <button @click="getUser">获取用户信息</button>
    <p v-if="user">用户ID: {{ user.id }}, 用户名: {{ user.name }}</p>
  </div>
</template>

<script>
import axios from 'axios'

export default {
  name: 'HelloWorld',
  data() {
    return {
      msg: 'Vue + SSM 测试',
      user: null
    }
  },
  methods: {
    getUser() {
      axios.get('/api/user/1') // 后端接口地址
          .then(response => {
            this.user = response.data
          })
          .catch(error => {
            console.log(error)
          })
    }
  }
}
</script>