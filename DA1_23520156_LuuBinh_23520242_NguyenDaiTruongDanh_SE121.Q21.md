**ĐẠI HỌC QUỐC GIA TP. HỒ CHÍ MINH**

**TRƯỜNG ĐẠI HỌC CÔNG NGHỆ THÔNG TIN**

**KHOA CÔNG NGHỆ PHẦN MỀM**

IMG_256

I

**ĐỒ ÁN 1**

**NỀN TẢNG ĐẶT ĐỒ ĂN TRỰC TUYẾN**

|  |  |  |
| --- | --- | --- |
| **Giảng viên hướng dẫn** | **:** | **Nguyễn Thị Xuân Hương** |
| **Sinh viên thực hiện 1** | **:** | **Lưu Bình** |
| **Mã sinh viên 1** | **:** | **23520156** |
| **Sinh viên thực hiện 2** | **:** | **Nguyễn Đại Trường Danh** |
| **Mã sinh viên 2** | **:** | **23520242** |

**TP. Hồ Chí Minh, 2026**

# LỜI CẢM ƠN

Nhóm thực hiện trân trọng cảm ơn giảng viên hướng dẫn Cô Nguyễn Thị Xuân Hương đã tận tâm định hướng, góp ý và theo dõi xuyên suốt quá trình thực hiện đề tài. Những góp ý về yêu cầu nghiệp vụ, kiến trúc hệ thống, cách tổ chức tài liệu và tiêu chuẩn trình bày đã giúp nhóm hoàn thiện sản phẩm theo hướng nhất quán giữa nhu cầu nghiệp vụ, hiện trạng triển khai và yêu cầu học thuật.

Nhóm cũng cảm ơn các thành viên đã phối hợp trong quá trình phân tích yêu cầu, xây dựng kiến trúc, phát triển ứng dụng backend, web, mobile, kiểm thử và hoàn thiện báo cáo cuối kỳ. Nội dung báo cáo được trình bày theo hướng độc lập, giúp người đọc nắm được mục tiêu, phạm vi, kiến trúc, thiết kế dữ liệu, giao diện, triển khai và kiểm thử của dự án UIT Food - Food Order Platform.

# MỤC LỤC

[LỜI CẢM ƠN 1](#lời-cảm-ơn)

[MỤC LỤC 2](#mục-lục)

[LỜI NÓI ĐẦU 11](#lời-nói-đầu)

[Chương 1. TỔNG QUAN ĐỀ TÀI 13](#chương-1-tổng-quan-đề-tài)

[1.1 Động lực nghiên cứu và lý do chọn đề tài 13](#11-động-lực-nghiên-cứu-và-lý-do-chọn-đề-tài)

[1.2 Khảo sát hiện trạng 14](#12-khảo-sát-hiện-trạng)

[1.3 Đối tượng và phạm vi nghiên cứu 15](#13-đối-tượng-và-phạm-vi-nghiên-cứu)

[Đối tượng 15](#đối-tượng)

[Phạm vi 16](#phạm-vi)

[1.4 Mục tiêu đề tài 17](#14-mục-tiêu-đề-tài)

[Business Objectives 17](#business-objectives)

[Success Metrics 17](#success-metrics)

[1.5 Yêu cầu chức năng hệ thống 18](#15-yêu-cầu-chức-năng-hệ-thống)

[Customer 18](#customer)

[Restaurant Partner 19](#restaurant-partner)

[Shipper 19](#shipper)

[Administrator 19](#administrator)

[1.6 Yêu cầu dữ liệu 20](#16-yêu-cầu-dữ-liệu)

[1.7 Yêu cầu giao diện, phần cứng, phần mềm 21](#17-yêu-cầu-giao-diện-phần-cứng-phần-mềm)

[Giao diện 21](#giao-diện)

[Phần cứng 21](#phần-cứng)

[Phần mềm 21](#phần-mềm)

[1.8 Yêu cầu phi chức năng 22](#18-yêu-cầu-phi-chức-năng)

[Chương 2. CƠ SỞ LÝ THUYẾT 24](#chương-2-cơ-sở-lý-thuyết)

[2.1 Các ngôn ngữ lập trình và công cụ sử dụng 24](#21-các-ngôn-ngữ-lập-trình-và-công-cụ-sử-dụng)

[2.1.1 TypeScript 24](#211-typescript)

[Giới thiệu 24](#giới-thiệu)

[Ưu điểm 24](#ưu-điểm)

[Nhược điểm 24](#nhược-điểm)

[Lý do lựa chọn 24](#lý-do-lựa-chọn)

[2.1.2 NestJS 25](#212-nestjs)

[Giới thiệu 25](#giới-thiệu-1)

[Ưu điểm 25](#ưu-điểm-1)

[Nhược điểm 25](#nhược-điểm-1)

[Lý do lựa chọn 25](#lý-do-lựa-chọn-1)

[2.1.3 React và Vite 26](#213-react-và-vite)

[Giới thiệu 26](#giới-thiệu-2)

[Ưu điểm 26](#ưu-điểm-2)

[Nhược điểm 26](#nhược-điểm-2)

[Lý do lựa chọn 26](#lý-do-lựa-chọn-2)

[2.1.4 Expo và React Native 27](#214-expo-và-react-native)

[Giới thiệu 27](#giới-thiệu-3)

[Ưu điểm 27](#ưu-điểm-3)

[Nhược điểm 27](#nhược-điểm-3)

[Lý do lựa chọn 27](#lý-do-lựa-chọn-3)

[2.1.5 PostgreSQL 28](#215-postgresql)

[Giới thiệu 28](#giới-thiệu-4)

[Ưu điểm 28](#ưu-điểm-4)

[Nhược điểm 28](#nhược-điểm-4)

[Lý do lựa chọn 28](#lý-do-lựa-chọn-4)

[2.1.6 Redis 28](#216-redis)

[Giới thiệu 29](#giới-thiệu-5)

[Ưu điểm 29](#ưu-điểm-5)

[Nhược điểm 29](#nhược-điểm-5)

[Lý do lựa chọn 29](#lý-do-lựa-chọn-5)

[2.1.7 Drizzle ORM và Drizzle Kit 29](#217-drizzle-orm-và-drizzle-kit)

[Giới thiệu 29](#giới-thiệu-6)

[Ưu điểm 29](#ưu-điểm-6)

[Nhược điểm 30](#nhược-điểm-6)

[Lý do lựa chọn 30](#lý-do-lựa-chọn-6)

[2.1.8 Better Auth 30](#218-better-auth)

[Giới thiệu 30](#giới-thiệu-7)

[Ưu điểm 30](#ưu-điểm-7)

[Nhược điểm 30](#nhược-điểm-7)

[Lý do lựa chọn 31](#lý-do-lựa-chọn-7)

[2.1.9 Cloudinary 31](#219-cloudinary)

[Giới thiệu 31](#giới-thiệu-8)

[Ưu điểm 31](#ưu-điểm-8)

[Nhược điểm 31](#nhược-điểm-8)

[Lý do lựa chọn 31](#lý-do-lựa-chọn-8)

[2.1.10 Firebase Cloud Messaging và SMTP 32](#2110-firebase-cloud-messaging-và-smtp)

[Giới thiệu 32](#giới-thiệu-9)

[Ưu điểm 32](#ưu-điểm-9)

[Nhược điểm 32](#nhược-điểm-9)

[Lý do lựa chọn 32](#lý-do-lựa-chọn-9)

[2.1.11 VNPay 32](#2111-vnpay)

[Giới thiệu 32](#giới-thiệu-10)

[Ưu điểm 33](#ưu-điểm-10)

[Nhược điểm 33](#nhược-điểm-10)

[Lý do lựa chọn 33](#lý-do-lựa-chọn-10)

[2.1.12 OpenTelemetry, Grafana Faro, PostHog và Sentry 33](#2112-opentelemetry-grafana-faro-posthog-và-sentry)

[Giới thiệu 33](#giới-thiệu-11)

[Ưu điểm 33](#ưu-điểm-11)

[Nhược điểm 34](#nhược-điểm-11)

[Lý do lựa chọn 34](#lý-do-lựa-chọn-11)

[2.1.13 Jest, Supertest và ts-jest 34](#2113-jest-supertest-và-ts-jest)

[Giới thiệu 34](#giới-thiệu-12)

[Ưu điểm 34](#ưu-điểm-12)

[Nhược điểm 34](#nhược-điểm-12)

[Lý do lựa chọn 35](#lý-do-lựa-chọn-12)

[2.1.14 Docker, GitHub Actions, GHCR, Render, Terraform và Turborepo 35](#2114-docker-github-actions-ghcr-render-terraform-và-turborepo)

[Giới thiệu 35](#giới-thiệu-13)

[Ưu điểm 35](#ưu-điểm-13)

[Nhược điểm 35](#nhược-điểm-13)

[Lý do lựa chọn 36](#lý-do-lựa-chọn-13)

[2.1.15 Swagger/OpenAPI và Scalar API Reference 36](#2115-swaggeropenapi-và-scalar-api-reference)

[Giới thiệu 36](#giới-thiệu-14)

[Ưu điểm 36](#ưu-điểm-14)

[Nhược điểm 36](#nhược-điểm-14)

[Lý do lựa chọn 36](#lý-do-lựa-chọn-14)

[2.1.16 Zod, class-validator và ValidationPipe 36](#2116-zod-class-validator-và-validationpipe)

[Giới thiệu 37](#giới-thiệu-15)

[Ưu điểm 37](#ưu-điểm-15)

[Nhược điểm 37](#nhược-điểm-15)

[Lý do lựa chọn 37](#lý-do-lựa-chọn-15)

[2.1.17 Client State, UI, Realtime, Mapping và Visualization Libraries 37](#2117-client-state-ui-realtime-mapping-và-visualization-libraries)

[Giới thiệu 37](#giới-thiệu-16)

[Ưu điểm 38](#ưu-điểm-16)

[Nhược điểm 38](#nhược-điểm-16)

[Lý do lựa chọn 38](#lý-do-lựa-chọn-16)

[2.2 Các mô hình AI áp dụng 39](#22-các-mô-hình-ai-áp-dụng)

[2.2.1 Bài toán 39](#221-bài-toán)

[2.2.2 Động lực áp dụng AI 39](#222-động-lực-áp-dụng-ai)

[2.2.3 Hạn chế của ảnh đơn lẻ 39](#223-hạn-chế-của-ảnh-đơn-lẻ)

[2.2.4 Hạn chế của văn bản đơn lẻ 40](#224-hạn-chế-của-văn-bản-đơn-lẻ)

[2.2.5 Lý do cần Multimodal AI 40](#225-lý-do-cần-multimodal-ai)

[2.2.6 ConvNeXt 40](#226-convnext)

[Giới thiệu 40](#giới-thiệu-17)

[Cách áp dụng 41](#cách-áp-dụng)

[Giá trị đối với hệ thống 41](#giá-trị-đối-với-hệ-thống)

[2.2.7 XLM-RoBERTa 41](#227-xlm-roberta)

[Giới thiệu 41](#giới-thiệu-18)

[Cách áp dụng 41](#cách-áp-dụng-1)

[Giá trị đối với hệ thống 41](#giá-trị-đối-với-hệ-thống-1)

[2.2.8 Fusion Layer 41](#228-fusion-layer)

[2.2.9 Explainable AI 42](#229-explainable-ai)

[2.2.10 AI Agent 42](#2210-ai-agent)

[2.2.11 Tích hợp AI vào hệ thống UIT Food 42](#2211-tích-hợp-ai-vào-hệ-thống-uit-food)

[2.2.12 Quy trình áp dụng AI vào hệ thống 44](#2212-quy-trình-áp-dụng-ai-vào-hệ-thống)

[2.2.13 Training và Evaluation 45](#2213-training-và-evaluation)

[Chương 3. PHÂN TÍCH VÀ THIẾT KẾ HỆ THỐNG 47](#chương-3-phân-tích-và-thiết-kế-hệ-thống)

[3.1 Kiến trúc hệ thống 47](#31-kiến-trúc-hệ-thống)

[3.1.1 Logical View 47](#311-logical-view)

[3.1.2 Runtime View 49](#312-runtime-view)

[3.1.2.1 Order Placement Runtime 49](#3121-order-placement-runtime)

[3.1.2.2 Event & ACL Synchronization Runtime 51](#3122-event--acl-synchronization-runtime)

[3.1.2.3 Payment & Compensation Runtime 52](#3123-payment--compensation-runtime)

[3.1.2.4 Delivery & Review Runtime 54](#3124-delivery--review-runtime)

[3.1.3 Implementation View 56](#313-implementation-view)

[3.1.4 Deployment View 58](#314-deployment-view)

[3.1.5 Architectural Decisions 59](#315-architectural-decisions)

[ADR-001 — Adopt Modular Monolith Architecture 59](#adr-001--adopt-modular-monolith-architecture)

[ADR-002 — Use Database per BC Ownership 61](#adr-002--use-database-per-bc-ownership)

[ADR-003 — Use In-process EventBus Communication 63](#adr-003--use-in-process-eventbus-communication)

[ADR-004 — Adopt ACL Snapshot Pattern 64](#adr-004--adopt-acl-snapshot-pattern)

[ADR-005 — Use Redis Runtime Layer 66](#adr-005--use-redis-runtime-layer)

[ADR-006 — Use Ports and Adapters Integration Pattern 67](#adr-006--use-ports-and-adapters-integration-pattern)

[ADR-007 — Adopt Drizzle Type-safe Persistence Layer 69](#adr-007--adopt-drizzle-type-safe-persistence-layer)

[3.1.6 Observability & Operational Monitoring 70](#316-observability--operational-monitoring)

[3.1.7 Maintainability & Extensibility 74](#317-maintainability--extensibility)

[3.1.8 Evolutionary Readiness 78](#318-evolutionary-readiness)

[3.1.9 Design Patterns Applied in the System 78](#319-design-patterns-applied-in-the-system)

[3.1.10 Architectural Traceability Matrix 81](#3110-architectural-traceability-matrix)

[3.2 Thiết kế Use Case 83](#32-thiết-kế-use-case)

[3.2.1 Sơ đồ Use Case 83](#321-sơ-đồ-use-case)

[3.2.1.1 System-Level Overview Diagram 83](#3211-system-level-overview-diagram)

[3.2.1.2 Authentication & Account Management 85](#3212-authentication--account-management)

[3.2.1.3 Restaurant Discovery & Search 86](#3213-restaurant-discovery--search)

[3.2.1.4 Cart & Checkout 87](#3214-cart--checkout)

[3.2.1.5 Payment 88](#3215-payment)

[3.2.1.6 Order Tracking & History 89](#3216-order-tracking--history)

[3.2.1.7 Restaurant Operations 90](#3217-restaurant-operations)

[3.2.1.8 Delivery Operations 91](#3218-delivery-operations)

[3.2.1.9 Notifications 92](#3219-notifications)

[3.2.1.10 Reviews & Feedback 93](#32110-reviews--feedback)

[3.2.1.11 Administration 94](#32111-administration)

[3.2.1.12 Real-time Tracking 95](#32112-real-time-tracking)

[3.2.1.13 Reporting & Monitoring 96](#32113-reporting--monitoring)

[3.2.2 Danh sách Use Case Domain 97](#322-danh-sách-use-case-domain)

[3.2.3 Đặc tả chi tiết Use Case Domain 98](#323-đặc-tả-chi-tiết-use-case-domain)

[3.2.3.1 UC-DOM-01 — Authentication & Account Management 98](#3231-uc-dom-01--authentication--account-management)

[3.2.3.2 UC-DOM-02 — Restaurant Discovery & Search 101](#3232-uc-dom-02--restaurant-discovery--search)

[3.2.3.3 UC-DOM-03 — Cart & Checkout 104](#3233-uc-dom-03--cart--checkout)

[3.2.3.4 UC-DOM-04 — Payment 107](#3234-uc-dom-04--payment)

[3.2.3.5 UC-DOM-05 — Order Tracking & History 110](#3235-uc-dom-05--order-tracking--history)

[3.2.3.6 UC-DOM-06 — Restaurant Operations 113](#3236-uc-dom-06--restaurant-operations)

[3.2.3.7 UC-DOM-07 — Delivery Operations 116](#3237-uc-dom-07--delivery-operations)

[3.2.3.8 UC-DOM-08 — Notifications 119](#3238-uc-dom-08--notifications)

[3.2.3.9 UC-DOM-09 — Reviews & Feedback 122](#3239-uc-dom-09--reviews--feedback)

[3.2.3.10 UC-DOM-10 — Administration 124](#32310-uc-dom-10--administration)

[3.2.3.11 UC-DOM-11 — Real-time Tracking 127](#32311-uc-dom-11--real-time-tracking)

[3.2.3.12 UC-DOM-12 — Reporting & Monitoring 129](#32312-uc-dom-12--reporting--monitoring)

[3.3 Thiết kế CSDL 132](#33-thiết-kế-csdl)

[3.3.1 Data View 132](#331-data-view)

[3.3.2 Auth BC Data Model 134](#332-auth-bc-data-model)

[Mô tả BC 135](#mô-tả-bc)

[Danh sách bảng 135](#danh-sách-bảng)

[Data Dictionary 135](#data-dictionary)

[Quan hệ 136](#quan-hệ)

[Ý nghĩa nghiệp vụ 136](#ý-nghĩa-nghiệp-vụ)

[3.3.3 Restaurant Catalog BC Data Model 136](#333-restaurant-catalog-bc-data-model)

[Mô tả BC 136](#mô-tả-bc-1)

[Danh sách bảng 137](#danh-sách-bảng-1)

[Data Dictionary 137](#data-dictionary-1)

[Quan hệ 138](#quan-hệ-1)

[Ý nghĩa nghiệp vụ 139](#ý-nghĩa-nghiệp-vụ-1)

[3.3.4 Ordering BC Data Model 139](#334-ordering-bc-data-model)

[Mô tả BC 139](#mô-tả-bc-2)

[Danh sách bảng 139](#danh-sách-bảng-2)

[Data Dictionary 140](#data-dictionary-2)

[Quan hệ 141](#quan-hệ-2)

[Ý nghĩa nghiệp vụ 141](#ý-nghĩa-nghiệp-vụ-2)

[3.3.5 Payment BC Data Model 141](#335-payment-bc-data-model)

[Mô tả BC 141](#mô-tả-bc-3)

[Danh sách bảng 141](#danh-sách-bảng-3)

[Data Dictionary 141](#data-dictionary-3)

[Quan hệ 142](#quan-hệ-3)

[Ý nghĩa nghiệp vụ 142](#ý-nghĩa-nghiệp-vụ-3)

[3.3.6 Promotion BC Data Model 142](#336-promotion-bc-data-model)

[Mô tả BC 142](#mô-tả-bc-4)

[Danh sách bảng 143](#danh-sách-bảng-4)

[Data Dictionary 143](#data-dictionary-4)

[Quan hệ 144](#quan-hệ-4)

[Ý nghĩa nghiệp vụ 144](#ý-nghĩa-nghiệp-vụ-4)

[3.3.7 Notification BC Data Model 144](#337-notification-bc-data-model)

[Mô tả BC 144](#mô-tả-bc-5)

[Danh sách bảng 144](#danh-sách-bảng-5)

[Data Dictionary 145](#data-dictionary-5)

[Quan hệ 146](#quan-hệ-5)

[Ý nghĩa nghiệp vụ 146](#ý-nghĩa-nghiệp-vụ-5)

[3.3.8 Review BC Data Model 146](#338-review-bc-data-model)

[Mô tả BC 146](#mô-tả-bc-6)

[Danh sách bảng 147](#danh-sách-bảng-6)

[Data Dictionary 147](#data-dictionary-6)

[Quan hệ 147](#quan-hệ-6)

[Ý nghĩa nghiệp vụ 147](#ý-nghĩa-nghiệp-vụ-6)

[3.3.9 Image BC Data Model 148](#339-image-bc-data-model)

[Mô tả BC 148](#mô-tả-bc-7)

[Danh sách bảng 148](#danh-sách-bảng-7)

[Data Dictionary 148](#data-dictionary-7)

[Quan hệ 148](#quan-hệ-7)

[Ý nghĩa nghiệp vụ 149](#ý-nghĩa-nghiệp-vụ-7)

[3.3.10 Governance/Admin BC Data Model 149](#3310-governanceadmin-bc-data-model)

[Mô tả BC 149](#mô-tả-bc-8)

[Danh sách bảng 149](#danh-sách-bảng-8)

[Data Dictionary 149](#data-dictionary-8)

[Quan hệ 150](#quan-hệ-8)

[Ý nghĩa nghiệp vụ 151](#ý-nghĩa-nghiệp-vụ-8)

[3.4 Thiết kế giao diện 151](#34-thiết-kế-giao-diện)

[3.4.1 Danh sách giao diện 151](#341-danh-sách-giao-diện)

[3.4.1.1 Mobile app - Khách hàng 151](#3411-mobile-app---khách-hàng)

[3.4.1.2 Web portal - Đối tác nhà hàng 154](#3412-web-portal---đối-tác-nhà-hàng)

[3.4.1.3 Admin portal - Quản trị hệ thống 156](#3413-admin-portal---quản-trị-hệ-thống)

[3.4.2 Chi tiết giao diện 157](#342-chi-tiết-giao-diện)

[3.4.2.1 Mobile app - Khách hàng 157](#3421-mobile-app---khách-hàng)

[M01. Chào mừng 157](#m01-chào-mừng)

[M02. Đăng nhập 159](#m02-đăng-nhập)

[M03. Đăng ký 160](#m03-đăng-ký)

[M04. Trang chủ / Khám phá nhà hàng 162](#m04-trang-chủ--khám-phá-nhà-hàng)

[M05. Chọn địa chỉ 164](#m05-chọn-địa-chỉ)

[M06. Thêm địa chỉ 166](#m06-thêm-địa-chỉ)

[M07. Chi tiết nhà hàng và menu 168](#m07-chi-tiết-nhà-hàng-và-menu)

[M08. Chi tiết món ăn 170](#m08-chi-tiết-món-ăn)

[M09. Chi tiết sản phẩm từ kết quả tìm kiếm 172](#m09-chi-tiết-sản-phẩm-từ-kết-quả-tìm-kiếm)

[M10. Giỏ hàng 174](#m10-giỏ-hàng)

[M11. Checkout 175](#m11-checkout)

[M12. Chọn địa chỉ giao hàng trong checkout 177](#m12-chọn-địa-chỉ-giao-hàng-trong-checkout)

[M13. Chọn ưu đãi / mã khuyến mãi 179](#m13-chọn-ưu-đãi--mã-khuyến-mãi)

[M14. Chọn phương thức thanh toán 180](#m14-chọn-phương-thức-thanh-toán)

[M15. Trạng thái thanh toán VNPay 182](#m15-trạng-thái-thanh-toán-vnpay)

[M16. Lịch sử đơn hàng 184](#m16-lịch-sử-đơn-hàng)

[M17. Chi tiết đơn hàng và Theo dõi trạng thái đơn hàng 186](#m17-chi-tiết-đơn-hàng-và-theo-dõi-trạng-thái-đơn-hàng)

[M18. Đánh giá đơn hàng 188](#m18-đánh-giá-đơn-hàng)

[M19. Hộp thư thông báo 190](#m19-hộp-thư-thông-báo)

[M20. Hồ sơ cá nhân 192](#m20-hồ-sơ-cá-nhân)

[M21. Sửa hồ sơ cá nhân 194](#m21-sửa-hồ-sơ-cá-nhân)

[M22. Phương thức thanh toán cá nhân 195](#m22-phương-thức-thanh-toán-cá-nhân)

[M23. Cài đặt 197](#m23-cài-đặt)

[3.4.2.2 Web portal - Đối tác nhà hàng 198](#3422-web-portal---đối-tác-nhà-hàng)

[W01. Trang giới thiệu đối tác 198](#w01-trang-giới-thiệu-đối-tác)

[W02. Đăng nhập đối tác 200](#w02-đăng-nhập-đối-tác)

[W03. Đăng ký tài khoản đối tác 201](#w03-đăng-ký-tài-khoản-đối-tác)

[W04. Đăng ký thông tin nhà hàng 202](#w04-đăng-ký-thông-tin-nhà-hàng)

[W05. Trạng thái hồ sơ đăng ký 203](#w05-trạng-thái-hồ-sơ-đăng-ký)

[W06. Dashboard nhà hàng 205](#w06-dashboard-nhà-hàng)

[W07. Bảng đơn hàng / Kitchen board 206](#w07-bảng-đơn-hàng--kitchen-board)

[W08. Chi tiết đơn hàng nhà hàng 207](#w08-chi-tiết-đơn-hàng-nhà-hàng)

[W09. Quản lý menu 208](#w09-quản-lý-menu)

[W10. Tạo món mới 209](#w10-tạo-món-mới)

[W11. Chỉnh sửa món và modifier 211](#w11-chỉnh-sửa-món-và-modifier)

[W12. Quản lý vùng giao hàng 212](#w12-quản-lý-vùng-giao-hàng)

[W13. Phân tích vận hành 213](#w13-phân-tích-vận-hành)

[W14. Quản lý khuyến mãi nhà hàng 214](#w14-quản-lý-khuyến-mãi-nhà-hàng)

[W15. Tạo / chỉnh sửa khuyến mãi nhà hàng 215](#w15-tạo--chỉnh-sửa-khuyến-mãi-nhà-hàng)

[W16. Cài đặt tài khoản và cửa hàng 217](#w16-cài-đặt-tài-khoản-và-cửa-hàng)

[3.4.2.3 Admin portal - Quản trị hệ thống 220](#3423-admin-portal---quản-trị-hệ-thống)

[A01. Đăng nhập admin 220](#a01-đăng-nhập-admin)

[A02. Dashboard nền tảng 222](#a02-dashboard-nền-tảng)

[A03. Quản lý nhà hàng 223](#a03-quản-lý-nhà-hàng)

[A04. Quản lý đơn hàng toàn nền tảng 225](#a04-quản-lý-đơn-hàng-toàn-nền-tảng)

[A05. Quản lý người dùng 226](#a05-quản-lý-người-dùng)

[A06. Quản lý khuyến mãi nền tảng 228](#a06-quản-lý-khuyến-mãi-nền-tảng)

[A07. Chi tiết khuyến mãi và mã coupon 229](#a07-chi-tiết-khuyến-mãi-và-mã-coupon)

[A08. Tạo / chỉnh sửa khuyến mãi nền tảng 230](#a08-tạo--chỉnh-sửa-khuyến-mãi-nền-tảng)

[A09. Cài đặt tài khoản admin 232](#a09-cài-đặt-tài-khoản-admin)

[Chương 4. XÂY DỰNG ỨNG DỤNG VÀ KIỂM THỬ CHƯƠNG TRÌNH 235](#chương-4-xây-dựng-ứng-dụng-và-kiểm-thử-chương-trình)

[4.1 Yêu cầu phần cứng và phần mềm 235](#41-yêu-cầu-phần-cứng-và-phần-mềm)

[Yêu cầu về phần cứng 235](#yêu-cầu-về-phần-cứng)

[Yêu cầu về phần mềm 235](#yêu-cầu-về-phần-mềm)

[4.2 Tổ chức thư mục của dự án 236](#42-tổ-chức-thư-mục-của-dự-án)

[4.3 Kiểm thử chương trình 237](#43-kiểm-thử-chương-trình)

[4.3.1 Testing Strategy 237](#431-testing-strategy)

[Testing Pyramid 237](#testing-pyramid)

[Testing Scope 237](#testing-scope)

[4.3.2 Unit Testing 238](#432-unit-testing)

[Framework 238](#framework)

[Structure 239](#structure)

[Example Tests 240](#example-tests)

[Coverage 240](#coverage)

[4.3.3 Integration Testing 241](#433-integration-testing)

[API Integration 241](#api-integration)

[Database Integration 241](#database-integration)

[4.3.4 End-to-End Testing 242](#434-end-to-end-testing)

[4.3.5 Non-functional Testing 244](#435-non-functional-testing)

[Performance 244](#performance)

[Reliability 244](#reliability)

[Security 245](#security)

[Availability 245](#availability)

[Observability 245](#observability)

[4.3.6 Kết quả kiểm thử chức năng 246](#436-kết-quả-kiểm-thử-chức-năng)

[4.3.7 Đánh giá kiểm thử 247](#437-đánh-giá-kiểm-thử)

[Chương 5. KẾT LUẬN VÀ HƯỚNG PHÁT TRIỂN 248](#chương-5-kết-luận-và-hướng-phát-triển)

[5.1 Kết luận 248](#51-kết-luận)

[5.2 Hướng phát triển 249](#52-hướng-phát-triển)

[Chương 6. TÀI LIỆU THAM KHẢO 250](#chương-6-tài-liệu-tham-khảo)

# LỜI NÓI ĐẦU

UIT Food - Food Order Platform là đề tài xây dựng nền tảng đặt và giao đồ ăn trực tuyến theo mô hình marketplace nhiều vai trò. Hệ thống kết nối khách hàng, đối tác nhà hàng, nhân sự giao hàng và quản trị viên trong cùng một chuỗi nghiệp vụ: khám phá nhà hàng, chọn món, quản lý giỏ hàng, đặt đơn, thanh toán, xử lý đơn, cập nhật giao hàng, thông báo và đánh giá sau khi hoàn tất.

Báo cáo này trình bày đề tài như một sản phẩm phần mềm hoàn chỉnh, không chỉ ở mức mô tả chức năng mà còn ở mức phân tích nghiệp vụ, kiến trúc, thiết kế dữ liệu, thiết kế giao diện, triển khai và kiểm thử. Nội dung được tổ chức theo yêu cầu báo cáo đồ án, đồng thời bảo đảm người đọc có thể hiểu được bối cảnh, mục tiêu, phạm vi, cấu trúc hệ thống và các quyết định kỹ thuật quan trọng mà không cần mở thêm các tài liệu phụ trợ.

Về mặt kỹ thuật, UIT Food được xây dựng theo hướng modular monolith trên nền tảng NestJS, PostgreSQL, Redis, Drizzle ORM, Better Auth, React, Expo/React Native và các tích hợp bên ngoài như VNPay, Cloudinary, Firebase Cloud Messaging, SMTP, OpenTelemetry và hệ thống CI/CD bằng GitHub Actions, GHCR, Docker và Render. Cách tiếp cận này giúp hệ thống giữ được ranh giới nghiệp vụ rõ ràng, giảm chi phí vận hành ở giai đoạn đồ án, đồng thời vẫn chuẩn bị được nền tảng để mở rộng trong các giai đoạn sau.

Báo cáo gồm bốn chương chính. Chương 1 trình bày tổng quan đề tài, hiện trạng, đối tượng, phạm vi và yêu cầu hệ thống. Chương 2 trình bày cơ sở lý thuyết, công nghệ sử dụng và hướng nghiên cứu AI đa phương thức. Chương 3 phân tích kiến trúc, use case, thiết kế dữ liệu và thiết kế giao diện. Chương 4 trình bày môi trường xây dựng, tổ chức mã nguồn và chiến lược kiểm thử chương trình.

# Chương 1. TỔNG QUAN ĐỀ TÀI

## 1.1 Động lực nghiên cứu và lý do chọn đề tài

Dịch vụ đặt và giao đồ ăn trực tuyến đã trở thành một phần quen thuộc của đời sống đô thị. Người dùng mong muốn đặt món nhanh, thanh toán thuận tiện, theo dõi trạng thái rõ ràng và nhận thông báo kịp thời. Nhà hàng cần một kênh bán hàng số giúp quản lý menu, tiếp nhận đơn và mở rộng tệp khách hàng. Nhân sự giao hàng cần quy trình nhận đơn, xác nhận lấy hàng và cập nhật giao hàng minh bạch. Đội ngũ vận hành cần công cụ quản trị để kiểm soát đối tác, đơn hàng, người dùng, khuyến mãi và các chỉ số vận hành.

Các hệ thống food delivery quy mô lớn đã chứng minh nhu cầu thị trường, nhưng chúng thường không công khai cấu trúc nghiệp vụ, kiến trúc, mô hình dữ liệu và cách kiểm thử ở mức có thể dùng cho một đồ án học thuật. Vì vậy, UIT Food được chọn làm đề tài vì vừa có giá trị thực tiễn, vừa đủ độ phức tạp để thể hiện đầy đủ quy trình phát triển phần mềm: phân tích yêu cầu, mô hình hóa nghiệp vụ, thiết kế kiến trúc, hiện thực hóa API, xây dựng giao diện, tích hợp thanh toán, xây dựng thông báo thời gian thực, thiết kế dữ liệu và kiểm thử.

Đề tài cũng phù hợp để nghiên cứu mô hình modular monolith. Food delivery là bài toán có nhiều miền nghiệp vụ liên quan chặt chẽ: authentication, catalog, ordering, payment, promotion, notification, review và administration. Nếu chia nhỏ thành microservices quá sớm, nhóm phải gánh chi phí vận hành lớn như message broker, distributed tracing, network failure, deployment orchestration và data consistency phân tán. Ngược lại, nếu xây dựng monolith không có ranh giới domain, hệ thống dễ phát sinh phụ thuộc chéo và khó bảo trì. Modular monolith giúp cân bằng hai yêu cầu: triển khai gọn trong một backend duy nhất nhưng vẫn giữ cấu trúc theo bounded context.

Lý do lựa chọn đề tài được tổng hợp như sau:

- Bài toán có nhu cầu thực tế, dễ kiểm chứng bằng trải nghiệm người dùng và quy trình vận hành.
- Hệ thống bao phủ nhiều vai trò, nhiều luồng nghiệp vụ và nhiều loại dữ liệu khác nhau.
- Đề tài cho phép kết hợp phân tích nghiệp vụ, thiết kế hệ thống, kiến trúc phần mềm, kiểm thử và DevOps.
- Các tích hợp như VNPay, Cloudinary, FCM, SMTP, Redis và WebSocket tạo chiều sâu kỹ thuật phù hợp với đồ án/capstone.
- Hệ thống có lộ trình mở rộng rõ ràng sang AI, phân tích dữ liệu, gợi ý món ăn, tối ưu giao hàng và đánh giá chất lượng dịch vụ.

## 1.2 Khảo sát hiện trạng

Các nền tảng như GrabFood, ShopeeFood và Baemin cho thấy thị trường giao đồ ăn trực tuyến tại Việt Nam đã có nhu cầu lớn và hành vi người dùng tương đối ổn định. Điểm chung của các nền tảng này là cung cấp một chuỗi trải nghiệm gồm tìm kiếm nhà hàng, chọn món, thanh toán, theo dõi đơn, giao hàng và chăm sóc sau giao. Tuy nhiên, mỗi nền tảng có trọng tâm riêng: GrabFood mạnh về mạng lưới logistics, ShopeeFood tận dụng hệ sinh thái thương mại điện tử, còn Baemin từng tạo dấu ấn về nhận diện thương hiệu và trải nghiệm giao diện.

UIT Food không đặt mục tiêu cạnh tranh với các nền tảng thương mại quy mô lớn. Mục tiêu của đề tài là xây dựng một nền tảng có phạm vi đủ thực tế, kiến trúc rõ ràng, mã nguồn có thể kiểm tra, tài liệu hóa đầy đủ và phù hợp với bối cảnh đồ án đại học. Hệ thống tập trung vào các chức năng lõi của Release 1: đăng ký/đăng nhập, khám phá nhà hàng, quản lý giỏ hàng, checkout, thanh toán COD/VNPay, vận hành nhà hàng, theo dõi trạng thái đơn, thông báo, quản trị nền tảng và nền tảng cho review/promotion.

***Bảng 1.1. So sánh hiện trạng các nền tảng giao đồ ăn***

| Tiêu chí | GrabFood | ShopeeFood | UIT Food |
| --- | --- | --- | --- |
| Mô hình | Marketplace giao đồ ăn quy mô lớn | Marketplace gắn với hệ sinh thái Shopee | Marketplace học thuật nhiều vai trò |
| Nhóm người dùng | Khách hàng, nhà hàng, tài xế, vận hành | Khách hàng, quán ăn, tài xế, vận hành | Customer, Restaurant Partner, Shipper, Administrator |
| Chức năng lõi | Đặt món, thanh toán, giao hàng, khuyến mãi | Đặt món, thanh toán, voucher, gợi ý | Auth, search, cart, checkout, payment, tracking, admin, notification |
| Theo dõi đơn | Có | Có | Có ở mức trạng thái đơn; live GPS là lộ trình mở rộng |
| Tài liệu kiến trúc | Không công khai ở mức học thuật | Không công khai ở mức học thuật | Có bộ tài liệu nghiệp vụ, yêu cầu, kiến trúc và triển khai |
| Mục tiêu chính | Thương mại hóa | Thương mại hóa | Hoàn thiện sản phẩm và báo cáo đồ án chuyên nghiệp |

Từ khảo sát này, UIT Food được định vị như một nền tảng food delivery thu nhỏ nhưng có chiều sâu về thiết kế. Hệ thống không chỉ trả lời câu hỏi “ứng dụng làm gì”, mà còn trả lời “vì sao tổ chức theo cách đó”, “dữ liệu được sở hữu bởi miền nào”, “luồng đặt đơn được bảo vệ khỏi lỗi lặp như thế nào”, “thanh toán online được xác minh ra sao” và “kiểm thử đảm bảo các ràng buộc nghiệp vụ quan trọng bằng cách nào”.

## 1.3 Đối tượng và phạm vi nghiên cứu

### Đối tượng

Bốn nhóm người dùng chính của hệ thống gồm:

- **Customer**: người dùng đặt món, quản lý giỏ hàng, chọn phương thức thanh toán, theo dõi đơn, nhận thông báo và đánh giá sau khi giao thành công.
- **Restaurant Partner**: đối tác nhà hàng quản lý hồ sơ, menu, modifier, khu vực giao hàng, trạng thái mở cửa và xử lý đơn hàng.
- **Shipper**: nhân sự giao hàng nhận đơn khả dụng, xác nhận lấy hàng, cập nhật trạng thái đang giao và hoàn tất giao hàng.
- **Administrator**: người vận hành nền tảng quản lý đối tác, người dùng, đơn hàng, khuyến mãi, báo cáo và các tình huống cần can thiệp nghiệp vụ.

Ngoài ra, hệ thống còn tương tác với các tác nhân phụ trợ như VNPay Gateway, Firebase Cloud Messaging, SMTP provider, Cloudinary, PostgreSQL, Redis và các workflow CI/CD.

### Phạm vi

Phạm vi chính của đồ án tập trung vào Release 1 và các chức năng lõi đã được hiện thực hóa hoặc chuẩn bị rõ trong hệ thống:

- Đăng ký, đăng nhập, phiên làm việc và quản lý vai trò cơ bản.
- Tìm kiếm nhà hàng, xem chi tiết nhà hàng, xem menu item, category, tag và modifier.
- Quản lý giỏ hàng một nhà hàng, cập nhật số lượng và modifier.
- Checkout với kiểm tra vùng giao hàng, phí giao hàng, giảm giá và idempotency.
- Thanh toán COD và VNPay, xử lý IPN, return URL, timeout và trạng thái giao dịch.
- Quản lý vòng đời đơn hàng từ tạo đơn, xác nhận, chuẩn bị, sẵn sàng lấy hàng, pickup, đang giao, đã giao, hủy hoặc hoàn tiền.
- Quản lý nhà hàng, menu, delivery zone, hình ảnh và trạng thái availability.
- Thông báo in-app, push, email, unread count, preference và device token.
- Khuyến mãi ở mức promotion, coupon, usage reservation và rollback.
- Review/rating ở mức nền tảng backend và mobile screen, với phạm vi nghiệp vụ đầy đủ thuộc giai đoạn mở rộng.
- Dashboard quản trị, phân tích vận hành và CI/CD triển khai image.

Các nội dung nằm ngoài phạm vi chính gồm microservices vật lý, live GPS tracking hoàn chỉnh, predictive ETA, fraud detection, recommendation engine, loyalty program, B2B ordering, subscription meal plan và pipeline AI production.

## 1.4 Mục tiêu đề tài

### Business Objectives

***Bảng 1.2. Business Objectives***

| ID | Mục tiêu | Chỉ tiêu đo lường | Thời hạn |
| --- | --- | --- | --- |
| BO-1 | Giảm 50% thời gian trung bình khách hàng cần để hoàn tất đặt món | Dưới 5 phút từ duyệt món đến xác nhận đơn; mục tiêu mở rộng dưới 3 phút | 6 tháng sau Release 1 |
| BO-2 | Giúp đối tác nhà hàng tăng số lượng đơn hằng ngày | Tăng 30% số đơn trung bình mỗi ngày trên mỗi đối tác hoạt động | 12 tháng sau Release 1 |
| BO-3 | Đạt tỷ lệ giao hàng thành công cao | Tối thiểu 95% đơn đã điều phối được giao thành công | 6 tháng sau Release 1 |
| BO-4 | Tăng tỷ lệ thanh toán trực tuyến | Tối thiểu 70% đơn hoàn tất được thanh toán qua VNPay hoặc ví điện tử được phê duyệt | 6 tháng sau Release 1 |

### Success Metrics

***Bảng 1.3. Success Metrics***

| ID | Chỉ số thành công | Mục tiêu | Cửa sổ đo lường |
| --- | --- | --- | --- |
| SM-1 | Khách hàng đăng ký có phát sinh đơn hằng tuần | Ít nhất 500 khách hàng | 3 tháng sau Release 1 |
| SM-2 | Đối tác nhà hàng hoạt động và xử lý đơn | Ít nhất 30 đối tác | 3 tháng sau Release 1 |
| SM-3 | Điểm hài lòng trung bình sau giao hàng | Ít nhất 4.0/5.0 | 6 tháng sau Release 1 |
| SM-4 | Thời gian trung bình từ đặt đơn đến giao trong vùng phục vụ | Không quá 45 phút | 6 tháng sau Release 1 |

## 1.5 Yêu cầu chức năng hệ thống

### Customer

- Đăng ký, đăng nhập, đăng xuất, duy trì session và quản lý hồ sơ cá nhân.
- Duyệt nhà hàng đã được phê duyệt, tìm kiếm nhà hàng/món ăn, xem chi tiết menu và modifier.
- Thêm món vào giỏ hàng, cập nhật số lượng, cập nhật modifier, xóa món và xóa giỏ hàng.
- Checkout với một nhà hàng duy nhất, chọn địa chỉ giao, xác nhận phí giao hàng, áp dụng promotion và chọn phương thức thanh toán.
- Thanh toán COD hoặc VNPay, nhận kết quả thanh toán và theo dõi trạng thái giao dịch.
- Xem lịch sử đơn, chi tiết đơn, timeline trạng thái, reorder và theo dõi đơn đang hoạt động.
- Nhận thông báo trong ứng dụng, push notification, email và quản lý tùy chọn thông báo.
- Gửi rating/review cho đơn hàng đã giao thành công trong phạm vi chức năng review.

### Restaurant Partner

- Đăng ký tài khoản đối tác và chờ quản trị viên phê duyệt trước khi vận hành.
- Quản lý hồ sơ nhà hàng, địa chỉ, tọa độ, loại ẩm thực, trạng thái mở cửa và hình ảnh.
- Quản lý menu category, menu item, modifier group, modifier option, tag, giá và trạng thái sold-out/unavailable.
- Cấu hình delivery zone, bán kính, phí cơ bản, phí theo km, thời gian chuẩn bị và buffer giao hàng.
- Theo dõi đơn mới, xác nhận hoặc từ chối, bắt đầu chuẩn bị, đánh dấu sẵn sàng lấy hàng và xử lý hủy hợp lệ.
- Quản lý khuyến mãi phạm vi nhà hàng và theo dõi hiệu quả vận hành qua dashboard.

### Shipper

- Đăng nhập và sử dụng ứng dụng khách hàng/shipper phù hợp với vai trò.
- Xem danh sách đơn khả dụng trong trạng thái sẵn sàng lấy hàng.
- Nhận đơn theo cơ chế tránh trùng shipper, xác nhận pickup, chuyển sang đang giao và hoàn tất giao hàng.
- Theo dõi lịch sử đơn giao và nhận thông báo nghiệp vụ liên quan.

### Administrator

- Phê duyệt hoặc từ chối nhà hàng/shipper mới.
- Quản lý người dùng, role, trạng thái khóa/mở và các hành động quản trị.
- Theo dõi đơn hàng toàn hệ thống, xem chi tiết đơn, can thiệp trạng thái trong trường hợp ngoại lệ.
- Quản lý khuyến mãi phạm vi nền tảng, coupon và chiến dịch.
- Xem dashboard vận hành, phân tích doanh thu, trạng thái đơn, bottleneck và hiệu suất đối tác.
- Giám sát health/observability và vận hành CI/CD triển khai.

## 1.6 Yêu cầu dữ liệu

Dữ liệu của UIT Food được tổ chức theo nhóm nghiệp vụ rõ ràng:

- **Identity data**: người dùng, session, account, verification, role và trạng thái banned.
- **Restaurant catalog data**: nhà hàng, delivery zone, menu category, menu item, modifier group, modifier option và image metadata.
- **Ordering data**: order, order item, order status log, delivery address, checkout snapshot, trạng thái shipper và các snapshot ACL phục vụ checkout.
- **Payment data**: payment transaction, VNPay response, IPN payload, payment URL, lifecycle timestamp và refund state.
- **Promotion data**: promotion, coupon code, usage reservation, quota, stacking mode và trạng thái rollback/confirm.
- **Notification data**: notification, device token, user preference, delivery log và restaurant snapshot phục vụ routing thông báo.
- **Review data**: review, star rating, comment, tag, moderation status và moderation reason.
- **Runtime data**: cart, idempotency key, lock và WebSocket presence được đặt trong Redis thay vì PostgreSQL để tối ưu độ trễ và TTL.

Các quan hệ dữ liệu phải bảo đảm bốn nguyên tắc: dữ liệu tiền tệ lưu bằng integer VND, dữ liệu thanh toán và đơn hàng có audit trail, tham chiếu xuyên context dùng snapshot hoặc UUID logic khi cần giữ ranh giới domain, và mọi mutation quan trọng phải có validation trước khi ghi.

## 1.7 Yêu cầu giao diện, phần cứng, phần mềm

### Giao diện

- **Mobile customer app**: phục vụ đăng nhập, trang chủ, restaurant detail, product detail, cart, checkout, payment return, order tracking, notification, profile và rating.
- **Restaurant web portal**: phục vụ dashboard, menu management, delivery zones, order board, promotions, analytics và settings.
- **Admin portal**: phục vụ login, platform dashboard, restaurant approval, users, orders, promotions và settings.
- **API documentation UI**: phục vụ kiểm tra REST API và Better Auth endpoints thông qua OpenAPI/Scalar.

### Phần cứng

- Máy phát triển có khả năng chạy Node.js, pnpm, Docker, PostgreSQL, Redis và các ứng dụng Vite/Expo.
- Môi trường triển khai có thể chạy container API, web/admin static service, PostgreSQL và Redis/Valkey.
- Thiết bị di động Android/iOS có Internet để chạy ứng dụng Expo/React Native.

### Phần mềm

- Node.js, pnpm, Turborepo, TypeScript, NestJS, Vite, React, Expo/React Native.
- PostgreSQL, Redis, Drizzle ORM và Drizzle Kit.
- Better Auth, class-validator, Zod, Swagger/OpenAPI, Scalar API Reference.
- Docker, Docker Compose, GitHub Actions, GHCR, Render và Terraform cho hạ tầng Render.
- OpenTelemetry, Grafana Faro, PostHog, Sentry và logging/telemetry phục vụ quan sát hệ thống.

## 1.8 Yêu cầu phi chức năng

***Bảng 1.4. Mục tiêu chất lượng phi chức năng***

| Thuộc tính chất lượng | Mục tiêu chất lượng | Ý nghĩa đối với hệ thống |
| --- | --- | --- |
| Performance | Search backend đạt p95 không quá 2 giây; checkout đạt p95 không quá 3 giây trong tải thông thường | Bảo đảm trải nghiệm đặt món nhanh và trực tiếp hỗ trợ mục tiêu giảm thời gian đặt hàng |
| Availability | Authentication và realtime status channel hướng đến mức sẵn sàng 99.9%, có fallback khi kênh realtime suy giảm | Người dùng vẫn có thể đăng nhập, xem đơn và phục hồi trạng thái khi mất kết nối |
| Reliability | Checkout không tạo trùng đơn khi retry; order lifecycle chặn chuyển trạng thái sai; payment callback được xử lý idempotent | Bảo vệ tính đúng đắn của đơn hàng, thanh toán, giao hàng và hoàn tiền |
| Security | Xác thực phiên, phân quyền admin/partner, xác minh chữ ký VNPay, validate input và không ghi log dữ liệu nhạy cảm | Giảm rủi ro giả mạo thanh toán, truy cập trái phép và khai thác dữ liệu |
| Scalability | Browse/search và cart/order flow có thể mở rộng bằng cách tăng số API instance, trong khi state runtime dùng Redis | Hệ thống có thể tăng tải mà không phá cấu trúc modular monolith |
| Modifiability | Thêm payment provider, thêm trạng thái đơn hoặc thay đổi provider notification phải tập trung ở ít module | Giảm chi phí thay đổi khi lộ trình sản phẩm mở rộng |
| Observability | Request, lỗi, log, trace, metric và sự kiện nghiệp vụ quan trọng có thể được quan sát và truy vết | Hỗ trợ phát hiện lỗi, phân tích sự cố, kiểm tra stuck order và đánh giá vận hành |
| Maintainability | Bounded context, repository, schema và controller/service được tổ chức rõ, tránh phụ thuộc chéo không kiểm soát | Giúp nhóm phát triển duy trì chất lượng khi codebase tăng kích thước |
| Testability | Lifecycle rule, payment handler, promotion engine, notification channel và observability helper có test tự động | Tăng độ tin cậy của thay đổi và giảm rủi ro regression |
| Usability | Đăng ký/đăng nhập hoàn tất nhanh; tìm nhà hàng và mở menu dễ dự đoán; lỗi checkout cần rõ ràng và có hành động tiếp theo | Bảo đảm hệ thống không chỉ đúng về kỹ thuật mà còn dùng được trong quy trình thật |
| Interoperability | VNPay, Cloudinary, FCM, SMTP và các client app được tích hợp qua adapter/contract rõ ràng | Giảm phụ thuộc trực tiếp vào chi tiết provider và chuẩn bị cho thay thế/mở rộng |
| Conceptual Integrity | Trạng thái đơn, payment method, role, notification type và dữ liệu tiền tệ phải thống nhất giữa tài liệu, API và database | Tránh sai lệch mô hình nghiệp vụ giữa các module và giao diện |

Các yêu cầu phi chức năng này là nền tảng cho thiết kế kiến trúc ở Chương 3. Chúng định hướng việc chọn modular monolith, data ownership theo bounded context, EventBus nội tiến trình, snapshot ACL, Redis runtime layer, ports/adapters và Drizzle type-safe persistence.

# Chương 2. CƠ SỞ LÝ THUYẾT

## 2.1 Các ngôn ngữ lập trình và công cụ sử dụng

### 2.1.1 TypeScript

#### Giới thiệu

TypeScript là ngôn ngữ mở rộng từ JavaScript, bổ sung hệ thống kiểu tĩnh, interface, generic, union type, type inference và khả năng kiểm tra lỗi ở thời điểm biên dịch. Trong các hệ thống nhiều ứng dụng như backend, web, admin và mobile, TypeScript giúp đội phát triển thống nhất model dữ liệu và giảm sai lệch giữa API contract, DTO, hook, state và UI.

#### Ưu điểm

- Phát hiện nhiều lỗi kiểu dữ liệu trước khi chạy chương trình.
- Tăng chất lượng refactor trong codebase có nhiều module và nhiều nhóm tính năng.
- Dễ chia sẻ tư duy model giữa NestJS, React, Expo/React Native và các thư viện validation.
- Kết hợp tốt với Drizzle ORM, Zod, class-validator và OpenAPI để mô tả dữ liệu có cấu trúc.

#### Nhược điểm

- Cần cấu hình compiler, lint, path alias và test transform cẩn thận.
- Đội phát triển phải hiểu rõ type system để tránh lạm dụng any hoặc type assertion.
- Kiểu tĩnh không thay thế được validation runtime đối với dữ liệu từ client hoặc external provider.

#### Lý do lựa chọn

UIT Food có nhiều bề mặt triển khai: API, web portal, admin portal và mobile app. TypeScript giúp giữ tính nhất quán giữa request/response shape, schema database, form data, state quản lý giỏ hàng, trạng thái đơn và dữ liệu thanh toán. Đây là nền tảng phù hợp cho hệ thống cần vừa phát triển nhanh vừa duy trì chất lượng kỹ thuật.

### 2.1.2 NestJS

#### Giới thiệu

NestJS là framework backend trên Node.js, tổ chức ứng dụng theo module, controller, provider, dependency injection và decorator. Framework này hỗ trợ REST API, WebSocket, schedule task, interceptor, pipe, guard, OpenAPI và CQRS.

#### Ưu điểm

- Phù hợp với modular monolith vì mỗi bounded context có thể được biểu diễn bằng module riêng.
- Dependency injection giúp tách controller, service, repository, provider và adapter.
- Hỗ trợ interceptor và middleware cho logging, observability, authentication và validation.
- Có hệ sinh thái tốt cho Swagger/OpenAPI, schedule jobs, WebSocket và testing.

#### Nhược điểm

- Cấu trúc decorator và dependency injection có độ phức tạp cao hơn Express thuần.
- Nếu module boundary không được kiểm soát, provider có thể bị import chéo và làm yếu ranh giới domain.
- Startup và build có chi phí lớn hơn các framework tối giản.

#### Lý do lựa chọn

Backend UIT Food cần nhiều nhóm nghiệp vụ độc lập nhưng vẫn chạy trong một application duy nhất. NestJS giúp biểu diễn các module như auth, restaurant-catalog, ordering, payment, promotion, notification, review, image và admin-analytics một cách rõ ràng. Cấu trúc này hỗ trợ phát triển theo bounded context, dùng EventBus nội tiến trình và giữ chi phí vận hành thấp trong giai đoạn đồ án.

### 2.1.3 React và Vite

#### Giới thiệu

React là thư viện xây dựng giao diện theo mô hình component. Vite là toolchain build/dev server hiện đại, tối ưu tốc độ khởi động và hot module replacement cho ứng dụng web.

#### Ưu điểm

- Component hóa tốt cho dashboard, form, table, kanban board và nhiều màn hình quản trị.
- Vite giúp tăng tốc vòng lặp phát triển, typecheck và build production.
- Hệ sinh thái phong phú: React Router, TanStack Query, React Hook Form, Zustand, Lucide, Recharts và các UI primitive.
- Phù hợp với web portal cần cập nhật dữ liệu API thường xuyên.

#### Nhược điểm

- React không áp đặt kiến trúc ứng dụng, do đó cần convention rõ cho feature, API client, hook và layout.
- Dashboard phức tạp dễ phát sinh state phân tán nếu không quản lý query/cache tốt.
- Vite build-time environment variables cần rebuild khi thay đổi cấu hình production.

#### Lý do lựa chọn

UIT Food có hai ứng dụng web: portal cho restaurant partner và portal quản trị. React + Vite phù hợp với các giao diện cần tương tác dày đặc như quản lý menu, order board, promotion, settings, users, dashboard và analytics. Kết hợp TanStack Query giúp đồng bộ dữ liệu API, trong khi React Router hỗ trợ tổ chức route theo màn hình nghiệp vụ.

### 2.1.4 Expo và React Native

#### Giới thiệu

React Native cho phép phát triển ứng dụng di động bằng JavaScript/TypeScript với UI native-style. Expo cung cấp toolchain, router, build profile, dev client và nhiều API thiết bị như notification, secure storage, location, haptics, file system và deep linking.

#### Ưu điểm

- Rút ngắn thời gian phát triển mobile app đa nền tảng.
- Tận dụng cùng tư duy component và TypeScript với web/backend.
- Hỗ trợ notification, deep link thanh toán, secure storage và route-based navigation.
- Phù hợp với customer app có nhiều màn hình: home, restaurant detail, cart, checkout, payment return, tracking, notifications và profile.

#### Nhược điểm

- Một số tính năng native như push notification, map, payment return và background behavior cần cấu hình thiết bị thật.
- Phụ thuộc vào độ tương thích giữa Expo SDK, React Native version và native libraries.
- Debug lỗi production mobile thường phức tạp hơn web.

#### Lý do lựa chọn

Customer app là bề mặt quan trọng nhất của food delivery. Expo/React Native giúp nhóm triển khai nhanh trải nghiệm đặt món trên thiết bị di động, tích hợp notification và route cho luồng checkout/payment/tracking mà không phải duy trì hai codebase native riêng biệt.

### 2.1.5 PostgreSQL

#### Giới thiệu

PostgreSQL là hệ quản trị cơ sở dữ liệu quan hệ hỗ trợ transaction ACID, index mạnh, JSONB, constraint, enum, check constraint và khả năng mở rộng tốt cho hệ thống nghiệp vụ.

#### Ưu điểm

- Phù hợp với các dữ liệu cần tính nhất quán cao như order, payment, promotion usage và notification audit.
- Hỗ trợ JSONB cho delivery address, payload và snapshot linh hoạt.
- Index, unique constraint và check constraint giúp bảo vệ invariants quan trọng.
- Có hệ sinh thái tốt với Drizzle ORM và containerized development.

#### Nhược điểm

- Cần thiết kế index và query cẩn thận khi dữ liệu tăng lớn.
- Không phải lựa chọn tốt nhất cho state tạm thời có TTL hoặc access rất nhanh như cart/session runtime.
- Migration production cần quy trình kiểm soát để tránh thay đổi phá vỡ dữ liệu.

#### Lý do lựa chọn

Food delivery có nhiều nghiệp vụ cần lưu bền vững và truy vết: đơn hàng, item snapshot, thanh toán, trạng thái đơn, khuyến mãi, thông báo và đánh giá. PostgreSQL cung cấp nền tảng ổn định để quản lý các dữ liệu này, trong khi vẫn hỗ trợ JSONB cho các trường có cấu trúc linh hoạt.

### 2.1.6 Redis

#### Giới thiệu

Redis là in-memory data store dùng cho dữ liệu runtime cần truy cập nhanh, thường được áp dụng cho cache, cart state, lock, presence, TTL key và idempotency.

#### Ưu điểm

- Độ trễ thấp, phù hợp cho giỏ hàng và trạng thái runtime.
- TTL tự nhiên giúp quản lý cart abandonment, idempotency window và lock expiry.
- Có thể dùng làm lớp chia sẻ state khi scale nhiều API instance.
- Hỗ trợ các pattern như distributed lock, presence tracking và rate-limit bucket.

#### Nhược điểm

- Không thay thế PostgreSQL cho dữ liệu nghiệp vụ bền vững.
- Dữ liệu có thể mất nếu cấu hình persistence/backup không phù hợp.
- Cần quản lý key naming và consistency giữa Redis và database cẩn thận.

#### Lý do lựa chọn

Cart trong UIT Food cần thao tác nhanh và có TTL; checkout cần idempotency key; WebSocket cần presence; một số tác vụ cần lock để tránh race condition. Redis phù hợp cho các nhu cầu này vì tách state runtime khỏi PostgreSQL, giữ database chính tập trung vào dữ liệu bền vững.

### 2.1.7 Drizzle ORM và Drizzle Kit

#### Giới thiệu

Drizzle ORM là ORM type-safe cho TypeScript, mô tả schema database bằng code và hỗ trợ query builder gần SQL. Drizzle Kit hỗ trợ generate migration, migrate, push schema và studio.

#### Ưu điểm

- Schema database nằm trong mã nguồn TypeScript, dễ review và typecheck.
- Mapping giữa bảng, enum, constraint và repository rõ ràng.
- Ít che giấu SQL, phù hợp với hệ thống cần kiểm soát transaction và index.
- Dễ tổ chức schema theo bounded context.

#### Nhược điểm

- Ít abstraction tự động hơn các ORM cấp cao như Prisma.
- Developer cần hiểu SQL và PostgreSQL để viết query hiệu quả.
- Một số khả năng như partial index có thể cần migration SQL thủ công.

#### Lý do lựa chọn

UIT Food cần kiểm soát chặt dữ liệu tiền tệ, trạng thái đơn, payment lifecycle và promotion usage. Drizzle giúp mô tả schema type-safe nhưng vẫn giữ tư duy gần database, phù hợp với yêu cầu học thuật về data model và yêu cầu kỹ thuật về tính đúng đắn.

### 2.1.8 Better Auth

#### Giới thiệu

Better Auth là thư viện xác thực hiện đại cho ứng dụng web/mobile, hỗ trợ session, account, verification, adapter database, integration với client và plugin quản trị.

#### Ưu điểm

- Giảm rủi ro tự triển khai credential/session handling từ đầu.
- Có adapter cho Drizzle và tích hợp được với NestJS.
- Dễ dùng chung cho backend, web, admin và mobile.
- Hỗ trợ quản lý session, account, verification và admin-related capability.

#### Nhược điểm

- Hệ thống phụ thuộc vào contract của thư viện và adapter.
- Một số luồng nâng cao như impersonation, social login hoặc policy riêng cần cấu hình kỹ.
- Debug lỗi session trên nhiều client có thể cần hiểu sâu cookie/header/token flow.

#### Lý do lựa chọn

Hệ thống có nhiều vai trò và nhiều bề mặt client. Better Auth giúp chuẩn hóa authentication/session, giảm rủi ro bảo mật và cho phép nhóm tập trung vào nghiệp vụ food delivery thay vì tự xây authentication framework.

### 2.1.9 Cloudinary

#### Giới thiệu

Cloudinary là dịch vụ cloud media hỗ trợ upload, lưu trữ, tối ưu và phân phối hình ảnh qua CDN.

#### Ưu điểm

- Tách binary image khỏi database nghiệp vụ.
- Cung cấp secure URL, public ID, metadata và tối ưu phân phối ảnh.
- Giảm chi phí vận hành hạ tầng file storage riêng.
- Phù hợp với ảnh nhà hàng, ảnh bìa và ảnh món ăn.

#### Nhược điểm

- Phụ thuộc vào provider bên ngoài.
- Cần bảo vệ API key, secret và upload signature.
- Cần chính sách kiểm soát loại file/kích thước để tránh lạm dụng.

#### Lý do lựa chọn

Restaurant catalog và menu cần hình ảnh để tăng khả năng khám phá món ăn. Cloudinary giúp quản lý media asset chuyên dụng, còn database chỉ lưu metadata và URL phục vụ giao diện web/mobile.

### 2.1.10 Firebase Cloud Messaging và SMTP

#### Giới thiệu

Firebase Cloud Messaging cung cấp push notification đa nền tảng. SMTP provider phục vụ email transactional như xác nhận, thông báo giao dịch hoặc thông báo trạng thái quan trọng.

#### Ưu điểm

- Push notification phù hợp với mobile app khi người dùng không mở ứng dụng.
- Email là kênh dự phòng cho các sự kiện cần lưu vết hoặc thông báo chính thức.
- Có thể kết hợp in-app, push và email để tăng khả năng nhận thông tin.
- Device token và delivery log giúp quản lý trạng thái gửi.

#### Nhược điểm

- Push token có thể hết hạn, bị vô hiệu hoặc thay đổi theo thiết bị.
- FCM/SMTP là external provider nên có thể gặp lỗi mạng, quota hoặc credential.
- Cần xử lý quiet hours, preference, retry và log thất bại.

#### Lý do lựa chọn

Food delivery cần thông báo tức thời về đơn mới, trạng thái đơn, thanh toán và giao hàng. FCM, SMTP và in-app notification giúp hệ thống duy trì giao tiếp đa kênh với customer, restaurant, shipper và admin.

### 2.1.11 VNPay

#### Giới thiệu

VNPay là cổng thanh toán trực tuyến phổ biến tại Việt Nam, hỗ trợ mô hình redirect payment, return URL và Instant Payment Notification.

#### Ưu điểm

- Phù hợp với bối cảnh thanh toán điện tử tại Việt Nam.
- Có cơ chế chữ ký HMAC để xác minh callback.
- Tách trải nghiệm thanh toán khỏi hệ thống food delivery nhưng vẫn cho phép đồng bộ trạng thái qua IPN.
- Có sandbox/manual test flow phù hợp giai đoạn phát triển.

#### Nhược điểm

- Luồng redirect và IPN cần xử lý idempotency, timeout và duplicate callback.
- Return URL không nên là nguồn ghi nhận trạng thái nghiệp vụ vì có thể bị người dùng can thiệp.
- Refund/reconciliation đòi hỏi quy trình vận hành chặt hơn COD.

#### Lý do lựa chọn

UIT Food cần hỗ trợ thanh toán online ngoài COD. VNPay là lựa chọn phù hợp với thị trường Việt Nam và đủ phức tạp để thể hiện năng lực tích hợp provider tài chính, xác minh chữ ký, quản lý transaction và đồng bộ trạng thái đơn hàng.

### 2.1.12 OpenTelemetry, Grafana Faro, PostHog và Sentry

#### Giới thiệu

Observability là tập hợp kỹ thuật giúp quan sát hệ thống thông qua logs, metrics, traces, frontend telemetry, error reporting và product analytics. OpenTelemetry cung cấp chuẩn instrumentation cho backend; Grafana Faro phục vụ frontend telemetry; PostHog phục vụ product analytics; Sentry phục vụ error monitoring cho mobile.

#### Ưu điểm

- Giúp phát hiện lỗi, đo latency, theo dõi request và phân tích hành vi người dùng.
- Tách quan sát kỹ thuật khỏi logic nghiệp vụ.
- Hỗ trợ điều tra sự cố qua correlation ID, route telemetry, redaction và structured logging.
- Cần thiết cho hệ thống có payment, order lifecycle và realtime notification.

#### Nhược điểm

- Tăng độ phức tạp cấu hình và chi phí vận hành.
- Cần kiểm soát dữ liệu nhạy cảm trước khi gửi logs/traces ra provider.
- Một số dashboard/alert chỉ có giá trị khi triển khai production đủ lâu.

#### Lý do lựa chọn

UIT Food có nhiều luồng khó debug nếu chỉ dựa vào console log: checkout, payment IPN, promotion rollback, notification fan-out và realtime connection. Observability giúp hệ thống có khả năng vận hành và hỗ trợ sự cố tốt hơn, đặc biệt khi triển khai lên môi trường cloud.

### 2.1.13 Jest, Supertest và ts-jest

#### Giới thiệu

Jest là framework kiểm thử JavaScript/TypeScript. ts-jest hỗ trợ chạy test TypeScript. Supertest dùng để kiểm thử HTTP endpoint ở mức integration/e2e.

#### Ưu điểm

- Phù hợp với unit test service, handler, utility, validator và adapter.
- Có thể chạy e2e test cho NestJS API với HTTP request thật.
- Dễ tích hợp vào CI pipeline.
- Hỗ trợ coverage report và test isolation.

#### Nhược điểm

- Test e2e cần môi trường PostgreSQL/Redis ổn định.
- Mock quá mức có thể làm test xa hành vi thực tế.
- Test bất đồng bộ với WebSocket, schedule task và provider bên ngoài cần thiết kế fixture cẩn thận.

#### Lý do lựa chọn

Food delivery có nhiều invariants cần tự động kiểm tra: single-restaurant cart, order transition, VNPay IPN, promotion reservation, notification channel, review eligibility và observability redaction. Jest/Supertest phù hợp để phủ cả unit test và API e2e test.

### 2.1.14 Docker, GitHub Actions, GHCR, Render, Terraform và Turborepo

#### Giới thiệu

Docker đóng gói ứng dụng thành image. GitHub Actions chạy CI/CD. GHCR lưu container images. Render chạy service production. Terraform mô tả hạ tầng Render. Turborepo điều phối build/lint/test trong monorepo.

#### Ưu điểm

- Docker bảo đảm môi trường build và runtime ổn định.
- GitHub Actions tự động hóa lint, typecheck, audit, test, build, migration sync và e2e.
- GHCR tạo kho image có tag theo branch và commit.
- Render đơn giản hóa triển khai web/API/database cho nhóm nhỏ.
- Terraform giúp mô tả hạ tầng có thể review và version.
- Turborepo giúp monorepo build/test có cache và affected task.

#### Nhược điểm

- CI/CD cần quản lý nhiều secret và biến môi trường.
- Docker image monorepo cần prune/build đúng để tránh image quá lớn.
- Terraform state và Render service cần quy trình quản trị cẩn thận.
- Web/mobile chưa có test tự động tương đương API nên chất lượng client cần tăng ở giai đoạn sau.

#### Lý do lựa chọn

UIT Food là monorepo gồm API, web, admin và mobile. Bộ công cụ này giúp hệ thống có quy trình phát triển, kiểm thử, đóng gói và triển khai rõ ràng, phù hợp với đồ án cần chứng minh không chỉ có code chạy được mà còn có pipeline vận hành.

### 2.1.15 Swagger/OpenAPI và Scalar API Reference

#### Giới thiệu

OpenAPI là chuẩn mô tả REST API. SwaggerModule trong NestJS có thể sinh OpenAPI document từ controller/decorator, còn Scalar API Reference cung cấp giao diện đọc và thử API hiện đại.

#### Ưu điểm

- Giúp frontend, mobile và tester hiểu contract API.
- Hỗ trợ bearer auth, schema, request body, response và tag grouping.
- Giảm chi phí giao tiếp giữa backend và client.
- Có thể gộp tài liệu Better Auth endpoints với NestJS endpoints.

#### Nhược điểm

- Tài liệu chỉ đúng khi decorator và DTO được duy trì đầy đủ.
- Một số endpoint dynamic hoặc provider callback cần mô tả thủ công để dễ hiểu.
- OpenAPI không thay thế kiểm thử contract thực tế.

#### Lý do lựa chọn

Hệ thống có nhiều endpoint cho restaurant, menu, cart, order, payment, promotion, notification và review. OpenAPI/Scalar giúp biến API thành tài sản kỹ thuật có thể kiểm tra, hỗ trợ phát triển client và đánh giá đồ án.

### 2.1.16 Zod, class-validator và ValidationPipe

#### Giới thiệu

Zod là thư viện validation/schema runtime thường dùng cho environment variables và dữ liệu cấu hình. class-validator kết hợp class-transformer và NestJS ValidationPipe để validate DTO từ request client.

#### Ưu điểm

- Zod giúp fail-fast khi thiếu hoặc sai biến môi trường quan trọng.
- class-validator giúp chặn payload sai trước khi vào service layer.
- ValidationPipe có thể transform dữ liệu query/body về đúng kiểu.
- Phù hợp với API nhiều endpoint và nhiều actor.

#### Nhược điểm

- Validation phải được duy trì đồng bộ với domain invariant.
- DTO validation không thay thế constraint ở database hoặc rule trong service.
- Nếu thông báo lỗi không được thiết kế tốt, người dùng cuối khó sửa dữ liệu nhập.

#### Lý do lựa chọn

UIT Food xử lý dữ liệu nhạy cảm như payment callback, promotion code, order transition và review text. Validation runtime là lớp bảo vệ bắt buộc trước service logic, trong khi Zod giúp đảm bảo backend không khởi động với cấu hình thiếu hoặc nguy hiểm.

### 2.1.17 Client State, UI, Realtime, Mapping và Visualization Libraries

#### Giới thiệu

Bên cạnh framework chính, UIT Food sử dụng một nhóm thư viện hỗ trợ trải nghiệm client và giao tiếp thời gian thực. Web/admin sử dụng TanStack Query cho server state, React Hook Form và Zod cho form validation, React Router cho điều hướng, Zustand cho một số state cục bộ, Tailwind CSS và các UI primitive cho giao diện. Admin dashboard dùng Recharts để trực quan hóa số liệu. Mobile sử dụng NativeWind, Expo Router, React Navigation, MapLibre React Native và các Expo module cho location/notification. Realtime notification dựa trên Socket.IO ở backend và client.

#### Ưu điểm

- TanStack Query giúp chuẩn hóa cache, refetch, loading/error state và invalidation ở các màn hình gọi API nhiều.
- React Hook Form kết hợp Zod giúp form nhẹ, dễ validate và ít re-render không cần thiết.
- Socket.IO phù hợp cho notification và trạng thái realtime vì hỗ trợ WebSocket cùng cơ chế fallback.
- Recharts, Leaflet và MapLibre giúp dashboard, bản đồ và dữ liệu không gian được trình bày trực quan hơn.
- Tailwind/NativeWind và UI primitives giúp các ứng dụng client giữ được tốc độ phát triển nhanh nhưng vẫn có cấu trúc component rõ.

#### Nhược điểm

- Nhiều thư viện client làm tăng chi phí học tập và rủi ro lệch convention giữa web, admin và mobile.
- Cache phía client cần được invalidation đúng; nếu không, UI có thể hiển thị dữ liệu cũ sau khi order hoặc promotion thay đổi.
- Realtime connection cần xử lý mất kết nối, reconnect và fallback để tránh gây hiểu nhầm cho người dùng.
- Mapping library và charting library làm tăng kích thước bundle nếu import không kiểm soát.

#### Lý do lựa chọn

Food delivery là hệ thống có nhiều màn hình dữ liệu động: danh sách nhà hàng, giỏ hàng, đơn hàng, inbox, dashboard vận hành và bản đồ giao hàng. Nhóm thư viện này giúp client phản hồi nhanh, giảm code lặp ở phần gọi API, hỗ trợ realtime notification và trình bày dữ liệu vận hành dễ đọc hơn. Việc dùng cùng hệ sinh thái TypeScript cũng giúp schema, DTO và validation nhất quán hơn giữa backend và các client.

## 2.2 Các mô hình AI áp dụng

### 2.2.1 Bài toán

Nền tảng food delivery không chỉ cần xử lý đặt đơn và giao hàng, mà còn cần hiểu chất lượng trải nghiệm sau giao. Khách hàng thường đánh giá món ăn bằng điểm sao, bình luận ngắn và đôi khi ảnh chụp. Những dữ liệu này chứa tín hiệu quan trọng về chất lượng món, cách đóng gói, độ tươi, độ đúng món, trải nghiệm giao hàng và cảm nhận tổng thể.

Nếu chỉ thống kê điểm sao trung bình, hệ thống dễ bỏ lỡ nguyên nhân sâu hơn. Hai nhà hàng có cùng điểm 4.2/5 có thể gặp vấn đề rất khác nhau: một bên bị chê vì giao chậm, một bên bị chê vì món bị nguội, hình ảnh khác mô tả hoặc bao bì kém. Vì vậy, bài toán AI được đặt ra là đánh giá chất lượng sản phẩm/dịch vụ từ dữ liệu đa phương thức gồm ảnh và văn bản, sau đó sinh ra giải thích có thể hiểu được.

### 2.2.2 Động lực áp dụng AI

Động lực áp dụng AI đến từ ba nhu cầu chính. Thứ nhất, nền tảng cần hỗ trợ nhà hàng cải thiện chất lượng bằng phản hồi có cấu trúc thay vì chỉ nhận comment rời rạc. Thứ hai, đội ngũ vận hành cần phát hiện xu hướng giảm chất lượng, sản phẩm thường bị phàn nàn hoặc trải nghiệm giao hàng không ổn định. Thứ ba, người dùng cần một hệ thống đánh giá đáng tin cậy hơn, không chỉ dựa trên điểm sao mà có thể giải thích lý do.

Trong lộ trình mở rộng, AI có thể tạo ra các khả năng như quality score, factor-level prediction, cảnh báo món có rủi ro chất lượng, phân tích sentiment, gợi ý cải thiện cho nhà hàng và hỗ trợ moderation review.

### 2.2.3 Hạn chế của ảnh đơn lẻ

Ảnh cung cấp tín hiệu trực quan mạnh: món ăn có đúng hình dạng không, bao bì có bị hỏng không, màu sắc có bất thường không, khẩu phần có thiếu không hoặc trình bày có kém không. Tuy nhiên, ảnh đơn lẻ không hiểu đầy đủ bối cảnh. Một ảnh món ăn đẹp không bảo đảm món ngon, giao đúng giờ hoặc đúng nhiệt độ. Ảnh cũng có thể bị thiếu sáng, chụp góc xấu, bị crop hoặc không thể hiện vấn đề mà khách hàng thật sự gặp.

Vì vậy, mô hình chỉ dựa vào ảnh dễ đánh giá sai các vấn đề mang tính cảm nhận như vị quá mặn, giao trễ, thiếu topping, shipper giao nhầm hoặc trải nghiệm không đúng kỳ vọng.

### 2.2.4 Hạn chế của văn bản đơn lẻ

Văn bản review chứa cảm nhận trực tiếp của khách hàng, nhưng thường ngắn, nhiều slang, lỗi chính tả, emoji, tiếng Việt không dấu, code-mixed tiếng Anh/Việt hoặc nhận xét mơ hồ như “ổn”, “tạm”, “không như hình”. Một số review mang tính chủ quan cao, trong khi có review thiếu mô tả cụ thể.

Nếu chỉ dùng text, mô hình không quan sát được bằng chứng hình ảnh. Khi khách hàng nói “món bị cháy”, “hộp bị móp” hoặc “không giống hình”, hệ thống cần ảnh để kiểm tra mức độ và vị trí vấn đề. Text đơn lẻ cũng khó phát hiện trường hợp review tích cực nhưng ảnh cho thấy chất lượng đóng gói kém.

### 2.2.5 Lý do cần Multimodal AI

Multimodal AI kết hợp cả ảnh và văn bản để tận dụng tín hiệu bổ sung. Ảnh trả lời câu hỏi “hệ thống nhìn thấy gì”; văn bản trả lời câu hỏi “khách hàng cảm nhận gì”. Khi hai nguồn dữ liệu khớp nhau, dự đoán đáng tin cậy hơn. Khi hai nguồn mâu thuẫn, mô hình có thể học cách cân bằng hoặc đánh dấu mẫu cần kiểm tra lại.

### 2.2.6 ConvNeXt

#### Giới thiệu

ConvNeXt là kiến trúc convolutional network hiện đại, kế thừa ưu điểm của CNN truyền thống nhưng được cải tiến để cạnh tranh tốt hơn với vision transformer trong nhiều bài toán thị giác.

#### Cách áp dụng

Ảnh món ăn hoặc ảnh sản phẩm được resize, normalize và đưa vào ConvNeXt để trích xuất visual embedding. Embedding này biểu diễn các đặc trưng như màu sắc, bề mặt, hình dạng, cấu trúc món, lỗi bao bì hoặc dấu hiệu bất thường. Sau đó, embedding ảnh được đưa sang fusion layer để kết hợp với embedding văn bản.

#### Giá trị đối với hệ thống

ConvNeXt giúp hệ thống hiểu tín hiệu thị giác từ review image. Trong food delivery, đây là nguồn dữ liệu quan trọng để đánh giá chất lượng trình bày, đóng gói, sai lệch so với kỳ vọng và các dấu hiệu lỗi có thể quan sát được.

### 2.2.7 XLM-RoBERTa

#### Giới thiệu

XLM-RoBERTa là mô hình transformer đa ngôn ngữ, phù hợp với dữ liệu review có nhiều ngôn ngữ, từ lóng, viết tắt và code-mixed.

#### Cách áp dụng

Review text được làm sạch, tokenize và đưa qua XLM-RoBERTa để tạo contextual embedding. Embedding này không chỉ biểu diễn từ khóa đơn lẻ mà còn nắm bắt ngữ cảnh, sắc thái và quan hệ giữa các cụm từ trong câu.

#### Giá trị đối với hệ thống

Trong môi trường Việt Nam, review có thể chứa tiếng Việt có dấu, không dấu, tiếng Anh, emoji và cách diễn đạt ngắn. XLM-RoBERTa giúp hệ thống đọc các phản hồi này tốt hơn so với các mô hình đơn ngôn ngữ, đồng thời cung cấp tín hiệu ngữ nghĩa cho fusion layer.

### 2.2.8 Fusion Layer

Fusion layer là lớp kết hợp embedding ảnh từ ConvNeXt và embedding văn bản từ XLM-RoBERTa. Hai hướng thiết kế chính gồm concatenation và cross-attention.

Với concatenation, hệ thống ghép hai vector embedding rồi đưa qua các lớp fully connected để dự đoán overall quality score và các factor-level scores. Cách này đơn giản, dễ huấn luyện và phù hợp baseline.

Với cross-attention, mô hình cho phép tín hiệu ảnh và văn bản chú ý lẫn nhau. Cách này hữu ích khi một review nhắc đến chi tiết cụ thể trong ảnh, hoặc khi ảnh và text có dấu hiệu mâu thuẫn.

Fusion layer là điểm trung tâm của bài toán đa phương thức vì nó quyết định cách hệ thống kết hợp “thấy” và “hiểu” trước khi đưa ra đánh giá cuối cùng.

### 2.2.9 Explainable AI

Explainable AI giúp kết quả dự đoán không còn là một con số khó hiểu. Các kỹ thuật đề xuất gồm:

- **Grad-CAM**: chỉ ra vùng ảnh ảnh hưởng mạnh đến dự đoán.
- **SHAP**: ước lượng mức đóng góp của đặc trưng vào đầu ra.
- **LIME**: tạo giải thích cục bộ cho từng mẫu dữ liệu.

Trong bối cảnh food delivery, explainability giúp nhà hàng biết vì sao món bị đánh giá thấp, giúp quản trị viên hiểu mẫu review đáng nghi và giúp khách hàng tin hơn vào đánh giá tổng hợp của nền tảng.

### 2.2.10 AI Agent

AI Agent là lớp diễn giải kết quả mô hình thành ngôn ngữ tự nhiên. Thay vì chỉ trả về qualityScore = 0.72, hệ thống có thể sinh mô tả như: “Điểm chất lượng giảm chủ yếu do bình luận tiêu cực về độ nguội của món và vùng ảnh cho thấy bao bì bị móp.”

Vai trò của AI Agent là biến output kỹ thuật thành insight có thể dùng được cho nhà hàng, quản trị viên và người dùng cuối.

### 2.2.11 Tích hợp AI vào hệ thống UIT Food

Trong kiến trúc mở rộng của UIT Food, AI không đứng ngoài nền tảng mà được đặt như một năng lực phân tích hậu giao hàng xoay quanh Review BC. Backend NestJS vẫn là điểm tiếp nhận nghiệp vụ chính: khách hàng gửi review qua mobile app, Review BC kiểm tra điều kiện đánh giá, lưu review, cập nhật rating projection của nhà hàng và phát sự kiện sau commit. Từ đây, lớp AI được kích hoạt như một pipeline phân tích bất đồng bộ, giúp hệ thống biến phản hồi thô thành báo cáo chất lượng có thể hành động.

Vị trí hợp lý của AI là một dịch vụ phân tích độc lập nhưng nằm trong biên kiến trúc UIT Food, kết nối với backend thông qua integration boundary rõ ràng. Cách bố trí này giữ cho Ordering, Review và Dashboard không phải mang logic machine learning bên trong business module, đồng thời cho phép thay đổi mô hình, chiến lược inference hay hạ tầng GPU mà không làm biến động lõi nghiệp vụ của nền tảng.

Những module tham gia trực tiếp vào luồng này gồm:

- Review BC: nguồn dữ liệu nghiệp vụ chính của AI, sở hữu reviews, kiểm soát eligibility và phát sinh sự kiện sau khi review được ghi nhận hợp lệ.
- Ordering BC: cung cấp ngữ cảnh đơn hàng và trạng thái đã giao để bảo đảm dữ liệu đầu vào là phản hồi sau trải nghiệm thực tế.
- Restaurant Catalog BC: nhận rating projection đã được cập nhật và tiếp tục dùng kết quả đó trong discovery/search.
- Image BC: có thể mở rộng để quản lý metadata ảnh review khi hệ thống bổ sung review_images hoặc cơ chế liên kết review với media asset.
- Dashboard tầng restaurant/admin: là nơi tiêu thụ kết quả AI dưới dạng quality score, factor score, xu hướng suy giảm chất lượng, cảnh báo theo món hoặc theo nhà hàng.

Dữ liệu đầu vào của AI không chỉ là ảnh và bình luận. Một bản ghi phân tích hoàn chỉnh nên bao gồm điểm sao, comment, tag, thời điểm review, nhà hàng, món/đơn liên quan, trạng thái giao hàng, cùng metadata ảnh nếu khách hàng gửi ảnh minh họa. Điều này giúp mô hình không chỉ dự đoán cảm xúc tổng quát mà còn liên kết chất lượng cảm nhận với bối cảnh vận hành thực tế.

Kết quả đầu ra của AI được sử dụng ở hai lớp. Lớp thứ nhất là restaurant dashboard, nơi chủ nhà hàng cần xem quality report, nguyên nhân chính làm giảm điểm và nhóm món cần cải thiện. Lớp thứ hai là admin dashboard, nơi đội ngũ vận hành quan sát xu hướng chất lượng, phát hiện cụm review bất thường, hỗ trợ moderation và ưu tiên kiểm tra các nhà hàng có tín hiệu suy giảm liên tục.

Vai trò của Review BC trong kiến trúc này là giữ vai trò source of truth của feedback sau giao hàng. AI không thay thế review, mà đọc review để tạo lớp diễn giải sâu hơn. Vai trò của dashboard là tiêu thụ kết quả phân tích thay vì tự suy luận. Nhờ đó, chuỗi giá trị dữ liệu được giữ mạch lạc: dữ liệu phát sinh ở giao dịch, được xác thực ở domain, được phân tích ở lớp AI, rồi quay trở lại hỗ trợ quyết định vận hành.

Ở góc nhìn kiến trúc, AI vì vậy nên được hiểu là một phần mở rộng của hệ thống UIT Food ở giai đoạn sau giao hàng. Nó bắt đầu từ dữ liệu nghiệp vụ thật do nền tảng tạo ra, quay lại phục vụ dashboard, moderation và cải thiện chất lượng nhà hàng. Cách đặt này giúp đề tài AI gắn tự nhiên với bài toán food delivery thay vì trở thành một phụ lục tách rời.

### 2.2.12 Quy trình áp dụng AI vào hệ thống

### 2.2.13 Training và Evaluation

Dữ liệu huấn luyện gồm ảnh sản phẩm/món ăn và review text. Dữ liệu cần được làm sạch do có nhiễu, ngôn ngữ không chuẩn, ảnh chất lượng thấp, nhãn không đồng đều và phản hồi chủ quan.

Chiến lược huấn luyện gồm:

- Bắt đầu từ ConvNeXt và XLM-RoBERTa pretrained.
- Fine-tune theo giai đoạn để tránh overfitting trên dữ liệu nhỏ.
- Dùng MSE/MAE cho bài toán regression overall score.
- Dùng Cross Entropy hoặc Binary Cross Entropy cho factor-level classification/multi-label.
- Dùng AdamW, learning-rate warmup, dropout và early stopping.

Các metric đánh giá gồm MAE, MSE, RMSE, Pearson/Spearman correlation cho regression; Accuracy, Precision, Recall, F1-score và Confusion Matrix cho classification; ngoài ra cần so sánh mô hình ảnh-only, text-only và multimodal để chứng minh giá trị của fusion.

# Chương 3. PHÂN TÍCH VÀ THIẾT KẾ HỆ THỐNG

## 3.1 Kiến trúc hệ thống

Kiến trúc UIT Food được tổ chức theo modular monolith. Backend chạy trong một NestJS application duy nhất, nhưng các miền nghiệp vụ được tách thành bounded context: Auth, Restaurant Catalog, Image, Ordering, Payment, Promotion, Notification, Review & Rating và Admin/Governance. Cách tổ chức này giúp nhóm giữ chi phí triển khai thấp trong giai đoạn đồ án, đồng thời vẫn kiểm soát được ranh giới domain, data ownership và khả năng mở rộng về sau.

Ở mức kiến trúc, hệ thống có ba nguyên tắc xuyên suốt:

- Ranh giới nghiệp vụ được thể hiện bằng module, schema, repository, service và event contract riêng.
- Dữ liệu bền vững nằm trong PostgreSQL, dữ liệu runtime tốc độ cao nằm trong Redis, còn media asset nằm ngoài database qua Cloudinary.
- Các tích hợp có biến động cao như payment, promotion, notification và media được đặt sau port/adapter hoặc provider để giảm coupling với luồng nghiệp vụ chính.

### 3.1.1 Logical View

Logical View trình bày hệ thống ở mức business capability. Các actor chính tương tác với các bounded context thay vì tương tác trực tiếp với bảng dữ liệu hay provider kỹ thuật. View này cho thấy Ordering là miền trung tâm của transaction đặt món, trong khi Payment, Promotion và Notification tham gia thông qua port, event và snapshot.

***Hình 3.1. Logical View***

Giải thích:

- Auth BC cung cấp danh tính, session, role và profile cho tất cả actor.
- Restaurant Catalog BC sở hữu nhà hàng, menu, tìm kiếm, delivery zone và availability.
- Ordering BC sở hữu cart, checkout, order lifecycle, order history và snapshot cần thiết để đặt đơn.
- Payment BC xử lý giao dịch VNPay, trạng thái thanh toán và hoàn tiền.
- Promotion BC xử lý luật khuyến mãi, coupon và reservation trong checkout.
- Notification BC xử lý inbox, push, email, preference và delivery log.
- Review & Rating BC xử lý đánh giá sau giao hàng và tổng hợp rating.
- Admin/Governance BC xử lý phê duyệt đối tác, giám sát, vai trò và audit.

### 3.1.2 Runtime View

Runtime View mô tả các luồng động có ảnh hưởng lớn nhất đến tính đúng đắn của hệ thống: tạo đơn, đồng bộ dữ liệu xuyên bounded context, xử lý thanh toán và bù trừ, cùng vòng đời giao hàng đến review.

#### 3.1.2.1 Order Placement Runtime

***Hình 3.2.1. Order Placement Runtime***

- Mục tiêu: biến giỏ hàng tạm thời thành một order bền vững, đúng giá, đúng vùng giao và không bị tạo lặp.
- Luồng xử lý: checkout đọc cart từ Redis, lấy snapshot nhà hàng và menu ở Ordering BC, kiểm tra điều kiện giao hàng, áp dụng khuyến mãi, ghi order cùng order items vào PostgreSQL, sau đó mới khởi tạo các tác vụ phụ như thanh toán VNPay và thông báo.
- Vai trò EventBus: EventBus tách phần “tạo đơn” khỏi các phản ứng sau commit như notification, giúp luồng đặt đơn giữ trọng tâm vào transaction chính thay vì gọi chồng nhiều service phụ thuộc trực tiếp.
- Vai trò Redis: Redis giữ cart, khóa checkout và kết quả idempotency. Nhờ vậy request retry hoặc double-tap ở giao diện không làm phát sinh nhiều order khác nhau cho cùng một cart.
- Vai trò Idempotency: idempotency key là lớp bảo vệ ở cạnh request, còn UNIQUE(cart_id) là lớp bảo vệ ở cạnh persistence. Hai lớp này kết hợp để giảm rủi ro trùng đơn khi mạng chập chờn hoặc người dùng gửi lại yêu cầu.
- Kết luận: runtime packet này thể hiện rõ triết lý của UIT Food ở luồng trọng yếu nhất: dữ liệu runtime ở Redis, dữ liệu nghiệp vụ bền vững ở PostgreSQL, còn side effects được trì hoãn đến sau khi order đã ổn định.

#### 3.1.2.2 Event & ACL Synchronization Runtime

***Hình 3.2.2. Event & ACL Synchronization Runtime***

- Mục tiêu: bảo đảm Ordering và Notification có dữ liệu cục bộ đủ dùng cho các quyết định runtime mà không phải phụ thuộc trực tiếp vào bảng của Restaurant Catalog.
- Luồng xử lý: sau khi Catalog lưu thay đổi của restaurant, menu hoặc delivery zone, hệ thống phát domain event; các projector trong Ordering và Notification nhận sự kiện rồi cập nhật snapshot nội bộ của chính bounded context đó.
- Vai trò ACL Snapshot: snapshot là lớp read model cục bộ, chỉ giữ đúng phần dữ liệu downstream cần. Ordering cần tên nhà hàng, trạng thái mở/đóng, menu item và delivery zone để checkout; Notification cần owner routing data để chuyển đúng thông báo.
- Eventual Consistency: dữ liệu giữa source context và consumer context không đồng bộ tuyệt đối từng mili giây, nhưng được đồng bộ đủ nhanh cho các luồng nghiệp vụ. Đổi lại, checkout không cần cross-BC join và notification không phải gọi ngược về Catalog trong thời điểm phát sinh sự kiện.
- Kết luận: runtime packet này cho thấy UIT Food ưu tiên ranh giới domain và độ ổn định của checkout hơn việc truy cập trực tiếp dữ liệu nguồn ở mọi nơi.

#### 3.1.2.3 Payment & Compensation Runtime

***Hình 3.2.3. Payment & Compensation Runtime***

- Mục tiêu: giữ cho trạng thái order, payment transaction, promotion usage và notification không bị lệch nhau khi thanh toán thất bại, hết hạn hoặc đơn đã thanh toán bị hủy.
- Payment Success: khi VNPay callback hợp lệ và transaction được xác minh thành công, Payment BC cập nhật transaction sang trạng thái hoàn tất, sau đó luồng Ordering có thể chuyển order VNPay từ chờ thanh toán sang đã thanh toán để tiếp tục vòng đời xử lý.
- Payment Failure: nhánh đầu của sơ đồ cho thấy callback thất bại hoặc timeout không dừng ở Payment BC. Sau khi transaction bị đánh dấu failed/expired, hệ thống phát sự kiện để Ordering hủy đơn liên quan, tránh giữ lại một order chờ xử lý nhưng không còn khả năng thanh toán hợp lệ.
- Compensation Flow: nếu một đơn đã thanh toán bị hủy về sau, hệ thống kích hoạt hoàn tác gồm refund state ở Payment BC, rollback reservation ở Promotion BC và thông báo cho các bên liên quan. Đây là phần quan trọng để giữ cho dữ liệu tài chính và ưu đãi không bị “mắc kẹt” sau một quyết định hủy đơn.
- Kết luận: runtime packet này thể hiện tư duy thiết kế bù trừ của UIT Food: không cố ép mọi thứ vào một transaction xuyên module, mà dùng state machine cộng với sự kiện hậu xử lý để đạt tính nhất quán nghiệp vụ.

#### 3.1.2.4 Delivery & Review Runtime

***Hình 3.2.4. Delivery & Review Runtime***

- Mục tiêu: nối trạng thái giao hàng hoàn tất với vòng phản hồi sau giao hàng, để review trở thành một phần của lifecycle dịch vụ chứ không chỉ là tính năng bổ sung ở giao diện.
- Delivery Lifecycle: shipper xác nhận giao thành công, Ordering cập nhật trạng thái bằng optimistic locking, ghi order status log và phát sự kiện để Notification thông báo cho khách hàng. Nhờ đó, cột mốc delivered được ghi nhận rõ ràng trước khi hệ thống mở quyền đánh giá.
- Review Eligibility: Review BC không tự đọc tùy ý toàn bộ nghiệp vụ Ordering mà đi qua một contract kiểm tra eligibility. Contract này xác nhận order tồn tại, thuộc về đúng customer và đã đi đến trạng thái cho phép review trước khi Review BC chấp nhận ghi nhận phản hồi.
- Future AI Integration: sau khi review được lưu và rating projection được cập nhật, ReviewSubmittedEvent là điểm móc tự nhiên để kích hoạt AI Quality Pipeline. Pipeline này có thể đọc comment, stars, tags và ảnh review mở rộng trong tương lai, sinh quality report rồi đẩy về dashboard cho nhà hàng và quản trị viên.
- Kết luận: runtime packet cuối cùng cho thấy UIT Food khép kín vòng phản hồi dịch vụ: từ giao hàng, thông báo, đánh giá đến phân tích chất lượng. Đây là nền tảng tốt để AI gắn vào hệ thống như một lớp tăng cường giá trị sau giao dịch.

### 3.1.3 Implementation View

Implementation View ánh xạ các quyết định kiến trúc vào cấu trúc mã nguồn. Mỗi bounded context có chuỗi controller, service, repository và schema tương ứng. Các provider bên ngoài như VNPay, Cloudinary, FCM và SMTP được đặt ở lớp adapter/provider thay vì trộn trực tiếp vào core business flow.

***Hình 3.3. Implementation View***

Giải thích:

- apps/api/src/module/auth quản lý identity/session/role.
- apps/api/src/module/restaurant-catalog quản lý restaurant, menu, search, modifiers và delivery zones.
- apps/api/src/module/ordering quản lý cart, checkout, order, lifecycle, order history, analytics và ACL snapshots.
- apps/api/src/module/payment quản lý payment transaction, VNPay service, IPN handler và refund event handler.
- apps/api/src/module/promotion quản lý promotion, coupon, usage và pricing engine.
- apps/api/src/module/notification quản lý notification, preferences, device token, channel dispatcher, gateway và delivery log.
- apps/api/src/module/review quản lý review submission và rating data.
- apps/web, apps/admin và apps/mobile là ba client application tương ứng với restaurant portal, admin portal và customer mobile app.

### 3.1.4 Deployment View

Deployment View mô tả topology triển khai mục tiêu của hệ thống: client thiết bị di động/trình duyệt, API container, web/admin static service, PostgreSQL, Redis/Valkey, GHCR, GitHub Actions, Render deploy hooks và các external providers.

***Hình 3.4. Deployment View***

Giải thích:

- GitHub Actions chạy validation, test, build và đóng gói image.
- GHCR lưu image API, web và admin với tag theo branch/commit.
- Render chạy service bằng image đã build, giúp tách build artifact khỏi runtime.
- PostgreSQL và Redis là các thành phần dùng chung cho các API instance.
- VNPay, Cloudinary, FCM và SMTP là provider bên ngoài cần cấu hình secret và quan sát lỗi.

### 3.1.5 Architectural Decisions

#### ADR-001 — Adopt Modular Monolith Architecture

**Bối cảnh**

UIT Food là nền tảng nhiều vai trò với các miền nghiệp vụ thay đổi vì những lý do khác nhau: xác thực người dùng, catalog nhà hàng, giỏ hàng, đặt đơn, thanh toán, khuyến mãi, thông báo, review và quản trị vận hành. Bài toán đặt ra là phải giữ ranh giới nghiệp vụ rõ ràng nhưng vẫn bảo đảm triển khai đơn giản, dễ chạy local, dễ kiểm thử và phù hợp với nguồn lực ở quy mô đồ án/capstone.

**Các phương án được xem xét**

- Candidate A: layered monolith, tổ chức code chủ yếu theo controller, service, repository và utility chung.
- Candidate B: microservices, tách Ordering, Payment, Promotion, Notification, Catalog và Review thành các service triển khai độc lập.
- Candidate C: modular monolith, giữ một backend deployable nhưng phân tách chặt theo bounded context và contract nội bộ.

**So sánh và đánh đổi**

***Bảng 3.1. ADR-001 — Adopt Modular Monolith Architecture***

| Tiêu chí | Candidate A | Candidate B | Candidate C |
| --- | --- | --- | --- |
| Ranh giới domain | Yếu, dễ trộn business logic | Rất mạnh do tách process | Mạnh ở mức module và contract |
| Chi phí vận hành | Thấp | Cao nhất | Thấp đến trung bình |
| Độ phức tạp checkout | Dễ bắt đầu nhưng dễ rối về sau | Cao do phân tán transaction và communication | Cân bằng giữa rõ domain và đơn giản runtime |
| Kiểm thử end-to-end | Dễ chạy nhưng khó cô lập domain | Khó hơn do nhiều service phụ thuộc | Dễ chạy và vẫn test được theo BC |
| Khả năng mở rộng tương lai | Bị giới hạn bởi cấu trúc layer | Tốt nhưng tốn chi phí sớm | Có đường tách service về sau |

**Quyết định**

Backend được tổ chức theo modular monolith.

**Lý do lựa chọn**

Phương án này giữ được một runtime duy nhất cho các luồng nhạy cảm như checkout và payment, đồng thời vẫn thể hiện rõ ownership của Auth, Restaurant Catalog, Ordering, Payment, Promotion, Notification và Review. Cách tổ chức này cũng phù hợp với thực tế monorepo hiện tại, nơi mobile app, web portal và admin portal cùng dựa vào một backend trung tâm.

**Tác động**

Hệ thống chỉ cần một pipeline triển khai backend và một môi trường local tương đối gọn. Đổi lại, các ranh giới không được cưỡng chế bằng hạ tầng nên nhóm phát triển phải giữ kỷ luật module, tránh import chéo tùy tiện và tránh để các truy vấn/reporting làm xói mòn boundary. Khi quy mô vận hành tăng lên, kiến trúc hiện tại vẫn cho phép tách dần các miền có nhu cầu riêng như Notification hoặc AI service.

#### ADR-002 — Use Database per BC Ownership

**Bối cảnh**

UIT Food lưu trữ nhiều nhóm dữ liệu khác nhau: user/session, restaurant/menu, image metadata, order, payment transaction, promotion usage, notification log và review. Một PostgreSQL duy nhất giúp hệ thống triển khai gọn, nhưng nếu mọi module có thể đọc ghi tự do mọi bảng thì data coupling sẽ phá vỡ toàn bộ ranh giới kiến trúc.

**Các phương án được xem xét**

- Candidate A: shared database không kiểm soát, cho phép join và mutate xuyên module theo nhu cầu chức năng.
- Candidate B: tách vật lý thành database riêng cho từng bounded context.
- Candidate C: dùng một PostgreSQL vật lý nhưng ownership của bảng thuộc về từng bounded context.

**So sánh và đánh đổi**

***Bảng 3.2. ADR-002 — Use Database per BC Ownership***

| Tiêu chí | Candidate A | Candidate B | Candidate C |
| --- | --- | --- | --- |
| Tốc độ triển khai ban đầu | Cao | Thấp | Cao |
| Kỷ luật ownership | Thấp | Rất cao | Cao |
| Độ phức tạp vận hành | Thấp | Cao | Thấp |
| Hỗ trợ transaction local | Tốt | Kém hơn do phân tán | Tốt |
| Khả năng service extraction | Thấp do phụ thuộc chéo | Cao | Khá tốt |

**Quyết định**

UIT Food dùng một PostgreSQL nhưng phân chia quyền sở hữu bảng theo bounded context.

**Lý do lựa chọn**

Phương án này cân bằng giữa tính thực dụng và chất lượng kiến trúc. Ordering có thể ghi orders, order_items, order_status_logs trong một transaction cục bộ; Payment sở hữu payment_transactions; Review sở hữu reviews; Notification sở hữu notifications, device_tokens, notification_preferences và notification_delivery_logs. Các liên kết xuyên context được biểu diễn bằng UUID logic hoặc snapshot, thay vì dựa vào việc một module truy cập trực tiếp bảng của module khác.

**Tác động**

Mỗi bounded context phải duy trì schema, repository và migration theo phần dữ liệu của mình. Các nhu cầu đọc xuyên context phải đi qua snapshot, projection hoặc contract ổn định. Nhược điểm là vẫn cần kỷ luật ở mức code review vì PostgreSQL vật lý vẫn là một điểm dùng chung; ưu điểm là luồng dữ liệu nghiệp vụ được tách bạch mà không phải chấp nhận chi phí của distributed persistence quá sớm.

#### ADR-003 — Use In-process EventBus Communication

**Bối cảnh**

Nhiều hành vi trong UIT Food có bản chất “một module phát sinh trạng thái, module khác cần phản ứng sau đó”. Ví dụ restaurant cập nhật menu thì Ordering phải đồng bộ snapshot; order được tạo thì Notification cần gửi thông báo; payment được xác nhận thì Ordering phải tiếp tục state machine; review được gửi thì nhà hàng cần nhận thông báo và dashboard có thể tiếp nhận phân tích mới.

**Các phương án được xem xét**

- Candidate A: gọi service trực tiếp giữa các module ngay trong luồng nghiệp vụ.
- Candidate B: dùng message broker bên ngoài cho toàn bộ domain event.
- Candidate C: dùng EventBus nội tiến trình trong một backend modular monolith.

**So sánh và đánh đổi**

***Bảng 3.3. ADR-003 — Use In-process EventBus Communication***

| Tiêu chí | Candidate A | Candidate B | Candidate C |
| --- | --- | --- | --- |
| Coupling giữa module | Cao | Thấp | Thấp đến trung bình |
| Chi phí hạ tầng | Thấp | Cao | Thấp |
| Độ bền của event | Phụ thuộc call chain | Cao | Thấp hơn broker |
| Tốc độ phản ứng nội bộ | Cao | Trung bình | Cao |
| Phù hợp giai đoạn hiện tại | Trung bình | Thấp | Cao |

**Quyết định**

UIT Food dùng EventBus nội tiến trình để truyền domain event giữa các bounded context.

**Lý do lựa chọn**

In-process EventBus giúp Catalog, Ordering, Payment, Notification và Review phối hợp mà không biến mỗi use case thành một chuỗi service call chặt khớp. Đây là lựa chọn hợp lý cho một modular monolith vì publisher và subscriber cùng sống trong một runtime, không cần thêm broker, consumer group hay cơ chế vận hành message queue. Đồng thời, code vẫn giữ được ngôn ngữ nghiệp vụ rõ: OrderPlacedEvent, PaymentFailedEvent, ReviewSubmittedEvent, RestaurantUpdatedEvent.

**Tác động**

Ưu điểm là business flow dễ đọc, dễ kiểm thử và dễ thêm subscriber mới. Nhược điểm là event không bền vững như broker và bị giới hạn trong phạm vi process hiện tại. Khi hệ thống cần multi-runtime event delivery hoặc cần durability chặt hơn, UIT Food sẽ phải tiến thêm một bước với outbox và external broker. Tuy nhiên ở giai đoạn hiện tại, EventBus nội tiến trình là điểm cân bằng hợp lý giữa độ tách rời và độ đơn giản.

#### ADR-004 — Adopt ACL Snapshot Pattern

**Bối cảnh**

Checkout là luồng nhạy cảm nhất của UIT Food, nhưng Ordering lại cần dữ liệu thuộc Restaurant Catalog như trạng thái mở cửa, menu item, modifier và delivery zone. Notification cũng cần dữ liệu tối thiểu của restaurant để xác định chủ nhà hàng khi phát thông báo. Nếu hai module này đọc trực tiếp bảng Catalog, ranh giới data ownership sẽ bị phá vỡ ngay tại các luồng quan trọng nhất.

**Các phương án được xem xét**

- Candidate A: join trực tiếp sang bảng của Restaurant Catalog khi cần.
- Candidate B: gọi runtime service sang Restaurant Catalog để lấy dữ liệu hiện thời.
- Candidate C: duy trì local snapshot theo Anti-Corruption Layer trong Ordering và Notification.

**So sánh và đánh đổi**

***Bảng 3.4. ADR-004 — Adopt ACL Snapshot Pattern***

| Tiêu chí | Candidate A | Candidate B | Candidate C |
| --- | --- | --- | --- |
| Tốc độ đọc trong checkout | Cao | Trung bình | Cao |
| Độ phụ thuộc vào module nguồn | Rất cao | Cao | Thấp |
| Khả năng bảo vệ boundary | Thấp | Trung bình | Cao |
| Độ phức tạp triển khai | Thấp | Trung bình | Trung bình |
| Rủi ro inconsistency ngắn hạn | Thấp | Thấp | Có, do eventual consistency |

**Quyết định**

UIT Food áp dụng ACL Snapshot Pattern cho các nhu cầu đọc xuyên bounded context ở Ordering và Notification.

**Lý do lựa chọn**

Snapshot cho phép consumer context đọc dữ liệu cục bộ với cấu trúc đúng nhu cầu của mình mà không cần biết chi tiết bên trong schema nguồn. Ordering có thể xác thực checkout bằng ordering_*_snapshots; Notification có thể định tuyến thông báo cho chủ nhà hàng bằng notification_restaurant_snapshots. Nhờ vậy, business rule của checkout được xử lý cục bộ, nhanh và ít phụ thuộc hơn.

**Tác động**

Đổi lại, hệ thống phải duy trì projector, upsert logic và cơ chế chịu đựng eventual consistency. Snapshot có thể chậm một nhịp so với dữ liệu nguồn, nên các projector phải đủ idempotent và dễ quan sát khi lỗi. Dù vậy, cái giá này hợp lý vì nó đổi lấy boundary sạch hơn, checkout ổn định hơn và một đường phát triển rõ ràng nếu sau này các bounded context được tách thành service độc lập.

#### ADR-005 — Use Redis Runtime Layer

**Bối cảnh**

Không phải mọi dữ liệu trong UIT Food đều có cùng đặc tính. Cart, checkout lock, idempotency key, WebSocket presence và một số cửa sổ rate limit là dữ liệu sống ngắn, cần TTL, đọc ghi nhanh và không nên gánh cùng cách xử lý với order hay payment transaction trong PostgreSQL.

**Các phương án được xem xét**

- Candidate A: chỉ dùng PostgreSQL cho cả business state lẫn runtime coordination.
- Candidate B: giữ state tạm hoàn toàn trong memory của process.
- Candidate C: dùng Redis làm runtime layer, còn PostgreSQL tiếp tục giữ durable business state.

**So sánh và đánh đổi**

***Bảng 3.5. ADR-005 — Use Redis Runtime Layer***

| Tiêu chí | Candidate A | Candidate B | Candidate C |
| --- | --- | --- | --- |
| TTL và cleanup | Không tự nhiên | Tự nhiên | Rất phù hợp |
| Chia sẻ state giữa nhiều instance | Có | Không | Có |
| Hiệu năng thao tác key/value | Trung bình | Rất cao | Rất cao |
| Độ bền dữ liệu | Cao | Thấp | Trung bình |
| Phù hợp cho cart/presence/lock | Trung bình | Chỉ hợp single-instance | Cao |

**Quyết định**

UIT Food dùng Redis làm lớp runtime state cho cart, lock, idempotency, presence và các nhu cầu coordination tốc độ cao.

**Lý do lựa chọn**

Redis khớp rất tự nhiên với các bài toán key-based và TTL-based của food delivery. Cart có thể hết hạn, checkout lock cần tự giải phóng, idempotency key cần tồn tại trong một khoảng retry window, còn WebSocket presence cần heartbeat và reference counting. Những đặc tính này nếu ép vào PostgreSQL sẽ làm tăng chi phí đọc ghi và cleanup không cần thiết.

**Tác động**

Hệ thống phải đặt quy ước rõ cho key naming, TTL, reconnect policy và cách fallback khi Redis gặp lỗi. Redis cũng trở thành một thành phần vận hành quan trọng đối với trải nghiệm checkout và notification realtime. Tuy nhiên, vì dữ liệu nghiệp vụ cuối cùng vẫn được ghi vào PostgreSQL, Redis chỉ đóng vai trò tăng tốc và điều phối runtime, không thay thế system of record.

#### ADR-006 — Use Ports and Adapters Integration Pattern

**Bối cảnh**

UIT Food tích hợp với nhiều capability có khả năng thay đổi: thanh toán VNPay, promotion engine, Cloudinary, Firebase Cloud Messaging, SMTP và về sau có thể thêm AI service. Nếu business logic import trực tiếp SDK hoặc concrete service ở khắp nơi, lõi nghiệp vụ sẽ nhanh chóng bị trộn với chi tiết hạ tầng và provider protocol.

**Các phương án được xem xét**

- Candidate A: import trực tiếp provider SDK hoặc concrete service vào business module.
- Candidate B: gom mọi tích hợp vào một số shared integration service dùng chung toàn hệ thống.
- Candidate C: định nghĩa port ở ranh giới nghiệp vụ và gắn adapter cụ thể ở module sở hữu tích hợp.

**So sánh và đánh đổi**

***Bảng 3.6. ADR-006 — Use Ports and Adapters Integration Pattern***

| Tiêu chí | Candidate A | Candidate B | Candidate C |
| --- | --- | --- | --- |
| Coupling với provider | Cao | Trung bình | Thấp |
| Độ rõ ownership | Thấp | Trung bình | Cao |
| Khả năng thay provider | Thấp | Trung bình | Cao |
| Số lượng abstraction | Thấp | Trung bình | Cao hơn |
| Testability | Trung bình | Trung bình | Cao |

**Quyết định**

UIT Food áp dụng Ports and Adapters cho các tích hợp xuyên context và tích hợp với hệ thống bên ngoài.

**Lý do lựa chọn**

Ordering chỉ cần “khởi tạo thanh toán” và “áp dụng/rollback khuyến mãi”, không cần biết chi tiết VNPay signing hay promotion repository. Tương tự, Notification cần một channel abstraction thay vì gắn chặt với FCM hay SMTP, còn AI service trong tương lai cũng nên xuất hiện như một capability phân tích thay vì một SDK bị gọi rải rác trong dashboard hoặc Review BC. Pattern này giữ cho các module nghiệp vụ chỉ phụ thuộc vào contract ổn định.

**Tác động**

Codebase sẽ có thêm interface, DI token và binding logic ở module composition. Đó là chi phí chấp nhận được để đổi lấy khả năng thay provider, viết test double và giữ business flow sạch hơn. Khi hệ thống mở rộng sang MoMo, nhà cung cấp push khác hoặc AI analysis service riêng, phần thay đổi chủ yếu nằm ở adapter thay vì lan vào Ordering hay Review.

#### ADR-007 — Adopt Drizzle Type-safe Persistence Layer

**Bối cảnh**

UIT Food cần một persistence layer vừa type-safe, vừa đủ gần SQL để kiểm soát transaction, constraint, enum, optimistic locking và migration cho các luồng có độ nhạy cao như checkout, payment lifecycle, notification delivery log và review uniqueness. Công nghệ persistence vì vậy không chỉ là lựa chọn coding style, mà còn ảnh hưởng trực tiếp đến chất lượng dữ liệu của toàn hệ thống.

**Các phương án được xem xét**

- Candidate A: dùng pg và raw SQL cho toàn bộ repository.
- Candidate B: dùng một high-level ORM như Prisma.
- Candidate C: dùng Drizzle ORM kết hợp Drizzle Kit.

**So sánh và đánh đổi**

***Bảng 3.7. ADR-007 — Adopt Drizzle Type-safe Persistence Layer***

| Tiêu chí | Candidate A | Candidate B | Candidate C |
| --- | --- | --- | --- |
| Kiểm soát SQL | Rất cao | Trung bình | Cao |
| Type safety | Thấp đến trung bình | Cao | Cao |
| Độ minh bạch của query | Cao | Trung bình | Cao |
| Mức độ phù hợp với module-local schema | Trung bình | Thấp đến trung bình | Cao |
| Chi phí viết repository | Cao | Thấp | Trung bình |

**Quyết định**

UIT Food dùng Drizzle ORM và Drizzle Kit làm type-safe persistence layer cho PostgreSQL.

**Lý do lựa chọn**

Drizzle phù hợp với kiến trúc modular monolith vì schema có thể sống gần bounded context sở hữu nó, trong khi query vẫn đủ tường minh để kiểm soát constraint, index, JSONB snapshot, uniqueness và transaction boundary. Nó cũng phù hợp với hệ sinh thái TypeScript của backend hiện tại, đồng thời hỗ trợ tốt cho Better Auth và workflow migration của repository.

**Tác động**

Nhóm phát triển cần hiểu rõ PostgreSQL và cách Drizzle biểu diễn query, chứ không thể xem ORM như một lớp che hoàn toàn database. Một số migration phức tạp vẫn đòi hỏi rà soát thủ công. Bù lại, data model trở nên minh bạch hơn, dễ review hơn và phù hợp với định hướng giữ ownership dữ liệu theo bounded context trong toàn bộ UIT Food.

### 3.1.6 Observability & Operational Monitoring

Một hệ thống giao đồ ăn không chỉ cần xử lý đúng nghiệp vụ mà còn phải cho phép đội vận hành quan sát được những gì đang diễn ra trong từng phiên checkout, thanh toán, giao hàng và gửi thông báo. Đặc điểm của UIT Food là nhiều luồng xử lý diễn ra theo thời gian thực, có sự phối hợp giữa HTTP request, command handler, domain event, Redis và các dịch vụ phía người dùng cuối. Vì vậy, khả năng quan sát không được xem là phần bổ sung tùy chọn mà là một năng lực vận hành cốt lõi giúp hệ thống phát hiện sự cố sớm, khoanh vùng nguyên nhân và đánh giá chất lượng trải nghiệm sau mỗi lần phát hành.

**Structured Logging và request context**

Tầng backend xây dựng logging theo hướng structured JSON thay vì log chuỗi tự do. Mỗi request được gắn một requestId ổn định, đồng thời giữ thêm các trường ngữ cảnh như traceId, spanId, method, path, routeTemplate, statusCode, durationMs, userId và thông tin lỗi khi phát sinh exception. Cách tiếp cận này giải quyết ba vấn đề vận hành thường gặp.

Thứ nhất, nó tạo ra một khóa liên kết xuyên suốt giữa log ứng dụng, trace và phản hồi trả về cho client. Khi người dùng báo lỗi ở một phiên thanh toán cụ thể, đội vận hành có thể lần ngược từ x-request-id để xác định đúng request, đúng handler và đúng thời điểm phát sinh lỗi. Thứ hai, logging theo cấu trúc giúp việc lọc dữ liệu trên các công cụ tập trung trở nên nhất quán hơn, đặc biệt với các tiêu chí như tuyến API, nhóm route hoặc actor đang thao tác. Thứ ba, cơ chế redaction ở logger hạn chế việc ghi nhận dữ liệu nhạy cảm vào log, từ đó giảm rủi ro lộ thông tin trong quá trình chẩn đoán sự cố.

Ngoài logging ở request layer, hệ thống còn gắn interceptor ở mức toàn cục để thu thập telemetry cho các lỗi chưa được xử lý ở controller và command flow. Điều này làm tăng độ đầy đủ của bằng chứng chẩn đoán, nhất là trong các luồng nghiệp vụ dài như đặt món kèm thanh toán trực tuyến hoặc xử lý callback từ cổng thanh toán.

**Distributed tracing và metrics**

UIT Food sử dụng OpenTelemetry làm lớp tiêu chuẩn hóa cho tracing, metrics và telemetry export. Việc lựa chọn một cơ chế chung giúp backend không bị khóa vào một công cụ quan sát cụ thể, đồng thời vẫn duy trì được khả năng xuất dữ liệu sang môi trường giám sát tập trung thông qua giao thức OTLP. Trong thực tế vận hành, cách tổ chức này đặc biệt hữu ích với các tác vụ có nhiều bước phụ thuộc lẫn nhau như:

- tạo phiên checkout và kiểm tra idempotency;
- khởi tạo giao dịch thanh toán;
- xử lý IPN và cập nhật trạng thái đơn hàng;
- phát sinh event để đồng bộ ACL hoặc gửi notification.

Ở mức kỹ thuật, trace cho phép biểu diễn một transaction nghiệp vụ dưới dạng cây thao tác thay vì các dòng log rời rạc. Khi thời gian xử lý tăng bất thường, đội vận hành có thể phân biệt được độ trễ nằm ở khâu truy vấn database, thao tác Redis hay bước tích hợp thanh toán. Metrics bổ sung thêm góc nhìn định lượng bằng các bộ đếm và histogram ở cả request layer lẫn domain layer, chẳng hạn số lượng request, số lỗi HTTP, thời gian phản hồi và các chỉ số nghiệp vụ như số đơn được đặt hoặc số lần thanh toán thất bại. Từ đó, hệ thống không chỉ trả lời câu hỏi "đã xảy ra lỗi gì" mà còn trả lời được "lỗi đó có tần suất bao nhiêu và đang ảnh hưởng đến khu vực nghiệp vụ nào".

Hạ tầng dashboard của dự án được chuẩn bị theo hướng tương thích với Grafana stack để trực quan hóa logs, traces và metrics trên cùng một mặt phẳng vận hành. Giá trị lớn nhất của cách tổ chức này nằm ở khả năng kết nối tín hiệu: một spike lỗi thanh toán có thể được soi tiếp bằng trace chi tiết, sau đó đối chiếu lại log của request tương ứng mà không phải chuyển đổi tư duy giữa nhiều hệ thống rời rạc.

**Quan sát phía frontend và thiết bị di động**

Khả năng quan sát của UIT Food không dừng ở backend. Ứng dụng web tích hợp Grafana Faro để ghi nhận lỗi phía trình duyệt, route transition, API breadcrumbs và các sự kiện giao diện liên quan đến hành vi sử dụng thật. Đây là lớp quan sát quan trọng vì nhiều vấn đề trải nghiệm người dùng không phát sinh từ server error mà đến từ rendering failure, lỗi điều hướng hoặc tương tác không hoàn tất ở client. Khi telemetry từ client được đặt cạnh telemetry từ backend, đội phát triển có thể xác định liệu một phiên checkout thất bại xuất phát từ API, từ giao diện hay từ sự kết hợp của cả hai.

Với ứng dụng mobile, hệ thống sử dụng Sentry để theo dõi lỗi runtime, gắn release metadata và lưu lại breadcrumb trong những thao tác có giá trị chẩn đoán như gọi API hoặc xử lý socket thông báo. Điều này giúp việc phân tích sự cố trên thiết bị di động trở nên khả thi hơn, nhất là khi lỗi xuất hiện phân tán theo phiên bản ứng dụng hoặc theo môi trường phát hành. Mobile telemetry vì vậy đóng vai trò như lớp bằng chứng bổ sung cho backend, thay vì chỉ là công cụ thống kê lỗi đơn lẻ.

Ở thời điểm hiện tại, phần telemetry phía client được triển khai rõ nhất trên web và mobile. Dashboard quản trị tập trung chủ yếu vào việc khai thác dữ liệu nghiệp vụ và tín hiệu vận hành đã được thu thập, thay vì tự nó trở thành một nguồn telemetry ngang hàng với hai ứng dụng người dùng cuối.

**Product analytics và quan sát hành vi sử dụng**

Ngoài tín hiệu phục vụ chẩn đoán kỹ thuật, UIT Food còn duy trì một lớp product analytics trên web thông qua PostHog. Mục tiêu của lớp này không phải thay thế logging hay tracing, mà là giúp nhóm phát triển hiểu người dùng đang tương tác với hệ thống như thế nào: họ có vào được trang thanh toán hay không, ở bước nào tỷ lệ rời bỏ cao hơn, hoặc sau khi thêm các tính năng như review và reorder thì tần suất sử dụng thay đổi ra sao.

Việc tách product analytics khỏi telemetry vận hành đem lại một lợi ích quan trọng: dữ liệu phân tích hành vi có thể được xử lý theo mô hình tối ưu cho sản phẩm, trong khi dữ liệu quan sát kỹ thuật vẫn giữ cấu trúc phù hợp cho điều tra sự cố. Đồng thời, lớp analytics hiện tại có cơ chế lọc bớt các thuộc tính nhạy cảm trước khi gửi sự kiện, từ đó cân bằng giữa nhu cầu hiểu người dùng và yêu cầu bảo vệ dữ liệu.

**Đối tượng sử dụng dữ liệu quan sát**

Dữ liệu observability được sử dụng bởi nhiều nhóm với mục tiêu khác nhau. Nhóm kỹ thuật dùng log, trace và metric để phân tích lỗi, đo độ trễ và đánh giá tác động của thay đổi code. Nhóm vận hành dùng dashboard và cảnh báo để phát hiện bất thường trong checkout, payment, notification hoặc API availability. Nhóm sản phẩm dùng product analytics để hiểu hành vi người dùng, tỷ lệ rời bỏ và mức độ sử dụng các tính năng như review, reorder hoặc dashboard. Nhóm quản trị dùng dữ liệu vận hành tổng hợp để quan sát chất lượng đối tác, trạng thái đơn hàng và các điểm nghẽn trong quá trình phục vụ.

**Lợi ích vận hành tổng thể**

Khi ghép các lớp structured logging, tracing, metrics, frontend monitoring, mobile error monitoring và analytics vào cùng một kiến trúc, UIT Food đạt được một mức độ hiển thị vận hành đủ sâu cho bối cảnh capstone có nhiều phân hệ. Hệ thống có thể:

- phát hiện sớm các bất thường như tăng độ trễ checkout hoặc lỗi IPN;
- rút ngắn thời gian phân tích nguyên nhân gốc nhờ liên kết giữa log, trace và request identifier;
- đánh giá ảnh hưởng của từng phiên bản phát hành thông qua release metadata ở cả backend và mobile;
- theo dõi tác động của thay đổi sản phẩm bằng dữ liệu hành vi thay vì chỉ dựa vào cảm nhận chủ quan.

Về bản chất, observability trong UIT Food không chỉ phục vụ sửa lỗi. Nó tạo nên nền tảng để hệ thống được vận hành có kiểm soát, đo lường được chất lượng dịch vụ và hỗ trợ các quyết định cải tiến sản phẩm trong những vòng phát triển tiếp theo.

### 3.1.7 Maintainability & Extensibility

Khả năng bảo trì của UIT Food được hình thành từ cách phân tách bounded context, tổ chức code theo module và bổ sung các cơ chế kiểm soát rủi ro ngay trong runtime. Thay vì xem bảo trì là hoạt động sửa lỗi sau cùng, kiến trúc của hệ thống hướng đến việc làm cho thay đổi trở nên cục bộ hơn, an toàn hơn và có thể kiểm chứng được bằng test cũng như tín hiệu vận hành. Dưới góc nhìn kỹ thuật phần mềm, năng lực này có thể được phân tích theo bốn loại bảo trì phổ biến.

**Corrective maintenance**

Corrective maintenance tập trung vào khả năng phát hiện, cô lập và sửa lỗi mà không làm tổn hại đến các luồng nghiệp vụ đã ổn định. UIT Food hỗ trợ mục tiêu này bằng một cấu trúc kiểm thử nhiều lớp gồm unit test, integration-oriented test và e2e test ở backend. Các kịch bản e2e không chỉ kiểm tra endpoint đơn lẻ mà còn bao phủ các chuỗi nghiệp vụ có rủi ro cao như order lifecycle, payment callback, promotion application, review submission và search behavior. Cách tổ chức này giúp mỗi lần chỉnh sửa lỗi đều có thể được đối chiếu ngay với hành vi hệ thống ở mức gần thực tế.

Khả năng sửa lỗi còn được tăng cường bởi validation tập trung và logging có ngữ cảnh. Khi dữ liệu đầu vào sai định dạng hoặc thiếu điều kiện tiền đề, lỗi được chặn ở sớm thay vì lan sâu vào domain flow. Khi lỗi vẫn lọt qua đến runtime, request context và structured log giúp đội phát triển truy nguyên được request nào, actor nào và handler nào đã gây ra bất thường. Nhờ đó, corrective maintenance không biến thành hoạt động phỏng đoán mà dựa trên bằng chứng tương đối rõ ràng.

**Adaptive maintenance**

Adaptive maintenance thể hiện ở khả năng thích ứng khi môi trường triển khai, đối tác tích hợp hoặc yêu cầu nghiệp vụ thay đổi. Trên phương diện kiến trúc, việc chia hệ thống thành các bounded context với ownership dữ liệu tương đối độc lập làm giảm phạm vi ảnh hưởng của thay đổi, cũng như dễ dàng migrate lên Microservices sau này khi hệ thống cần mở rộng. Một điều chỉnh ở Notification BC hoặc Payment BC không buộc toàn bộ hệ thống phải đồng thời thay đổi schema, repository và service ở các context khác.

Trong Notification BC, khả năng thích ứng được thể hiện rõ qua cơ chế Strategy cho channel và provider. Lớp điều phối gửi thông báo làm việc với abstraction mức kênh như in-app, email và push; bên dưới, từng kênh tiếp tục chọn provider phù hợp như NodemailerEmailProvider, FirebasePushProvider. Cấu trúc này cho phép hệ thống thay đổi cách gửi thông báo theo môi trường hoặc theo nhà cung cấp mà không phải viết lại toàn bộ luồng notification nghiệp vụ.

Đối với thanh toán, logic đặc thù của VNPay được cô lập trong Payment BC, còn phần orchestration chung nằm ở PaymentService. Thiết kế này chưa đồng nghĩa với việc bài toán đa cổng thanh toán đã hoàn tất, nhưng nó tạo ra một điểm mở rộng hợp lý: khi cần bổ sung thêm nhà cung cấp mới, nhóm phát triển có thể tập trung thay đổi tại Payment BC thay vì phát tán logic thanh toán sang Ordering hay Notification.

Khả năng thích ứng còn thể hiện ở phương diện nền tảng. Hệ thống được chuẩn bị cho quy trình build và triển khai container hóa, đồng thời sử dụng schema validation cho biến môi trường để phát hiện sai lệch cấu hình ngay từ đầu vòng đời chạy ứng dụng. Cách tổ chức đó làm giảm rủi ro khi chuyển môi trường từ máy phát triển sang CI hoặc môi trường triển khai thực tế, và đặc biệt hữu ích với một hệ thống có backend, web, admin và mobile cùng phát triển song song.

**Perfective maintenance**

Perfective maintenance hướng đến việc cải thiện hiệu năng, khả năng sử dụng và giá trị nghiệp vụ khi hệ thống đã hoạt động ổn định. Trong UIT Food, lớp Redis runtime đóng vai trò quan trọng cho nhóm cải tiến này. Shopping cart được đặt trên Redis để hỗ trợ thao tác cập nhật nhanh và giảm độ phụ thuộc vào database giao dịch cho các hành vi tần suất cao. Cùng với đó, Redis còn được dùng cho những nhu cầu runtime như idempotency, lock ngắn hạn và một phần dữ liệu phục vụ xử lý thời gian thực, qua đó giúp hệ thống phản hồi mượt hơn ở các luồng nhạy cảm.

Ở tầng dữ liệu, schema được thiết kế kèm index và constraint cho các truy vấn quan trọng như order lookup, notification delivery, review và payment transaction. Điều này không chỉ phục vụ tính đúng đắn mà còn tạo điều kiện để tối ưu hiệu năng truy vấn khi dữ liệu tăng dần. Bên cạnh đó, việc xây dựng dashboard quản trị, lớp analytics trên web và cơ chế theo dõi review mở rộng giá trị của hệ thống từ một ứng dụng đặt món đơn thuần thành một nền tảng có khả năng hỗ trợ quyết định vận hành.

Hướng phát triển AI cho review quality analysis cũng thuộc nhóm perfective maintenance. Nó không thay đổi bản chất lõi của nghiệp vụ đặt món, nhưng làm tăng chiều sâu giá trị dữ liệu sau bán bằng cách biến review thành nguồn tri thức phục vụ nhà hàng và đội quản trị.

**Preventive maintenance**

Preventive maintenance trong UIT Food tập trung vào việc giảm xác suất phát sinh lỗi khó phục hồi trước khi chúng xảy ra trong môi trường thật. Ở luồng đặt hàng, hệ thống áp dụng idempotency key và checkout lock trên Redis để hạn chế tình trạng submit lặp hoặc tạo nhiều đơn ngoài ý muốn. Trong các transaction nhạy cảm như payment transaction hoặc cập nhật trạng thái đơn hàng, optimistic locking giúp phát hiện xung đột ghi thay vì âm thầm ghi đè dữ liệu mới bằng dữ liệu cũ.

ACL snapshot pattern cũng là một biện pháp phòng ngừa quan trọng. Thay vì để các bounded context truy vấn chéo dữ liệu nghiệp vụ theo thời gian thực, hệ thống sao chụp những phần thông tin cần thiết về context sở hữu cục bộ. Cách làm này giảm coupling trực tiếp, giảm xác suất lỗi dây chuyền khi một context thay đổi cấu trúc đọc và đồng thời làm cho các giao diện nội bộ ổn định hơn.

Một yếu tố phòng ngừa khác là cơ chế state transition của đơn hàng. Việc biểu diễn lifecycle bằng tập chuyển trạng thái hợp lệ giúp loại bỏ nhiều lớp lỗi logic như nhảy trạng thái không hợp lệ hoặc xử lý sai thứ tự nghiệp vụ. Các tác vụ nền như timeout payment session hoặc dọn dẹp device token cũ tiếp tục củng cố preventive maintenance bằng cách ngăn dữ liệu tạm thời hoặc phiên giao dịch treo tích tụ theo thời gian.

Cuối cùng, chuỗi CI/CD với lint, typecheck, audit, test và build tạo thành quality gate tự động trước khi mã nguồn được đóng gói và triển khai. Đây là lớp phòng thủ cuối nhưng rất quan trọng, bởi nó giúp ngăn các lỗi hồi quy phổ biến xâm nhập vào môi trường chạy thật ngay từ sớm trong pipeline phát triển.

Nhìn tổng thể, khả năng bảo trì của UIT Food không đến từ một kỹ thuật đơn lẻ mà từ sự phối hợp giữa modular architecture, kiểm thử tự động, cơ chế runtime an toàn và quy trình phát hành có kiểm soát. Nhờ vậy, hệ thống có thể tiếp tục sửa đổi và ổn định hóa các luồng nghiệp vụ cốt lõi mà không làm gia tăng mất kiểm soát về mặt kỹ thuật.

### 3.1.8 Evolutionary Readiness

Ngoài khả năng bảo trì thường xuyên, kiến trúc hiện tại còn được tổ chức để sẵn sàng cho các vòng mở rộng tiếp theo. Modular monolith giúp mỗi bounded context phát triển theo nhịp riêng nhưng vẫn chia sẻ cùng một runtime transaction boundary ở giai đoạn đồ án. Cách tổ chức này đặc biệt phù hợp với các hướng mở rộng đã hiện diện trong codebase và tài liệu như bổ sung payment provider mới, mở rộng notification channel, tăng chiều sâu analytics, thêm AI service cho review và tách dần một số miền sang service độc lập khi quy mô vận hành tăng.

Các quyết định như dùng ACL snapshot cho Ordering và Notification, dùng ports/adapters cho Payment và Promotion, tách Redis runtime state khỏi PostgreSQL, và tách Image BC khỏi binary storage đều tạo ra các điểm mở rộng rõ ràng. Governance/Admin BC cũng cho thấy hướng tiến hóa phù hợp: hiện tại đọc dữ liệu tổng hợp từ các BC sở hữu nguồn, nhưng vẫn có thể phát triển thành một miền riêng với audit log, policy store hoặc approval workflow mà không phải viết lại các nguồn dữ liệu gốc. Đây là nền tảng giúp UIT Food tiến hóa theo hướng lớn dần mà vẫn giữ được tính nhất quán kiến trúc.

### 3.1.9 Design Patterns Applied in the System

UIT Food không theo đuổi việc áp dụng design pattern một cách hình thức. Các pattern xuất hiện chủ yếu như kết quả của việc giải quyết những vấn đề thực tế: điều phối command, phát tán event, thay thế provider, gom logic phức tạp sau một façade hay thích nghi với cơ chế lưu trữ cụ thể. Việc nhận diện đúng các pattern này giúp làm rõ vì sao codebase vẫn giữ được tính tổ chức khi số lượng module và luồng nghiệp vụ tăng lên.

**Singleton**

Mô hình singleton xuất hiện dưới dạng framework-assisted singleton thông qua cơ chế dependency injection của NestJS. Những service dùng chung như RedisService, GeoService và một số provider hạ tầng toàn cục được khởi tạo một lần và tái sử dụng xuyên suốt ứng dụng. Cách tổ chức này giúp hệ thống tránh việc mở nhiều kết nối hoặc tạo nhiều bản thể không cần thiết cho các thành phần mang tính dùng chung ở cấp hạ tầng.

**Strategy**

Strategy là pattern nổi bật trong Notification BC. Ở lớp kênh gửi, hệ thống lựa chọn giữa in-app, email và push tùy theo cấu hình thông báo và ngữ cảnh nghiệp vụ. Ở lớp provider phía dưới, email có thể được xử lý bởi NodemailerEmailProvider, còn push có thể dùng FirebasePushProvider. Lợi ích kiến trúc của pattern này là tách phần quyết định "gửi bằng cách nào" ra khỏi phần "khi nào cần gửi", nhờ đó luồng nghiệp vụ giữ được tính ổn định ngay cả khi hạ tầng tích hợp thay đổi.

**Command**

Pattern Command được thể hiện rõ trong các nghiệp vụ có side effect lớn như PlaceOrderCommand, TransitionOrderCommand, ProcessIpnCommand và SubmitReviewCommand. Việc đóng gói dữ liệu đầu vào thành command object rồi chuyển cho handler phù hợp giúp hệ thống biểu diễn được ý định nghiệp vụ một cách tường minh, đồng thời làm cho transaction boundary, validation và telemetry dễ gắn vào hơn. Đây cũng là cơ sở để các tác vụ thay đổi trạng thái được tách khỏi controller và trở nên thuận tiện hơn trong kiểm thử.

**Observer**

Observer xuất hiện ở cơ chế domain event và các subscriber đăng ký qua EventBus. Sau khi một sự kiện nghiệp vụ được phát ra, nhiều thành phần có thể phản ứng độc lập như đồng bộ ACL snapshot, gửi notification hoặc cập nhật read model. Pattern này giúp UIT Food giảm phụ thuộc trực tiếp giữa nơi phát sinh sự kiện và nơi xử lý hậu quả của sự kiện, từ đó phù hợp với kiến trúc bounded context có nhu cầu cộng tác nhưng không muốn ghép chặt.

**Mediator**

CommandBus và EventBus đóng vai trò mediator ở mức kiến trúc ứng dụng. Thay vì để controller hoặc service gọi trực tiếp lẫn nhau theo kiểu point-to-point, các thành phần gửi yêu cầu hoặc phát sự kiện vào bus chung, còn việc chọn đúng handler hay subscriber được mediator đảm nhận. Cách tổ chức này làm giảm coupling giữa người gửi và người nhận, đồng thời giữ cho luồng điều phối ở mức application trở nên nhất quán hơn khi số lượng use case tăng dần.

**Facade**

Một số service được thiết kế như facade nhằm che bớt sự phân mảnh nội bộ của module. NotificationService gom logic tạo thông báo, quản lý preference, đăng ký push token và phối hợp channel dispatch. CartService cung cấp một mặt truy cập thống nhất cho giỏ hàng đặt trên Redis. OrderHistoryService và AclService che đi chi tiết truy vấn, mapping và kiểm tra điều kiện đọc dữ liệu. Nhờ facade, controller và tầng gọi phía trên không cần biết toàn bộ cấu trúc repository, projector hay provider nằm phía dưới.

**Adapter**

Adapter được áp dụng tại các điểm mà hệ thống cần thích nghi một contract chung với cơ chế triển khai cụ thể. CartRedisRepository là ví dụ rõ nhất khi lớp repository cho giỏ hàng được thiết kế xoay quanh Redis nhưng vẫn đóng vai trò như cổng truy cập ổn định cho tầng nghiệp vụ. Bên cạnh đó, drizzleAdapter() là cầu nối giữa cơ chế persistence của ứng dụng và thư viện xác thực, cho phép lớp xác thực làm việc với hạ tầng dữ liệu hiện tại mà không kéo business module phụ thuộc trực tiếp vào chi tiết triển khai của auth stack.

***Bảng 3.8. Tổng hợp các design pattern đã áp dụng***

| Pattern | Applied Component | Architecture Benefit |
| --- | --- | --- |
| Singleton | RedisService, GeoService, global infrastructure providers | Tái sử dụng tài nguyên dùng chung, giảm chi phí khởi tạo và giữ cấu hình hạ tầng nhất quán |
| Strategy | INotificationChannel, EmailChannelService, PushChannelService, NodemailerEmailProvider, FirebasePushProvider | Cho phép thay đổi channel hoặc provider mà không làm vỡ luồng notification nghiệp vụ |
| Command | PlaceOrderCommand, TransitionOrderCommand, ProcessIpnCommand, SubmitReviewCommand | Biểu diễn ý định nghiệp vụ rõ ràng, thuận lợi cho transaction management, telemetry và test |
| Observer | Domain events và các @EventsHandler subscriber | Giảm coupling giữa nơi phát sinh sự kiện và nơi phản ứng, hỗ trợ mở rộng hậu xử lý |
| Mediator | CommandBus, EventBus | Chuẩn hóa cơ chế điều phối ở application layer, hạn chế giao tiếp point-to-point phức tạp |
| Facade | NotificationService, CartService, OrderHistoryService, AclService | Đơn giản hóa bề mặt truy cập của module và che giấu phức tạp nội bộ |
| Adapter | CartRedisRepository, drizzleAdapter() | Thích nghi contract chung với hạ tầng triển khai cụ thể, giảm ràng buộc chéo giữa các lớp |

### 3.1.10 Architectural Traceability Matrix

Sau các view kiến trúc, ADR và pattern, có thể tóm tắt mối liên hệ giữa vấn đề nghiệp vụ và giải pháp kiến trúc chủ đạo của UIT Food như sau. Ma trận này giúp nhìn thấy vì sao từng quyết định kiến trúc tồn tại và nó đóng góp gì cho chất lượng vận hành của hệ thống.

***Bảng 3.9. Ma trận liên kết vấn đề nghiệp vụ và giải pháp kiến trúc***

| Business Problem | Architecture Solution | Giá trị mang lại |
| --- | --- | --- |
| Khách hàng gửi checkout lặp do double-tap hoặc mạng chập chờn | Idempotency key, checkout lock và unique cart_id | Giảm rủi ro tạo trùng đơn và bảo vệ tính đúng đắn của checkout |
| Ordering cần dữ liệu catalog ổn định khi đặt đơn | ACL snapshot cho restaurant, menu item và delivery zone | Checkout không phụ thuộc cross-BC query trực tiếp và vẫn giữ được giá tại thời điểm đặt |
| Trạng thái runtime như cart, lock, presence không phù hợp để ghi vào PostgreSQL | Redis runtime layer | Tăng tốc thao tác tần suất cao và tách dữ liệu tạm thời khỏi dữ liệu nghiệp vụ bền vững |
| Thanh toán VNPay có callback, timeout và retry phức tạp | Payment BC, payment transaction state và compensation event | Giữ payment/order/promotion nhất quán khi thành công, thất bại hoặc hủy sau thanh toán |
| Notification cần thay đổi provider theo môi trường | Strategy cho channel, email provider và push provider | Cho phép thay SMTP/FCM/stub mà không làm thay đổi luồng notification nghiệp vụ |
| Hệ thống cần mở rộng mà không tăng chi phí vận hành như microservices quá sớm | Modular monolith theo bounded context | Giữ ranh giới domain rõ, test/deploy đơn giản và chuẩn bị đường tách service trong tương lai |
| Sự cố vận hành cần được điều tra nhanh | Structured logging, OpenTelemetry, Grafana Faro, Sentry và PostHog | Liên kết request, trace, lỗi client và dữ liệu hành vi để rút ngắn thời gian phân tích nguyên nhân |
| Review cần trở thành nguồn dữ liệu chất lượng cho nhà hàng | Review BC và AI quality analysis roadmap | Biến phản hồi sau giao hàng thành tín hiệu cải tiến chất lượng dịch vụ và dashboard nhà hàng |

## 3.2 Thiết kế Use Case

Thiết kế use case của hệ thống được trình bày ở mức domain-level. Cách trình bày này giữ nguyên 12 use case domain lớn, mỗi domain đại diện cho một nhóm năng lực nghiệp vụ chính của nền tảng. Các use case chi tiết hơn được bao hàm trong từng domain thông qua normal course, alternative course, exception, include, extend và special requirements.

### 3.2.1 Sơ đồ Use Case

### 3.2.1.1 System-Level Overview Diagram

***Hình 3.5. System-Level Use Case Overview***

### 3.2.1.2 Authentication & Account Management

***Hình 3.6. Authentication & Account Management Use Case***

### 3.2.1.3 Restaurant Discovery & Search

***Hình 3.7. Restaurant Discovery & Search Use Case***

### 3.2.1.4 Cart & Checkout

***Hình 3.8. Cart & Checkout Use Case***

### 3.2.1.5 Payment

***Hình 3.9. Payment Use Case***

### 3.2.1.6 Order Tracking & History

***Hình 3.10. Order Tracking & History Use Case***

### 3.2.1.7 Restaurant Operations

***Hình 3.11. Restaurant Operations Use Case***

### 3.2.1.8 Delivery Operations

***Hình 3.12. Delivery Operations Use Case***

### 3.2.1.9 Notifications

***Hình 3.13. Notifications Use Case***

### 3.2.1.10 Reviews & Feedback

***Hình 3.14. Reviews & Feedback Use Case***

### 3.2.1.11 Administration

***Hình 3.15. Administration Use Case***

### 3.2.1.12 Real-time Tracking

***Hình 3.16. Real-time Tracking Use Case***

### 3.2.1.13 Reporting & Monitoring

***Hình 3.17. Reporting & Monitoring Use Case***

### 3.2.2 Danh sách Use Case Domain

The following table summarizes every domain-level use case specification contained in this document. Each row represents a **major business domain**; the underlying atomic use cases (UC-XXX-NN) are inventoried in the Use Case Proposal and elaborated within the corresponding domain specification.

***Bảng 3.10. Danh sách Use Case Domain***

| Spec ID | Domain Use Case | Primary Actor(s) | Priority | Status |
| --- | --- | --- | --- | --- |
| UC-DOM-01 | Authentication & Account Management | Guest, Customer, Restaurant, Shipper, Admin | P1 | Implemented |
| UC-DOM-02 | Restaurant Discovery & Search | Guest, Customer | P1 | Implemented |
| UC-DOM-03 | Cart & Checkout | Customer | P1 | Implemented |
| UC-DOM-04 | Payment | Customer, Admin, VNPay, System | P1 | Implemented |
| UC-DOM-05 | Order Tracking & History | Customer, System | P1 | Implemented |
| UC-DOM-06 | Restaurant Operations | Restaurant, Admin | P1 | Implemented (flash sales planned) |
| UC-DOM-07 | Delivery Operations | Shipper, Admin | P1 | Implemented (routing/earnings planned) |
| UC-DOM-08 | Notifications | Customer, Restaurant, Shipper, Admin, System | P1 | Implemented |
| UC-DOM-09 | Reviews & Feedback | Customer, Restaurant, Admin | P3 | Implemented |
| UC-DOM-10 | Administration | Admin | P1 | Implemented |
| UC-DOM-11 | Real-time Tracking | Customer, Shipper | P1 / P3 | Status updates implemented; live GPS planned (R2) |
| UC-DOM-12 | Reporting & Monitoring | Admin | P2 | Implemented |

### 3.2.3 Đặc tả chi tiết Use Case Domain

Each domain specification follows the same template:

\> **Use Case ID, Use Case Name, Created By, Last Updated By, Created Date, Updated Date, Actors, Description, Preconditions, Postconditions, Priority, Frequency of Use, Normal Course of Events, Alternative Courses, Exceptions, Includes, Extends, Special Requirements, Assumptions, Notes & Issues.**

### 3.2.3.1 UC-DOM-01 — Authentication & Account Management

***Bảng 3.11. Đặc tả UC-DOM-01 — Authentication & Account Management***

| Attribute | Detail |
| --- | --- |
| **Use Case ID** | UC-DOM-01 |
| **Use Case Name** | Authentication & Account Management |
| **Created By** | Business Analysis Team |
| **Last Updated By** | Business Analysis Team |
| **Created Date** | 15/01/2026 |
| **Updated Date** | 28/01/2026 |
| **Actors** | Primary: Guest, Customer, Restaurant Partner, Delivery Personnel, System Administrator. |
| **Description** | This domain enables identity establishment and identity-related lifecycle operations across the platform. It covers self-registration, sign-in, sign-out, session refresh, profile management, email verification, password recovery, social sign-in (planned), and administrative role and account-state controls. Authentication is the prerequisite for every personalized capability such as cart management, ordering, partner operations, and delivery assignments. |
| **Preconditions** | The platform is reachable. The user has an internet-connected client device. For administrative sub-flows, the actor's session is associated with the admin role. |
| **Postconditions** | A valid authenticated session is established or invalidated as appropriate. User profile attributes, role assignments, or account-state flags are persisted. |
| **Priority** | P1 — Must |
| **Frequency of Use** | Very high — every interactive session begins with authentication. |
| **Normal Course of Events** | 1. The actor opens the client application.   <br>2. The actor selects "Register" or "Sign In".   <br>3. For registration, the actor supplies name, email, password, and accepts the terms of service.   <br>4. The system validates input format, ensures email uniqueness, persists the user account, and assigns the default user role.   <br>5. The actor signs in with email and password; the system verifies credentials and issues an authenticated session token.   <br>6. The actor may view and update profile details (display name, avatar, phone) at any time.   <br>7. The actor may sign out, which invalidates the current session. |
| **Alternative Courses** | **A1 — Email verification:** Following registration, the customer requests verification; the system dispatches a verification email containing a single-use link.   <br>**A2 — Forgotten password recovery:** The actor selects "Forgot password"; the system emails a time-limited reset link; the actor sets a new password and is redirected to sign-in.   <br>**A3 — Social sign-in (Planned, R2):** The actor signs in with an external identity provider; on first use, a platform account is created and linked to the provider identity.   <br>**A4 — Administrative role assignment:** The administrator selects a user account and assigns or revokes a role (restaurant, shipper, admin).   <br>**A5 — Administrative ban / suspension:** The administrator marks a user account as banned; subsequent sign-in attempts are rejected.   <br>**A6 — Administrative impersonation (Planned/Partial):** The administrator initiates a debug impersonation session for a target user, scoped and audit-logged. |
| **Exceptions** | **E1 — Duplicate email:** Registration is rejected with a clear error; the actor is invited to sign in or recover the password.   <br>**E2 — Invalid credentials:** Sign-in is rejected; the system applies rate-limiting after repeated failures.   <br>**E3 — Banned account:** Sign-in is rejected with a notice referring the actor to support.   <br>**E4 — Expired session:** Protected actions return an authentication error; the actor is redirected to sign in or refresh.   <br>**E5 — Reset link expired or already used:** The recovery flow is rejected; the actor is invited to request a new link. |
| **Includes** | None. |
| **Extends** | Request Email Verification «extends» Register Account. |
| **Special Requirements** | Credentials must be stored using industry-standard hashing. Sessions must be invalidated upon explicit sign-out. The platform must enforce role-based access control (RBAC) on all protected endpoints. All authentication traffic must be transported over TLS. PII must not appear in application logs. |
| **Assumptions** | Users have access to the email account they register with. The administrator account is provisioned out-of-band before go-live. |
| **Notes & Issues** | Social sign-in (UC-AUTH-11) is approved business capability but not configured in the current release. Password reset (UC-AUTH-12) is partial — recovery flow exists; UI exposure is finalized in R1.1. |

### 3.2.3.2 UC-DOM-02 — Restaurant Discovery & Search

***Bảng 3.12. Đặc tả UC-DOM-02 — Restaurant Discovery & Search***

| Attribute | Detail |
| --- | --- |
| **Use Case ID** | UC-DOM-02 |
| **Use Case Name** | Restaurant Discovery & Search |
| **Created By** | Business Analysis Team |
| **Last Updated By** | Business Analysis Team |
| **Created Date** | 15/01/2026 |
| **Updated Date** | 28/01/2026 |
| **Actors** | Primary: Guest, Customer. |
| **Description** | This domain exposes the unified discovery surface through which guests and customers browse approved restaurants, examine menus and modifier options, search by keyword, filter by cuisine, category, tag, and geographic proximity, and review delivery fee estimates and rating summaries. The discovery surface drives the order funnel and is intentionally accessible without authentication for restaurants and menu items. |
| **Preconditions** | The platform is reachable. At least one restaurant is approved and active. For geographic filtering, the actor's device has supplied a location or the actor has entered a delivery address. |
| **Postconditions** | The actor has obtained a list of restaurants and/or menu items consistent with the supplied criteria. No business state is modified by discovery actions. |
| **Priority** | P1 — Must |
| **Frequency of Use** | Very high — discovery is the primary entry point to ordering. |
| **Normal Course of Events** | 1. The actor opens the application's discovery surface.   <br>2. The system displays approved restaurants ordered by relevance and proximity.   <br>3. The actor selects a restaurant; the system displays the restaurant profile, operating hours, menu categories, and menu items.   <br>4. The actor opens a menu item detail view; the system displays item description, pricing, availability, image, and configurable modifier options.  <br>5. The actor optionally enters a delivery address; the system computes and displays the delivery fee estimate based on the restaurant's configured delivery zone. |
| **Alternative Courses** | **A1 — Keyword search:** The actor enters a search term; the system returns matching restaurants and menu items in a single response with separate result counts.   <br>**A2 — Filter by cuisine, category, or tag:** The actor applies one or more filters; the system constrains results accordingly.   <br>**A3 — Filter by delivery radius:** The actor enables proximity-based filtering; the system returns only restaurants whose delivery zone covers the actor's location.   <br>**A4 — View ratings summary (Planned, R2):** The actor opens a restaurant's profile; the system displays aggregate star rating and recent reviews. |
| **Exceptions** | **E1 — No results:** The system displays a clear empty-state with suggestions to broaden criteria.   <br>**E2 — Out-of-zone address:** The delivery estimate sub-flow returns a zone-coverage error; the actor is invited to revise the address or choose another restaurant.   <br>**E3 — Restaurant unavailable:** A restaurant currently closed or sold out is displayed with a non-actionable indicator. |
| **Includes** | View Restaurant Detail «include» View Delivery Fee Estimate; View Menu Item Detail «include» View Modifier Options. |
| **Extends** | Filter by Cuisine «extends» Search Restaurants & Menu Items; Filter by Category/Tag «extends» Search Restaurants & Menu Items; Filter by Delivery Radius «extends» Search Restaurants & Menu Items. |
| **Special Requirements** | Search must support accent-insensitive matching for the Vietnamese language. Discovery endpoints must remain accessible to anonymous users. Result pagination must be enforced to bound response sizes. |
| **Assumptions** | Restaurant partners maintain accurate menu data and operating hours. Geolocation services are available with sufficient quota. |
| **Notes & Issues** | Ratings summary depends on the Reviews & Feedback domain (UC-DOM-09) and inherits its planned-R2 status. |

### 3.2.3.3 UC-DOM-03 — Cart & Checkout

***Bảng 3.13. Đặc tả UC-DOM-03 — Cart & Checkout***

| Attribute | Detail |
| --- | --- |
| **Use Case ID** | UC-DOM-03 |
| **Use Case Name** | Cart & Checkout |
| **Created By** | Business Analysis Team |
| **Last Updated By** | Business Analysis Team |
| **Created Date** | 15/01/2026 |
| **Updated Date** | 28/01/2026 |
| **Actors** | Primary: Customer. Secondary: Automated System. |
| **Description** | This domain governs the construction of the customer's cart, modification of cart items and modifier selections, and the checkout transition that converts the cart into a confirmed order. Checkout enforces the single-restaurant cart constraint, delivery zone eligibility, payment method selection, and order idempotency. |
| **Preconditions** | The customer is authenticated. The customer has selected at least one menu item from one approved restaurant. The customer has a deliverable address. |
| **Postconditions** | An order has been created and is associated with the customer, the restaurant, and the chosen payment method. The cart is cleared on successful checkout. |
| **Priority** | P1 — Must |
| **Frequency of Use** | High — every transaction passes through this domain. |
| **Normal Course of Events** | 1. The customer adds a menu item to the cart, optionally with modifier selections and quantity.   <br>2. The system validates the single-restaurant constraint and persists the cart line.   <br>3. The customer reviews, updates quantity, edits modifiers, or removes items.   <br>4. The customer initiates checkout.   <br>5. The system re-validates the cart, confirms delivery zone eligibility for the supplied address, computes delivery fee, and presents the order summary.   <br>6. The customer selects a payment method (COD or VNPay) and confirms the order.   <br>7. The system applies an idempotency key, persists the order in pending state, clears the cart, and dispatches the appropriate downstream events (notifications and, for VNPay, payment URL generation). |
| **Alternative Courses** | **A1 — Cross-restaurant addition:** The customer attempts to add an item from a different restaurant; the system prompts the customer to either clear the existing cart or cancel the action.   <br>**A2 — Modifier price re-resolution:** At checkout, the system re-resolves modifier prices from the catalog snapshot to guarantee price integrity.   **A3 — Apply discount code (Planned, R2):** The customer enters a promotion code; the system validates eligibility and adjusts the order total.   <br>**A4 — Save delivery address:** On checkout, the customer may save the entered address to their profile for future use. |
| **Exceptions** | **E1 — Item unavailable at checkout:** A previously cart-added item is now sold out; the system invites the customer to remove it before continuing.   <br>**E2 — Address outside delivery zone:** Checkout is blocked with a zone-coverage error; the customer must enter a deliverable address.   <br>**E3 — Duplicate submission:** A repeated submission within the idempotency window is silently de-duplicated.   <br>**E4 — Restaurant closed:** Checkout is blocked with a restaurant-status error. |
| **Includes** | Place Order «include» Validate Single-Restaurant Cart; Place Order «include» Validate Delivery Radius; Place Order «include» Apply Idempotency Key; Place Order «include» Select Payment Method. |
| **Extends** | Apply Discount Code «extends» Place Order. |
| **Special Requirements** | Cart state is held in a low-latency cache keyed by user identity. Checkout enforces transactional integrity — an order is either fully created or not created. Modifier and item pricing must be re-resolved server-side at checkout. The idempotency window must align with the configured platform setting. |
| **Assumptions** | Customers have valid delivery addresses within the platform's service area. Restaurants maintain up-to-date availability flags on items. |
| **Notes & Issues** | Promotion-code redemption is approved and modeled but deferred to Release 2. |

### 3.2.3.4 UC-DOM-04 — Payment

***Bảng 3.14. Đặc tả UC-DOM-04 — Payment***

| Attribute | Detail |
| --- | --- |
| **Use Case ID** | UC-DOM-04 |
| **Use Case Name** | Payment |
| **Created By** | Business Analysis Team |
| **Last Updated By** | Business Analysis Team |
| **Created Date** | 15/01/2026 |
| **Updated Date** | 28/01/2026 |
| **Actors** | Primary: Customer, System Administrator. Secondary: VNPay Gateway, Automated System. |
| **Description** | This domain manages the financial settlement of orders. It supports two payment paths: Cash on Delivery (COD), in which the order proceeds directly to the restaurant fulfillment workflow; and VNPay, in which the customer is redirected to the gateway, the platform receives an Instant Payment Notification (IPN), and the order is transitioned to paid only after cryptographic verification. The domain also encompasses payment-driven auto-cancellation for unpaid orders, refund initiation on cancellation of paid orders, and administrator-initiated dispute refunds on delivered orders. |
| **Preconditions** | An order has been placed and is in the pending state. For VNPay, the customer is signed in and the gateway is reachable. For dispute refund, the order is in the delivered state. |
| **Postconditions** | The order's payment state is recorded as paid, failed, cancelled, or refunded. Notifications are dispatched to relevant participants. |
| **Priority** | P1 — Must |
| **Frequency of Use** | Very high — every order produces at least one payment-domain interaction. |
| **Normal Course of Events** | **VNPay flow**:<br>1. At checkout the system generates a signed VNPay payment URL and redirects the customer.   <br>2. The customer completes payment at the VNPay portal.   <br>3. The gateway sends an IPN callback to the platform.   <br>4. The platform verifies the HMAC signature, reconciles the transaction, and transitions the order to paid.   <br>5. The browser-return URL renders a UI confirmation; no business state is mutated through this redirect.   <br>**COD flow**:<br>1. The customer selects COD at checkout.   <br>2. The order proceeds directly to the restaurant for acceptance; settlement is recorded by the shipper at delivery time. |
| **Alternative Courses** | **A1 — Payment timeout:** A pending order whose VNPay payment is not confirmed within the configured threshold is auto-transitioned to cancelled; a payment-failed notification is dispatched.   <br>**A2 — Refund on cancellation after payment:** When a paid order is cancelled, the platform initiates a refund to the original payment instrument and notifies the customer.   <br>**A3 — Admin dispute refund:** The administrator approves a refund on a delivered order; the platform initiates the refund and transitions the order to refunded.   <br>**A4 — View payment receipt:** The customer reviews the receipt and transaction reference from order detail. |
| **Exceptions** | **E1 — Signature verification failure:** The IPN is rejected; no state change is applied; the event is logged for audit.   **E2 — Duplicate IPN:** Repeated callbacks for the same transaction are idempotently ignored.   <br>**E3 — Gateway unreachable:** The customer is informed; the order remains in pending until the timeout cycle resolves it.   <br>**E4 — Refund rejected by gateway:** The administrator is alerted; the order remains marked for manual reconciliation. |
| **Includes** | Process VNPay IPN «include» Transition Order to Paid. |
| **Extends** | None |
| **Special Requirements** | All gateway communications must be signed and verified using the configured HMAC scheme. Gateway credentials must be managed via environment variables. Payment-state transitions must be idempotent. PII and payment identifiers must not appear in application logs. |
| **Assumptions** | The VNPay sandbox certification has been completed prior to production deployment. The payment gateway maintains the SLA stated in BRD AS-3. |
| **Notes & Issues** | MoMo integration is approved as a Release 2 capability and is modeled here as a future extension of the VNPay flow. |

### 3.2.3.5 UC-DOM-05 — Order Tracking & History

***Bảng 3.15. Đặc tả UC-DOM-05 — Order Tracking & History***

| Attribute | Detail |
| --- | --- |
| **Use Case ID** | UC-DOM-05 |
| **Use Case Name** | Order Tracking & History |
| **Created By** | Business Analysis Team |
| **Last Updated By** | Business Analysis Team |
| **Created Date** | 15/01/2026 |
| **Updated Date** | 28/01/2026 |
| **Actors** | Primary: Customer. Secondary: Automated System. |
| **Description** | This domain enables the customer to monitor the lifecycle of their orders and review historical orders. It includes paginated history retrieval, order detail inspection, real-time status tracking, status timeline review, customer-initiated cancellation of orders that have not yet entered preparation, system-driven auto-cancellation when restaurant acceptance times out, and one-tap reorder convenience. |
| **Preconditions** | The customer is authenticated and has at least one order on record (for history-related flows). For real-time tracking, the customer holds an active order in a non-terminal state. |
| **Postconditions** | The customer has obtained the requested view. For cancellation, the order is transitioned to cancelled and downstream refund and notification events are dispatched. For reorder, a draft cart is prepared with the previous order's items and modifiers. |
| **Priority** | P1 — Must |
| **Frequency of Use** | High — order history and tracking are accessed once per active order and on demand thereafter. |
| **Normal Course of Events** | 1. The customer opens "My Orders".   <br>2. The system displays a paginated list of orders sorted by recency, including status, total, and restaurant.   <br>3. The customer selects an order to view detail, including items, modifiers, charges, payment method, status, and the status transition timeline.   <br>4. For an active order, the system streams real-time status updates to the customer through the notification channel. |
| **Alternative Courses** | **A1 — Cancel order before preparation:** The customer cancels an order in pending or paid state; the system records the reason, transitions the order to cancelled, and triggers refund and notifications as applicable.   <br>**A2 — Reorder:** The customer selects "Reorder" on a previous order; the system returns the items and modifier selections from the source order for the client to pre-fill the cart (read-only; no server-side cart state is created).   <br>**A3 — System-driven auto-cancellation:** When a restaurant fails to accept an order within the configured threshold, the platform automatically transitions the order to cancelled and notifies the customer. |
| **Exceptions** | **E1 — Cancellation no longer permitted:** The order is in preparation or later; the system blocks cancellation and informs the customer.   <br>**E2 — Reorder item unavailable:** Some items in the source order are no longer available; the customer is informed and asked to confirm the partial reorder. |
| **Includes** | View Order Detail «include» View Status Timeline. |
| **Extends** | None. |
| **Special Requirements** | Real-time status delivery latency must remain under 3 seconds under normal operating load. Order timeline entries must be immutable and timestamped at second precision. |
| **Assumptions** | The customer remains authenticated when accessing personal order data. The customer's device supports persistent real-time connectivity. |
| **Notes & Issues** | Live shipper GPS tracking is covered separately in UC-DOM-11 (Real-time Tracking) and is targeted for Release 2. |

### 3.2.3.6 UC-DOM-06 — Restaurant Operations

***Bảng 3.16. Đặc tả UC-DOM-06 — Restaurant Operations***

| Attribute | Detail |
| --- | --- |
| **Use Case ID** | UC-DOM-06 |
| **Use Case Name** | Restaurant Operations |
| **Created By** | Business Analysis Team |
| **Last Updated By** | Business Analysis Team |
| **Created Date** | 15/01/2026 |
| **Updated Date** | 28/01/2026 |
| **Actors** | Primary: Restaurant Partner. Secondary: System Administrator (oversight and elevated privileges). |
| **Description** | This domain provides the restaurant partner with the operational tools required to run their business on the platform. It encompasses restaurant onboarding and profile management, real-time open/closed control, end-to-end order handling from acceptance through ready-for-pickup, full menu and modifier management, and configuration of delivery zones with associated fees and ETAs. Flash-sale management is approved as a Release 2 extension. |
| **Preconditions** | The actor is authenticated as a restaurant partner. For order-handling sub-flows, the restaurant has at least one active order. For administrative override, the actor is authenticated as administrator. |
| **Postconditions** | Restaurant profile, menu, modifier, and delivery zone changes are persisted and reflected to customers. Order state transitions are recorded with timestamp and actor attribution. Downstream notifications are dispatched. |
| **Priority** | P1 — Must |
| **Frequency of Use** | Continuous during restaurant operating hours. |
| **Normal Course of Events** | **Onboarding** — <br>1. The restaurant partner registers the restaurant, supplying name, address, contact information, opening hours, and cuisine type.   <br>2. The restaurant remains in unapproved state until administrator approval.   **Daily operations** — <br>3. The partner toggles the restaurant to "open" at the start of service.   <br>4. New orders appear in the kitchen view in real time.   <br>5. The partner accepts each order, transitioning it to confirmed.   <br>6. The partner marks the order as preparing when work begins, then ready_for_pickup when complete.   **Menu management** — <br>7. The partner creates and maintains menu categories, items, modifier groups, and modifier options, with images, prices, and availability flags.   <br>**Delivery zone management** — <br>8. The partner configures one or more delivery zones with radius, base fee, distance pricing, ETA parameters, and quiet hours. |
| **Alternative Courses** | **A1 — Reject / cancel order before preparation:** The partner cancels an order with a reason; refund is initiated when applicable.   <br>**A2 — Toggle item availability:** The partner marks an item as sold out; it is hidden from new cart additions and search results.   <br>**A3 — Update modifier group:** The partner adjusts modifier options or pricing; existing carts are not retroactively repriced.   <br>**A4 — Deactivate delivery zone:** The partner removes coverage of a zone; subsequent orders for addresses in that zone are blocked at checkout.   <br>**A5 — Manage flash sale:** The partner creates a time-limited price reduction for selected items.   <br>**A6 — Administrator override:** The administrator updates restaurant data or transitions order state on behalf of the partner. |
| **Exceptions** | **E1 — Restaurant not yet approved:** Customer-facing operations (open status, accepting orders) are blocked until administrator approval.   <br>**E2 — Item in active cart:** Deletion of an item with active customer carts is allowed; carts are revalidated at checkout.   <br>**E3 — Order acceptance timeout:** If the partner does not accept the order within the configured threshold, the platform auto-cancels and notifies the customer.   **E4 — Invalid zone radius:** Configuration with an unreasonable radius is rejected by validation. |
| **Includes** | None. |
| **Extends** | None. |
| **Special Requirements** | The kitchen view must update in real time without page refresh. Menu and modifier changes must propagate promptly to the customer-facing catalog. Delivery zone fee computation must be deterministic and auditable. |
| **Assumptions** | Restaurant staff have stable internet connectivity at the order-reception point. Menu pricing is the partner's responsibility. |
| **Notes & Issues** | Multi-branch grouping is approved for Release 3 and treated as a future extension of restaurant onboarding. |

### 3.2.3.7 UC-DOM-07 — Delivery Operations

***Bảng 3.17. Đặc tả UC-DOM-07 — Delivery Operations***

| Attribute | Detail |
| --- | --- |
| **Use Case ID** | UC-DOM-07 |
| **Use Case Name** | Delivery Operations |
| **Created By** | Business Analysis Team |
| **Last Updated By** | Business Analysis Team |
| **Created Date** | 15/01/2026 |
| **Updated Date** | 28/01/2026 |
| **Actors** | Primary: Delivery Personnel (Shipper). Secondary: System Administrator. |
| **Description** | This domain enables delivery personnel to claim, transport, and complete delivery assignments. It provides visibility into the available order pool, the shipper's currently active delivery, and historical deliveries. Optimized routing and earnings statements are approved Release 2 extensions. |
| **Preconditions** | The actor is authenticated as delivery personnel and has been approved by the administrator. The shipper holds a current online status. |
| **Postconditions** | The order moves through the delivery lifecycle (ready_for_pickup → picked_up → delivering → delivered). Each transition is timestamped and actor-attributed. Notifications are dispatched to the customer and the restaurant at the appropriate stages. |
| **Priority** | P1 — Must |
| **Frequency of Use** | Continuous during delivery shifts. |
| **Normal Course of Events** | 1. The shipper opens the delivery application and views the available order pool — orders in ready_for_pickup state.   <br>2. The shipper selects an order; the platform applies first-come-first-served self-assignment.   <br>3. The shipper navigates to the restaurant and confirms pickup, transitioning the order to picked_up.   <br>4. The shipper marks the order as en-route, transitioning to delivering.   5. Upon handing the order to the customer, the shipper confirms delivery; the order transitions to delivered.   <br>6. The shipper reviews delivery history at any time. |
| **Alternative Courses** | **A1 — Multiple shippers attempt to claim:** Only the first claim succeeds; subsequent attempts receive a contention error and the pool is refreshed.   <br>**A2 — Administrator override:** The administrator transitions the order on the shipper's behalf for exceptional cases.   **A3 — View optimized route (Planned, R2):** The shipper views a suggested pickup-and-delivery route.   <br>**A4 — View earnings statement:** The shipper reviews cumulative earnings and commission deductions by period. |
| **Exceptions** | **E1 — Order no longer available:** The selected order has been cancelled or claimed; the pool is refreshed.   <br>**E2 — Pickup denied at restaurant:** The shipper reports a discrepancy; the administrator intervenes.   <br>**E3 — Customer not reachable:** The shipper logs the issue; the administrator decides on resolution. |
| **Includes** | None. |
| **Extends** | None in current scope. |
| **Special Requirements** | Self-assignment must be atomic to prevent duplicate claims. The shipper's active delivery is constrained to one at a time. Live GPS broadcast (UC-TRACK-03) is governed under UC-DOM-11. |
| **Assumptions** | Shippers operate GPS-enabled smartphones with mobile data. Identity verification is completed during onboarding. |
| **Notes & Issues** | Earnings reporting depends on commission configuration in UC-DOM-10 and the reporting subsystem in UC-DOM-12. |

### 3.2.3.8 UC-DOM-08 — Notifications

***Bảng 3.18. Đặc tả UC-DOM-08 — Notifications***

| Attribute | Detail |
| --- | --- |
| **Use Case ID** | UC-DOM-08 |
| **Use Case Name** | Notifications |
| **Created By** | Business Analysis Team |
| **Last Updated By** | Business Analysis Team |
| **Created Date** | 15/01/2026 |
| **Updated Date** | 28/01/2026 |
| **Actors** | Primary: Authenticated User (Customer, Restaurant Partner, Delivery Personnel, System Administrator). Secondary: Automated System, Firebase Cloud Messaging, Email Provider. |
| **Description** | This domain delivers timely workflow alerts across in-app, push, email, and real-time notification channels. It supports a real-time notification stream, push notifications via Firebase Cloud Messaging (FCM), and transactional email notifications for customer-facing events such as order confirmation, payment confirmation, refund processing, and delivery completion. Authenticated users may manage devices, configure notification preferences, and benefit from quiet-hours suppression for non-urgent channels. |
| **Preconditions** | The recipient is an authenticated user. For push delivery, the user has registered at least one valid device token. For email delivery, the customer account contains a valid email address. For real-time delivery, the user has an active real-time session connection. |
| **Postconditions** | The notification is recorded in the user's inbox, dispatched on the eligible channels according to role eligibility and notification preferences, and reflected in the unread count. |
| **Priority** | P1 — Must |
| **Frequency of Use** | Continuous and event-driven; tightly coupled to order lifecycle events. |
| **Normal Course of Events** | 1. A domain event (e.g., order placed, order status changed, payment confirmed) occurs.   <br>2. The notification subsystem maps the event to one or more recipient–channel combinations defined by the platform's status-transition map.   <br>3. For each recipient, the in-app record is persisted.   <br>4. Push and email channels are dispatched subject to user preferences and quiet-hours rules.   <br>5. The recipient views, reads, or batch-reads notifications from the inbox. |
| **Alternative Courses** | **A1 — Register device push token:** The user registers a new device token for push delivery.   <br>**A2 — Update notification preferences:** The user toggles channels (in-app, push, email) and configures quiet-hours windows.   <br>**A3 — Mark all as read:** The user clears the unread badge in a single action.   <br>**A4 — Manage registered devices:** The user reviews and removes previously registered devices associated with their account.   <br>**A5 — Token cleanup:** The platform automatically purges inactive or invalid tokens.   <br>**A6 — Quiet-hours suppression:** During configured windows, push and email notifications are suppressed while in-app notifications remain available. |
| **Exceptions** | **E1 — FCM rejection:** A push delivery fails for a token; the system records the failure and may deactivate persistently failing tokens.   <br>**E2 — Email bounce:** The email provider reports a bounce; the system marks the address as undeliverable for that channel.   <br>**E3 — User offline:** The user is not connected; in-app notifications are persisted and surfaced upon next sign-in. |
| **Includes** | View Notification Inbox «include» View Unread Count; Receive Push Notification «include» Respect Quiet Hours; Receive Email Notification «include» Respect Quiet Hours. |
| **Extends** | Mark Notification as Read «extends» View Notification Inbox; Mark All as Read «extends» View Notification Inbox. |
| **Special Requirements** | Real-time event-to-client latency must be under 3 seconds under normal load. Real-time presence state is tracked centrally to support multi-device notification delivery. PII must be excluded from server logs. Notification delivery must remain consistent across multiple devices for the same user. |
| **Assumptions** | FCM and SMTP providers maintain availability targets. Users keep at least one device active for time-sensitive workflows. |
| **Notes & Issues** | Shipper-assignment notifications and multi-device synchronization are approved platform capabilities and may be expanded in Release 2 without affecting the core notification lifecycle. Channel-fanout policy is owned by the platform and may be tuned without business-rule changes. |

### 3.2.3.9 UC-DOM-09 — Reviews & Feedback

***Bảng 3.19. Đặc tả UC-DOM-09 — Reviews & Feedback***

| Attribute | Detail |
| --- | --- |
| **Use Case ID** | UC-DOM-09 |
| **Use Case Name** | Reviews & Feedback |
| **Created By** | Business Analysis Team |
| **Last Updated By** | Business Analysis Team |
| **Created Date** | 15/01/2026 |
| **Updated Date** | 28/01/2026 |
| **Actors** | Primary: Guest, Customer, Restaurant Partner, System Administrator. |
| **Description** | This domain enables customers to submit numeric ratings and written reviews of completed orders, restaurant partners to respond to customer reviews, and administrators to moderate inappropriate content. Aggregate rating statistics are surfaced on restaurant profiles and search results. The domain is approved for Release 2. |
| **Preconditions** | For submission, the customer has at least one order in delivered status that has not yet been reviewed. For moderation, the actor is the system administrator. |
| **Postconditions** | The review is persisted, optionally moderated, and aggregated into the restaurant's rating profile. Restaurant responses and moderation outcomes are linked to the originating review. |
| **Priority** | P3 — Could |
| **Frequency of Use** | Moderate — once per delivered order at most. |
| **Normal Course of Events** | 1. The customer opens a delivered order.   2. The customer submits a star rating (1–5) and an optional written comment.   3. The platform persists the review, links it to the order and restaurant, and updates the aggregate rating.   <br>4. The restaurant partner views and optionally responds to the review.   <br>5. Guests and customers see the review on the restaurant's public profile. |
| **Alternative Courses** | **A1 — Flag abusive review:** Any user reports a review for moderation.   <br>**A2 — Administrator moderation:** The administrator reviews flagged content and either approves, redacts, or removes the review.   <br>**A3 — View restaurant rating summary:** Discovery surfaces and restaurant profiles display the aggregate star rating and recent reviews. |
| **Exceptions** | **E1 — Ineligible order:** Submission is rejected if the order is not delivered or is already reviewed.   <br>**E2 — Inappropriate content:** Automated content checks (planned) flag the review for moderation prior to publication. |
| **Includes** | None. |
| **Extends** | None. |
| **Special Requirements** | Each customer may submit at most one review per order. Reviews must be linked to the originating order for auditability. Moderation actions must be logged in the administrator audit trail. |
| **Assumptions** | A content moderation policy will be defined prior to Release 2 launch. |
| **Notes & Issues** | Open issue OI-6 in the BRD records the choice between manual and automated content moderation; resolution is pending. |

### 3.2.3.10 UC-DOM-10 — Administration

***Bảng 3.20. Đặc tả UC-DOM-10 — Administration***

| Attribute | Detail |
| --- | --- |
| **Use Case ID** | UC-DOM-10 |
| **Use Case Name** | Administration |
| **Created By** | Business Analysis Team |
| **Last Updated By** | Business Analysis Team |
| **Created Date** | 15/01/2026 |
| **Updated Date** | 28/01/2026 |
| **Actors** | Primary: System Administrator. |
| **Description** | This domain provides cross-cutting platform governance, operational oversight, configuration management, and monitoring capabilities. It encompasses restaurant and shipper approval workflows, partner suspension management, full-platform order oversight with composable filters, order-state override authority, dispute refunds on delivered orders, user account administration and suspension control, configuration of application settings and commission rates, audit-log inspection, promotion-performance monitoring, and revenue-report access. |
| **Preconditions** | The actor is authenticated as administrator. |
| **Postconditions** | The selected administrative action is applied. Partner approval and suspension states, user states, order states, refunds, and configuration values are persisted. Notifications are dispatched where business-relevant, and audit-log entries are recorded for auditability. |
| **Priority** | P1 — Must |
| **Frequency of Use** | Continuous — administration is a daily activity. |
| **Normal Course of Events** | 1. The administrator signs in to the web portal.   <br>2. The administrator reviews pending restaurant registrations and approves eligible partners.   <br>3. The administrator monitors active orders across the platform using composable filters (status, date, restaurant, customer).   <br>4. The administrator inspects order detail and, where required, overrides order state (e.g., force-cancel an unresponsive order).   <br>5. The administrator approves a dispute refund on a delivered order.   <br>6. The administrator manages user accounts — search, role assignment, ban / unban.   <br>7. The administrator reviews and updates application settings such as timeout thresholds and commission rates. |
| **Alternative Courses** | **A1 — Suspend a restaurant:** A non-compliant restaurant is suspended and removed from the public catalog.   **A2 — Approve / suspend shipper:** The administrator manages shipper onboarding state.   <br>**A3 — View revenue reports:** The administrator runs a report by period or restaurant.   <br>**A4 — View promotion performance (Planned, R3):** The administrator analyzes campaign uptake.   <br>**A5 — Review audit log:** The administrator inspects historical administrative actions. |
| **Exceptions** | **E1 — Override blocked by lifecycle:** Some transitions are not permitted from certain states; the system rejects the override with an explanatory message.   **E2 — Refund failure at gateway:** The dispute refund cannot be settled automatically; a manual reconciliation case is created.   <br>**E3 — Ban during active session:** Banning a user with an active session immediately invalidates the session. |
| **Includes** | View All Orders «include» View Any Order Detail. |
| **Extends** | None. |
| **Special Requirements** | All administrative actions must be auditable. Administrator privileges are subject to role-based access control. Configuration changes must take effect without service restart. Refund execution must be idempotent and reconcilable with gateway records. |
| **Assumptions** | The administrator team is small and trusted in the initial release; advanced delegation models (sub-roles) are not required for MVP. |
| **Notes & Issues** | Audit log surfacing (UC-ADMIN-14) is approved and planned for Release 2. Commission-rate management (UC-ADMIN-15) is partial and to be completed alongside the reporting suite. |

### 3.2.3.11 UC-DOM-11 — Real-time Tracking

***Bảng 3.21. Đặc tả UC-DOM-11 — Real-time Tracking***

| Attribute | Detail |
| --- | --- |
| **Use Case ID** | UC-DOM-11 |
| **Use Case Name** | Real-time Tracking |
| **Created By** | Business Analysis Team |
| **Last Updated By** | Business Analysis Team |
| **Created Date** | 15/01/2026 |
| **Updated Date** | 28/01/2026 |
| **Actors** | Primary: Customer, Delivery Personnel. |
| **Description** | This domain provides the customer with real-time visibility into their active order. In Release 1, this manifests as real-time order-status tracking delivered through persistent client connections. In Release 2, the domain is extended with live GPS broadcast from the delivery personnel and dynamic estimated-arrival-time updates rendered on a map. |
| **Preconditions** | The customer holds an active order in a non-terminal state. The customer's client device maintains an active real-time session connection. For live GPS, the shipper has consented to location broadcast and is actively delivering the order. |
| **Postconditions** | The customer is presented with the most recent order status and, when available, the live shipper position and updated ETA. No business state is mutated by tracking. |
| **Priority** | P1 — Must (status updates) ; P3 — Could (live GPS, R2) |
| **Frequency of Use** | High during active orders. |
| **Normal Course of Events** | 1. The customer opens the active order screen.   <br>2. The system continuously updates the customer with the latest order status as the delivery lifecycle progresses.   <br>3. As the order enters the delivering state, the customer sees status indication and an ETA derived from the configured zone parameters. |
| **Alternative Courses** | **A1 — Live GPS tracking (Planned, R2):** The shipper's location is broadcast at a moderate cadence; the customer sees the delivery location update on the map in real time.   <br>**A2 — Dynamic estimated arrival time :** The platform recomputes estimated arrival time based on current delivery progress and routing conditions.   <br>**A3 — Reconnection:** The client recovers from a transient disconnect and re-synchronizes with the latest server-side state. |
| **Exceptions** | **E1 — Connection lost:** The client falls back to periodic synchronization and re-establishes the real-time session when connectivity is restored.   <br>**E2 — GPS unavailable on shipper device:** Live GPS is suppressed; status updates remain available. |
| **Includes** | View Live GPS of Shipper on Map «include» Share Live Delivery Location. |
| **Extends** | None. |
| **Special Requirements** | Latency from event to client must remain under 3 seconds. Live GPS broadcast must respect the shipper's privacy and only be active for the assigned customer during the active order. |
| **Assumptions** | Customers maintain network connectivity during the delivery window. Map provider quotas are sufficient for projected concurrency. |
| **Notes & Issues** | Open issue OI-1 in the BRD records the pending decision between Google Maps and Mapbox; resolution affects this domain. |

### 3.2.3.12 UC-DOM-12 — Reporting & Monitoring

***Bảng 3.22. Đặc tả UC-DOM-12 — Reporting & Monitoring***

| Attribute | Detail |
| --- | --- |
| **Use Case ID** | UC-DOM-12 |
| **Use Case Name** | Reporting & Monitoring |
| **Created By** | Business Analysis Team |
| **Last Updated By** | Business Analysis Team |
| **Created Date** | 15/01/2026 |
| **Updated Date** | 28/01/2026 |
| **Actors** | Primary: System Administrator. |
| **Description** | This domain provides administrators with operational and financial visibility into platform activity. It includes platform-wide order volume and status breakdown, restaurant performance reporting, delivery performance monitoring, platform revenue metrics, commission reporting, exportable reporting datasets, and demand heatmaps. Basic monitoring capabilities are available in Release 1 through composable operational filters, while the complete reporting suite is approved for Release 2. |
| **Preconditions** | The actor is authenticated as administrator. Sufficient historical data exists for the requested reporting period. |
| **Postconditions** | The administrator has obtained the requested report, monitoring view, or exported dataset. No business state is modified by reporting actions. |
| **Priority** | P2 — Should |
| **Frequency of Use** | Daily for operational monitoring; periodic for financial and performance reporting. |
| **Normal Course of Events** | 1. The administrator opens the reporting console.   <br>2. The administrator selects the desired operational or financial report and the reporting period.   <br>3. The system computes aggregates and presents the results in tabular and chart form.   4. The administrator may export the selected reporting dataset for offline analysis or reconciliation. |
| **Alternative Courses** | **A1 — Filter by restaurant or delivery personnel:** The administrator narrows the report to a specific operational partner.   <br>**A2 — Export reporting data:** The administrator exports the selected reporting dataset for offline analysis and reconciliation.   <br>**A3 — Live operational monitoring:** The administrator observes near real-time operational activity using filtered order and status views. |
| **Exceptions** | **E1 — No data in reporting period:** The system displays a clear empty-state result.   <br>**E2 — Export size limit exceeded:** The administrator is prompted to narrow the reporting scope or period. |
| **Includes** | None. |
| **Extends** | None. |
| **Special Requirements** | Reports must complete within the platform's interactive performance budget for the requested period. Aggregation queries must not negatively impact operational order-processing workloads. Personally identifiable information (PII) must be excluded from exported datasets unless explicitly authorized for support or audit purposes through access-controlled workflows. |
| **Assumptions** | The reporting subsystem reads from operational data stores in Release 1. A dedicated analytics datastore may be introduced in Release 2 if reporting performance or scalability requirements increase. |
| **Notes & Issues** | Reporting depends on commission configuration managed under UC-DOM-10. Demand heatmaps depend on the geolocation provider selected under BRD Open Issue OI-1. |

## 3.3 Thiết kế CSDL

Thiết kế dữ liệu của UIT Food tuân theo nguyên tắc mỗi bounded context sở hữu nhóm bảng nghiệp vụ của mình. Hệ thống sử dụng một PostgreSQL vật lý để giảm chi phí vận hành, nhưng các bảng được tổ chức theo ownership rõ ràng. Các dữ liệu runtime như cart, idempotency key, lock và presence được lưu trong Redis nên không xuất hiện như bảng PostgreSQL. Phần 3.3.1 đóng vai trò database architecture overview trước khi đi vào từng bounded context data model.

### 3.3.1 Data View

Data View trình bày cách dữ liệu được sở hữu và lưu trữ. PostgreSQL là database bền vững chính, Redis là lớp runtime state, còn Cloudinary là nơi lưu trữ media asset. Các bảng được nhóm theo bounded context để tránh một module đọc/ghi tùy tiện dữ liệu thuộc module khác.

***Hình 3.18. Data View***

Giải thích:

- Auth BC sở hữu user, session, account, verification.
- Restaurant Catalog BC sở hữu restaurants, delivery_zones, menu_categories, menu_items, modifier_groups, modifier_options.
- Image BC sở hữu images và metadata liên quan đến Cloudinary.
- Ordering BC sở hữu orders, order*items, order\_status\_logs, app\_settings và các snapshot ordering*\\*.
- Payment BC sở hữu payment_transactions.
- Promotion BC sở hữu promotions, coupon_codes, promotion_usages.
- Notification BC sở hữu notifications, device_tokens, notification_preferences, notification_delivery_logs, notification_restaurant_snapshots.
- Review BC sở hữu reviews.
- Governance/Admin hiện chưa sở hữu bảng PostgreSQL riêng trong phiên bản hiện tại; dashboard quản trị khai thác dữ liệu tổng hợp từ các bounded context đã có.

Data View cho thấy hai loại quan hệ dữ liệu. Loại thứ nhất là quan hệ ownership nội bộ trong cùng bounded context, ví dụ user với session/account, restaurant với menu/delivery zone, order với order item và notification với delivery log. Loại thứ hai là quan hệ logic xuyên context được lưu bằng UUID hoặc bằng projection cục bộ thay vì foreign key trực tiếp, ví dụ orders.restaurant_id, payment_transactions.order_id, promotion_usages.order_id, reviews.order_id, ordering_*_snapshots và notification_restaurant_snapshots. Cách tổ chức này bám đúng codebase hiện tại: business state bền vững nằm trong PostgreSQL, runtime coordination nằm trong Redis, media binary thuộc Cloudinary, còn Governance/Admin BC chủ yếu đọc dữ liệu tổng hợp thay vì tạo system of record riêng.

### 3.3.2 Auth BC Data Model

#### Mô tả BC

Auth BC quản lý danh tính, tài khoản đăng nhập, session, verification token, role và trạng thái khóa tài khoản. Đây là nền tảng bảo mật cho toàn bộ hệ thống vì mọi workflow cá nhân hóa như đặt đơn, quản lý nhà hàng, giao hàng và quản trị đều cần session hợp lệ.

#### Danh sách bảng

***Bảng 3.23. Danh sách bảng của Auth BC***

| Bảng | Mục đích |
| --- | --- |
| user | Lưu thông tin người dùng, email, role, avatar, trạng thái xác minh và trạng thái banned |
| session | Lưu session token, thời điểm hết hạn, IP, user agent và liên kết user |
| account | Lưu tài khoản đăng nhập theo provider, password hash hoặc token provider |
| verification | Lưu verification value và thời hạn cho email/password recovery flow |

#### Data Dictionary

***Bảng 3.24. Data Dictionary của Auth BC***

| Bảng | Cột chính | Ghi chú nghiệp vụ |
| --- | --- | --- |
| user | id, name, email, phone_number, email_verified, phone_number_verified, image, role, banned, ban_reason, ban_expires, created_at, updated_at | email là duy nhất; role quyết định quyền truy cập; banned chặn hoạt động tài khoản |
| session | id, expires_at, token, ip_address, user_agent, user_id, impersonated_by, created_at, updated_at | token duy nhất; user_id cascade khi user bị xóa |
| account | id, account_id, provider_id, user_id, access_token, refresh_token, id_token, password, scope, created_at, updated_at | Cho phép nhiều provider/account gắn với một user |
| verification | id, identifier, value, expires_at, created_at, updated_at | Phục vụ xác minh hoặc recovery có thời hạn |

#### Quan hệ

- user 1-n session.
- user 1-n account.
- verification không bắt buộc foreign key trực tiếp tới user; bảng này hoạt động theo identifier/token.

#### Ý nghĩa nghiệp vụ

Auth BC bảo đảm chỉ người dùng hợp lệ mới được truy cập các chức năng cá nhân hóa. Role của user là nền tảng cho phân quyền customer, restaurant, shipper và admin. Session giúp các client web/mobile duy trì trạng thái đăng nhập, còn verification hỗ trợ các luồng xác minh và phục hồi tài khoản.

### 3.3.3 Restaurant Catalog BC Data Model

#### Mô tả BC

Restaurant Catalog BC sở hữu dữ liệu hiển thị và dữ liệu vận hành của nhà hàng: hồ sơ nhà hàng, menu, danh mục, modifier, vùng giao hàng, trạng thái mở cửa và trạng thái món. Đây là nguồn dữ liệu chính cho discovery, search, menu browsing và checkout snapshot.

#### Danh sách bảng

***Bảng 3.25. Danh sách bảng của Restaurant Catalog BC***

| Bảng | Mục đích |
| --- | --- |
| restaurants | Hồ sơ nhà hàng, trạng thái mở cửa/phê duyệt, tọa độ, ảnh và rating projection |
| delivery_zones | Vùng giao hàng, bán kính, phí giao, vận tốc trung bình và thời gian chuẩn bị |
| menu_categories | Nhóm món theo từng nhà hàng |
| menu_items | Món ăn, giá, ảnh, trạng thái availability, tag và category |
| modifier_groups | Nhóm tùy chọn cho từng món, ví dụ size, topping, độ cay |
| modifier_options | Tùy chọn cụ thể trong modifier group |

#### Data Dictionary

***Bảng 3.26. Data Dictionary của Restaurant Catalog BC***

| Bảng | Cột chính | Ghi chú nghiệp vụ |
| --- | --- | --- |
| restaurants | id, owner_id, name, description, address, phone, is_open, is_approved, latitude, longitude, cuisine_type, logo_url, cover_image_url, average_rating, rating_sum, review_count, created_at, updated_at | is_approved chặn nhà hàng chưa được duyệt; is_open chặn checkout khi đóng cửa; rating projection giúp discovery nhanh |
| delivery_zones | id, restaurant_id, name, radius_km, base_fee, per_km_rate, avg_speed_kmh, prep_time_minutes, buffer_minutes, is_active, created_at, updated_at | Dùng để kiểm tra địa chỉ giao có nằm trong vùng phục vụ và tính phí/ETA |
| menu_categories | id, restaurant_id, name, display_order, created_at, updated_at | Unique theo restaurant_id + name để tránh trùng category trong một nhà hàng |
| menu_items | id, restaurant_id, name, description, price, sku, category_id, status, image_url, tags, created_at, updated_at | price lưu integer VND; status là availability canonical; tags hỗ trợ search/filter |
| modifier_groups | id, menu_item_id, name, min_selections, max_selections, display_order, created_at, updated_at | Ràng buộc số lượng option khách hàng được chọn |
| modifier_options | id, group_id, name, price, is_default, display_order, is_available, created_at, updated_at | Mỗi option có giá riêng và trạng thái khả dụng |

#### Quan hệ

- restaurants 1-n delivery_zones.
- restaurants 1-n menu_categories.
- restaurants 1-n menu_items.
- menu_categories 1-n menu_items, với category_id có thể null.
- menu_items 1-n modifier_groups.
- modifier_groups 1-n modifier_options.
- Trường ảnh trong restaurants và menu_items tham chiếu media thông qua URL, không tạo FK cứng sang Image BC.

#### Ý nghĩa nghiệp vụ

Restaurant Catalog BC quyết định nội dung khách hàng nhìn thấy khi khám phá nhà hàng. Bảng delivery zone liên quan trực tiếp đến khả năng checkout; menu item và modifier quyết định giá trị order item; trạng thái availability giúp nhà hàng chặn đơn mới khi món hết hoặc nhà hàng đóng cửa.

### 3.3.4 Ordering BC Data Model

#### Mô tả BC

Ordering BC quản lý cart, checkout, order lifecycle, order history, delivery progress và các snapshot cần thiết để đặt đơn không phụ thuộc trực tiếp vào Catalog ở runtime. Cart nằm trong Redis; PostgreSQL lưu order aggregate, order item, status log, setting và snapshot ACL.

#### Danh sách bảng

***Bảng 3.27. Danh sách bảng của Ordering BC***

| Bảng | Mục đích |
| --- | --- |
| orders | Aggregate đơn hàng, tổng tiền, trạng thái, payment method, địa chỉ giao, shipper và version |
| order_items | Line item bất biến tại thời điểm checkout |
| order_status_logs | Audit log cho mọi chuyển trạng thái đơn |
| ordering_restaurant_snapshots | Snapshot restaurant phục vụ checkout và authorization restaurant owner |
| ordering_menu_item_snapshots | Snapshot menu item, price, status và modifier tree phục vụ cart/checkout |
| ordering_delivery_zone_snapshots | Snapshot delivery zone phục vụ tính phí và kiểm tra bán kính giao |
| app_settings | Cấu hình runtime như idempotency TTL, timeout chấp nhận đơn, cart abandoned TTL |

#### Data Dictionary

***Bảng 3.28. Data Dictionary của Ordering BC***

| Bảng | Cột chính | Ghi chú nghiệp vụ |
| --- | --- | --- |
| orders | id, customer_id, restaurant_id, restaurant_name, cart_id, status, total_amount, shipping_fee, discount_amount, estimated_delivery_minutes, payment_method, delivery_address, note, payment_url, expires_at, version, shipper_id, created_at, updated_at | cart_id unique để ngăn một cart tạo nhiều order; version hỗ trợ optimistic locking; tiền lưu integer VND |
| order_items | id, order_id, menu_item_id, item_name, unit_price, modifiers_price, quantity, subtotal, modifiers | Lưu snapshot món và modifier tại thời điểm đặt đơn; không phụ thuộc giá catalog sau này |
| order_status_logs | id, order_id, from_status, to_status, triggered_by, triggered_by_role, note, cancellation_reason, created_at | Audit trail append-only cho lifecycle và tranh chấp vận hành |
| ordering_restaurant_snapshots | restaurant_id, name, is_open, is_approved, address, cuisine_type, latitude, longitude, owner_id, last_synced_at | Cho phép checkout kiểm tra restaurant mà không đọc bảng Catalog |
| ordering_menu_item_snapshots | menu_item_id, restaurant_id, name, price, status, modifiers, last_synced_at | Cho phép cart/checkout re-resolve giá, trạng thái và modifier hợp lệ |
| ordering_delivery_zone_snapshots | zone_id, restaurant_id, name, radius_km, base_fee, per_km_rate, avg_speed_kmh, prep_time_minutes, buffer_minutes, is_active, is_deleted, last_synced_at | Kiểm tra giao hàng trong vùng, tính phí và ETA |
| app_settings | key, value, description, updated_at | Cấu hình vận hành có thể thay đổi mà không cần redeploy |

#### Quan hệ

- orders 1-n order_items.
- orders 1-n order_status_logs.
- ordering_*_snapshots dùng upstream ID làm khóa chính hoặc chỉ mục, không tạo FK trực tiếp tới Catalog.
- payment_transactions, promotion_usages, notifications và reviews tham chiếu orders.id bằng UUID logic khi cần.

#### Ý nghĩa nghiệp vụ

Ordering BC là lõi giao dịch của hệ thống. Nó bảo đảm đơn hàng được tạo chính xác, giá được snapshot, chuyển trạng thái được kiểm soát và mọi thay đổi trạng thái đều có log. Các bảng snapshot là điểm quan trọng giúp checkout nhanh, ổn định và ít coupling.

### 3.3.5 Payment BC Data Model

#### Mô tả BC

Payment BC quản lý vòng đời giao dịch thanh toán, đặc biệt với VNPay. Bảng dữ liệu lưu payment attempt, amount, trạng thái, redirect URL, provider transaction id, raw IPN payload, timestamp từng giai đoạn, timeout và optimistic locking.

#### Danh sách bảng

***Bảng 3.29. Danh sách bảng của Payment BC***

| Bảng | Mục đích |
| --- | --- |
| payment_transactions | Một dòng cho mỗi payment attempt; quản lý VNPay URL, IPN, trạng thái và refund state |

#### Data Dictionary

***Bảng 3.30. Data Dictionary của Payment BC***

| Bảng | Cột chính | Ghi chú nghiệp vụ |
| --- | --- | --- |
| payment_transactions | id, order_id, customer_id, amount, status, payment_url, provider_txn_id, vnp_response_code, raw_ipn_payload, ipn_received_at, paid_at, refund_initiated_at, refunded_at, refund_retry_count, expires_at, version, created_at, updated_at | provider_txn_id unique giúp chống xử lý trùng IPN; expires_at phục vụ timeout; version phục vụ concurrent update |

#### Quan hệ

- payment_transactions.order_id là tham chiếu logic tới orders.id.
- payment_transactions.customer_id là tham chiếu logic tới user.
- Không tạo foreign key xuyên BC để giữ Payment có ownership riêng.

#### Ý nghĩa nghiệp vụ

Payment BC giúp hệ thống tách bạch giữa order lifecycle và trạng thái tài chính. Khi VNPay callback thành công, payment state được ghi nhận trước khi order chuyển sang trạng thái phù hợp. Khi thất bại hoặc timeout, hệ thống có dữ liệu để hủy đơn, rollback promotion và thông báo cho người dùng.

### 3.3.6 Promotion BC Data Model

#### Mô tả BC

Promotion BC quản lý chương trình khuyến mãi, coupon code và usage ledger. Mô hình dữ liệu hỗ trợ promotion theo phạm vi platform hoặc restaurant, nhiều loại giảm giá, quota, trigger, stacking mode, reservation, confirmation và rollback.

#### Danh sách bảng

***Bảng 3.31. Danh sách bảng của Promotion BC***

| Bảng | Mục đích |
| --- | --- |
| promotions | Aggregate khuyến mãi, loại giảm giá, phạm vi, trạng thái, thời gian hiệu lực và quota |
| coupon_codes | Mã coupon duy nhất, trạng thái, quota riêng và thời hạn |
| promotion_usages | Ledger ghi nhận reservation/confirmation/rollback cho từng order/customer |

#### Data Dictionary

***Bảng 3.32. Data Dictionary của Promotion BC***

| Bảng | Cột chính | Ghi chú nghiệp vụ |
| --- | --- | --- |
| promotions | id, name, description, type, scope, status, trigger, stacking_mode, restaurant_id, discount_value, min_order_amount, max_discount_amount, max_total_uses, current_total_uses, max_uses_per_user, requires_approved_restaurant, starts_at, ends_at, version, created_at, updated_at | Hỗ trợ percentage, fixed amount, free delivery, reduced delivery và các loại mở rộng |
| coupon_codes | id, promotion_id, code, status, max_uses, current_uses, expires_at, version, created_at, updated_at | code unique toàn hệ thống; quota cập nhật có kiểm soát |
| promotion_usages | id, promotion_id, coupon_code_id, order_id, customer_id, discount_on_items, discount_on_shipping, discount_amount, status, reserved_at, confirmed_at, rolled_back_at, created_at, updated_at | Ghi nhận discount đã reserve và trạng thái confirm/rollback |

#### Quan hệ

- promotions 1-n coupon_codes theo UUID logic promotion_id.
- promotions 1-n promotion_usages.
- coupon_codes 1-n promotion_usages khi promotion dùng coupon.
- promotion_usages.order_id tham chiếu logic tới orders.id.

#### Ý nghĩa nghiệp vụ

Promotion BC bảo đảm giảm giá không chỉ là phép tính tạm thời ở UI. Mọi lượt áp dụng khuyến mãi đều được reserve, confirm hoặc rollback, giúp kiểm soát quota, chống dùng vượt giới hạn và hỗ trợ hoàn tác khi checkout hoặc payment thất bại.

### 3.3.7 Notification BC Data Model

#### Mô tả BC

Notification BC quản lý thông báo đa kênh, unread state, device token, user preferences, quiet hours, delivery attempt logs và snapshot restaurant phục vụ routing thông báo cho restaurant owner.

#### Danh sách bảng

***Bảng 3.33. Danh sách bảng của Notification BC***

| Bảng | Mục đích |
| --- | --- |
| notifications | Thông báo theo recipient, channel, type, content, state và idempotency key |
| device_tokens | FCM token theo user/device/platform |
| notification_preferences | Tùy chọn kênh, quiet hours, muted type và email của user |
| notification_delivery_logs | Log từng lần gửi thông báo qua channel |
| notification_restaurant_snapshots | Snapshot restaurant owner/name để route thông báo cho nhà hàng |

#### Data Dictionary

***Bảng 3.34. Data Dictionary của Notification BC***

| Bảng | Cột chính | Ghi chú nghiệp vụ |
| --- | --- | --- |
| notifications | id, recipient_id, recipient_role, type, channel, title, body, data, status, is_read, read_at, order_id, idempotency_key, delivery_attempts, last_attempt_at, next_retry_at, created_at, sent_at, expires_at | Một sự kiện có thể tạo nhiều dòng theo channel; idempotency_key chống trùng khi event replay |
| device_tokens | id, user_id, token, platform, is_active, last_seen_at, created_at | Unique theo user_id + token; token lỗi có thể bị deactivate |
| notification_preferences | id, user_id, push_enabled, in_app_enabled, email_enabled, sms_enabled, quiet_hours_start, quiet_hours_end, muted_types, email, timezone, created_at, updated_at | Mỗi user có một preference row; nếu chưa có thì dùng default |
| notification_delivery_logs | id, notification_id, channel, status, attempt_number, error_code, error_message, attempted_at | Audit từng attempt, hỗ trợ điều tra vì sao thông báo không đến |
| notification_restaurant_snapshots | restaurant_id, owner_id, name, last_synced_at | Notification cần biết owner để gửi thông báo nhà hàng khi có order mới |

#### Quan hệ

- notifications 1-n notification_delivery_logs theo notification_id logic.
- device_tokens.user_id và notification_preferences.user_id tham chiếu logic tới user.
- notification_restaurant_snapshots.restaurant_id là upstream restaurant ID và không phụ thuộc FK tới Catalog.

#### Ý nghĩa nghiệp vụ

Notification BC giúp hệ thống giao tiếp với người dùng đúng thời điểm. Một đơn hàng thay đổi trạng thái cần thông báo cho customer, restaurant hoặc shipper; một payment thất bại cần thông báo rõ cho customer; một review mới cần báo cho nhà hàng. Dữ liệu delivery log và preference giúp notification không chỉ “gửi đi” mà còn có thể vận hành và kiểm tra.

### 3.3.8 Review BC Data Model

#### Mô tả BC

Review BC quản lý đánh giá sau giao hàng. Dữ liệu review liên kết logic với order, customer và restaurant, lưu điểm sao, bình luận, tag và trạng thái moderation. Schema hiện tại có bảng reviews; chưa có bảng review_images. Nếu cần ảnh review trong giai đoạn sau, hệ thống có thể mở rộng bằng bảng riêng hoặc dùng Image BC để quản lý metadata ảnh.

#### Danh sách bảng

***Bảng 3.35. Danh sách bảng của Review BC***

| Bảng | Mục đích |
| --- | --- |
| reviews | Lưu một review cho mỗi order đã giao, gồm stars, comment, tags và moderation state |

#### Data Dictionary

***Bảng 3.36. Data Dictionary của Review BC***

| Bảng | Cột chính | Ghi chú nghiệp vụ |
| --- | --- | --- |
| reviews | id, order_id, customer_id, restaurant_id, stars, comment, tags, moderation_status, moderation_reason, created_at, updated_at | order_id unique để mỗi order chỉ có một review; stars có check constraint từ 1 đến 5; moderation state gồm visible, flagged, hidden |

#### Quan hệ

- reviews.order_id tham chiếu logic tới đơn hàng đã giao.
- reviews.customer_id tham chiếu logic tới customer.
- reviews.restaurant_id tham chiếu logic tới restaurant.
- Restaurant Catalog giữ rating projection thông qua average_rating, rating_sum và review_count.

#### Ý nghĩa nghiệp vụ

Review BC tạo vòng phản hồi sau giao hàng. Điểm sao và bình luận giúp đo chất lượng nhà hàng, hỗ trợ discovery, dashboard vận hành và lộ trình AI phân tích chất lượng. Unique constraint trên order_id bảo đảm một đơn hàng chỉ được đánh giá một lần, còn moderation state cho phép xử lý nội dung không phù hợp.

### 3.3.9 Image BC Data Model

#### Mô tả BC

Image BC quản lý metadata của media asset được lưu ngoài database, hiện tập trung vào việc ghi nhận thông tin ảnh đã upload lên Cloudinary. Theo codebase hiện tại, schema images chỉ lưu metadata tối thiểu gồm public id, secure URL và kích thước ảnh; các bounded context nghiệp vụ như Restaurant Catalog tham chiếu ảnh thông qua URL nghiệp vụ như logo_url, cover_image_url hoặc image_url thay vì tạo foreign key trực tiếp sang Image BC.

#### Danh sách bảng

***Bảng 3.37. Danh sách bảng của Image BC***

| Bảng | Mục đích |
| --- | --- |
| images | Lưu metadata ảnh đã upload lên Cloudinary, gồm public id, URL và kích cỡ |

#### Data Dictionary

***Bảng 3.38. Data Dictionary của Image BC***

| Bảng | Cột chính | Ghi chú nghiệp vụ |
| --- | --- | --- |
| images | id, public_id, secure_url, width, height, created_at | public_id là định danh asset ở Cloudinary; secure_url là đường dẫn phân phối cho client; không lưu binary trong DB |

#### Quan hệ

- Image BC hiện không tạo foreign key cứng tới Restaurant Catalog, Review hay các BC khác.
- Các bảng nghiệp vụ như restaurants và menu_items lưu URL ảnh ở cột nghiệp vụ tương ứng để phục vụ hiển thị.
- Quan hệ giữa Image BC và Cloudinary là quan hệ ownership metadata, trong đó PostgreSQL lưu metadata còn Cloudinary sở hữu binary asset.

#### Ý nghĩa nghiệp vụ

Image BC giúp tách hạ tầng media khỏi dữ liệu nghiệp vụ lõi. Cách tách này giảm tải cho PostgreSQL, tận dụng CDN/object delivery của Cloudinary và giữ cho các bảng như restaurant, menu item hoặc review tập trung vào thông tin nghiệp vụ thay vì lưu file nhị phân.

### 3.3.10 Governance/Admin BC Data Model

#### Mô tả BC

Governance/Admin BC cung cấp năng lực quản trị, giám sát vận hành và khai thác dashboard nền tảng. Trong codebase hiện tại, BC này chưa sở hữu bảng PostgreSQL chuyên biệt; thay vào đó nó đọc và tổng hợp dữ liệu từ các bounded context khác thông qua repository phân tích như admin-analytics.repository.ts, các admin endpoint của Ordering, Restaurant Catalog, Promotion và Auth-related role governance.

#### Danh sách bảng

***Bảng 3.39. Danh sách bảng của Governance/Admin BC***

| Bảng | Mục đích |
| --- | --- |
| Không có | Chưa có bảng governance/admin chuyên biệt trong schema hiện tại |

#### Data Dictionary

***Bảng 3.40. Data Dictionary của Governance/Admin BC***

| Bảng | Cột chính | Ghi chú nghiệp vụ |
| --- | --- | --- |
| Auth BC | user, role, trạng thái khóa tài khoản | Phục vụ phân quyền, quản lý người dùng và giám sát tài khoản |
| Restaurant Catalog BC | restaurants, trạng thái phê duyệt/mở cửa, thông tin menu và rating | Phục vụ phê duyệt đối tác, giám sát nhà hàng và theo dõi chất lượng danh mục |
| Ordering BC | orders, order_status_logs, địa chỉ giao và số liệu timeline vận hành | Phục vụ dashboard đơn hàng, thống kê success/failure, bottleneck và district load |
| Payment BC | payment_transactions | Phục vụ theo dõi giao dịch, trạng thái IPN, refund state và điều tra sự cố tài chính |
| Promotion BC | promotions, coupon_codes, promotion_usages | Phục vụ quản trị chiến dịch, coupon và hiệu quả sử dụng khuyến mãi |
| Notification BC | notifications, notification_delivery_logs, notification_preferences | Phục vụ kiểm tra tình trạng gửi thông báo và hành vi delivery |
| Review BC | reviews | Phục vụ theo dõi chất lượng dịch vụ, moderation và đánh giá đối tác |

#### Quan hệ

- Governance/Admin BC không tạo ownership dữ liệu mới ở phiên bản hiện tại.
- Các màn hình quản trị và analytics khai thác dữ liệu tổng hợp bằng query read-only hoặc API quản trị từ các BC sở hữu nguồn.
- Nếu hệ thống bổ sung audit log, policy store hoặc workflow duyệt đối tác chuyên biệt trong tương lai, các bảng đó nên được đặt dưới ownership rõ ràng của Governance/Admin BC.

#### Ý nghĩa nghiệp vụ

Việc chưa tạo bảng riêng cho Governance/Admin là phù hợp với phạm vi hiện tại vì dashboard và công cụ vận hành chủ yếu đóng vai trò quan sát, tổng hợp và điều phối. Cách tiếp cận này tránh tạo dữ liệu quản trị trùng lặp quá sớm, đồng thời vẫn để ngỏ khả năng mở rộng sang audit log, approval workflow hoặc policy management khi hệ thống bước vào giai đoạn vận hành sâu hơn.

## 3.4 Thiết kế giao diện

### 3.4.1 Danh sách giao diện

#### 3.4.1.1 Mobile app - Khách hàng

| STT | Tên màn hình | Miêu tả màn hình |
| --- | --- | --- |
| 1 | Chào mừng | Màn hình mở đầu của ứng dụng mobile, giới thiệu nhanh dịch vụ và điều hướng người dùng đến đăng nhập hoặc đăng ký. |
| 2 | Đăng nhập | Cho phép khách hàng đăng nhập bằng email và mật khẩu, đồng thời hỗ trợ điều hướng sang đăng ký hoặc khôi phục mật khẩu. |
| 3 | Đăng ký | Thu thập thông tin tài khoản khách hàng gồm họ tên, email, số điện thoại, mật khẩu và xác nhận điều khoản sử dụng. |
| 4 | Trang chủ / Khám phá nhà hàng | Hiển thị địa chỉ hiện tại, danh mục món ăn, ưu đãi nổi bật, danh sách nhà hàng gần người dùng và kết quả tìm kiếm món ăn. |
| 5 | Chọn địa chỉ | Cho phép khách hàng chọn địa chỉ đang dùng từ địa chỉ đã lưu, địa chỉ gần đây hoặc vị trí hiện tại. |
| 6 | Thêm địa chỉ | Cho phép khách hàng thêm địa chỉ giao hàng mới, kèm tên gợi nhớ, chi tiết địa chỉ và ghi chú cho tài xế. |
| 7 | Chi tiết nhà hàng và menu | Hiển thị thông tin nhà hàng, trạng thái hoạt động, danh mục món, danh sách món ăn, đánh giá và thanh xem giỏ hàng. |
| 8 | Chi tiết món ăn | Hiển thị thông tin món ăn, tùy chọn modifier, số lượng và thao tác thêm hoặc cập nhật món trong giỏ hàng. |
| 9 | Chi tiết sản phẩm từ kết quả tìm kiếm | Hiển thị thông tin một món ăn được mở trực tiếp từ kết quả tìm kiếm hoặc danh sách gợi ý. |
| 10 | Giỏ hàng | Hiển thị các món đã chọn, cho phép chỉnh số lượng, xóa món, xem tạm tính và chuyển sang checkout. |
| 11 | Checkout một màn hình | Tổng hợp địa chỉ giao hàng, chi tiết đơn hàng, phí, khuyến mãi, phương thức thanh toán và thao tác đặt hàng. |
| 12 | Chọn địa chỉ giao hàng trong checkout | Cho phép khách hàng xác nhận hoặc thay đổi địa chỉ giao hàng trước khi đặt đơn. |
| 13 | Chọn ưu đãi / mã khuyến mãi | Hiển thị các ưu đãi khả dụng theo nhà hàng, điều kiện áp dụng và trạng thái đủ điều kiện. |
| 14 | Chọn phương thức thanh toán | Cho phép khách hàng chọn tiền mặt, VNPay hoặc phương thức đã lưu cho đơn hàng. |
| 15 | Rà soát đơn hàng | Cho phép khách hàng kiểm tra lại món, địa chỉ, phí, khuyến mãi và tổng tiền trước khi xác nhận đặt hàng. |
| 16 | Trạng thái thanh toán VNPay | Hiển thị kết quả thanh toán VNPay, trạng thái xử lý đơn hàng và các thao tác tiếp theo. |
| 17 | Lịch sử đơn hàng | Hiển thị danh sách đơn hàng đã đặt, trạng thái hiện tại và cho phép mở chi tiết hoặc theo dõi đơn. |
| 18 | Chi tiết đơn hàng | Hiển thị thông tin đầy đủ của một đơn hàng gồm món, thanh toán, địa chỉ, trạng thái và đánh giá nếu có. |
| 19 | Theo dõi trạng thái đơn hàng | Hiển thị tiến trình xử lý đơn hàng theo thời gian thực từ khi đặt đến khi hoàn tất hoặc hủy. |
| 20 | Đánh giá đơn hàng | Cho phép khách hàng đánh giá sao, chọn thẻ nhận xét và gửi bình luận sau khi đơn hàng hoàn tất. |
| 21 | Hộp thư thông báo | Hiển thị danh sách thông báo, trạng thái đã đọc/chưa đọc và điều hướng theo nội dung thông báo. |
| 22 | Hồ sơ cá nhân | Hiển thị thông tin tài khoản, các lối tắt quản lý địa chỉ, thanh toán, cài đặt và đăng xuất. |
| 23 | Sửa hồ sơ cá nhân | Cho phép khách hàng cập nhật tên hiển thị và một số thông tin hồ sơ cơ bản. |
| 24 | Phương thức thanh toán cá nhân | Cho phép khách hàng quản lý phương thức thanh toán mặc định dùng cho đơn hàng. |
| 25 | Cài đặt | Cho phép khách hàng cấu hình thông báo, cập nhật đơn hàng, ngôn ngữ, điều khoản và thông tin ứng dụng. |

#### 3.4.1.2 Web portal - Đối tác nhà hàng

| STT | Tên màn hình | Miêu tả màn hình |
| --- | --- | --- |
| 1 | Trang giới thiệu đối tác | Trang công khai dành cho nhà hàng, giới thiệu lợi ích tham gia nền tảng và điều hướng đến đăng ký hoặc đăng nhập. |
| 2 | Đăng nhập đối tác | Cho phép chủ nhà hàng hoặc nhân viên nhà hàng đăng nhập vào portal vận hành. |
| 3 | Đăng ký tài khoản đối tác | Thu thập thông tin tài khoản đại diện nhà hàng trước khi khai báo thông tin kinh doanh. |
| 4 | Đăng ký thông tin nhà hàng | Thu thập tên nhà hàng, loại hình ẩm thực, liên hệ, địa chỉ và tọa độ phục vụ phê duyệt. |
| 5 | Trạng thái hồ sơ đăng ký | Hiển thị trạng thái hồ sơ đang chờ xét duyệt, các bước tiếp theo và thông tin hỗ trợ. |
| 6 | Chờ phê duyệt sau đăng nhập | Màn hình bảo vệ dành cho tài khoản đã đăng nhập nhưng nhà hàng chưa được kích hoạt. |
| 7 | Dashboard nhà hàng | Hiển thị tổng quan doanh thu, đơn hàng, trạng thái cửa hàng, cảnh báo vận hành và đơn cần xử lý. |
| 8 | Bảng đơn hàng / Kitchen board | Hiển thị các đơn hàng theo cột trạng thái để nhà hàng xác nhận, chuẩn bị và đánh dấu sẵn sàng giao. |
| 9 | Chi tiết đơn hàng nhà hàng | Hiển thị đầy đủ chi tiết đơn, khách hàng, thanh toán, timeline, bản đồ và thao tác cập nhật trạng thái. |
| 10 | Quản lý menu | Cho phép nhà hàng xem danh sách món, lọc theo danh mục, bật/tắt món, thêm danh mục, sửa hoặc xóa món. |
| 11 | Tạo món mới | Cho phép nhà hàng khai báo món ăn mới gồm thông tin cơ bản, giá, hình ảnh, danh mục và trạng thái hiển thị. |
| 12 | Chỉnh sửa món và modifier | Cho phép cập nhật món ăn đã có và cấu hình tùy chọn modifier cho món. |
| 13 | Quản lý vùng giao hàng | Cho phép nhà hàng tạo, sửa, bật/tắt vùng giao hàng, phí giao hàng và thời gian ước tính. |
| 14 | Phân tích vận hành | Hiển thị chỉ số kinh doanh, biểu đồ, so sánh kỳ trước và xuất báo cáo vận hành của nhà hàng. |
| 15 | Quản lý khuyến mãi nhà hàng | Hiển thị danh sách khuyến mãi của nhà hàng, trạng thái và các thao tác tạo, sửa, tạm dừng hoặc xóa. |
| 16 | Tạo / chỉnh sửa khuyến mãi nhà hàng | Cho phép nhà hàng cấu hình nội dung ưu đãi, điều kiện áp dụng, ngân sách, lịch chạy và trạng thái phát hành. |
| 17 | Cài đặt tài khoản và cửa hàng | Quản lý hồ sơ, thông tin cửa hàng, bảo mật, thông báo, thiết bị đăng nhập và vùng nguy hiểm. |

#### 3.4.1.3 Admin portal - Quản trị hệ thống

| STT | Tên màn hình | Miêu tả màn hình |
| --- | --- | --- |
| 1 | Đăng nhập admin | Cho phép quản trị viên đăng nhập vào hệ thống quản trị với tài khoản có vai trò admin. |
| 2 | Dashboard nền tảng | Hiển thị tổng quan GMV, doanh thu, sức khỏe vận hành, đơn hàng, nhà hàng nổi bật và hồ sơ chờ duyệt. |
| 3 | Quản lý nhà hàng | Cho phép admin tìm kiếm, xem chi tiết, phê duyệt, tạm ngưng hoặc xóa nhà hàng. |
| 4 | Quản lý đơn hàng toàn nền tảng | Hiển thị và lọc đơn hàng toàn hệ thống, xem chi tiết đơn, thanh toán, khách hàng và timeline. |
| 5 | Quản lý người dùng | Cho phép admin tìm kiếm, lọc, xem chi tiết, đổi vai trò, khóa/mở khóa hoặc xóa tài khoản người dùng. |
| 6 | Quản lý khuyến mãi nền tảng | Hiển thị danh sách khuyến mãi cấp nền tảng và các thao tác phát hành, tạm dừng, hủy hoặc xóa. |
| 7 | Chi tiết khuyến mãi và mã coupon | Hiển thị chi tiết một khuyến mãi, danh sách mã coupon và thao tác sinh hoặc thu hồi mã. |
| 8 | Tạo / chỉnh sửa khuyến mãi nền tảng | Cho phép admin cấu hình ưu đãi nền tảng, phạm vi áp dụng, loại kích hoạt, lịch chạy và ngân sách. |
| 9 | Cài đặt tài khoản admin | Cho phép admin cập nhật hồ sơ cá nhân, đổi mật khẩu, thu hồi phiên đăng nhập và đăng xuất. |

### 3.4.2 Chi tiết giao diện

#### 3.4.2.1 Mobile app - Khách hàng

##### M01. Chào mừng

- **Mục đích chính:** Giới thiệu nhanh ứng dụng cho khách hàng mới và điều hướng họ đến luồng đăng nhập hoặc đăng ký.
- **Luồng tham chiếu (Use Case):** Là điểm bắt đầu cho UC-DOM-01 - Authentication & Account Management, liên quan UC-1 và yêu cầu tài khoản khách hàng BRD-01.
- **Các Control chính:** Button "Get Started", button "Sign In", button "Continue with Google", link "Terms of Service", link "Privacy Policy".
- **Màn hình con / Component phụ:** Khối hero giới thiệu dịch vụ, vùng nút hành động, thông báo lỗi đăng nhập mạng xã hội nếu có.
- **Mô tả sử dụng và xử lý sự kiện:**

1. Người dùng mới xem phần giới thiệu, có thể mở "Terms of Service" hoặc "Privacy Policy" để đọc thông tin trước khi bắt đầu.
2. Khi nhấn "Get Started", ứng dụng chuyển sang màn hình đăng ký; khi nhấn "Sign In", ứng dụng chuyển sang màn hình đăng nhập.
3. Khi chọn "Continue with Google", ứng dụng mở luồng xác thực Google và hiển thị trạng thái đang xử lý để tránh người dùng bấm lặp.
4. Nếu xác thực thành công, hệ thống tạo phiên đăng nhập và đưa người dùng vào trang chủ; nếu thất bại, màn hình giữ nguyên và hiển thị lý do lỗi dễ hiểu.

##### M02. Đăng nhập

- **Mục đích chính:** Xác thực khách hàng đã có tài khoản và tạo phiên làm việc trên thiết bị mobile.
- **Luồng tham chiếu (Use Case):** Thuộc UC-DOM-01, là tiền điều kiện cho các luồng đặt món như UC-2, UC-4, UC-8; tham chiếu UC-1 và BRD-01.
- **Các Control chính:** Textbox "Email", textbox "Password", button ẩn/hiện mật khẩu, button "Sign In", link "Forgot Password", link "Sign Up", button "Continue with Google".
- **Màn hình con / Component phụ:** Thông báo lỗi xác thực, trạng thái loading trên button, bộ điều hướng quay lại màn hình chào mừng.
- **Mô tả sử dụng và xử lý sự kiện:**

1. Người dùng nhập email, mật khẩu và có thể dùng nút ẩn/hiện mật khẩu để kiểm tra lại trước khi đăng nhập.
2. Khi nhấn "Sign In", ứng dụng kiểm tra email rỗng, email sai định dạng hoặc mật khẩu chưa nhập và hiển thị lỗi ngay tại trường tương ứng.
3. Nếu dữ liệu hợp lệ, hệ thống gọi API đăng nhập, lưu token, tải thông tin hồ sơ và chuyển người dùng đến trang chủ hoặc màn hình đang cần đăng nhập.
4. Nếu sai thông tin hoặc mất kết nối, ứng dụng giữ email đã nhập, thông báo lỗi rõ ràng và cho phép người dùng sửa lại mật khẩu.

##### M03. Đăng ký

- **Mục đích chính:** Tạo tài khoản khách hàng mới để sử dụng các chức năng đặt món và theo dõi đơn hàng.
- **Luồng tham chiếu (Use Case):** Thuộc UC-DOM-01, thực hiện UC-1, đáp ứng yêu cầu tạo tài khoản khách hàng BRD-01.
- **Các Control chính:** Textbox "Full Name", textbox "Email", textbox "Phone Number", textbox "Password", checkbox chấp nhận điều khoản, button "Continue", link "Log in".
- **Màn hình con / Component phụ:** Thông báo lỗi kiểm tra dữ liệu, trạng thái loading, component điều khoản sử dụng và quyền riêng tư.
- **Mô tả sử dụng và xử lý sự kiện:**

1. Người dùng nhập họ tên, email, số điện thoại, mật khẩu và đánh dấu đồng ý điều khoản trước khi nhấn "Continue".
2. Ứng dụng kiểm tra từng trường, nhắc người dùng khi email sai định dạng, số điện thoại không hợp lệ, mật khẩu quá yếu hoặc chưa đồng ý điều khoản.
3. Nếu thông tin hợp lệ, hệ thống gửi yêu cầu tạo tài khoản và hiển thị trạng thái đang xử lý trên nút "Continue".
4. Khi đăng ký thành công, người dùng được đưa vào app hoặc sang bước đăng nhập; nếu email đã tồn tại hoặc dữ liệu bị từ chối, lỗi được hiển thị tại đúng trường để người dùng sửa.

##### M04. Trang chủ / Khám phá nhà hàng

- **Mục đích chính:** Giúp khách hàng tìm nhà hàng, món ăn và ưu đãi dựa trên vị trí giao hàng hiện tại.
- **Luồng tham chiếu (Use Case):** Thuộc UC-DOM-02 - Restaurant Discovery & Search, liên quan UC-2, UC-3, UC-DOM-08, BRD-03.
- **Các Control chính:** Button chọn địa chỉ, icon thông báo, ô tìm kiếm, chip danh mục, danh sách ưu đãi, card nhà hàng, card món ăn, nút làm mới, thanh giỏ hàng nổi.
- **Màn hình con / Component phụ:** Header địa chỉ, danh mục món, carousel ưu đãi, danh sách nhà hàng gần bạn, trạng thái loading/empty/error, bottom tabs.
- **Mô tả sử dụng và xử lý sự kiện:**

1. Khi mở trang chủ, người dùng thấy địa chỉ đang dùng, danh mục món ăn, ưu đãi nổi bật và danh sách nhà hàng phù hợp với vị trí đó.
2. Người dùng có thể đổi địa chỉ, nhập từ khóa tìm kiếm hoặc chọn chip danh mục để thu hẹp danh sách món ăn và nhà hàng.
3. Khi chọn card nhà hàng, ứng dụng mở màn hình chi tiết nhà hàng; khi chọn món ăn, ứng dụng mở màn hình chi tiết món hoặc kết quả liên quan.
4. Trong lúc tải dữ liệu, màn hình hiển thị trạng thái loading; nếu không có kết quả hoặc có lỗi mạng, người dùng thấy thông báo rỗng/lỗi và nút làm mới.
5. Nếu giỏ hàng đã có món, thanh giỏ hàng nổi hiển thị số món, tổng tiền tạm tính và cho phép đi nhanh đến màn hình giỏ hàng.

##### M05. Chọn địa chỉ

- **Mục đích chính:** Cho phép khách hàng chọn địa chỉ giao hàng hiện tại để hệ thống kiểm tra phạm vi phục vụ và tính phí giao hàng.
- **Luồng tham chiếu (Use Case):** Thuộc UC-6 - Save & Manage Delivery Addresses, hỗ trợ UC-DOM-02, UC-DOM-03 và yêu cầu vùng phục vụ BRD-06.
- **Các Control chính:** Ô tìm kiếm địa chỉ, button "Use current location", tab "Recent", tab "Saved", danh sách địa chỉ, button thêm địa chỉ, icon sửa/xóa.
- **Màn hình con / Component phụ:** Danh sách địa chỉ gần đây, danh sách địa chỉ đã lưu, hộp xác nhận xóa, trạng thái quyền vị trí.
- **Mô tả sử dụng và xử lý sự kiện:**

1. Người dùng nhập từ khóa để tìm địa chỉ, chuyển giữa tab "Recent" và "Saved", hoặc chọn nhanh một địa chỉ đã lưu.
2. Khi nhấn "Use current location", ứng dụng xin quyền vị trí nếu chưa có quyền và hiển thị trạng thái đang xác định vị trí.
3. Sau khi chọn địa chỉ, hệ thống kiểm tra khả năng phục vụ, lưu địa chỉ làm địa chỉ hiện tại và dùng địa chỉ này cho trang chủ, giỏ hàng và checkout.
4. Nếu người dùng từ chối quyền vị trí hoặc thiết bị không lấy được tọa độ, màn hình giải thích lỗi và gợi ý nhập địa chỉ thủ công.

##### M06. Thêm địa chỉ

- **Mục đích chính:** Lưu địa chỉ giao hàng mới để khách hàng sử dụng lại trong các lần đặt món sau.
- **Luồng tham chiếu (Use Case):** Thuộc UC-6, liên quan BRD-06 về quản lý địa chỉ và kiểm tra khả năng giao hàng.
- **Các Control chính:** Bản đồ hoặc vùng placeholder bản đồ, textbox tên địa chỉ, textbox tìm kiếm địa chỉ, textbox chi tiết địa chỉ, textbox ghi chú cho tài xế, button lưu.
- **Màn hình con / Component phụ:** Bộ chọn vị trí trên bản đồ, gợi ý địa chỉ, thông báo lỗi thiếu thông tin, trạng thái lưu địa chỉ.
- **Mô tả sử dụng và xử lý sự kiện:**

1. Người dùng chọn vị trí trên bản đồ hoặc từ gợi ý tìm kiếm, sau đó nhập tên gợi nhớ, địa chỉ chi tiết và ghi chú cho tài xế nếu cần.
2. Khi nhấn lưu, ứng dụng kiểm tra tọa độ, tên địa chỉ và phần mô tả chi tiết; trường nào thiếu sẽ được đánh dấu ngay trên form.
3. Nếu dữ liệu hợp lệ, hệ thống lưu địa chỉ vào tài khoản và đặt làm địa chỉ đang dùng khi người dùng thêm địa chỉ từ luồng checkout.
4. Nếu lưu thất bại do lỗi mạng hoặc địa chỉ không hỗ trợ giao hàng, màn hình giữ lại dữ liệu đã nhập và hiển thị lựa chọn thử lại.

##### M07. Chi tiết nhà hàng và menu

- **Mục đích chính:** Hiển thị thông tin nhà hàng và cho phép khách hàng duyệt menu để chọn món.
- **Luồng tham chiếu (Use Case):** Thuộc UC-DOM-02, liên quan UC-3 - View Restaurant Details, UC-4 - Add Item to Cart, UC-DOM-09, BRD-03, BRD-04.
- **Các Control chính:** Button quay lại, button yêu thích, tab/chip danh mục, card món ăn, button thêm nhanh, button xem đánh giá, thanh "View Cart".
- **Màn hình con / Component phụ:** Header ảnh nhà hàng, thông tin phí/thời gian giao, danh mục menu, danh sách món, phần đánh giá, trạng thái nhà hàng đóng cửa.
- **Mô tả sử dụng và xử lý sự kiện:**

1. Người dùng xem thông tin nhà hàng, phí giao hàng, thời gian dự kiến và cuộn menu để chọn nhóm món phù hợp.
2. Khi chọn chip danh mục, danh sách món cuộn đến đúng nhóm để người dùng mới dễ định vị món cần tìm.
3. Nếu nhấn vào card món, ứng dụng mở màn hình chi tiết món; nếu nhấn thêm nhanh và món không có tùy chọn bắt buộc, hệ thống thêm món với cấu hình mặc định.
4. Sau khi thêm món, thanh "View Cart" cập nhật số lượng và tổng tiền tạm tính; nhấn vào thanh này sẽ mở giỏ hàng.
5. Nếu nhà hàng đang đóng cửa hoặc món hết hàng, nút thêm món bị khóa và màn hình hiển thị lý do để người dùng biết cần chọn món khác.

##### M08. Chi tiết món ăn

- **Mục đích chính:** Cho phép khách hàng xem chi tiết món, chọn modifier, điều chỉnh số lượng và thêm món vào giỏ.
- **Luồng tham chiếu (Use Case):** Thực hiện UC-4, thuộc UC-DOM-03 - Cart & Checkout, liên quan yêu cầu giỏ hàng một nhà hàng BRD-05.
- **Các Control chính:** Button quay lại, button chia sẻ, button yêu thích, nhóm chọn modifier một lựa chọn/nhiều lựa chọn, stepper số lượng, button "Add to Cart" hoặc "Update Cart".
- **Màn hình con / Component phụ:** Ảnh món, mô tả món, nhãn modifier bắt buộc/tùy chọn, thông báo thiếu lựa chọn bắt buộc, thanh tổng giá.
- **Mô tả sử dụng và xử lý sự kiện:**

1. Người dùng đọc mô tả món, chọn các modifier bắt buộc như size/topping và chọn thêm các tùy chọn không bắt buộc nếu muốn.
2. Khi người dùng thay đổi modifier hoặc số lượng, ứng dụng cập nhật tổng giá ngay trên thanh cuối màn hình.
3. Khi nhấn "Add to Cart" hoặc "Update Cart", hệ thống kiểm tra các nhóm modifier bắt buộc và trạng thái còn bán của món.
4. Nếu hợp lệ, món được thêm mới hoặc cập nhật trong giỏ hàng và người dùng nhận thông báo thành công; nếu còn thiếu lựa chọn, màn hình cuộn đến nhóm bị thiếu và hiển thị cảnh báo.
5. Nếu giỏ hàng đang có món từ nhà hàng khác, ứng dụng yêu cầu người dùng xác nhận trước khi thay thế giỏ hàng hiện tại.

##### M09. Chi tiết sản phẩm từ kết quả tìm kiếm

- **Mục đích chính:** Cho phép khách hàng xem nhanh một món ăn được mở từ kết quả tìm kiếm hoặc danh sách gợi ý.
- **Luồng tham chiếu (Use Case):** Hỗ trợ UC-2, UC-3, UC-4, thuộc UC-DOM-02 và UC-DOM-03.
- **Các Control chính:** Button quay lại, ảnh món, thông tin giá, bộ điều chỉnh số lượng, danh sách món liên quan, button thêm vào giỏ.
- **Màn hình con / Component phụ:** Card thông tin sản phẩm, khu vực mô tả, danh sách sản phẩm liên quan, toast thêm giỏ hàng.
- **Mô tả sử dụng và xử lý sự kiện:**

1. Người dùng mở món từ kết quả tìm kiếm, xem ảnh, giá, mô tả ngắn và thông tin nhà hàng cung cấp món đó.
2. Người dùng có thể tăng/giảm số lượng hoặc chọn món liên quan để chuyển sang chi tiết món mới.
3. Khi nhấn thêm vào giỏ, hệ thống kiểm tra món còn bán, kiểm tra giỏ hàng một nhà hàng và cập nhật giỏ nếu hợp lệ.
4. Sau khi thêm thành công, ứng dụng hiển thị toast xác nhận và cập nhật thanh giỏ hàng; nếu món không còn khả dụng, nút thêm bị khóa hoặc thông báo lỗi được hiển thị.

##### M10. Giỏ hàng

- **Mục đích chính:** Cho phép khách hàng kiểm tra và chỉnh sửa các món đã chọn trước khi checkout.
- **Luồng tham chiếu (Use Case):** Thực hiện UC-5 - Manage Shopping Cart, thuộc UC-DOM-03, liên quan BRD-05.
- **Các Control chính:** Danh sách món trong giỏ, button tăng/giảm số lượng, button xóa món, phần tạm tính/phí giao hàng, button "Proceed to Checkout".
- **Màn hình con / Component phụ:** Empty cart state, dòng tổng tiền, cảnh báo giỏ hàng một nhà hàng, thông báo cập nhật số lượng.
- **Mô tả sử dụng và xử lý sự kiện:**

1. Người dùng xem lại từng món trong giỏ, gồm tên món, modifier đã chọn, số lượng và giá tạm tính.
2. Khi tăng/giảm số lượng, hệ thống cập nhật dòng món, tạm tính, phí liên quan và tổng tiền ngay trên màn hình.
3. Khi xóa món, ứng dụng cập nhật giỏ hàng; nếu giỏ không còn món, màn hình chuyển sang trạng thái rỗng và gợi ý quay lại chọn món.
4. Button "Proceed to Checkout" chỉ bật khi giỏ hàng còn món hợp lệ; nếu có món hết hàng hoặc lỗi giỏ hàng một nhà hàng, màn hình chỉ rõ mục cần sửa trước khi checkout.

##### M11. Checkout

- **Mục đích chính:** Gom các bước xác nhận địa chỉ, đơn hàng, phí, ưu đãi và thanh toán vào một màn hình đặt hàng.
- **Luồng tham chiếu (Use Case):** Thực hiện UC-8 - Place Order, liên quan UC-6, UC-9, UC-23, UC-DOM-03, UC-DOM-04, BRD-06, BRD-07.
- **Các Control chính:** Card địa chỉ, danh sách món, phần giá trị đơn hàng, ô/chọn mã khuyến mãi, card phương thức thanh toán, button "Place Order".
- **Màn hình con / Component phụ:** Delivery section, order summary, price breakdown, promotion section, payment section, thanh đặt hàng cố định.
- **Mô tả sử dụng và xử lý sự kiện:**

1. Người dùng kiểm tra địa chỉ giao hàng, danh sách món, phí giao hàng, khuyến mãi, phương thức thanh toán và tổng tiền trong cùng một màn hình.
2. Khi người dùng thay đổi địa chỉ, ưu đãi hoặc phương thức thanh toán, hệ thống tính lại phí, giảm giá và tổng tiền trước khi cho đặt hàng.
3. Khi nhấn "Place Order", ứng dụng khóa nút đặt hàng, hiển thị trạng thái đang tạo đơn và gửi dữ liệu checkout lên hệ thống.
4. Hệ thống kiểm tra lại vùng giao, món còn bán, giá hiện tại, mã ưu đãi và phương thức thanh toán; lỗi ở phần nào sẽ được hiển thị ngay tại phần đó.
5. Nếu tạo đơn thành công, người dùng được chuyển sang thanh toán VNPay hoặc màn hình theo dõi đơn tùy phương thức thanh toán đã chọn.

##### M12. Chọn địa chỉ giao hàng trong checkout

- **Mục đích chính:** Xác nhận địa chỉ được dùng riêng cho đơn hàng đang checkout.
- **Luồng tham chiếu (Use Case):** Thuộc UC-6 và là bước hỗ trợ cho UC-8, liên quan BRD-06.
- **Các Control chính:** Danh sách địa chỉ đã lưu, button dùng vị trí hiện tại, button thêm địa chỉ mới, radio/chọn địa chỉ, button xác nhận.
- **Màn hình con / Component phụ:** Order preview, trạng thái kiểm tra vùng giao hàng, thông báo địa chỉ không khả dụng.
- **Mô tả sử dụng và xử lý sự kiện:**

1. Người dùng mở màn hình này từ checkout để xem các địa chỉ đã lưu hoặc chọn dùng vị trí hiện tại.
2. Khi chọn một địa chỉ, hệ thống kiểm tra địa chỉ đó với vùng giao hàng của nhà hàng và hiển thị phí/thời gian giao dự kiến nếu có.
3. Khi nhấn xác nhận, địa chỉ được đưa về checkout, đồng thời tổng tiền và thời gian giao hàng được tính lại.
4. Nếu địa chỉ nằm ngoài vùng phục vụ, địa chỉ đó được đánh dấu không khả dụng và người dùng được yêu cầu chọn hoặc thêm địa chỉ khác.

##### M13. Chọn ưu đãi / mã khuyến mãi

- **Mục đích chính:** Cho phép khách hàng chọn ưu đãi phù hợp với nhà hàng và giá trị đơn hàng.
- **Luồng tham chiếu (Use Case):** Hỗ trợ UC-23 - Manage Restaurant Promotions, UC-24 - Manage Platform Promotions, thuộc BRD-14.
- **Các Control chính:** Danh sách ưu đãi, nhãn điều kiện đơn tối thiểu, nhãn giảm giá, button chọn/bỏ chọn, vùng hiển thị trạng thái đủ điều kiện.
- **Màn hình con / Component phụ:** Card ưu đãi khả dụng, card ưu đãi chưa đủ điều kiện, thông báo hết lượt/hết hạn, trạng thái selected promotion.
- **Mô tả sử dụng và xử lý sự kiện:**

1. Người dùng xem danh sách ưu đãi, trong đó mỗi card nêu rõ mức giảm, điều kiện đơn tối thiểu, thời hạn và trạng thái đủ điều kiện.
2. Khi chọn một ưu đãi, ứng dụng đánh dấu ưu đãi đang chọn và hiển thị số tiền giảm dự kiến để người dùng dễ so sánh.
3. Hệ thống kiểm tra nhà hàng áp dụng, thời gian hiệu lực, giá trị đơn hàng, số lượt dùng và điều kiện coupon trước khi đưa ưu đãi về checkout.
4. Nếu đủ điều kiện, ưu đãi được áp dụng và tổng tiền checkout cập nhật; nếu không đủ điều kiện, màn hình giải thích điều kiện còn thiếu như "cần thêm 30.000đ" hoặc "mã đã hết lượt".

##### M14. Chọn phương thức thanh toán

- **Mục đích chính:** Cho phép khách hàng chọn cách thanh toán cho đơn hàng.
- **Luồng tham chiếu (Use Case):** Thực hiện UC-9 - Make Online Payment, thuộc UC-DOM-04 - Payment, liên quan BRD-07.
- **Các Control chính:** Radio/card "Cash on Delivery", radio/card "VNPay", danh sách phương thức đã lưu, button lưu hoặc xác nhận.
- **Màn hình con / Component phụ:** Trạng thái phương thức chưa khả dụng, nhãn phương thức mặc định, thông báo thay đổi thành công.
- **Mô tả sử dụng và xử lý sự kiện:**

1. Người dùng xem các phương thức có thể dùng như tiền mặt khi nhận hàng, VNPay hoặc phương thức đã lưu.
2. Khi chọn một phương thức, card được đánh dấu đang chọn để người dùng biết đơn hàng sẽ dùng cách thanh toán nào.
3. Khi nhấn lưu hoặc xác nhận, hệ thống ghi nhận lựa chọn cho đơn hàng hiện tại và có thể cập nhật phương thức mặc định nếu màn hình hỗ trợ.
4. Nếu chọn VNPay, sau khi đặt hàng người dùng sẽ được điều hướng sang thanh toán trực tuyến; nếu chọn tiền mặt, đơn được tạo theo hình thức COD.
5. Phương thức chưa hỗ trợ hoặc tạm lỗi được khóa và hiển thị lý do thay vì cho người dùng chọn rồi mới báo lỗi.

##### M15. Trạng thái thanh toán VNPay

- **Mục đích chính:** Hiển thị trạng thái thanh toán trực tuyến và hướng dẫn khách hàng xử lý tiếp.
- **Luồng tham chiếu (Use Case):** Thuộc UC-9, UC-DOM-04, liên quan BRD-07 và trạng thái đơn hàng BRD-08.
- **Các Control chính:** Vùng trạng thái thanh toán, button tiếp tục thanh toán, button theo dõi đơn hàng, button về trang chủ, button làm mới.
- **Màn hình con / Component phụ:** Bộ đếm/polling trạng thái, order summary, thông báo thanh toán thành công/thất bại/đang xử lý.
- **Mô tả sử dụng và xử lý sự kiện:**

1. Sau khi người dùng quay lại từ VNPay, màn hình hiển thị trạng thái đang kiểm tra để người dùng biết giao dịch chưa bị mất.
2. Hệ thống đọc mã kết quả VNPay, đối soát trạng thái giao dịch và cập nhật trạng thái thanh toán của đơn hàng.
3. Nếu thanh toán thành công, người dùng thấy thông báo thành công và có thể chuyển ngay sang theo dõi đơn hàng.
4. Nếu thanh toán thất bại, bị hủy hoặc hết hạn, màn hình hiển thị lý do, cho phép thử thanh toán lại hoặc quay về trang chủ mà không tạo đơn trùng.
5. Button làm mới gọi lại kiểm tra trạng thái khi người dùng chưa thấy kết quả mới nhất.

##### M16. Lịch sử đơn hàng

- **Mục đích chính:** Cho phép khách hàng xem lại các đơn hàng đã đặt và truy cập nhanh vào theo dõi hoặc chi tiết đơn.
- **Luồng tham chiếu (Use Case):** Thực hiện UC-10 - View Order History, thuộc UC-DOM-05 - Order Tracking & History.
- **Các Control chính:** Danh sách order card, button lọc, pull-to-refresh, button mở chi tiết, nhãn trạng thái đơn.
- **Màn hình con / Component phụ:** Empty state, loading skeleton, error state, order card gồm mã đơn, nhà hàng, tổng tiền và trạng thái.
- **Mô tả sử dụng và xử lý sự kiện:**

1. Người dùng mở lịch sử để xem các đơn gần đây được sắp xếp từ mới đến cũ, mỗi card hiển thị mã đơn, nhà hàng, tổng tiền và trạng thái.
2. Khi kéo để làm mới hoặc dùng bộ lọc, hệ thống tải lại danh sách đơn của tài khoản hiện tại và cập nhật trạng thái mới nhất.
3. Khi chọn một đơn, ứng dụng mở chi tiết đơn; với đơn đang xử lý, người dùng có thể đi tiếp sang màn hình theo dõi trạng thái.
4. Nếu chưa có đơn hàng, màn hình hiển thị trạng thái rỗng thân thiện; nếu tải thất bại, người dùng có nút thử lại.

##### M17. Chi tiết đơn hàng và Theo dõi trạng thái đơn hàng

- **Mục đích chính:** Hiển thị toàn bộ dữ liệu của một đơn hàng đã đặt và cung cấp tiến trình xử lý đơn hàng theo thời gian thực cho khách hàng.
- **Luồng tham chiếu (Use Case):** Hỗ trợ UC-10, UC-20, UC-9, UC-22, thuộc UC-DOM-05, UC-20 - Track Order Status, thuộc UC-DOM-05 và UC-DOM-11 - Real-time Tracking, liên quan BRD-08.

- **Các Control chính:** Header trạng thái, danh sách món, phần thanh toán, phần địa chỉ, timeline trạng thái, card thông tin nhà hàng, danh sách món, bảng phí, button đánh giá khi đủ điều kiện.
- **Màn hình con / Component phụ:** Order summary, payment summary, delivery address card, review entry, loading/error state.
- **Mô tả sử dụng và xử lý sự kiện:**

1. Người dùng mở đơn từ lịch sử, thông báo hoặc màn hình theo dõi để xem lại toàn bộ thông tin của đơn.
2. Hệ thống tải danh sách món, địa chỉ giao hàng, thanh toán, phí, khuyến mãi và timeline trạng thái.
3. Tùy trạng thái đơn, màn hình hiển thị thao tác phù hợp như theo dõi đơn, đánh giá hoặc quay lại lịch sử.
4. Nếu tải chi tiết thất bại, màn hình giữ người dùng tại trang này và cung cấp nút thử lại thay vì đưa về danh sách.

##### M18. Đánh giá đơn hàng

- **Mục đích chính:** Thu thập phản hồi của khách hàng sau khi đơn hàng kết thúc.
- **Luồng tham chiếu (Use Case):** Thực hiện UC-22 - Submit Rating & Review, thuộc UC-DOM-09 - Reviews & Feedback, liên quan BRD-13.
- **Các Control chính:** Bộ chọn sao 1-5, tag nhận xét, textbox bình luận, button gửi đánh giá, button quay lại.
- **Màn hình con / Component phụ:** Existing review read-only state, bộ đếm ký tự, thông báo gửi thành công/thất bại, trạng thái loading.
- **Mô tả sử dụng và xử lý sự kiện:**

1. Người dùng chọn số sao, chọn các tag nhận xét phù hợp và có thể nhập bình luận chi tiết nếu muốn.
2. Ứng dụng hiển thị bộ đếm ký tự và nhắc người dùng khi chưa chọn số sao hoặc nội dung vượt giới hạn.
3. Khi nhấn gửi đánh giá, hệ thống kiểm tra đơn đã hoàn tất và chưa từng được đánh giá bởi tài khoản hiện tại.
4. Nếu gửi thành công, review được lưu và màn hình đơn hàng cập nhật trạng thái đã đánh giá; nếu thất bại, lỗi như "đơn chưa hoàn tất" hoặc "đã đánh giá" được hiển thị rõ.

##### M19. Hộp thư thông báo

- **Mục đích chính:** Tập trung các thông báo liên quan đơn hàng, khuyến mãi và tài khoản cho khách hàng.
- **Luồng tham chiếu (Use Case):** Thực hiện UC-26 - Manage Real-Time Notifications, thuộc UC-DOM-08 - Notifications, liên quan BRD-11.
- **Các Control chính:** Danh sách thông báo, button "Mark all read", pull-to-refresh, item thông báo, badge chưa đọc.
- **Màn hình con / Component phụ:** Empty notification state, unread indicator, notification detail navigation, loading/error state.
- **Mô tả sử dụng và xử lý sự kiện:**

1. Người dùng mở hộp thư để xem thông báo đơn hàng, ưu đãi và tài khoản, trong đó thông báo chưa đọc có badge riêng.
2. Khi kéo để làm mới, hệ thống tải thông báo mới nhất và giữ thứ tự theo thời gian.
3. Khi chọn một thông báo, hệ thống đánh dấu đã đọc rồi điều hướng đến màn hình liên quan như chi tiết đơn, ưu đãi hoặc cài đặt.
4. Khi nhấn "Mark all read", toàn bộ thông báo chưa đọc được cập nhật trạng thái; nếu thao tác thất bại, badge chưa đọc được giữ nguyên và hiển thị lỗi.

##### M20. Hồ sơ cá nhân

- **Mục đích chính:** Hiển thị trung tâm tài khoản cá nhân và các lối tắt quản lý thông tin khách hàng.
- **Luồng tham chiếu (Use Case):** Thuộc UC-DOM-01, hỗ trợ UC-6, UC-9, UC-26, liên quan BRD-01, BRD-06, BRD-07.
- **Các Control chính:** Avatar, tên/email, menu "Personal Info", "Saved Addresses", "Payment Methods", "Settings", button "Log Out".
- **Màn hình con / Component phụ:** Hộp xác nhận đăng xuất, trạng thái hủy đăng ký push token, bottom tab profile.
- **Mô tả sử dụng và xử lý sự kiện:**

1. Người dùng xem avatar, tên, email và các lối tắt quản lý thông tin cá nhân trong một màn hình trung tâm.
2. Khi chọn "Personal Info", "Saved Addresses", "Payment Methods" hoặc "Settings", ứng dụng mở đúng màn hình quản lý tương ứng.
3. Khi nhấn "Log Out", ứng dụng hiển thị hộp xác nhận để tránh đăng xuất nhầm.
4. Nếu người dùng xác nhận, hệ thống hủy token thông báo của thiết bị, xóa phiên đăng nhập và đưa người dùng về luồng xác thực.

##### M21. Sửa hồ sơ cá nhân

- **Mục đích chính:** Cho phép khách hàng cập nhật thông tin hồ sơ cơ bản.
- **Luồng tham chiếu (Use Case):** Thuộc UC-DOM-01, liên quan UC-1 và BRD-01.
- **Các Control chính:** Textbox tên hiển thị, textbox email, trường số điện thoại chỉ đọc, button lưu, button hủy.
- **Màn hình con / Component phụ:** Placeholder ảnh đại diện, thông báo lưu thành công/thất bại, trạng thái loading.
- **Mô tả sử dụng và xử lý sự kiện:**

1. Người dùng chỉnh tên hiển thị hoặc email trong phạm vi hệ thống cho phép; số điện thoại chỉ đọc để tránh thay đổi thông tin xác thực ngoài quy trình.
2. Khi nhấn lưu, ứng dụng kiểm tra trường bắt buộc, định dạng email và các ràng buộc hồ sơ.
3. Nếu hợp lệ, hệ thống gửi yêu cầu cập nhật, hiển thị trạng thái đang lưu và làm mới thông tin hồ sơ sau khi thành công.
4. Nếu lưu thất bại, màn hình giữ dữ liệu người dùng vừa nhập và hiển thị lỗi để người dùng sửa hoặc thử lại.

##### M22. Phương thức thanh toán cá nhân

- **Mục đích chính:** Quản lý phương thức thanh toán ưu tiên của khách hàng.
- **Luồng tham chiếu (Use Case):** Thuộc UC-9, UC-DOM-04, liên quan BRD-07.
- **Các Control chính:** Card COD, card VNPay, trạng thái phương thức thẻ chưa hỗ trợ, button lưu.
- **Màn hình con / Component phụ:** Nhãn phương thức mặc định, cảnh báo tính khả dụng, thông báo lưu lựa chọn.
- **Mô tả sử dụng và xử lý sự kiện:**

1. Người dùng xem các phương thức thanh toán có thể đặt làm mặc định, gồm COD và VNPay.
2. Khi chọn một card, màn hình đánh dấu phương thức đang chọn và mô tả cách phương thức đó sẽ được dùng trong đơn hàng sau.
3. Khi nhấn lưu, hệ thống cập nhật lựa chọn vào hồ sơ khách hàng và hiển thị thông báo lưu thành công.
4. Nếu một phương thức chưa hỗ trợ, card được khóa kèm lý do để người dùng không nhầm là lỗi thao tác.

##### M23. Cài đặt

- **Mục đích chính:** Cho phép khách hàng cấu hình hành vi ứng dụng và truy cập thông tin pháp lý.
- **Luồng tham chiếu (Use Case):** Thuộc UC-DOM-08, liên quan UC-26, BRD-11 và quản lý tài khoản BRD-01.
- **Các Control chính:** Toggle "Push Notifications", toggle "Order Updates", menu "Language", "Privacy Policy", "Terms of Service", "About".
- **Màn hình con / Component phụ:** Dialog quyền thông báo, trang điều khoản, trang chính sách quyền riêng tư, trạng thái lưu cài đặt.
- **Mô tả sử dụng và xử lý sự kiện:**

1. Người dùng bật/tắt "Push Notifications" và "Order Updates" để kiểm soát loại thông báo muốn nhận.
2. Nếu bật thông báo khi thiết bị chưa cấp quyền, ứng dụng mở dialog xin quyền hoặc hướng dẫn người dùng vào cài đặt hệ điều hành.
3. Khi thay đổi tùy chọn, hệ thống lưu cấu hình, đăng ký hoặc hủy đăng ký push token tương ứng với thiết bị hiện tại.
4. Khi mở "Language", "Privacy Policy", "Terms of Service" hoặc "About", ứng dụng điều hướng đến trang thông tin tương ứng mà không làm mất các cài đặt đã lưu.

#### 3.4.2.2 Web portal - Đối tác nhà hàng

##### W01. Trang giới thiệu đối tác

- **Mục đích chính:** Giới thiệu portal cho đối tác nhà hàng và chuyển đổi khách truy cập thành tài khoản đăng ký.
- **Luồng tham chiếu (Use Case):** Là điểm đầu của UC-DOM-06 - Restaurant Operations, liên quan UC-11 - Restaurant Registration & Profile Management, BRD-02.
- **Các Control chính:** Navigation "Features", "How it works", "Stories", button "Start selling", button "Sign in", các CTA đăng ký.
- **Màn hình con / Component phụ:** Hero đối tác, phần lợi ích, quy trình tham gia, câu chuyện thành công, footer.
- **Mô tả sử dụng và xử lý sự kiện:**

1. Người dùng đọc các phần giới thiệu lợi ích, quy trình tham gia, câu chuyện thành công và thông tin hỗ trợ trước khi quyết định đăng ký.
2. Khi nhấn "Start selling" hoặc CTA đăng ký, portal chuyển đến màn hình đăng ký tài khoản đối tác; khi nhấn "Sign in", portal chuyển đến màn hình đăng nhập.
3. Khi chọn các mục "Features", "How it works" hoặc "Stories", hệ thống cuộn đến đúng section để người dùng không phải tự tìm nội dung.
4. Nếu người dùng đã đăng nhập, portal có thể điều hướng thẳng đến dashboard hoặc màn hình trạng thái hồ sơ tùy trạng thái nhà hàng.

##### W02. Đăng nhập đối tác

- **Mục đích chính:** Xác thực chủ nhà hàng hoặc nhân viên nhà hàng trước khi truy cập portal vận hành.
- **Luồng tham chiếu (Use Case):** Thuộc UC-DOM-01, là tiền điều kiện cho UC-DOM-06, UC-12, UC-14, UC-23; liên quan BRD-01.
- **Các Control chính:** Textbox "Work Email", textbox "Password", button ẩn/hiện mật khẩu, checkbox "Remember this device", button "Authorize Access", link đăng ký, link "Forgot Access".
- **Màn hình con / Component phụ:** Login form, trạng thái loading, alert lỗi đăng nhập, panel nhận diện thương hiệu partner portal.
- **Mô tả sử dụng và xử lý sự kiện:**

1. Chủ nhà hàng hoặc nhân viên nhập email công việc, mật khẩu và có thể chọn "Remember this device" trước khi đăng nhập.
2. Khi nhấn "Authorize Access", portal kiểm tra email, mật khẩu rỗng hoặc sai định dạng trước khi gửi yêu cầu xác thực.
3. Nếu xác thực thành công, hệ thống kiểm tra vai trò và trạng thái hồ sơ nhà hàng để chuyển đến dashboard, màn hình chờ phê duyệt hoặc trang trạng thái phù hợp.
4. Nếu sai thông tin, tài khoản không có quyền đối tác hoặc có lỗi mạng, portal không tạo phiên và hiển thị lỗi rõ ràng ngay trong login form.

##### W03. Đăng ký tài khoản đối tác

- **Mục đích chính:** Tạo tài khoản đại diện nhà hàng trước khi khai báo hồ sơ kinh doanh.
- **Luồng tham chiếu (Use Case):** Thuộc UC-11, UC-DOM-01, UC-DOM-06, liên quan BRD-02.
- **Các Control chính:** Textbox họ tên, textbox email, textbox mật khẩu, button ẩn/hiện mật khẩu, button "Create Account", button Google, button Apple, link đăng nhập.
- **Màn hình con / Component phụ:** Register form, social auth section, trạng thái loading, thông báo lỗi dữ liệu.
- **Mô tả sử dụng và xử lý sự kiện:**

1. Người dùng nhập thông tin đại diện nhà hàng như họ tên, email và mật khẩu hoặc chọn đăng ký nhanh bằng Google/Apple nếu được hỗ trợ.
2. Portal hiển thị gợi ý độ mạnh mật khẩu và báo lỗi tại từng trường khi email sai định dạng, mật khẩu yếu hoặc thiếu thông tin bắt buộc.
3. Khi nhấn "Create Account", hệ thống gọi API đăng ký tài khoản đối tác và hiển thị trạng thái đang xử lý.
4. Nếu tạo tài khoản thành công, người dùng được chuyển sang bước khai báo thông tin nhà hàng; nếu email đã được sử dụng hoặc dữ liệu không hợp lệ, form giữ nguyên dữ liệu để người dùng sửa.

##### W04. Đăng ký thông tin nhà hàng

- **Mục đích chính:** Thu thập hồ sơ nhà hàng để hệ thống và admin xét duyệt trước khi cho phép bán hàng.
- **Luồng tham chiếu (Use Case):** Thực hiện UC-11, hỗ trợ UC-27 - Approve/Reject Restaurant Applications, liên quan BRD-02, BRD-04, BRD-06.
- **Các Control chính:** Textbox tên nhà hàng, combobox loại ẩm thực, textbox điện thoại, textbox email công khai, textbox địa chỉ, button định vị, trường lat/lon ẩn, button gửi hồ sơ.
- **Màn hình con / Component phụ:** Bản đồ/khối định vị, form thông tin liên hệ, thông báo lỗi địa chỉ, footer tiến trình đăng ký.
- **Mô tả sử dụng và xử lý sự kiện:**

1. Người dùng nhập tên nhà hàng, loại hình ẩm thực, số điện thoại, email công khai và địa chỉ phục vụ xét duyệt.
2. Khi nhấn button định vị hoặc nhập địa chỉ, portal chuẩn hóa địa chỉ, xác định tọa độ và hiển thị bản đồ/khối định vị để người dùng kiểm tra lại.
3. Khi gửi hồ sơ, hệ thống kiểm tra các trường bắt buộc, định dạng liên hệ và tọa độ địa chỉ trước khi lưu hồ sơ.
4. Nếu gửi thành công, người dùng được chuyển đến màn hình trạng thái chờ duyệt; nếu thất bại, portal chỉ rõ trường cần sửa như thiếu địa chỉ, sai số điện thoại hoặc không xác định được tọa độ.

##### W05. Trạng thái hồ sơ đăng ký

- **Mục đích chính:** Thông báo cho đối tác rằng hồ sơ đã được gửi và đang chờ phê duyệt.
- **Luồng tham chiếu (Use Case):** Hỗ trợ UC-11 và UC-27, liên quan BRD-02.
- **Các Control chính:** Button quay về trang chủ, button liên hệ hỗ trợ, link đăng nhập, vùng hiển thị các bước tiếp theo.
- **Màn hình con / Component phụ:** Status card, timeline xét duyệt, alert hướng dẫn, thông tin liên hệ hỗ trợ.
- **Mô tả sử dụng và xử lý sự kiện:**

1. Sau khi gửi hồ sơ, người dùng thấy trạng thái hiện tại của hồ sơ như đang chờ duyệt, cần bổ sung thông tin hoặc đã bị từ chối.
2. Màn hình hiển thị các bước tiếp theo, thời điểm gửi và hướng dẫn để người dùng biết mình cần chờ hay cần hành động thêm.
3. Khi người dùng quay lại hoặc làm mới trạng thái, hệ thống tải trạng thái xét duyệt mới nhất từ backend.
4. Nếu hồ sơ được phê duyệt, lần đăng nhập tiếp theo sẽ vào dashboard; nếu cần hỗ trợ, người dùng có thể dùng CTA liên hệ hoặc link đăng nhập.

##### W06. Dashboard nhà hàng

- **Mục đích chính:** Cung cấp tổng quan vận hành nhà hàng và các việc cần xử lý ngay.
- **Luồng tham chiếu (Use Case):** Thuộc UC-DOM-06, UC-DOM-12 - Reporting & Monitoring, liên quan UC-13, UC-14, UC-33, BRD-08, BRD-09, BRD-15.
- **Các Control chính:** Toggle trạng thái cửa hàng, KPI cards, danh sách cảnh báo, danh sách đơn gần đây, button xem đơn, khu vực doanh thu.
- **Màn hình con / Component phụ:** Store status panel, urgent alerts, revenue summary, average order value, recent orders table/card.
- **Mô tả sử dụng và xử lý sự kiện:**

1. Người dùng xem nhanh doanh thu, số đơn, cảnh báo vận hành, đơn mới và trạng thái đang nhận đơn của cửa hàng.
2. Khi đổi khoảng thời gian hoặc làm mới trang, hệ thống tải lại KPI, biểu đồ và danh sách đơn gần đây.
3. Khi bật hoặc tắt trạng thái cửa hàng, portal cập nhật khả năng nhận đơn và hiển thị kết quả để nhân viên biết cửa hàng đang online hay offline.
4. Khi chọn một đơn trong danh sách, portal điều hướng đến màn hình chi tiết đơn để nhân viên xác nhận, chuẩn bị hoặc xử lý tiếp.

##### W07. Bảng đơn hàng / Kitchen board

- **Mục đích chính:** Giúp nhà hàng xử lý đơn theo luồng vận hành bếp từ yêu cầu mới đến sẵn sàng giao.
- **Luồng tham chiếu (Use Case):** Thực hiện UC-14 - Accept or Reject Order, UC-15 - Prepare Order for Pickup, thuộc UC-DOM-06, liên quan BRD-09.
- **Các Control chính:** Cột trạng thái đơn, order card, thao tác kéo thả, button xác nhận, button bắt đầu chuẩn bị, button đánh dấu sẵn sàng, toast đơn mới.
- **Màn hình con / Component phụ:** Kanban columns, order card detail snippet, realtime new order notification, empty column state.
- **Mô tả sử dụng và xử lý sự kiện:**

1. Nhân viên xem đơn theo từng cột trạng thái để biết đơn nào mới, đơn nào đang chuẩn bị và đơn nào đã sẵn sàng giao.
2. Nhân viên có thể kéo thả order card hoặc nhấn button hành động trên card để chuyển trạng thái đơn.
3. Hệ thống kiểm tra bước chuyển trạng thái có hợp lệ không, sau đó gọi API cập nhật và tạm thời hiển thị card ở trạng thái mới.
4. Nếu cập nhật thành công, khách hàng nhận thông báo trạng thái mới; nếu thất bại, portal hoàn nguyên card về cột cũ và hiển thị lỗi cho nhân viên.

##### W08. Chi tiết đơn hàng nhà hàng

- **Mục đích chính:** Cung cấp đầy đủ thông tin đơn để nhà hàng xác nhận, chuẩn bị, hủy hoặc đánh dấu sẵn sàng.
- **Luồng tham chiếu (Use Case):** Thuộc UC-14, UC-15, UC-21 - Cancel Order, UC-DOM-06, liên quan BRD-08, BRD-09.
- **Các Control chính:** Button xác nhận, button bắt đầu chuẩn bị, button sẵn sàng, button hủy đơn, dialog lý do hủy, danh sách món, timeline.
- **Màn hình con / Component phụ:** Order header, item list, customer/payment panel, delivery map, cancellation dialog, order notes.
- **Mô tả sử dụng và xử lý sự kiện:**

1. Nhân viên mở đơn để xem mã đơn, danh sách món, modifier, ghi chú của khách, thông tin thanh toán và địa chỉ giao hàng.
2. Portal chỉ hiển thị các hành động hợp lệ với trạng thái hiện tại, ví dụ xác nhận đơn, bắt đầu chuẩn bị, đánh dấu sẵn sàng hoặc hủy đơn.
3. Với thao tác hủy hoặc thao tác ảnh hưởng khách hàng, hệ thống yêu cầu xác nhận và nhập lý do nếu cần.
4. Khi hành động được xác nhận, backend cập nhật trạng thái đơn, đồng bộ về kitchen board và gửi cập nhật đến mobile khách hàng.
5. Nếu thao tác thất bại, portal giữ trạng thái cũ của đơn và hiển thị lỗi để nhân viên thử lại hoặc kiểm tra đơn.

##### W09. Quản lý menu

- **Mục đích chính:** Cho phép nhà hàng quản lý danh sách món và trạng thái bán của menu.
- **Luồng tham chiếu (Use Case):** Thực hiện UC-12 - Manage Menu Items, UC-13 - Toggle Item & Restaurant Availability, thuộc UC-DOM-06, liên quan BRD-04.
- **Các Control chính:** Danh sách món, bộ lọc danh mục, button thêm món, form thêm danh mục, switch bật/tắt món, button sửa, button xóa, toggle cửa hàng online/offline.
- **Màn hình con / Component phụ:** Sidebar danh mục, confirm delete dialog, empty menu state, item availability badge.
- **Mô tả sử dụng và xử lý sự kiện:**

1. Người dùng xem danh sách món theo danh mục, dùng bộ lọc để tìm món cần chỉnh và nhận biết món đang hiển thị hay tạm ẩn qua badge trạng thái.
2. Khi bật/tắt switch của món, hệ thống cập nhật trạng thái bán để món xuất hiện hoặc bị ẩn trên mobile app khách hàng.
3. Khi nhấn thêm danh mục hoặc sửa món, portal mở form tương ứng để người dùng cập nhật nội dung menu.
4. Khi xóa món, hệ thống hiển thị hộp xác nhận để tránh mất dữ liệu ngoài ý muốn; sau khi xác nhận, danh sách được làm mới.

##### W10. Tạo món mới

- **Mục đích chính:** Cho phép nhà hàng khai báo món ăn mới để hiển thị trên mobile app khách hàng.
- **Luồng tham chiếu (Use Case):** Thực hiện UC-12, thuộc UC-DOM-06, liên quan BRD-04.
- **Các Control chính:** Textbox tên món, textarea mô tả, input giá, combobox danh mục, upload ảnh, tag chế độ ăn, switch hiển thị, button discard, button publish.
- **Màn hình con / Component phụ:** Product essence form, dietary tags, media uploader, visibility panel, footer action bar.
- **Mô tả sử dụng và xử lý sự kiện:**

1. Người dùng nhập tên món, mô tả, giá, danh mục, ảnh, tag chế độ ăn và chọn món có hiển thị ngay sau khi tạo hay không.
2. Nếu nhấn "discard" khi form đã thay đổi, portal yêu cầu xác nhận để tránh mất nội dung đang nhập.
3. Khi nhấn "publish", hệ thống kiểm tra trường bắt buộc, định dạng giá và ảnh tải lên trước khi tạo món.
4. Nếu tạo thành công, portal điều hướng về quản lý menu và hiển thị món mới; nếu thất bại, lỗi được hiển thị tại trường hoặc khu vực upload liên quan.

##### W11. Chỉnh sửa món và modifier

- **Mục đích chính:** Cho phép nhà hàng cập nhật món đã có và cấu hình các lựa chọn thêm như size, topping hoặc ghi chú bắt buộc.
- **Luồng tham chiếu (Use Case):** Thực hiện UC-12, UC-13, thuộc UC-DOM-06, liên quan BRD-04.
- **Các Control chính:** Form thông tin món, upload ảnh, switch trạng thái, khu vực modifier, button thêm nhóm modifier, button lưu thay đổi.
- **Màn hình con / Component phụ:** Modifier card, nhóm option, trạng thái loading dữ liệu món, alert lưu thành công/thất bại.
- **Mô tả sử dụng và xử lý sự kiện:**

1. Người dùng mở món đã có, chờ portal tải dữ liệu hiện tại rồi chỉnh thông tin cơ bản, ảnh, trạng thái hiển thị hoặc nhóm modifier.
2. Khi thêm nhóm modifier, người dùng cấu hình tên nhóm, bắt buộc/tùy chọn, số lựa chọn và danh sách option.
3. Khi nhấn lưu, hệ thống kiểm tra giá, danh mục, trạng thái món và các nhóm modifier bắt buộc có option hợp lệ.
4. Nếu lưu thành công, thay đổi được đồng bộ lên menu khách hàng; nếu thất bại, portal hiển thị lỗi tại phần thông tin món hoặc modifier cần sửa.

##### W12. Quản lý vùng giao hàng

- **Mục đích chính:** Cho phép nhà hàng cấu hình khu vực có thể giao hàng, phí và thời gian dự kiến.
- **Luồng tham chiếu (Use Case):** Thực hiện UC-7 - Manage Delivery Zones, thuộc UC-DOM-06 và UC-DOM-07, liên quan BRD-06.
- **Các Control chính:** Danh sách vùng giao, button tạo vùng mới, dialog tạo/sửa vùng, switch kích hoạt, input phí giao hàng, input thời gian, công cụ ước tính giao hàng.
- **Màn hình con / Component phụ:** Delivery zone list, coverage map, delivery estimator, empty state, form dialog.
- **Mô tả sử dụng và xử lý sự kiện:**

1. Người dùng xem các vùng giao hàng hiện có, phí giao hàng, thời gian ước tính và trạng thái bật/tắt của từng vùng.
2. Khi tạo hoặc sửa vùng, portal mở dialog để nhập phạm vi, phí, thời gian giao và trạng thái kích hoạt.
3. Khi lưu, hệ thống kiểm tra dữ liệu vùng giao như phạm vi, phí và thời gian không được bỏ trống hoặc sai định dạng.
4. Vùng giao được bật sẽ dùng để kiểm tra địa chỉ khách trong checkout; vùng bị tắt sẽ không được tính là khả dụng dù địa chỉ nằm trong phạm vi đó.

##### W13. Phân tích vận hành

- **Mục đích chính:** Cung cấp báo cáo hiệu suất bán hàng và vận hành cho nhà hàng.
- **Luồng tham chiếu (Use Case):** Thực hiện UC-33 - View and Export Operational Reports, thuộc UC-DOM-12, liên quan BRD-15.
- **Các Control chính:** Bộ chọn khoảng thời gian, toggle so sánh baseline, button export, KPI row, biểu đồ doanh thu, bảng món bán chạy, danh sách sự cố.
- **Màn hình con / Component phụ:** Operational banner, chart panels, data tables, export state, empty analytics state.
- **Mô tả sử dụng và xử lý sự kiện:**

1. Người dùng chọn khoảng thời gian cần xem và có thể bật so sánh với kỳ trước để hiểu biến động vận hành.
2. Hệ thống tải lại KPI, biểu đồ doanh thu, bảng món bán chạy và danh sách sự cố theo bộ lọc đã chọn.
3. Khi nhấn export, portal tạo file báo cáo hoặc gọi API xuất dữ liệu và hiển thị trạng thái đang xuất để người dùng chờ.
4. Nếu không có dữ liệu trong khoảng thời gian đã chọn, màn hình hiển thị empty state; nếu tải lỗi, người dùng có thể thử lại.

##### W14. Quản lý khuyến mãi nhà hàng

- **Mục đích chính:** Cho phép nhà hàng quản lý các ưu đãi do nhà hàng tự tạo.
- **Luồng tham chiếu (Use Case):** Thực hiện UC-23 - Manage Restaurant Promotions, thuộc UC-DOM-06, liên quan BRD-14.
- **Các Control chính:** Summary cards, filter pills, promotion cards, button "New Promotion", button edit, button pause/publish/resume, button delete.
- **Màn hình con / Component phụ:** Promotion status badge, confirm delete dialog, empty promotion state, action menu.
- **Mô tả sử dụng và xử lý sự kiện:**

1. Người dùng xem các khuyến mãi của nhà hàng theo trạng thái như nháp, đang chạy, tạm dừng hoặc đã kết thúc.
2. Khi nhấn "New Promotion" hoặc edit, portal mở form tạo/chỉnh sửa khuyến mãi với dữ liệu tương ứng.
3. Khi pause, resume, publish hoặc delete, hệ thống kiểm tra quyền sở hữu nhà hàng và yêu cầu xác nhận nếu thao tác ảnh hưởng khuyến mãi đang chạy.
4. Nếu thao tác thành công, danh sách và badge trạng thái được cập nhật; nếu thất bại, portal giữ trạng thái cũ và hiển thị lý do.

##### W15. Tạo / chỉnh sửa khuyến mãi nhà hàng

- **Mục đích chính:** Cấu hình nội dung và điều kiện áp dụng ưu đãi cấp nhà hàng.
- **Luồng tham chiếu (Use Case):** Thực hiện UC-23, liên quan BRD-14.
- **Các Control chính:** Textbox tên khuyến mãi, textarea mô tả, combobox loại giảm giá, input giá trị giảm, input đơn tối thiểu, input giới hạn lượt dùng, lịch bắt đầu/kết thúc, button lưu nháp, button publish.
- **Màn hình con / Component phụ:** Promotion form sections, validation summary, schedule picker, stacking mode selector.
- **Mô tả sử dụng và xử lý sự kiện:**

1. Người dùng nhập tên, mô tả, loại giảm giá, giá trị giảm, đơn tối thiểu, giới hạn lượt dùng và lịch bắt đầu/kết thúc.
2. Khi chọn lưu nháp, hệ thống lưu cấu hình hiện có để người dùng có thể hoàn thiện sau.
3. Khi chọn publish, hệ thống kiểm tra chặt hơn về thời gian chạy, giá trị giảm, giới hạn lượt dùng và điều kiện áp dụng.
4. Nếu hợp lệ, khuyến mãi được lưu và danh sách khuyến mãi cập nhật; nếu chưa hợp lệ, validation summary và từng trường lỗi hướng dẫn người dùng sửa.

##### W16. Cài đặt tài khoản và cửa hàng

- **Mục đích chính:** Quản lý cấu hình tài khoản đối tác, thông tin cửa hàng, bảo mật, thông báo và thiết bị đăng nhập.
- **Luồng tham chiếu (Use Case):** Thuộc UC-DOM-01, UC-DOM-06, UC-DOM-08, liên quan UC-11, UC-26, BRD-01, BRD-04, BRD-11.
- **Các Control chính:** Sidebar tab Profile/Store/Security/Notifications/Devices/Danger, form hồ sơ, form cửa hàng, form đổi mật khẩu, toggle thông báo, button đăng xuất hoặc thao tác nguy hiểm.
- **Màn hình con / Component phụ:** Settings sidebar, profile panel, store panel, security panel, notification preferences, device sessions, danger zone.
- **Mô tả sử dụng và xử lý sự kiện:**

1. Người dùng chọn tab Profile, Store, Security, Notifications, Devices hoặc Danger để quản lý đúng nhóm cài đặt cần thay đổi.
2. Khi chỉnh thông tin và nhấn lưu trong một tab, portal chỉ gửi dữ liệu của nhóm đó để tránh ảnh hưởng các phần khác.
3. Hệ thống kiểm tra quyền và ràng buộc dữ liệu trước khi lưu; nếu thiếu thông tin, lỗi được hiển thị tại form đang thao tác.
4. Với thao tác nhạy cảm như đổi mật khẩu, đăng xuất thiết bị hoặc thao tác trong Danger zone, hệ thống yêu cầu xác nhận và cập nhật phiên đăng nhập sau khi thành công.

#### 3.4.2.3 Admin portal - Quản trị hệ thống

##### A01. Đăng nhập admin

- **Mục đích chính:** Xác thực quản trị viên và đảm bảo chỉ tài khoản có vai trò admin được truy cập portal quản trị.
- **Luồng tham chiếu (Use Case):** Thuộc UC-DOM-01, là tiền điều kiện cho UC-DOM-10 - Administration, liên quan UC-35 - Manage Admin Roles & Permissions, BRD-01, BRD-16.
- **Các Control chính:** Textbox email, textbox mật khẩu, button đăng nhập, link chuyển sang restaurant portal, thông báo lỗi.
- **Màn hình con / Component phụ:** Login panel, trạng thái loading, alert lỗi quyền truy cập, session bootstrap.
- **Mô tả sử dụng và xử lý sự kiện:**

1. Admin nhập email và mật khẩu, sau đó nhấn đăng nhập để truy cập portal quản trị.
2. Màn hình kiểm tra email, mật khẩu rỗng hoặc sai định dạng trước khi gửi yêu cầu xác thực.
3. Hệ thống xác thực tài khoản, kiểm tra vai trò admin và khởi tạo phiên cùng danh sách quyền được phép sử dụng.
4. Nếu hợp lệ, admin được chuyển vào dashboard nền tảng; nếu sai thông tin hoặc không có vai trò admin, hệ thống hiển thị lỗi và không cấp quyền truy cập.
5. Link chuyển sang restaurant portal đưa người dùng ra đúng màn hình đăng nhập đối tác khi họ vào nhầm portal.

##### A02. Dashboard nền tảng

- **Mục đích chính:** Cung cấp góc nhìn tổng quan về sức khỏe kinh doanh và vận hành toàn nền tảng.
- **Luồng tham chiếu (Use Case):** Thực hiện UC-34 - View Dashboard & Platform Overview, hỗ trợ UC-30, UC-33, thuộc UC-DOM-10, UC-DOM-12, liên quan BRD-15, BRD-16.
- **Các Control chính:** Bộ chọn khoảng thời gian, KPI cards, biểu đồ GMV/doanh thu, heatmap vận hành, danh sách nhà hàng top, danh sách hồ sơ chờ duyệt.
- **Màn hình con / Component phụ:** Revenue chart, operations heatmap, top earners table, bottleneck panel, pending approval panel.
- **Mô tả sử dụng và xử lý sự kiện:**

1. Admin chọn khoảng thời gian để xem GMV, doanh thu, sức khỏe vận hành, đơn hàng và hồ sơ đang chờ duyệt.
2. Khi bộ lọc thời gian thay đổi, hệ thống tải lại KPI cards, biểu đồ doanh thu, heatmap vận hành và danh sách nhà hàng nổi bật.
3. Khi chọn một hồ sơ chờ duyệt, nhà hàng top hoặc điểm nghẽn vận hành, portal điều hướng đến module quản lý tương ứng với bộ lọc phù hợp.
4. Nếu dữ liệu đang tải, dashboard hiển thị trạng thái loading; nếu không có dữ liệu hoặc tải lỗi, màn hình hiển thị empty/error state để admin biết cần làm mới.

##### A03. Quản lý nhà hàng

- **Mục đích chính:** Cho phép admin quản lý vòng đời hồ sơ nhà hàng trên nền tảng.
- **Luồng tham chiếu (Use Case):** Thực hiện UC-27 - Approve/Reject Restaurant Applications, thuộc UC-DOM-10, liên quan BRD-02, BRD-16.
- **Các Control chính:** KPI trạng thái nhà hàng, ô tìm kiếm, button export, bảng nhà hàng, filter trạng thái, review sheet, button approve, button suspend, button delete.
- **Màn hình con / Component phụ:** Restaurant detail sheet, timeline hồ sơ, owner info, address panel, confirm action dialogs.
- **Mô tả sử dụng và xử lý sự kiện:**

1. Admin dùng ô tìm kiếm, filter trạng thái và KPI để thu hẹp danh sách nhà hàng cần kiểm tra.
2. Khi mở review sheet, portal hiển thị thông tin chủ sở hữu, địa chỉ, timeline hồ sơ và dữ liệu cần xét duyệt.
3. Khi approve, suspend hoặc delete, hệ thống yêu cầu xác nhận và có thể yêu cầu lý do với thao tác ảnh hưởng hoạt động nhà hàng.
4. Sau khi xác nhận, hệ thống kiểm tra quyền admin, gọi API cập nhật trạng thái, làm mới bảng và ghi nhận thao tác phục vụ kiểm soát quản trị.
5. Nếu thao tác thất bại, sheet vẫn mở để admin đọc lỗi và xử lý lại mà không mất ngữ cảnh đang xem.

##### A04. Quản lý đơn hàng toàn nền tảng

- **Mục đích chính:** Cho phép admin giám sát và tra cứu đơn hàng trên toàn hệ thống.
- **Luồng tham chiếu (Use Case):** Thực hiện UC-30 - Monitor Orders and Platform Health, hỗ trợ UC-32 - Administrative Order Cancellation & Refund, thuộc UC-DOM-10, liên quan BRD-08, BRD-16.
- **Các Control chính:** KPI đơn hàng, ô tìm kiếm, filter phương thức thanh toán, filter trạng thái, button export, bảng đơn hàng, phân trang, detail sheet.
- **Màn hình con / Component phụ:** Order detail sheet, tabs Items/Timeline/Customer/Payment, link VNPay nếu có, loading/error state.
- **Mô tả sử dụng và xử lý sự kiện:**

1. Admin lọc đơn theo trạng thái, phương thức thanh toán, từ khóa hoặc phân trang để tìm đơn cần giám sát.
2. Khi mở detail sheet, hệ thống hiển thị các tab món, timeline, khách hàng và thanh toán để admin kiểm tra đầy đủ ngữ cảnh.
3. Nếu đơn có giao dịch VNPay, link VNPay được hiển thị để admin mở thông tin đối soát khi cần.
4. Khi nhấn export, hệ thống xuất dữ liệu theo bộ lọc hiện tại; nếu bảng hoặc chi tiết tải lỗi, portal hiển thị trạng thái lỗi và cho phép thử lại.

##### A05. Quản lý người dùng

- **Mục đích chính:** Cho phép admin quản lý tài khoản khách hàng, đối tác và quản trị viên.
- **Luồng tham chiếu (Use Case):** Thực hiện UC-31 - Search and Manage User Accounts, hỗ trợ UC-35, thuộc UC-DOM-10, liên quan BRD-01, BRD-16.
- **Các Control chính:** KPI theo vai trò, ô tìm kiếm, filter trạng thái, role pills, bảng người dùng, phân trang, detail sheet, button đổi vai trò, button khóa/mở khóa, button xóa.
- **Màn hình con / Component phụ:** User detail sheet, ban reason form, ban duration selector, role change confirmation, delete confirmation.
- **Mô tả sử dụng và xử lý sự kiện:**

1. Admin xem KPI theo vai trò, dùng tìm kiếm và filter trạng thái để tìm tài khoản khách hàng, đối tác hoặc quản trị viên.
2. Khi mở detail sheet, portal hiển thị thông tin tài khoản, vai trò hiện tại, trạng thái và các thao tác được phép.
3. Khi đổi vai trò, khóa/mở khóa hoặc xóa tài khoản, hệ thống yêu cầu xác nhận; với thao tác khóa, admin phải nhập lý do và thời hạn nếu có.
4. Hệ thống kiểm tra quyền admin, ngăn thao tác không hợp lệ như tự hạ quyền tài khoản đang dùng, rồi cập nhật danh sách sau khi thành công.
5. Nếu thao tác bị từ chối hoặc lỗi, portal hiển thị lý do để admin biết đó là lỗi quyền, lỗi dữ liệu hay lỗi hệ thống.

##### A06. Quản lý khuyến mãi nền tảng

- **Mục đích chính:** Cho phép admin quản lý các chương trình ưu đãi ở cấp nền tảng.
- **Luồng tham chiếu (Use Case):** Thực hiện UC-24 - Manage Platform Promotions, thuộc UC-DOM-10, liên quan BRD-14, BRD-16.
- **Các Control chính:** Summary cards, bộ lọc trạng thái, danh sách promotion cards, button tạo mới, button xem chi tiết, button publish/pause/resume/cancel/delete.
- **Màn hình con / Component phụ:** Promotion status badge, action menu, confirm action dialog, empty state.
- **Mô tả sử dụng và xử lý sự kiện:**

1. Admin xem danh sách chương trình ưu đãi nền tảng, trạng thái hiện tại và phạm vi ảnh hưởng của từng chương trình.
2. Admin dùng bộ lọc trạng thái hoặc mở chi tiết để kiểm tra trước khi publish, pause, resume, cancel hoặc delete.
3. Hệ thống kiểm tra thời gian hiệu lực, phạm vi áp dụng và quyền admin trước khi cập nhật trạng thái khuyến mãi.
4. Với thao tác hủy hoặc xóa, portal yêu cầu xác nhận để tránh ảnh hưởng người dùng đang checkout hoặc đang giữ coupon.
5. Sau khi thao tác thành công, badge trạng thái và danh sách được cập nhật; nếu thất bại, trạng thái cũ được giữ nguyên.

##### A07. Chi tiết khuyến mãi và mã coupon

- **Mục đích chính:** Hiển thị đầy đủ thông tin một chương trình khuyến mãi và quản lý mã coupon phát sinh.
- **Luồng tham chiếu (Use Case):** Thuộc UC-24, hỗ trợ quản lý coupon trong BRD-14.
- **Các Control chính:** Tabs chi tiết/coupons, button edit, button publish, button pause, button cancel, button generate coupon, button revoke coupon.
- **Màn hình con / Component phụ:** Promotion detail panel, coupon table, coupon generation dialog, revoke confirmation, usage statistics.
- **Mô tả sử dụng và xử lý sự kiện:**

1. Admin mở một khuyến mãi để xem cấu hình, phạm vi áp dụng, thống kê sử dụng và danh sách coupon đã phát sinh.
2. Khi chuyển tab chi tiết/coupons, portal giữ nguyên khuyến mãi đang xem để admin không mất ngữ cảnh.
3. Khi sinh coupon, admin nhập số lượng và điều kiện trong dialog; hệ thống tạo mã, cập nhật bảng coupon và thống kê liên quan.
4. Khi thu hồi coupon, portal yêu cầu xác nhận; sau khi thu hồi, coupon không còn được áp dụng trong checkout và bảng được làm mới.
5. Các thao tác edit, publish, pause hoặc cancel cập nhật trạng thái khuyến mãi sau khi hệ thống kiểm tra quyền và điều kiện hợp lệ.

##### A08. Tạo / chỉnh sửa khuyến mãi nền tảng

- **Mục đích chính:** Cấu hình chương trình ưu đãi cấp nền tảng với phạm vi và cơ chế áp dụng linh hoạt.
- **Luồng tham chiếu (Use Case):** Thực hiện UC-24, liên quan BRD-14, BRD-16.
- **Các Control chính:** Textbox tên, textarea mô tả, selector phạm vi platform/restaurant, selector trigger tự động/coupon, selector loại giảm, input giá trị giảm, input giới hạn ngân sách/lượt dùng, lịch chạy, button save draft, button publish.
- **Màn hình con / Component phụ:** Scope selector, trigger selector, discount configuration, limit configuration, schedule picker, validation summary.
- **Mô tả sử dụng và xử lý sự kiện:**

1. Admin nhập tên, mô tả, phạm vi áp dụng, cơ chế kích hoạt, loại giảm giá, giá trị giảm, ngân sách/lượt dùng và lịch chạy.
2. Khi chọn save draft, hệ thống lưu cấu hình hiện có để admin tiếp tục hoàn thiện sau mà chưa phát hành ra người dùng.
3. Khi chọn publish, hệ thống kiểm tra phạm vi áp dụng, điều kiện giảm giá, lịch chạy, ngân sách và giới hạn sử dụng trước khi phát hành.
4. Nếu hợp lệ, khuyến mãi được lưu và danh sách cập nhật; nếu chưa hợp lệ, validation summary nhóm lỗi theo từng phần cấu hình để admin sửa nhanh.

##### A09. Cài đặt tài khoản admin

- **Mục đích chính:** Cho phép quản trị viên cập nhật hồ sơ cá nhân và tăng cường bảo mật tài khoản.
- **Luồng tham chiếu (Use Case):** Thuộc UC-DOM-01, hỗ trợ UC-35, liên quan BRD-01, BRD-16.
- **Các Control chính:** Tab Profile, tab Security, textbox display name, textbox avatar URL, email chỉ đọc, form đổi mật khẩu, chỉ báo độ mạnh mật khẩu, button revoke other sessions, button sign out.
- **Màn hình con / Component phụ:** Profile settings form, security settings form, password strength indicator, session revocation confirmation.
- **Mô tả sử dụng và xử lý sự kiện:**

1. Admin chọn tab Profile để cập nhật tên hiển thị hoặc avatar URL, hoặc chọn tab Security để đổi mật khẩu và quản lý phiên đăng nhập.
2. Khi lưu hồ sơ, hệ thống kiểm tra dữ liệu cơ bản và cập nhật thông tin hiển thị của tài khoản admin.
3. Khi đổi mật khẩu, portal yêu cầu mật khẩu hiện tại, mật khẩu mới hợp lệ và hiển thị chỉ báo độ mạnh mật khẩu để admin kiểm tra trước khi lưu.
4. Khi nhấn revoke other sessions, hệ thống yêu cầu xác nhận rồi thu hồi các phiên đăng nhập khác để giảm rủi ro bảo mật.
5. Khi sign out, phiên hiện tại bị xóa và admin được đưa về màn hình đăng nhập admin.

# Chương 4. XÂY DỰNG ỨNG DỤNG VÀ KIỂM THỬ CHƯƠNG TRÌNH

## 4.1 Yêu cầu phần cứng và phần mềm

### Yêu cầu về phần cứng

- Máy chủ triển khai API có khả năng chạy container Node.js/NestJS, kết nối tới PostgreSQL và Redis.
- Máy chủ hoặc dịch vụ web có khả năng chạy container nginx phục vụ web build output.
- Thiết bị di động Android/iOS có kết nối Internet để chạy ứng dụng Expo/React Native.
- Máy trạm phát triển đủ tài nguyên để chạy monorepo, Docker Compose, database cục bộ và các lệnh build/test.

### Yêu cầu về phần mềm

- Node.js và pnpm để quản lý monorepo.
- Turbo để orchestrate build/lint/test ở cấp repository.
- Docker/Docker Compose cho local development và packaging.
- PostgreSQL làm persistent database.
- Redis/Valkey-compatible service cho runtime state.
- GitHub Actions và GHCR cho CI/publish image.
- Render cho deployment image-backed service theo CD Guide.

Các biến môi trường triển khai quan trọng theo CD Guide gồm DATABASE_URL, BETTER_AUTH_SECRET, BETTER_AUTH_URL, CORS_ORIGIN, REDIS_HOST, REDIS_PORT, VNPAY_TMN_CODE, VNPAY_HASH_SECRET, VNPAY_URL, VNPAY_RETURN_URL, CLOUDINARY_CLOUD_NAME, CLOUDINARY_API_KEY, CLOUDINARY_API_SECRET và các biến mail/firebase tùy chọn.

## 4.2 Tổ chức thư mục của dự án

Repository hiện tại được tổ chức theo mô hình monorepo. Cấu trúc khái quát như sau:

UIT Food-Food-Order-and-Deliver-App/

├─ apps/

│  ├─ api/

│  │  ├─ src/

│  │  │  ├─ module/

│  │  │  │  ├─ admin-analytics/

│  │  │  │  ├─ auth/

│  │  │  │  ├─ image/

│  │  │  │  ├─ notification/

│  │  │  │  ├─ ordering/

│  │  │  │  ├─ payment/

│  │  │  │  ├─ promotion/

│  │  │  │  ├─ restaurant-catalog/

│  │  │  │  └─ review/

│  │  │  ├─ drizzle/

│  │  │  ├─ lib/

│  │  │  ├─ config/

│  │  │  ├─ observability/

│  │  │  └─ shared/

│  │  ├─ docs/

│  │  └─ test/

│  ├─ mobile/

│  │  ├─ src/app/

│  │  ├─ src/features/

│  │  ├─ src/lib/

│  │  └─ assets/

│  ├─ web/

│  │  ├─ src/app/pages/

│  │  ├─ src/features/

│  │  ├─ src/components/

│  │  └─ src/lib/

│  └─ admin/

│     ├─ src/app/pages/

│     ├─ src/features/

│     └─ src/components/

├─ docs/

├─ infra/

│  └─ render/

├─ tools/

├─ package.json

├─ pnpm-workspace.yaml

└─ turbo.json

Ý nghĩa cấu trúc:

- apps/api chứa backend chính và toàn bộ bounded contexts nghiệp vụ.
- apps/mobile là customer mobile app.
- apps/web là restaurant/partner portal.
- apps/admin là admin portal riêng.
- docs và apps/api/docs chứa tài liệu kiến trúc, vận hành, kiểm thử và final documents.
- infra/render chứa Terraform cho hạ tầng Render.
- tools chứa script hỗ trợ.

## 4.3 Kiểm thử chương trình

Kiểm thử của UIT Food được tổ chức xoay quanh rủi ro nghiệp vụ. Các luồng như authentication, cart, checkout, payment, order lifecycle, promotion, notification, review và observability cần được kiểm thử tự động vì lỗi ở các luồng này có thể tạo đơn trùng, sai tiền, sai trạng thái, mất thông báo hoặc giảm độ tin cậy vận hành.

### 4.3.1 Testing Strategy

#### Testing Pyramid

Chiến lược kiểm thử sử dụng testing pyramid gồm ba tầng chính:

- **Unit test**: kiểm thử service, handler, pricing engine, validator, utility, channel provider và logic chuyển trạng thái. Đây là tầng nhiều nhất vì chạy nhanh và phát hiện lỗi nghiệp vụ sớm.
- **Integration test**: kiểm thử API module, repository, database interaction, Redis interaction, provider adapter và luồng HTTP qua NestJS application.
- **End-to-end test**: kiểm thử các workflow lớn từ client/API perspective như cart, checkout, payment, order lifecycle, promotion, notification inbox, review và observability.

#### Testing Scope

***Bảng 4.1. Testing Scope***

| Nhóm kiểm thử | Phạm vi |
| --- | --- |
| Authentication | Session, role, test user middleware, protected endpoint và admin access |
| Restaurant Catalog | Restaurant CRUD, delivery zone, menu item, modifier và search |
| Ordering | Cart, checkout, order creation, lifecycle transition, order history, analytics, ACL snapshot |
| Payment | VNPay URL, IPN, timeout, payment state, refund-related event |
| Promotion | Promotion engine, coupon validation, reservation, checkout integration, rollback |
| Notification | In-app, push, email, preference, quiet hours, device token, delivery log, gateway |
| Review | Submit review, list restaurant reviews, one-review-per-order, moderation-related data |
| Observability | JSON logger, redaction, request context, route telemetry, config validation |
| DevOps | Lint, typecheck, audit, build, database sync, e2e trong CI |

### 4.3.2 Unit Testing

#### Framework

API sử dụng Jest, ts-jest và NestJS TestingModule. Unit test nằm trong apps/api/src với pattern *.spec.ts. Test được chạy bằng lệnh:

pnpm --filter=api test

Coverage có thể được tạo bằng:

pnpm --filter=api test:cov

#### Structure

Các nhóm unit test tiêu biểu:

***Bảng 4.2. Cấu trúc unit test tiêu biểu***

| Nhóm | File đại diện | Mục tiêu |
| --- | --- | --- |
| Config | src/config/env.schema.spec.ts | Kiểm tra biến môi trường, secret, URL và cấu hình fail-fast |
| Auth | src/module/auth/role.util.spec.ts | Kiểm tra role parsing và role matching |
| Cart | src/module/ordering/cart/cart.service.spec.ts | Kiểm tra single-restaurant cart, update quantity, modifier và clear cart |
| Place Order | src/module/ordering/order/commands/place-order.handler.spec.ts | Kiểm tra checkout, idempotency, snapshot, payment/promotion port |
| Lifecycle | src/module/ordering/order-lifecycle/\*/*.spec.ts | Kiểm tra state transition, timeout, optimistic locking và event handling |
| Payment | src/module/payment/\*\*/*.spec.ts | Kiểm tra VNPay service, payment service, process IPN, refund-related handler |
| Promotion | src/module/promotion/\*\*/*.spec.ts | Kiểm tra promotion pricing engine và promotion service |
| Notification | src/module/notification/\*\*/*.spec.ts | Kiểm tra channel dispatcher, push/email/in-app, quiet hours, cleanup task |
| Image | src/module/image/image.service.spec.ts | Kiểm tra image service và metadata handling |
| Observability | src/observability/*.spec.ts | Kiểm tra logger, redaction, request context, config và route telemetry |

#### Example Tests

Các ví dụ test quan trọng trong hệ thống:

- transitions.spec.ts kiểm tra các cạnh allowed/forbidden của order lifecycle.
- transition-order.handler.spec.ts kiểm tra quyền actor và optimistic update khi chuyển trạng thái.
- process-ipn.handler.spec.ts kiểm tra VNPay IPN, chữ ký, duplicate callback và trạng thái payment.
- promotion-pricing-engine.spec.ts kiểm tra giảm giá theo phần trăm, fixed amount, free delivery, reduced delivery và stacking rule.
- notification.service.spec.ts kiểm tra tạo notification, idempotency key, inbox và unread count.
- redaction.spec.ts kiểm tra việc loại bỏ token/secret khỏi log.

#### Coverage

Repository có cấu hình test:cov cho API nhưng chưa lưu báo cáo coverage cố định trong tài liệu cuối kỳ. Vì vậy, báo cáo không ghi một con số coverage tuyệt đối. Đánh giá chất lượng kiểm thử nên dựa vào phạm vi test suite hiện có và khả năng chạy lại bằng CI.

### 4.3.3 Integration Testing

#### API Integration

API integration test được hiện thực qua NestJS application factory và Supertest trong thư mục apps/api/test. E2E config nằm ở apps/api/test/jest-e2e.json, với setup tách riêng cho app, database và environment.

Các helper chính:

***Bảng 4.3. Helper phục vụ API integration và E2E test***

| Helper | Vai trò |
| --- | --- |
| test/setup/app-factory.ts | Khởi tạo NestJS application cho e2e test |
| test/setup/db-setup.ts | Chuẩn bị database test và cleanup dữ liệu |
| test/setup/env-setup.ts | Nạp biến môi trường test |
| test/helpers/auth.ts | Hỗ trợ xác thực request trong test |
| test/helpers/db.ts | Hỗ trợ thao tác database test |
| test/helpers/test-auth.ts | Hỗ trợ user/session giả lập |

#### Database Integration

Database integration tập trung vào Drizzle schema, repository và constraint:

- Unique constraint orders_cart_id_unique chống tạo trùng order từ cùng cart.
- Unique constraint payment_transactions_provider_txn_id_unique chống xử lý trùng VNPay transaction.
- Unique constraint coupon_codes_code_unique bảo đảm coupon code duy nhất.
- Unique constraint reviews_order_id_unique bảo đảm mỗi order chỉ có một review.
- Check constraint reviews_stars_check bảo đảm stars nằm trong 1 đến 5.
- Index notification, promotion, delivery zone và search phục vụ query thường dùng.

PostgreSQL và Redis được khởi động trong CI để các test API có thể kiểm tra hành vi gần runtime thật hơn thay vì chỉ mock hoàn toàn.

### 4.3.4 End-to-End Testing

E2E test được chạy bằng:

pnpm --filter=api test:e2e

Các test suite e2e hiện có trong apps/api/test/e2e gồm:

***Bảng 4.4. Các test suite end-to-end hiện có***

| Test suite | Phạm vi |
| --- | --- |
| acl.e2e-spec.ts | ACL snapshot và truy cập dữ liệu ordering snapshot |
| cart.e2e-spec.ts | Giỏ hàng, thêm/sửa/xóa item, modifier, single-restaurant rule |
| menu.e2e-spec.ts | Menu item và category APIs |
| modifiers.e2e-spec.ts | Modifier group và modifier option APIs |
| notification-inbox.e2e-spec.ts | Inbox, unread count, read/read-all |
| notification-n4.e2e-spec.ts | Notification channel và device token behavior |
| observability.e2e-spec.ts | Route telemetry và observability behavior |
| order.e2e-spec.ts | Place order và order detail |
| order-history.e2e-spec.ts | Customer/restaurant/shipper/admin order history |
| order-lifecycle.e2e-spec.ts | Confirm, preparing, ready, pickup, delivering, delivered, cancel, refund |
| payment.e2e-spec.ts | Payment API smoke flow ở cấp e2e root |
| payment-phase8.e2e-spec.ts | Payment lifecycle và VNPay-related flow |
| promotion-checkout.e2e-spec.ts | Áp dụng promotion trong checkout |
| promotion-pr1-pr2.e2e-spec.ts | Promotion CRUD, coupon và eligibility |
| restaurant.e2e-spec.ts | Restaurant APIs |
| review.e2e-spec.ts | Review submission và review listing |
| search.e2e-spec.ts | Search restaurant/menu |
| spec-e2e.e2e-spec.ts | Smoke test cho bootstrap API e2e |
| zones.e2e-spec.ts | Delivery zone APIs và delivery estimate |

Một workflow e2e tiêu biểu cho khách hàng:

Login

↓

Search Restaurant

↓

Open Restaurant Detail

↓

Add Item To Cart

↓

Apply Modifier

↓

Checkout

↓

VNPay or COD Payment

↓

Track Order Status

↓

Receive Notification

↓

Submit Review

Một workflow e2e tiêu biểu cho nhà hàng/shipper:

Restaurant Login

↓

Receive New Order

↓

Confirm Order

↓

Start Preparing

↓

Mark Ready For Pickup

↓

Shipper Claims Order

↓

Pickup

↓

Deliver

↓

Customer Sees Delivered Status

### 4.3.5 Non-functional Testing

#### Performance

Performance testing tập trung vào các endpoint đọc nhiều và luồng checkout. Các điểm cần đo gồm:

- Search restaurant/menu p95 response time.
- Cart mutation latency khi Redis hoạt động ổn định.
- Checkout p95 latency gồm đọc snapshot, tính phí, áp dụng promotion và ghi order.
- Notification emit latency từ order event đến inbox/WebSocket/push dispatch.
- Admin dashboard query latency khi số lượng order tăng.

Repository có kịch bản k6 ở tools/k6/realistic-user.js, cho phép mở rộng kiểm thử tải theo hành vi người dùng thực tế trong giai đoạn sau.

#### Reliability

Reliability testing tập trung vào các tình huống dễ gây sai dữ liệu:

- Retry checkout với cùng idempotency key không tạo order mới.
- Chuyển trạng thái sai thứ tự bị từ chối.
- Hai shipper đồng thời claim một order chỉ một người thành công.
- VNPay gửi duplicate IPN không tạo duplicate payment event.
- Promotion reservation được rollback khi checkout/payment thất bại.
- Notification idempotency key không tạo nhiều thông báo giống nhau khi event replay.

#### Security

Security testing gồm:

- Request thiếu session hoặc sai role bị từ chối ở endpoint protected.
- Payload DTO sai format bị ValidationPipe chặn.
- VNPay callback bị sửa chữ ký không làm thay đổi trạng thái payment/order.
- Log redaction loại bỏ token, secret, credential và dữ liệu nhạy cảm.
- pnpm audit --audit-level high chạy trong CI để chặn dependency risk nghiêm trọng.

#### Availability

Availability testing tập trung vào khả năng phục hồi khi provider hoặc connection suy giảm:

- Notification vẫn được lưu in-app khi push/email provider lỗi.
- Client có thể đọc inbox/unread count khi realtime connection mất.
- API fail-fast nếu thiếu cấu hình bắt buộc, tránh chạy production ở trạng thái nguy hiểm.
- Docker/Render runtime có health/startup behavior rõ ràng.

#### Observability

Observability testing gồm kiểm tra JSON logger, request context, route telemetry, redaction và cấu hình telemetry. Mục tiêu là bảo đảm lỗi trong payment/order/notification có đủ ngữ cảnh để điều tra mà không lộ dữ liệu nhạy cảm.

### 4.3.6 Kết quả kiểm thử chức năng

***Bảng 4.5. Kết quả kiểm thử chức năng***

| Nhóm chức năng | Kết quả hiện tại | Ghi chú |
| --- | --- | --- |
| Authentication | Đạt mức nền tảng | Better Auth, session và role utility đã có; cần mở rộng thêm test UI client |
| Restaurant Catalog | Đạt | Restaurant, menu, modifier, search và delivery zone có API/test |
| Cart & Checkout | Đạt | Cart Redis, single-restaurant rule, checkout và promotion/payment integration được test |
| Payment | Đạt một phần cao | VNPay/IPN/payment lifecycle có test; refund provider thực tế cần hoàn thiện thêm khi go-live |
| Order Lifecycle | Đạt | Transition map, service, handler, timeout và e2e lifecycle được phủ tốt |
| Promotion | Đạt | Promotion CRUD, coupon, pricing engine và checkout integration có test |
| Notification | Đạt | Inbox, preference, device token, channel dispatcher và provider behavior có test |
| Review | Đạt mức nền tảng | Backend/mobile flow đã có; phạm vi nghiệp vụ mở rộng cần moderation/AI sau |
| Admin/Analytics | Đạt một phần | Admin dashboard và admin analytics có triển khai; cần thêm e2e/UI test chuyên sâu |
| Web/Admin/Mobile UI | Đạt ở mức build/typecheck | Scripts test hiện tại chưa có test UI tự động thực sự cho web/admin/mobile |

### 4.3.7 Đánh giá kiểm thử

API là phần có test suite mạnh nhất của hệ thống, gồm unit test và e2e test cho các domain trọng yếu. Điều này phù hợp vì backend là nơi giữ invariant nghiệp vụ và dữ liệu bền vững. Web, admin và mobile hiện chủ yếu dựa vào typecheck, lint, build và kiểm thử thủ công; đây là điểm cần cải thiện trong giai đoạn sau bằng Playwright, React Testing Library hoặc Detox/Maestro cho mobile.

Chiến lược kiểm thử hiện tại đủ để bảo vệ các luồng lõi của đồ án, đặc biệt là cart, checkout, payment, order lifecycle, promotion, notification và review. Tuy nhiên, để đạt mức production cao hơn, hệ thống cần bổ sung load testing định kỳ, security regression suite, contract test giữa client/API và UI e2e cho các workflow chính.

# Chương 5. KẾT LUẬN VÀ HƯỚNG PHÁT TRIỂN

## 5.1 Kết luận

Đề tài UIT Food - Food Order Platform đã xây dựng được một nền tảng nhiều vai trò có cấu trúc kiến trúc rõ ràng, bao phủ các luồng nghiệp vụ cốt lõi của bài toán đặt và giao đồ ăn trực tuyến. Hệ thống thể hiện được sự kết hợp giữa phân tích nghiệp vụ, thiết kế kiến trúc, thiết kế dữ liệu, hiện thực hóa API, xây dựng giao diện và kiểm thử chương trình.

Mức độ đáp ứng mục tiêu đề tài:

- **BO-1:** Hệ thống đã hiện thực trục discovery → cart → checkout với customer mobile flow khá đầy đủ, tạo nền tảng để rút ngắn thời gian đặt món.
- **BO-2:** Restaurant portal và các năng lực menu/order handling hỗ trợ đối tác nhà hàng mở rộng kênh bán hàng số.
- **BO-3:** Luồng shipper, order lifecycle, realtime status visibility và atomic assignment tạo nền tảng để nâng tỷ lệ giao hàng thành công.
- **BO-4:** Thanh toán online qua VNPay đã được tích hợp trong Release 1; mục tiêu mở rộng tỷ lệ online payment tiếp tục phụ thuộc vào adoption và các payment provider bổ sung như MoMo.

Mức độ sẵn sàng cho các chỉ số thành công:

- **SM-1** và **SM-2** phụ thuộc vào dữ liệu vận hành thật sau triển khai, nhưng hệ thống đã có đầy đủ các capability cốt lõi để onboard khách hàng và nhà hàng.
- **SM-3** hiện cần hoàn thiện nhất quán năng lực review/rating để đo lường chất lượng dịch vụ sau giao hàng đầy đủ hơn.
- **SM-4** đã có cơ chế delivery zone, ETA estimate, order lifecycle và shipping flow, tạo nền tảng theo dõi performance giao hàng trong vùng phục vụ.

Từ góc độ học thuật và kỹ thuật, giá trị lớn nhất của UIT Food nằm ở việc hệ thống không chỉ được xây dựng ở mức tính năng, mà còn có cấu trúc kiến trúc, mô hình dữ liệu, luồng nghiệp vụ và chiến lược kiểm thử đủ rõ để tiếp tục phát triển trong các giai đoạn sau.

## 5.2 Hướng phát triển

Các hướng phát triển tiếp theo gồm:

1. **AI Review Analysis**: mở rộng từ review text/rating hiện có sang các bài toán phân tích cảm xúc, aspect extraction và explanation generation.
2. **Multimodal Quality Assessment**: tích hợp đề xuất ConvNeXt + XLM-R + Fusion + XAI + AI Agent như một dịch vụ AI độc lập để đánh giá chất lượng sản phẩm hoặc đánh giá nội dung review nâng cao.
3. **Loyalty Program**: bổ sung điểm thưởng, voucher tích lũy và cơ chế giữ chân người dùng ở Release 3.
4. **Predictive ETA**: nâng ETA hiện tại từ rule-based estimation lên mô hình dự đoán theo lịch sử vận hành, tình trạng nhà hàng và mật độ giao hàng.
5. **Recommendation Engine**: gợi ý nhà hàng, món ăn và khuyến mãi theo lịch sử đơn và hành vi người dùng.
6. **Payment Expansion**: bổ sung MoMo và các ví điện tử khác để đa dạng hóa lựa chọn thanh toán.
7. **Full Realtime Tracking**: hoàn thiện live GPS tracking và multi-instance realtime correctness thông qua Redis adapter hoặc chiến lược websocket scaling phù hợp.
8. **Operational Analytics**: mở rộng dashboard quản trị, export và monitoring sang heatmap, bottleneck diagnostics, fraud detection và analytics chuyên sâu.

# Chương 6. TÀI LIỆU THAM KHẢO

\[1] NestJS Team, "NestJS Documentation". Available:[https://docs.nestjs.com/](https://docs.nestjs.com/)[https://docs.nestjs.com](https://docs.nestjs.com/)

\[2] PostgreSQL Global Development Group, "PostgreSQL Documentation". Available:[https://www.postgresql.org/docs](https://www.postgresql.org/docs)[https://www.postgresql.org/docs](https://www.postgresql.org/docs)

\[3] Redis Ltd., "Redis Documentation". Available:[https://redis.io/docs](https://redis.io/docs)[https://redis.io/docs](https://redis.io/docs)

\[4] Drizzle Team, "Drizzle ORM Documentation". Available:[https://orm.drizzle.team/](https://orm.drizzle.team/)[https://orm.drizzle.team](https://orm.drizzle.team/)

\[5] Better Auth Team, "Better Auth Documentation". Available:[https://www.better-auth.com/docs](https://www.better-auth.com/docs)[https://www.better-auth.com/docs](https://www.better-auth.com/docs)

\[6] React Team, "React Documentation". Available:[https://react.dev/](https://react.dev/)[https://react.dev](https://react.dev/)

\[7] Vite Team, "Vite Documentation". Available:[https://vitejs.dev/](https://vitejs.dev/)[https://vitejs.dev](https://vitejs.dev/)

\[8] Expo Team, "Expo Documentation". Available:[https://docs.expo.dev/](https://docs.expo.dev/)[https://docs.expo.dev](https://docs.expo.dev/)

\[9] React Native Team, "React Native Documentation". Available:[https://reactnative.dev/](https://reactnative.dev/)[https://reactnative.dev](https://reactnative.dev/)

\[10] Cloudinary Ltd., "Cloudinary Documentation". Available:[https://cloudinary.com/documentation](https://cloudinary.com/documentation)[https://cloudinary.com/documentation](https://cloudinary.com/documentation)

\[11] Firebase Team, "Firebase Cloud Messaging Documentation". Available:[https://firebase.google.com/docs/cloud-messaging](https://firebase.google.com/docs/cloud-messaging)[https://firebase.google.com/docs/cloud-messaging](https://firebase.google.com/docs/cloud-messaging)

\[12] VNPAY, "VNPAY Payment Gateway Documentation". Available:[https://sandbox.vnpayment.vn/apis/docs](https://sandbox.vnpayment.vn/apis/docs)[https://sandbox.vnpayment.vn/apis/docs](https://sandbox.vnpayment.vn/apis/docs)

\[13] OpenTelemetry Authors, "OpenTelemetry Documentation". Available:[https://opentelemetry.io/docs](https://opentelemetry.io/docs)[https://opentelemetry.io/docs](https://opentelemetry.io/docs)

\[14] Grafana Labs, "Grafana Faro Documentation". Available:[https://grafana.com/docs/grafana-cloud/monitor-applications/frontend-observability](https://grafana.com/docs/grafana-cloud/monitor-applications/frontend-observability)[https://grafana.com/docs/grafana-cloud/monitor-applications/frontend-observability](https://grafana.com/docs/grafana-cloud/monitor-applications/frontend-observability)

\[15] Sentry Team, "Sentry Documentation". Available:[https://docs.sentry.io/](https://docs.sentry.io/)[https://docs.sentry.io](https://docs.sentry.io/)

\[16] PostHog Team, "PostHog Documentation". Available:[https://posthog.com/docs](https://posthog.com/docs)[https://posthog.com/docs](https://posthog.com/docs)

\[17] Docker Inc., "Docker Documentation". Available:[https://docs.docker.com/](https://docs.docker.com/)[https://docs.docker.com](https://docs.docker.com/)

\[18] GitHub, "GitHub Actions Documentation". Available:[https://docs.github.com/actions](https://docs.github.com/actions)[https://docs.github.com/actions](https://docs.github.com/actions)

\[19] GitHub, "GitHub Container Registry (GHCR) Documentation". Available:[https://docs.github.com/packages/working-with-a-github-packages-registry/working-with-the-container-registry](https://docs.github.com/packages/working-with-a-github-packages-registry/working-with-the-container-registry)[https://docs.github.com/packages/working-with-a-github-packages-registry/working-with-the-container-registry](https://docs.github.com/packages/working-with-a-github-packages-registry/working-with-the-container-registry)

\[20] Render, "Render Documentation". Available:[https://render.com/docs](https://render.com/docs)[https://render.com/docs](https://render.com/docs)

\[21] HashiCorp, "Terraform Documentation". Available:[https://developer.hashicorp.com/terraform/docs](https://developer.hashicorp.com/terraform/docs)[https://developer.hashicorp.com/terraform/docs](https://developer.hashicorp.com/terraform/docs)

\[22] Jest Team, "Jest Documentation". Available:[https://jestjs.io/docs](https://jestjs.io/docs)[https://jestjs.io/docs](https://jestjs.io/docs)

\[23] OpenAPI Initiative, "OpenAPI Specification". Available:[https://spec.openapis.org/oas/latest.html](https://spec.openapis.org/oas/latest.html)[https://spec.openapis.org/oas/latest.html](https://spec.openapis.org/oas/latest.html)

\[24] Martin Fowler, "Patterns of Enterprise Application Architecture". Addison-Wesley, 2002.

\[25] Eric Evans, "Domain-Driven Design: Tackling Complexity in the Heart of Software". Addison-Wesley, 2003.

\[26] Bass, Clements, Kazman, "Software Architecture in Practice", 4th Edition. Addison-Wesley, 2021.
