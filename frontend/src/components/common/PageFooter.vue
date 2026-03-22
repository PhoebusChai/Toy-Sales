<template>
  <footer class="page-footer">
    <div class="container">
      <div class="footer-content">
        <!-- 关于我们 -->
        <div class="footer-section">
          <h3>
            <Gift :size="20" />
            关于我们
          </h3>
          <p>玩具销售系统致力于为儿童提供优质、安全的玩具产品，让每一个孩子都能拥有快乐的童年时光。</p>
          <div class="company-info">
            <div class="info-item">
              <Building2 :size="14" />
              <span>玩具商城有限公司</span>
            </div>
            <div class="info-item">
              <MapPin :size="14" />
              <span>中国 · 北京</span>
            </div>
          </div>
        </div>

        <!-- 帮助中心 -->
        <div class="footer-section">
          <h3>
            <HelpCircle :size="20" />
            帮助中心
          </h3>
          <ul>
            <li>
              <ChevronRight :size="14" />
              <a href="#">购物指南</a>
            </li>
            <li>
              <ChevronRight :size="14" />
              <a href="#">配送方式</a>
            </li>
            <li>
              <ChevronRight :size="14" />
              <a href="#">支付方式</a>
            </li>
            <li>
              <ChevronRight :size="14" />
              <a href="#">售后服务</a>
            </li>
            <li>
              <ChevronRight :size="14" />
              <a href="#">常见问题</a>
            </li>
          </ul>
        </div>

        <!-- 联系我们 -->
        <div class="footer-section">
          <h3>
            <Phone :size="20" />
            联系我们
          </h3>
          <ul>
            <li>
              <Phone :size="14" />
              <span>客服电话: 400-888-8888</span>
            </li>
            <li>
              <Clock :size="14" />
              <span>工作时间: 9:00 - 18:00</span>
            </li>
            <li>
              <Mail :size="14" />
              <span>邮箱: service@toysales.com</span>
            </li>
            <li>
              <MessageCircle :size="14" />
              <span>在线客服</span>
            </li>
          </ul>
        </div>

        <!-- 关注我们 -->
        <div class="footer-section">
          <h3>
            <Share2 :size="20" />
            关注我们
          </h3>
          <div class="social-links">
            <div class="social-item">
              <div class="social-icon wechat">
                <MessageSquare :size="20" />
              </div>
              <span>微信公众号</span>
            </div>
            <div class="social-item">
              <div class="social-icon weibo">
                <Hash :size="20" />
              </div>
              <span>官方微博</span>
            </div>
          </div>
          <div class="qr-code-tip">
            <Smartphone :size="14" />
            <span>扫码关注获取更多优惠</span>
          </div>
        </div>
      </div>

      <!-- 底部版权信息 -->
      <div class="footer-bottom">
        <div class="footer-links">
          <a href="#">
            <Shield :size="14" />
            隐私政策
          </a>
          <span class="divider">|</span>
          <a href="#">
            <FileText :size="14" />
            使用条款
          </a>
          <span class="divider">|</span>
          <a href="#">
            <Award :size="14" />
            品质保证
          </a>
          <span class="divider">|</span>
          <a href="#">
            <TrendingUp :size="14" />
            加入我们
          </a>
        </div>
        <p class="copyright">
          <Copyright :size="14" />
          2025 玩具销售系统. All rights reserved.
        </p>
      </div>
    </div>
  </footer>
</template>

<script setup>
import {
  Gift,
  Building2,
  MapPin,
  HelpCircle,
  ChevronRight,
  Phone,
  Clock,
  Mail,
  MessageCircle,
  Share2,
  MessageSquare,
  Hash,
  Smartphone,
  Shield,
  FileText,
  Award,
  TrendingUp,
  Copyright
} from 'lucide-vue-next'
</script>

