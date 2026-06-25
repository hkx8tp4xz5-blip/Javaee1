import request from './request'

const userApi = {
  /**
   * 用户登录
   * @param {Object} data - { username, password }
   */
  login(data) {
    return request.post('/login', data)
  }
}

export default userApi
