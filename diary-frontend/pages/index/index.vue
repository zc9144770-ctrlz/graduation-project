<template>
    <view class="container">
        <input v-model="keyword" @confirm="handleSearch" placeholder="搜索日记" />
        <button @click="goToPost">写日记</button>
        <view v-for="diary in diaries" :key="diary.id" class="diary-card">
            <text>{{ diary.title }}</text>
            <text>{{ diary.date }}</text>
        </view>
    </view>
</template>

<script>
import { getMyDiaries, searchDiaries } from '@/api/diary.js';

export default {
    data() {
        return {
            diaries: [],
            keyword: ''
        };
    },
    onShow() {
        this.fetchDiaries();
    },
    methods: {
        async fetchDiaries() {
            try {
                const res = await getMyDiaries();
                if (res.data.code === 200) {
                    this.diaries = res.data.data;
                } else {
                    uni.showToast({ title: res.data.message, icon: 'none' });
                }
            } catch (error) {
                uni.showToast({ title: '请求失败', icon: 'none' });
            }
        },
        async handleSearch() {
            if (!this.keyword) {
                this.fetchDiaries();
                return;
            }
            try {
                const res = await searchDiaries(this.keyword);
                if (res.data.code === 200) {
                    this.diaries = res.data.data;
                } else {
                    uni.showToast({ title: res.data.message, icon: 'none' });
                }
            } catch (error) {
                uni.showToast({ title: '请求失败', icon: 'none' });
            }
        },
        goToPost() {
            uni.navigateTo({ url: '/pages/post/post' });
        }
    }
};
</script>

<style>
.diary-card {
    border: 1px solid #ccc;
    padding: 10px;
    margin-bottom: 10px;
}
</style>
