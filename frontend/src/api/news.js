import request from './request'

const newsApi = {
  /**
   * 获取新闻列表（分页）
   * @param {Object} params - 查询参数 { page, pageSize, category, keyword }
   */
  getList(params) {
    return request.get('/news', { params })
  },

  /**
   * 根据ID获取新闻详情
   * @param {number|string} id
   */
  getById(id) {
    return request.get(`/news/${id}`)
  },

  /**
   * 获取最新新闻
   * @param {number} limit - 条数，默认5
   */
  getLatest(limit = 5) {
    return request.get('/news', { params: { page: 1, size: limit, latest: 'true' } })
  },

  /**
   * 创建新闻
   * @param {Object} data - { title, summary, content, category }
   */
  create(data) {
    return request.post('/news', data)
  },

  /**
   * 更新新闻
   * @param {number|string} id
   * @param {Object} data
   */
  update(id, data) {
    return request.put(`/news/${id}`, data)
  },

  /**
   * 删除新闻
   * @param {number|string} id
   */
  delete(id) {
    return request.delete(`/news/${id}`)
  }
}

export default newsApi
