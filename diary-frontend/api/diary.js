const BASE_URL = 'http://192.168.0.104:8080/api/diary'; // 网关地址

export const createDiary = (data) => {
    return uni.request({
        url: `${BASE_URL}/diaries`,
        method: 'POST',
        header: {
            'Authorization': 'Bearer ' + uni.getStorageSync('token')
        },
        data
    });
};

export const getMyDiaries = () => {
    return uni.request({
        url: `${BASE_URL}/diaries`,
        method: 'GET',
        header: {
            'Authorization': 'Bearer ' + uni.getStorageSync('token')
        }
    });
};

export const searchDiaries = (keyword) => {
    return uni.request({
        url: `${BASE_URL}/diaries/search?keyword=${keyword}`,
        method: 'GET',
        header: {
            'Authorization': 'Bearer ' + uni.getStorageSync('token')
        }
    });
};
