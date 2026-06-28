<template>
  <div class="banner-wrapper">
    <el-carousel
      :interval="5000"
      arrow="never"
      height="500px"
      :indicator-position="'none'"
    >
      <!-- 轮播项 1: 学院风采 -->
      <el-carousel-item>
        <div class="banner-slide slide-1">
          <!-- 浮动几何装饰 -->
          <div class="deco-circle deco-1"></div>
          <div class="deco-triangle deco-2"></div>
          <div class="deco-hexagon deco-3"></div>
          <div class="deco-circle deco-4"></div>
          <div class="deco-dots deco-5"></div>

          <div class="banner-content">
            <div class="banner-left-bar"></div>
            <div class="banner-text">
              <h1 class="banner-title">智慧理院 &middot; 焕新启航</h1>
              <p class="banner-subtitle">探索科学真理，培养创新人才，服务国家发展</p>
              <el-button type="primary" size="large" round @click="$router.push('/about')">
                了解更多
                <el-icon class="el-icon--right"><ArrowRight /></el-icon>
              </el-button>
            </div>
          </div>
        </div>
      </el-carousel-item>

      <!-- 轮播项 2: 师资力量 -->
      <el-carousel-item>
        <div class="banner-slide slide-2">
          <div class="deco-circle deco-1"></div>
          <div class="deco-triangle deco-3"></div>
          <div class="deco-hexagon deco-2"></div>
          <div class="deco-circle deco-4"></div>
          <div class="deco-ring deco-5"></div>

          <div class="banner-content">
            <div class="banner-left-bar"></div>
            <div class="banner-text">
              <h1 class="banner-title">汇聚一流师资</h1>
              <p class="banner-subtitle">院士领衔，国家级教学团队，高水平科研平台</p>
              <el-button type="primary" size="large" round @click="$router.push('/faculty')">
                查看师资
                <el-icon class="el-icon--right"><ArrowRight /></el-icon>
              </el-button>
            </div>
          </div>
        </div>
      </el-carousel-item>

      <!-- 轮播项 3: 学术科研 -->
      <el-carousel-item>
        <div class="banner-slide slide-3">
          <div class="deco-hexagon deco-1"></div>
          <div class="deco-circle deco-2"></div>
          <div class="deco-triangle deco-3"></div>
          <div class="deco-ring deco-4"></div>
          <div class="deco-dots deco-5"></div>

          <div class="banner-content">
            <div class="banner-left-bar"></div>
            <div class="banner-text">
              <h1 class="banner-title">前沿学术动态</h1>
              <p class="banner-subtitle">第一时间掌握学院最新通知与学术活动</p>
              <el-button type="primary" size="large" round @click="$router.push('/news')">
                查看公告
                <el-icon class="el-icon--right"><ArrowRight /></el-icon>
              </el-button>
            </div>
          </div>
        </div>
      </el-carousel-item>
    </el-carousel>

    <!-- 自定义指示器 -->
    <div class="custom-indicators">
      <span
        v-for="(_, idx) in 3"
        :key="idx"
        class="indicator-dot"
        :class="{ active: activeSlide === idx }"
        @click="activeSlide = idx"
      ></span>
    </div>
  </div>
</template>

<script setup>
import { ref, onMounted, onUnmounted } from 'vue'

const activeSlide = ref(0)
let carouselTimer = null

onMounted(() => {
  startAutoPlay()
})

onUnmounted(() => {
  clearInterval(carouselTimer)
})

function startAutoPlay() {
  carouselTimer = setInterval(() => {
    activeSlide.value = (activeSlide.value + 1) % 3
  }, 5000)
}
</script>

<style scoped>
.banner-wrapper {
  width: 100vw;
  height: 500px;
  position: relative;
  overflow: hidden;
  margin-left: calc(-50vw + 50%);
}

/* 所有轮播项统一重置指示器 */
:deep(.el-carousel__container) {
  height: 500px !important;
}

:deep(.el-carousel__indicators) {
  display: none !important;
}

/* --- 每一帧 --- */
.banner-slide {
  width: 100%;
  height: 100%;
  display: flex;
  align-items: center;
  justify-content: center;
  position: relative;
  overflow: hidden;
}

