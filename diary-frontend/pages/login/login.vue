<template>
    <view class="container">
        <input v-model="phone" placeholder="请输入手机号" />
        <input v-model="password" type="password" placeholder="请输入密码" />
        <button @click="handleLogin">登录</button>
        <navigator url="/pages/register/register">没有账号？去注册</navigator>
    </view>
</template>

<script>
import { login } from '@/api/user.js';

export default {
    data() {
        return {
            phone: '',
            password: ''
        };
    },
    methods: {
        async handleLogin() {
            try {
                const res = await login({ phone: this.phone, password: this.password });
                if (res.data.code === 200) {
                    uni.setStorageSync('token', res.data.data.token);
                    uni.showToast({ title: '登录成功' });
                    // 跳转到首页
                    uni.switchTab({ url: '/pages/index/index' });
                } else {
                    uni.showToast({ title: res.data.message, icon: 'none' });
                }
            } catch (error) {
                uni.showToast({ title: '请求失败', icon: 'none' });
            }
        }
    }
};
</script>

<style>
.container {
    padding: 20px;
}
input {
    border: 1px solid #ccc;
    padding: 10px;
    margin-bottom: 10px;
}
</style>
