<template>
  <div class="contact-page">
    <NavBar />

    <!-- 顶部Banner -->
    <div class="contact-banner">
      <div class="banner-bg"></div>
      <div class="banner-content fade-in">
        <h1 class="banner-title">联系我们</h1>
        <div class="banner-line"></div>
        <p class="banner-subtitle">欢迎来电来函咨询</p>
      </div>
    </div>

    <!-- 三栏信息卡片 -->
    <div class="page-container">
      <div class="info-cards-grid">
        <div class="info-card card fade-in delay-1">
          <div class="info-icon-wrapper address-icon">
            <el-icon :size="28"><Location /></el-icon>
          </div>
          <h3 class="info-card-title">学院地址</h3>
          <p class="info-card-text">北京市海淀区学院路XX号<br />智慧理学院</p>
        </div>

        <div class="info-card card fade-in delay-2">
          <div class="info-icon-wrapper phone-icon">
            <el-icon :size="28"><Phone /></el-icon>
          </div>
          <h3 class="info-card-title">联系电话</h3>
          <p class="info-card-text">
            办公室：010-XXXXXXXX<br />
            教务办：010-XXXXXXXX
          </p>
        </div>

        <div class="info-card card fade-in delay-3">
          <div class="info-icon-wrapper email-icon">
            <el-icon :size="28"><Message /></el-icon>
          </div>
          <h3 class="info-card-title">电子邮箱</h3>
          <p class="info-card-text">
            学院邮箱：contact@lixueyuan.edu.cn<br />
            招生咨询：admissions@lixueyuan.edu.cn
          </p>
        </div>
      </div>

      <!-- 地图 + 详细联系信息 -->
      <div class="contact-detail-grid slide-up">
        <!-- 地图 -->
        <div class="map-card card">
          <h3 class="section-card-title">学院位置</h3>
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

        <!-- 详细联系信息 -->
        <div class="contact-detail-card card">
          <h3 class="section-card-title">详细信息</h3>
          <div class="detail-list">
            <div class="detail-item">
              <div class="detail-icon address-icon">
                <el-icon :size="20"><Location /></el-icon>
              </div>
              <div class="detail-content">
                <h4>地址</h4>
                <p>北京市海淀区学院路XX号 智慧理学院</p>
              </div>
            </div>
            <div class="detail-item">
              <div class="detail-icon phone-icon">
                <el-icon :size="20"><Phone /></el-icon>
              </div>
              <div class="detail-content">
                <h4>电话</h4>
                <p>办公室：010-XXXXXXXX</p>
                <p>教务办：010-XXXXXXXX</p>
              </div>
            </div>
            <div class="detail-item">
              <div class="detail-icon email-icon">
                <el-icon :size="20"><Message /></el-icon>
              </div>
              <div class="detail-content">
                <h4>邮箱</h4>
                <p>学院邮箱：contact@lixueyuan.edu.cn</p>
                <p>招生咨询：admissions@lixueyuan.edu.cn</p>
              </div>
            </div>
            <div class="detail-item">
              <div class="detail-icon time-icon">
                <el-icon :size="20"><Clock /></el-icon>
              </div>
              <div class="detail-content">
                <h4>办公时间</h4>
                <p>周一至周五：8:00 - 17:30</p>
                <p>周六、周日：休息</p>
              </div>
            </div>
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

/* ========== Banner ========== */
.contact-banner {
  position: relative;
  height: 300px;
  display: flex;
  align-items: center;
  justify-content: center;
  overflow: hidden;
}

