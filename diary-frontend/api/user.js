const BASE_URL = 'http://192.168.0.104:8080/api/user'; // 网关地址

export const sendCode = (phone) => {
    return uni.request({
        url: `${BASE_URL}/send-code`,
        method: 'POST',
        data: {
            phone
        }
    });
};

export const register = (data) => {
    return uni.request({
        url: `${BASE_URL}/register`,
        method: 'POST',
        data
    });
};

export const login = (data) => {
    return uni.request({
        url: `${BASE_URL}/login`,
        method: 'POST',
        data
    });
};

export const getMyInfo = () => {
    return uni.request({
        url: `${BASE_URL}/me`,
        method: 'GET',
        header: {
            'Authorization': 'Bearer ' + uni.getStorageSync('token')
        }
    });
};
