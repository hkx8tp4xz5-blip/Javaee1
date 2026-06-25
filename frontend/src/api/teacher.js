import request from './request'

const teacherApi = {
  /**
   * 获取教师列表
   */
  getList() {
    return request.get('/teachers')
  },

  /**
   * 创建教师
   * @param {Object} data - { name, title, avatar, introduction }
   */
  create(data) {
    return request.post('/teachers', data)
  },

  /**
   * 更新教师信息
   * @param {number|string} id
   * @param {Object} data
   */
  update(id, data) {
    return request.put(`/teachers/${id}`, data)
  },

  /**
   * 删除教师
   * @param {number|string} id
   */
  delete(id) {
    return request.delete(`/teachers/${id}`)
  }
}

export default teacherApi
