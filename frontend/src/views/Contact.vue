<template>
  <div class="contact-page">
    <NavBar />

    <div class="page-container">
      <h1 class="page-title">联系我们</h1>

      <div class="contact-grid">
        <!-- 联系信息卡片 -->
        <div class="card contact-info-card">
          <h2 class="card-title">联系方式</h2>

          <div class="info-item">
            <div class="info-icon">
              <el-icon :size="24"><Location /></el-icon>
            </div>
            <div class="info-content">
              <h4>学院地址</h4>
              <p>北京市海淀区学院路XX号 智慧理学院</p>
            </div>
          </div>

          <div class="info-item">
            <div class="info-icon">
              <el-icon :size="24"><Phone /></el-icon>
            </div>
            <div class="info-content">
              <h4>联系电话</h4>
              <p>办公室：010-XXXXXXXX</p>
              <p>教务办：010-XXXXXXXX</p>
            </div>
          </div>

          <div class="info-item">
            <div class="info-icon">
              <el-icon :size="24"><Message /></el-icon>
            </div>
            <div class="info-content">
              <h4>电子邮箱</h4>
              <p>学院邮箱：contact@lixueyuan.edu.cn</p>
              <p>招生咨询：admissions@lixueyuan.edu.cn</p>
            </div>
          </div>

          <div class="info-item">
            <div class="info-icon">
              <el-icon :size="24"><Clock /></el-icon>
            </div>
            <div class="info-content">
              <h4>办公时间</h4>
              <p>周一至周五：8:00 - 17:30</p>
              <p>周六、周日：休息</p>
            </div>
          </div>
        </div>

        <!-- 地图区域 -->
        <div class="card map-card">
          <h2 class="card-title">学院位置</h2>
          <div class="map-container">
            <iframe
              src="https://map.baidu.com"
              width="100%"
              height="100%"
              frameborder="0"
              style="border:0; border-radius: 8px;"
              allowfullscreen
              loading="lazy"
              referrerpolicy="no-referrer-when-downgrade"
              title="学院地图"
            ></iframe>
          </div>
        </div>
      </div>
    </div>

    <Footer />
  </div>
</template>

<script setup>
import NavBar from '../components/NavBar.vue'
import Footer from '../components/Footer.vue'
</script>

<style scoped>
.contact-page {
  min-height: 100vh;
  display: flex;
  flex-direction: column;
}

.contact-grid {
  display: grid;
  grid-template-columns: 1fr 1fr;
  gap: 24px;
}

.card-title {
  font-size: 20px;
  font-weight: 600;
  color: #303133;
  margin-bottom: 24px;
  padding-bottom: 12px;
  border-bottom: 2px solid #1a73e8;
}

.contact-info-card {
  display: flex;
  flex-direction: column;
  gap: 0;
}

.info-item {
  display: flex;
  gap: 16px;
  padding: 16px 0;
  border-bottom: 1px solid #f0f0f0;
}

.info-item:last-child {
  border-bottom: none;
}

.info-icon {
  width: 44px;
  height: 44px;
  border-radius: 12px;
  background: #f0f4ff;
  display: flex;
  align-items: center;
  justify-content: center;
  color: #1a73e8;
  flex-shrink: 0;
}

.info-content h4 {
  font-size: 15px;
  font-weight: 600;
  color: #303133;
  margin-bottom: 4px;
}

.info-content p {
  font-size: 14px;
  color: #606266;
  margin: 2px 0;
}

.map-card {
  display: flex;
  flex-direction: column;
}

.map-container {
  flex: 1;
  min-height: 400px;
  border-radius: 8px;
  overflow: hidden;
}
</style>
