<template>
    <view class="container">
        <input v-model="phone" placeholder="请输入手机号" />
        <view class="code-wrapper">
            <input v-model="code" placeholder="请输入验证码" />
            <button @click="handleSendCode" :disabled="isSending">{{ sendText }}</button>
        </view>
        <input v-model="password" type="password" placeholder="请输入密码" />
        <button @click="handleRegister">注册</button>
    </view>
</template>

<script>
import { sendCode, register } from '@/api/user.js';

export default {
    data() {
        return {
            phone: '',
            code: '',
            password: '',
            isSending: false,
            sendText: '发送验证码',
            countdown: 60
        };
    },
    methods: {
        async handleSendCode() {
            this.isSending = true;
            try {
                const res = await sendCode(this.phone);
                if (res.data.code === 200) {
                    uni.showToast({ title: '验证码已发送' });
                    this.startCountdown();
                } else {
                    uni.showToast({ title: res.data.message, icon: 'none' });
                    this.isSending = false;
                }
            } catch (error) {
                uni.showToast({ title: '请求失败', icon: 'none' });
                this.isSending = false;
            }
        },
        startCountdown() {
            this.sendText = `${this.countdown}s`;
            const timer = setInterval(() => {
                this.countdown--;
                this.sendText = `${this.countdown}s`;
                if (this.countdown === 0) {
                    clearInterval(timer);
                    this.sendText = '发送验证码';
                    this.isSending = false;
                    this.countdown = 60;
                }
            }, 1000);
        },
        async handleRegister() {
            try {
                const res = await register({ phone: this.phone, password: this.password, code: this.code });
                if (res.data.code === 200) {
                    uni.showToast({ title: '注册成功' });
                    // 跳转到登录页
                    uni.navigateTo({ url: '/pages/login/login' });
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
.code-wrapper {
    display: flex;
}
</style>
