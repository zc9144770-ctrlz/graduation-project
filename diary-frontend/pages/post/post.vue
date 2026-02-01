<template>
    <view class="container">
        <input v-model="form.title" placeholder="标题" />
        <textarea v-model="form.content" placeholder="内容"></textarea>
        <input v-model="form.weather" placeholder="天气" />
        <input v-model="form.location" placeholder="地点" />
        <input v-model="tagsStr" placeholder="标签（用逗号分隔）" />
        <button @click="submit">发布</button>
    </view>
</template>

<script>
import { createDiary } from '@/api/diary.js';

export default {
    data() {
        return {
            form: {
                title: '',
                content: '',
                weather: '',
                location: '',
                date: new Date().toISOString().slice(0, 10),
                tags: []
            },
            tagsStr: ''
        };
    },
    methods: {
        async submit() {
            this.form.tags = this.tagsStr.split(',').map(tag => tag.trim());
            try {
                const res = await createDiary(this.form);
                if (res.data.code === 200) {
                    uni.showToast({ title: '发布成功' });
                    uni.navigateBack();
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
input, textarea {
    border: 1px solid #ccc;
    padding: 10px;
    margin-bottom: 10px;
    width: 100%;
}
</style>
