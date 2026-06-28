<template>
  <footer class="footer">
    <div class="footer-inner">
      <!-- 三栏布局 -->
      <div class="footer-grid">
        <!-- 第一栏: 学院信息 -->
        <div class="footer-col footer-brand-col">
          <div class="footer-logo">
            <svg class="footer-shield" viewBox="0 0 48 48" width="36" height="36" fill="none" xmlns="http://www.w3.org/2000/svg">
              <path
                d="M24 2L6 12V22C6 33.6 13.8 44.4 24 48C34.2 44.4 42 33.6 42 22V12L24 2Z"
                fill="currentColor"
                opacity="0.08"
              />
              <path
                d="M24 2L6 12V22C6 33.6 13.8 44.4 24 48C34.2 44.4 42 33.6 42 22V12L24 2Z"
                stroke="currentColor"
                stroke-width="1.5"
                fill="none"
              />
              <line x1="10" y1="22" x2="38" y2="22" stroke="currentColor" stroke-width="1" opacity="0.3" />
              <line x1="24" y1="8" x2="24" y2="42" stroke="currentColor" stroke-width="1" opacity="0.3" />
              <rect x="20" y="16" width="8" height="10" rx="1" stroke="currentColor" stroke-width="1.2" fill="none" />
              <line x1="20" y1="30" x2="28" y2="30" stroke="currentColor" stroke-width="1.2" stroke-linecap="round" />
              <circle cx="24" cy="7" r="1.5" fill="currentColor" opacity="0.5" />
            </svg>
            <span class="footer-title">智慧理学院</span>
          </div>
          <p class="footer-desc">
            ＂格物致知，明理笃行。＂智慧理学院致力于数理基础研究与交叉学科创新，培育具有科学素养与人文情怀的新时代人才。
          </p>
        </div>

        <!-- 第二栏: 快速链接 -->
        <div class="footer-col">
          <h4 class="footer-heading">快速链接</h4>
          <ul class="footer-links">
            <li><router-link to="/about" class="footer-link">学院概况</router-link></li>
            <li><router-link to="/faculty" class="footer-link">师资队伍</router-link></li>
            <li><router-link to="/news" class="footer-link">通知公告</router-link></li>
            <li><router-link to="/contact" class="footer-link">联系我们</router-link></li>
          </ul>
        </div>

        <!-- 第三栏: 联系方式 -->
        <div class="footer-col">
          <h4 class="footer-heading">联系方式</h4>
          <ul class="footer-contact">
            <li class="contact-item">
              <svg width="15" height="15" viewBox="0 0 24 24" fill="none" stroke="currentColor" stroke-width="1.5" stroke-linecap="round" stroke-linejoin="round">
                <path d="M21 10c0 7-9 13-9 13s-9-6-9-13a9 9 0 0 1 18 0z" />
                <circle cx="12" cy="10" r="3" />
              </svg>
              <span>北京市海淀区学院路XX号</span>
            </li>
            <li class="contact-item">
              <svg width="15" height="15" viewBox="0 0 24 24" fill="none" stroke="currentColor" stroke-width="1.5" stroke-linecap="round" stroke-linejoin="round">
                <path d="M22 16.92v3a2 2 0 0 1-2.18 2 19.79 19.79 0 0 1-8.63-3.07 19.5 19.5 0 0 1-6-6 19.79 19.79 0 0 1-3.07-8.67A2 2 0 0 1 4.11 2h3a2 2 0 0 1 2 1.72 12.84 12.84 0 0 0 .7 2.81 2 2 0 0 1-.45 2.11L8.09 9.91a16 16 0 0 0 6 6l1.27-1.27a2 2 0 0 1 2.11-.45 12.84 12.84 0 0 0 2.81.7A2 2 0 0 1 22 16.92z" />
              </svg>
              <span>010-XXXXXXXX</span>
            </li>
            <li class="contact-item">
              <svg width="15" height="15" viewBox="0 0 24 24" fill="none" stroke="currentColor" stroke-width="1.5" stroke-linecap="round" stroke-linejoin="round">
                <path d="M4 4h16c1.1 0 2 .9 2 2v12c0 1.1-.9 2-2 2H4c-1.1 0-2-.9-2-2V6c0-1.1.9-2 2-2z" />
                <polyline points="22,6 12,13 2,6" />
              </svg>
              <span>contact@lixueyuan.edu.cn</span>
            </li>
            <li class="contact-item">
              <svg width="15" height="15" viewBox="0 0 24 24" fill="none" stroke="currentColor" stroke-width="1.5" stroke-linecap="round" stroke-linejoin="round">
                <rect x="2" y="3" width="20" height="14" rx="2" ry="2" />
                <line x1="8" y1="21" x2="16" y2="21" />
                <line x1="12" y1="17" x2="12" y2="21" />
              </svg>
              <span>邮编: 100000</span>
            </li>
          </ul>
        </div>
      </div>

      <!-- 版权信息 -->
      <div class="footer-bottom">
        <p>&copy; 2024 智慧理学院 版权所有 &nbsp;|&nbsp; 京ICP备XXXXXXXX号</p>
      </div>
    </div>
  </footer>