<style lang="scss" scoped>
.page-footer {
  background: linear-gradient(135deg, #2c2c2c 0%, #1a1a1a 100%);
  color: #fff;
  padding: 60px 0 20px;
  margin-top: 80px;

  .container {
    max-width: 1200px;
    margin: 0 auto;
    padding: 0 20px;
  }

  .footer-content {
    display: grid;
    grid-template-columns: repeat(4, 1fr);
    gap: 60px;
    margin-bottom: 40px;

    .footer-section {
      h3 {
        font-size: 18px;
        margin-bottom: 20px;
        font-weight: 600;
        display: flex;
        align-items: center;
        gap: 8px;
        color: #fff;

        svg {
          color: #ff6b35;
        }
      }

      p {
        font-size: 14px;
        color: rgba(255, 255, 255, 0.7);
        line-height: 1.8;
        margin-bottom: 16px;
      }

      .company-info {
        display: flex;
        flex-direction: column;
        gap: 8px;
        margin-top: 16px;

        .info-item {
          display: flex;
          align-items: center;
          gap: 8px;
          font-size: 13px;
          color: rgba(255, 255, 255, 0.6);

          svg {
            color: #f7931e;
          }
        }
      }

      ul {
        list-style: none;

        li {
          margin-bottom: 12px;
          font-size: 14px;
          color: rgba(255, 255, 255, 0.7);
          display: flex;
          align-items: center;
          gap: 8px;
          transition: all 0.3s;

          svg {
            color: #ff6b35;
            transition: transform 0.3s;
          }

          &:hover {
            color: #fff;
            transform: translateX(4px);

            svg {
              transform: translateX(2px);
            }
          }

          a {
            color: rgba(255, 255, 255, 0.7);
            text-decoration: none;
            transition: color 0.3s;

            &:hover {
              color: #ff6b35;
            }
          }
        }
      }

      .social-links {
        display: flex;
        gap: 24px;
        margin-bottom: 16px;

        .social-item {
          display: flex;
          flex-direction: column;
          align-items: center;
          gap: 8px;
          cursor: pointer;
          transition: all 0.3s;

          &:hover {
            transform: translateY(-4px);

            .social-icon {
              box-shadow: 0 6px 16px rgba(255, 107, 53, 0.4);

              &.wechat {
                background: linear-gradient(135deg, #52c41a, #73d13d);
              }

              &.weibo {
                background: linear-gradient(135deg, #ff6b35, #ff4d4f);
              }
            }
          }

          .social-icon {
            width: 48px;
            height: 48px;
            border-radius: 12px;
            display: flex;
            align-items: center;
            justify-content: center;
            color: #fff;
            transition: all 0.3s;

            &.wechat {
              background: linear-gradient(135deg, #52c41a 0%, #52c41a 100%);
            }

            &.weibo {
              background: linear-gradient(135deg, #ff6b35 0%, #f7931e 100%);
            }
          }

          span {
            font-size: 12px;
            color: rgba(255, 255, 255, 0.6);
            transition: color 0.3s;
          }
        }
      }

      .qr-code-tip {
        display: flex;
        align-items: center;
        gap: 6px;
        font-size: 12px;
        color: rgba(255, 255, 255, 0.5);
        margin-top: 8px;

        svg {
          color: #f7931e;
        }
      }
    }
  }

  .footer-bottom {
    border-top: 1px solid rgba(255, 255, 255, 0.1);
    padding-top: 24px;

    .footer-links {
      display: flex;
      align-items: center;
      justify-content: center;
      gap: 16px;
      margin-bottom: 16px;
      flex-wrap: wrap;

      a {
        display: flex;
        align-items: center;
        gap: 4px;
        font-size: 13px;
        color: rgba(255, 255, 255, 0.6);
        text-decoration: none;
        transition: all 0.3s;

        svg {
          color: #f7931e;
        }

        &:hover {
          color: #ff6b35;

          svg {
            color: #ff6b35;
          }
        }
      }

      .divider {
        color: rgba(255, 255, 255, 0.3);
      }
    }

    .copyright {
      text-align: center;
      font-size: 13px;
      color: rgba(255, 255, 255, 0.5);
      display: flex;
      align-items: center;
      justify-content: center;
      gap: 6px;

      svg {
        color: #ff6b35;
      }
    }
  }
}

@media screen and (max-width: 1024px) {
  .footer-content {
    grid-template-columns: repeat(2, 1fr) !important;
    gap: 40px !important;
  }
}

@media screen and (max-width: 768px) {
  .page-footer {
    padding: 40px 0 20px;
    margin-top: 60px;
  }

  .footer-content {
    grid-template-columns: 1fr !important;
    gap: 32px !important;
  }

  .footer-links {
    font-size: 12px !important;
  }
}
</style>
