import request from './request'

const aboutApi = {
  /**
   * 获取学院简介
   */
  get() {
    return request.get('/about')
  },

  /**
   * 更新学院简介
   * @param {Object} data - { content }
   */
  update(data) {
    return request.put('/about', data)
  }
}

export default aboutApi