.banner-bg {
  position: absolute;
  inset: 0;
  background: linear-gradient(135deg, var(--primary-deeper, #0a2a5c) 0%, var(--primary-dark) 40%, var(--primary) 100%);
  z-index: 0;
}

.banner-bg::before {
  content: '';
  position: absolute;
  inset: 0;
  background-image:
    radial-gradient(circle at 20% 50%, rgba(255, 255, 255, 0.04) 0%, transparent 50%),
    radial-gradient(circle at 80% 20%, rgba(212, 168, 67, 0.06) 0%, transparent 40%),
    radial-gradient(circle at 50% 80%, rgba(255, 255, 255, 0.03) 0%, transparent 40%);
  z-index: 1;
}

.banner-bg::after {
  content: '';
  position: absolute;
  inset: 0;
  background-image:
    linear-gradient(rgba(255, 255, 255, 0.03) 1px, transparent 1px),
    linear-gradient(90deg, rgba(255, 255, 255, 0.03) 1px, transparent 1px);
  background-size: 60px 60px;
  z-index: 1;
}

.banner-content {
  position: relative;
  z-index: 2;
  text-align: center;
  color: #fff;
}

.banner-title {
  font-family: var(--font-display);
  font-size: 36px;
  font-weight: 700;
  color: #fff;
  letter-spacing: 0.08em;
  margin-bottom: 16px;
}

.banner-line {
  width: 60px;
  height: 3px;
  background: var(--accent-gold);
  margin: 0 auto 16px;
  border-radius: 3px;
}

.banner-subtitle {
  font-size: 16px;
  color: rgba(255, 255, 255, 0.65);
  letter-spacing: 0.15em;
  font-weight: 300;
}

/* ========== 三栏信息卡片 ========== */
.info-cards-grid {
  display: grid;
  grid-template-columns: repeat(3, 1fr);
  gap: 24px;
  margin-top: -50px;
  position: relative;
  z-index: 3;
  margin-bottom: 40px;
}

.info-card {
  text-align: center;
  padding: 36px 24px;
  border-radius: var(--radius-md);
  background: var(--bg-white);
  transition: all var(--transition-base);
}

.info-card:hover {
  transform: translateY(-4px);
  box-shadow: var(--shadow-lg);
}

.info-icon-wrapper {
  width: 64px;
  height: 64px;
  border-radius: 16px;
  display: flex;
  align-items: center;
  justify-content: center;
  margin: 0 auto 20px;
  transition: all var(--transition-base);
}

.info-card:hover .info-icon-wrapper {
  transform: scale(1.08);
}

.address-icon {
  background: rgba(26, 115, 232, 0.10);
  color: var(--primary);
}

.phone-icon {
  background: rgba(52, 168, 83, 0.10);
  color: #34a853;
}

.email-icon {
  background: rgba(212, 168, 67, 0.12);
  color: var(--accent-gold);
}

.time-icon {
  background: rgba(156, 39, 176, 0.08);
  color: #9c27b0;
}

.info-card-title {
  font-family: var(--font-display);
  font-size: 18px;
  font-weight: 600;
  color: var(--text-primary);
  margin-bottom: 10px;
}

.info-card-text {
  font-size: var(--text-sm);
  color: var(--text-secondary);
  line-height: 1.8;
}

/* ========== 地图 + 详细联系信息 ========== */
.contact-detail-grid {
  display: grid;
  grid-template-columns: 1.2fr 1fr;
  gap: 24px;
  margin-bottom: 48px;
}

.section-card-title {
  font-family: var(--font-display);
  font-size: 18px;
  font-weight: 600;
  color: var(--text-primary);
  margin-bottom: 20px;
  padding-bottom: 12px;
  border-bottom: 2px solid var(--primary-light);
  position: relative;
}

.section-card-title::after {
  content: '';
  position: absolute;
  bottom: -2px;
  left: 0;
  width: 40px;
  height: 2px;
  background: var(--primary);
  border-radius: 2px;
}

.map-card {
  display: flex;
  flex-direction: column;
  padding: 24px;
}

.map-container {
  flex: 1;
  min-height: 350px;
  border-radius: var(--radius-sm);
  overflow: hidden;
}

.contact-detail-card {
  padding: 24px;
}

.detail-list {
  display: flex;
  flex-direction: column;
  gap: 0;
}

.detail-item {
  display: flex;
  gap: 16px;
  padding: 16px 0;
  border-bottom: 1px solid var(--border-light);
}

.detail-item:last-child {
  border-bottom: none;
}

.detail-icon {
  width: 40px;
  height: 40px;
  border-radius: 10px;
  display: flex;
  align-items: center;
  justify-content: center;
  flex-shrink: 0;
}

.detail-content h4 {
  font-size: 14px;
  font-weight: 600;
  color: var(--text-primary);
  margin-bottom: 4px;
}

.detail-content p {
  font-size: var(--text-sm);
  color: var(--text-secondary);
  margin: 2px 0;
  line-height: 1.5;
}

/* ========== 响应式 ========== */
@media (max-width: 768px) {
  .contact-banner {
    height: 220px;
  }

  .banner-title {
    font-size: 28px;
  }

  .info-cards-grid {
    grid-template-columns: 1fr;
    margin-top: -40px;
    gap: 16px;
    padding: 0 16px;
  }

  .contact-detail-grid {
    grid-template-columns: 1fr;
    padding: 0 16px;
  }

  .map-container {
    min-height: 280px;
  }
}

@media (max-width: 480px) {
  .contact-banner {
    height: 180px;
  }

  .banner-title {
    font-size: 24px;
  }

  .info-cards-grid {
    margin-top: -30px;
  }

  .info-card {
    padding: 24px 16px;
  }
}
</style>