/* ---- 渐变背景 ---- */
.slide-1 {
  background: linear-gradient(135deg, #0d1a3a 0%, #0d47a1 50%, #1a73e8 100%);
}

.slide-2 {
  background: linear-gradient(135deg, #0a1640 0%, #0f3b7a 50%, #2563eb 100%);
}

.slide-3 {
  background: linear-gradient(135deg, #0d1a3a 0%, #1a3a6a 50%, #1a73e8 100%);
}

/* ============================================================
   浮动几何装饰元素
   ============================================================ */

/* --- 圆形 --- */
.deco-circle {
  position: absolute;
  border-radius: 50%;
  opacity: 0.10;
}

.deco-1 {
  width: 240px;
  height: 240px;
  background: radial-gradient(circle, rgba(255,255,255,0.3), transparent 70%);
  top: -60px;
  right: 10%;
  animation: floatCircle 8s ease-in-out infinite;
}

.deco-4 {
  width: 120px;
  height: 120px;
  background: radial-gradient(circle, rgba(255,255,255,0.15), transparent 70%);
  bottom: 10%;
  left: 8%;
  animation: floatCircle 6s ease-in-out infinite reverse;
}

/* --- 三角形 (用 border) --- */
.deco-triangle {
  position: absolute;
  width: 0;
  height: 0;
  border-left: 40px solid transparent;
  border-right: 40px solid transparent;
  border-bottom: 70px solid rgba(255,255,255,0.08);
  opacity: 0.6;
}

.deco-2 {
  top: 18%;
  left: 6%;
  animation: floatTriangle 7s ease-in-out infinite;
}

.deco-3 {
  bottom: 20%;
  right: 6%;
  animation: floatTriangle 9s ease-in-out infinite reverse;
}

/* --- 六边形 (clip-path) --- */
.deco-hexagon {
  position: absolute;
  width: 80px;
  height: 92px;
  background: rgba(255,255,255,0.06);
  clip-path: polygon(50% 0%, 100% 25%, 100% 75%, 50% 100%, 0% 75%, 0% 25%);
  opacity: 0.5;
}

.deco-3 .deco-hexagon.deco-1 {
  top: 12%;
  left: 20%;
  width: 60px;
  height: 69px;
  animation: floatHexagon 10s ease-in-out infinite;
}

.slide-1 .deco-hexagon.deco-3 {
  top: 12%;
  left: 20%;
}

.slide-2 .deco-hexagon.deco-2 {
  top: 65%;
  left: 75%;
  width: 100px;
  height: 115px;
  animation: floatHexagon 12s ease-in-out infinite reverse;
}

.slide-3 .deco-hexagon.deco-1 {
  top: 15%;
  left: 15%;
  width: 90px;
  height: 104px;
  animation: floatHexagon 11s ease-in-out infinite;
}

/* --- 环形 (border-ring) --- */
.deco-ring {
  position: absolute;
  border: 2px solid rgba(255,255,255,0.08);
  border-radius: 50%;
  opacity: 0.5;
}

.slide-2 .deco-ring.deco-5 {
  width: 180px;
  height: 180px;
  bottom: 5%;
  right: 20%;
  animation: floatCircle 9s ease-in-out infinite;
}

.slide-3 .deco-ring.deco-4 {
  width: 140px;
  height: 140px;
  bottom: 15%;
  left: 25%;
  animation: floatCircle 7s ease-in-out infinite reverse;
}

/* --- 点阵装饰 --- */
.deco-dots {
  position: absolute;
  width: 120px;
  height: 120px;
  background-image: radial-gradient(rgba(255,255,255,0.10) 2px, transparent 2px);
  background-size: 16px 16px;
  opacity: 0.4;
}

.slide-1 .deco-dots.deco-5 {
  bottom: 8%;
  right: 8%;
  animation: floatDots 8s ease-in-out infinite;
}

.slide-3 .deco-dots.deco-5 {
  top: 8%;
  right: 8%;
  animation: floatDots 8s ease-in-out infinite reverse;
}

/* ============================================================
   动画关键帧
   ============================================================ */
@keyframes floatCircle {
  0%, 100% { transform: translate(0, 0) scale(1); }
  33% { transform: translate(12px, -16px) scale(1.05); }
  66% { transform: translate(-8px, 12px) scale(0.95); }
}

@keyframes floatTriangle {
  0%, 100% { transform: translate(0, 0) rotate(0deg); }
  50% { transform: translate(20px, -20px) rotate(15deg); }
}

@keyframes floatHexagon {
  0%, 100% { transform: translate(0, 0) rotate(0deg); }
  50% { transform: translate(-15px, 20px) rotate(30deg); }
}

@keyframes floatDots {
  0%, 100% { transform: translate(0, 0); }
  50% { transform: translate(10px, -10px); }
}

/* ============================================================
   内容区域
   ============================================================ */
.banner-content {
  display: flex;
  align-items: center;
  gap: 24px;
  z-index: 2;
  position: relative;
}

.banner-left-bar {
  width: 4px;
  height: 90px;
  background: linear-gradient(to bottom, #d4a843, rgba(212, 168, 67, 0.3));
  border-radius: 4px;
  flex-shrink: 0;
}

.banner-text {
  text-align: left;
}

.banner-title {
  font-family: var(--font-display);
  font-size: 48px;
  font-weight: 700;
  color: #fff;
  margin-bottom: 16px;
  letter-spacing: 4px;
  text-shadow: 0 2px 12px rgba(0, 0, 0, 0.20);
}

.banner-subtitle {
  font-family: var(--font-body);
  font-size: 18px;
  color: rgba(255, 255, 255, 0.85);
  margin-bottom: 32px;
  letter-spacing: 1px;
  line-height: 1.6;
}

/* --- 自定义指示器 (右下) --- */
.custom-indicators {
  position: absolute;
  bottom: 24px;
  right: 32px;
  display: flex;
  gap: 10px;
  z-index: 10;
}

.indicator-dot {
  width: 10px;
  height: 10px;
  border-radius: 50%;
  background: rgba(255, 255, 255, 0.35);
  cursor: pointer;
  transition: all var(--transition-base);
  border: 1px solid rgba(255, 255, 255, 0.15);
}

.indicator-dot.active {
  width: 28px;
  border-radius: 12px;
  background: #fff;
  border-color: #fff;
}

.indicator-dot:hover {
  background: rgba(255, 255, 255, 0.6);
}

/* --- 响应式 --- */
@media (max-width: 768px) {
  .banner-wrapper {
    height: 380px;
  }
  :deep(.el-carousel__container) {
    height: 380px !important;
  }
  .banner-title {
    font-size: 32px;
    letter-spacing: 2px;
  }
  .banner-subtitle {
    font-size: 15px;
  }
  .banner-content {
    padding: 0 20px;
  }
}
</style>