</template>

<script setup>
</script>

<style scoped>
/* ========================================================
   Footer — 深蓝渐变 · 学术质感
   ======================================================== */

.footer {
  background: linear-gradient(160deg, #0d1a3a 0%, #0d47a1 100%);
  color: rgba(255, 255, 255, 0.90);
  position: relative;
  overflow: hidden;
}

/* 顶部微光装饰线 */
.footer::before {
  content: '';
  position: absolute;
  top: 0;
  left: 0;
  right: 0;
  height: 1px;
  background: linear-gradient(
    90deg,
    transparent 0%,
    rgba(212, 168, 67, 0.30) 30%,
    rgba(212, 168, 67, 0.50) 50%,
    rgba(212, 168, 67, 0.30) 70%,
    transparent 100%
  );
}

.footer-inner {
  max-width: var(--content-max-width, 1200px);
  margin: 0 auto;
  padding: 56px 24px 0;
}

/* ---------- 三栏网格 ---------- */
.footer-grid {
  display: grid;
  grid-template-columns: 1.6fr 1fr 1.3fr;
  gap: 48px;
  padding-bottom: 40px;
}

/* ---------- 第一栏: Logo + 简介 ---------- */
.footer-logo {
  display: flex;
  align-items: center;
  gap: 10px;
  margin-bottom: 16px;
}

.footer-shield {
  flex-shrink: 0;
  color: rgba(255, 255, 255, 0.85);
}

.footer-title {
  font-family: var(--font-display, 'Noto Serif SC', serif);
  font-size: 1.375rem;
  font-weight: 700;
  color: #fff;
  letter-spacing: 0.05em;
}

.footer-desc {
  font-size: 0.875rem;
  line-height: 1.8;
  color: rgba(255, 255, 255, 0.60);
  max-width: 360px;
}

/* ---------- 栏目标题 ---------- */
.footer-heading {
  font-family: var(--font-display, 'Noto Serif SC', serif);
  font-size: 1rem;
  font-weight: 600;
  color: #fff;
  margin-bottom: 20px;
  letter-spacing: 0.03em;
  position: relative;
  padding-bottom: 12px;
}

.footer-heading::after {
  content: '';
  position: absolute;
  bottom: 0;
  left: 0;
  width: 28px;
  height: 2px;
  background: var(--accent-gold, #d4a843);
  border-radius: 2px;
}

/* ---------- 链接列表 ---------- */
.footer-links {
  list-style: none;
  display: flex;
  flex-direction: column;
  gap: 12px;
}

.footer-link {
  display: inline-block;
  font-size: 0.875rem;
  color: rgba(255, 255, 255, 0.65);
  text-decoration: none;
  transition: color var(--transition-fast);
  position: relative;
  padding-bottom: 2px;
}

/* 下划线展开动画 */
.footer-link::after {
  content: '';
  position: absolute;
  bottom: 0;
  left: 0;
  width: 0;
  height: 1px;
  background: var(--accent-gold, #d4a843);
  transition: width var(--transition-base);
}

.footer-link:hover {
  color: #fff;
}

.footer-link:hover::after {
  width: 100%;
}

/* ---------- 联系方式 ---------- */
.footer-contact {
  list-style: none;
  display: flex;
  flex-direction: column;
  gap: 14px;
}

.contact-item {
  display: flex;
  align-items: center;
  gap: 10px;
  font-size: 0.875rem;
  color: rgba(255, 255, 255, 0.65);
  line-height: 1.5;
}

.contact-item svg {
  flex-shrink: 0;
  opacity: 0.7;
  color: var(--accent-gold, #d4a843);
}

.contact-item span {
  flex: 1;
}

/* ---------- 版权信息 ---------- */
.footer-bottom {
  border-top: 1px solid rgba(255, 255, 255, 0.08);
  padding: 18px 0;
  text-align: center;
  font-size: 0.8125rem;
  color: rgba(255, 255, 255, 0.40);
  letter-spacing: 0.3px;
}

.footer-bottom p {
  margin: 0;
}

/* ========================================================
   响应式
   ======================================================== */
@media (max-width: 768px) {
  .footer-inner {
    padding: 40px 20px 0;
  }

  .footer-grid {
    grid-template-columns: 1fr;
    gap: 32px;
  }

  .footer-desc {
    max-width: 100%;
  }
}

@media (max-width: 480px) {
  .footer-inner {
    padding: 32px 16px 0;
  }

  .footer-grid {
    gap: 28px;
  }

  .footer-title {
    font-size: 1.125rem;
  }
}
</style>
