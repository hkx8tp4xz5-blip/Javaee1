<template>
  <div class="banner-wrapper">
    <el-carousel
      :interval="5000"
      arrow="always"
      height="420px"
      indicator-position="dots"
    >
      <!-- 轮播项 1: 学院风采 -->
      <el-carousel-item>
        <div class="banner-slide slide-1">
          <div class="banner-content">
            <h1 class="banner-title">智慧理院 · 焕新启航</h1>
            <p class="banner-subtitle">探索科学真理，培养创新人才，服务国家发展</p>
            <el-button type="primary" size="large" round @click="$router.push('/about')">
              了解更多
              <el-icon class="el-icon--right"><ArrowRight /></el-icon>
            </el-button>
          </div>
        </div>
      </el-carousel-item>

      <!-- 轮播项 2: 师资力量 -->
      <el-carousel-item>
        <div class="banner-slide slide-2">
          <div class="banner-content">
            <h1 class="banner-title">汇聚一流师资</h1>
            <p class="banner-subtitle">院士领衔，国家级教学团队，高水平科研平台</p>
            <el-button type="primary" size="large" round @click="$router.push('/faculty')">
              查看师资
              <el-icon class="el-icon--right"><ArrowRight /></el-icon>
            </el-button>
          </div>
        </div>
      </el-carousel-item>

      <!-- 轮播项 3: 学术科研 -->
      <el-carousel-item>
        <div class="banner-slide slide-3">
          <div class="banner-content">
            <h1 class="banner-title">前沿学术动态</h1>
            <p class="banner-subtitle">第一时间掌握学院最新通知与学术活动</p>
            <el-button type="primary" size="large" round @click="$router.push('/news')">
              查看公告
              <el-icon class="el-icon--right"><ArrowRight /></el-icon>
            </el-button>
          </div>
        </div>
      </el-carousel-item>
    </el-carousel>
  </div>
</template>

<script setup>
</script>

<style scoped>
.banner-wrapper {
  width: 100%;
}

.banner-slide {
  width: 100%;
  height: 100%;
  display: flex;
  align-items: center;
  justify-content: center;
}

/* 渐变背景：科技蓝风格 */
.slide-1 {
  background: linear-gradient(135deg, #1a73e8 0%, #4a9eff 50%, #6db3ff 100%);
}

.slide-2 {
  background: linear-gradient(135deg, #1557b0 0%, #1a73e8 50%, #4a9eff 100%);
}

.slide-3 {
  background: linear-gradient(135deg, #0d47a1 0%, #1a73e8 50%, #5ba3ff 100%);
}

.banner-content {
  text-align: center;
  color: #fff;
  padding: 0 20px;
}

.banner-title {
  font-size: 42px;
  font-weight: 700;
  margin-bottom: 16px;
  text-shadow: 0 2px 8px rgba(0, 0, 0, 0.15);
  letter-spacing: 2px;
}

.banner-subtitle {
  font-size: 18px;
  opacity: 0.9;
  margin-bottom: 32px;
  letter-spacing: 1px;
}
</style>
