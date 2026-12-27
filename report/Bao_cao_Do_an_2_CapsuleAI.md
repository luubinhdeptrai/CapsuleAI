**ĐẠI HỌC QUỐC GIA TP. HỒ CHÍ MINH**

**TRƯỜNG ĐẠI HỌC CÔNG NGHỆ THÔNG TIN**

**KHOA CÔNG NGHỆ PHẦN MỀM**

---

**ĐỒ ÁN 2**

**CAPSULEAI – HỆ THỐNG QUẢN LÝ TỦ ĐỒ VÀ GỢI Ý PHỐI ĐỒ THÔNG MINH ỨNG DỤNG TRÍ TUỆ NHÂN TẠO**

| Thành phần | Thông tin |
| --- | --- |
| **Giảng viên hướng dẫn** | Nguyễn Thị Xuân Hương |
| **Sinh viên thực hiện 1** | Lưu Bình |
| **Mã sinh viên 1** | 23520156 |
| **Sinh viên thực hiện 2** | Nguyễn Đại Trường Danh |
| **Mã sinh viên 2** | 23520242 |

**TP. Hồ Chí Minh, 2026**

---

# LỜI CẢM ƠN

Nhóm thực hiện xin trân trọng cảm ơn cô Nguyễn Thị Xuân Hương, giảng viên hướng dẫn Đồ án 2. Sự hướng dẫn của cô giúp nhóm xác định rõ vấn đề cần giải quyết, xem xét mối liên hệ giữa yêu cầu của người sử dụng với các quyết định thiết kế và trình bày cơ sở đánh giá sản phẩm một cách có hệ thống.

Nhóm xin cảm ơn quý thầy cô Khoa Công nghệ Phần mềm, Trường Đại học Công nghệ Thông tin, Đại học Quốc gia TP. Hồ Chí Minh đã trang bị kiến thức về phân tích yêu cầu, thiết kế kiến trúc, quản lý dữ liệu và kiểm thử phần mềm. Nhóm cũng xin gửi lời cảm ơn đến gia đình và bạn bè đã động viên, hỗ trợ trong quá trình thực hiện đề tài.

Nhóm thực hiện xin trân trọng cảm ơn.

# MỤC LỤC

- [Chương 1. TỔNG QUAN ĐỀ TÀI](#sec-1)
    - [1.1 Động lực nghiên cứu và lý do chọn đề tài](#sec-1-1)
    - [1.2 Khảo sát hiện trạng](#sec-1-2)
    - [1.3 Đối tượng và phạm vi nghiên cứu](#sec-1-3)
        - [1.3.1 Đối tượng](#sec-1-3-1)
        - [1.3.2 Phạm vi](#sec-1-3-2)
    - [1.4 Mục tiêu đề tài](#sec-1-4)
        - [1.4.1 Business Objectives](#sec-1-4-1)
        - [1.4.2 Success Metrics](#sec-1-4-2)
    - [1.5 Yêu cầu chức năng hệ thống](#sec-1-5)
        - [1.5.1 Người dùng và quyền truy cập](#sec-1-5-1)
        - [1.5.2 Chủ tủ đồ và quyết định cá nhân](#sec-1-5-2)
        - [1.5.3 Người xem, người chia sẻ và nguồn bổ trợ](#sec-1-5-3)
    - [1.6 Yêu cầu dữ liệu](#sec-1-6)
        - [1.6.1 Hồ sơ trang phục và từ vựng kiểm soát](#sec-1-6-1)
        - [1.6.2 Nguồn gốc, quyền đọc và vòng đời](#sec-1-6-2)
    - [1.7 Yêu cầu giao diện, phần cứng, phần mềm](#sec-1-7)
    - [1.8 Yêu cầu phi chức năng](#sec-1-8)
- [Chương 2. CƠ SỞ LÝ THUYẾT](#sec-2)
    - [2.1 Các ngôn ngữ lập trình và công cụ sử dụng](#sec-2-1)
        - [2.1.1 Java 21 và Spring Boot 4.1.1](#sec-2-1-1)
        - [2.1.2 Spring Security, JWT và quản lý phiên](#sec-2-1-2)
        - [2.1.3 Spring JDBC và JdbcClient](#sec-2-1-3)
        - [2.1.4 PostgreSQL và Flyway](#sec-2-1-4)
        - [2.1.5 Amazon Simple Storage Service](#sec-2-1-5)
        - [2.1.6 Thư giao dịch qua SMTP](#sec-2-1-6)
        - [2.1.7 Open-Meteo và dữ liệu môi trường](#sec-2-1-7)
        - [2.1.8 REST và OpenAPI](#sec-2-1-8)
        - [2.1.9 TypeScript, React Native và Expo](#sec-2-1-9)
        - [2.1.10 Expo Router](#sec-2-1-10)
        - [2.1.11 TanStack Query và Zustand](#sec-2-1-11)
        - [2.1.12 Zod và Uniwind](#sec-2-1-12)
        - [2.1.13 Maven và bộ công cụ kiểm thử](#sec-2-1-13)
        - [2.1.14 Docker, GitHub Actions và GHCR](#sec-2-1-14)
    - [2.2 Các mô hình AI áp dụng](#sec-2-2)
- [Chương 3. PHÂN TÍCH VÀ THIẾT KẾ HỆ THỐNG](#sec-3)
    - [3.1 Kiến trúc hệ thống](#sec-3-1)
        - [3.1.1 Logical View](#sec-3-1-1)
        - [3.1.2 Runtime View](#sec-3-1-2)
            - [3.1.2.1 Đăng nhập và luân chuyển phiên](#sec-3-1-2-1)
            - [3.1.2.2 Thêm món có ảnh hoặc nhập tay](#sec-3-1-2-2)
            - [3.1.2.3 Xác nhận từng mục trong lô](#sec-3-1-2-3)
            - [3.1.2.4 Chọn bộ và ghi nhận mặc](#sec-3-1-2-4)
            - [3.1.2.5 Đánh giá tác dụng của một món dự định mua](#sec-3-1-2-5)
        - [3.1.3 Implementation View](#sec-3-1-3)
        - [3.1.4 Deployment View](#sec-3-1-4)
        - [3.1.5 Architectural Decisions](#sec-3-1-5)
            - [3.1.5.1 ADA-001 — Tổ chức lõi nghiệp vụ](#sec-3-1-5-1)
            - [3.1.5.2 ADA-002 — Nền tảng chạy nghiệp vụ](#sec-3-1-5-2)
            - [3.1.5.3 ADA-003 — Nơi lưu trạng thái chính](#sec-3-1-5-3)
            - [3.1.5.4 ADA-004 — Biên xử lý hình ảnh](#sec-3-1-5-4)
            - [3.1.5.5 ADA-005 — Hình thức nhận kết quả hỗ trợ](#sec-3-1-5-5)
            - [3.1.5.6 ADA-006 — Cách kết nối dịch vụ ngoài](#sec-3-1-5-6)
            - [3.1.5.7 ADA-007 — Lưu trữ và phân phối ảnh](#sec-3-1-5-7)
            - [3.1.5.8 ADA-008 — Thẩm quyền của phiên và khôi phục](#sec-3-1-5-8)
            - [3.1.5.9 ADA-009 — Chống lặp thao tác logic](#sec-3-1-5-9)
            - [3.1.5.10 ADA-010 — Thời điểm tính lời khuyên](#sec-3-1-5-10)
            - [3.1.5.11 ADA-011 — Chiến lược lưu đệm](#sec-3-1-5-11)
            - [3.1.5.12 ADA-012 — Điều phối tác vụ nền](#sec-3-1-5-12)
            - [3.1.5.13 ADA-013 — Bố trí tài nguyên thực thi](#sec-3-1-5-13)
            - [3.1.5.14 ADA-014 — Khả năng quan sát](#sec-3-1-5-14)
            - [3.1.5.15 ADA-015 — Kiến trúc bên trong mô-đun](#sec-3-1-5-15)
            - [3.1.5.16 ADA-016 — Quyền sở hữu dữ liệu](#sec-3-1-5-16)
            - [3.1.5.17 ADA-017 — Giao tiếp giữa các ngữ cảnh](#sec-3-1-5-17)
            - [3.1.5.18 ADA-018 — Cô lập mô hình và chuyển đổi ngữ nghĩa](#sec-3-1-5-18)
            - [3.1.5.19 Quy tắc sở hữu dữ liệu và quyết định cụ thể hóa](#sec-3-1-5-19)
        - [3.1.6 Observability & Operational Monitoring](#sec-3-1-6)
        - [3.1.7 Maintainability & Extensibility](#sec-3-1-7)
        - [3.1.8 Evolutionary Readiness](#sec-3-1-8)
        - [3.1.9 Design Patterns Applied in the System](#sec-3-1-9)
        - [3.1.10 Architectural Traceability Matrix](#sec-3-1-10)
    - [3.2 Thiết kế Use Case](#sec-3-2)
        - [3.2.1 Sơ đồ Use Case](#sec-3-2-1)
        - [3.2.2 Danh sách Use Case Domain](#sec-3-2-2)
        - [3.2.3 Đặc tả chi tiết Use Case Domain](#sec-3-2-3)
            - [3.2.3.1 Account & Onboarding](#sec-3-2-3-1)
                - [3.2.3.1.1 UC-001 – Đăng ký tài khoản](#uc-001)
                - [3.2.3.1.2 UC-002 – Đăng nhập](#uc-002)
                - [3.2.3.1.3 UC-003 – Đăng xuất](#uc-003)
                - [3.2.3.1.4 UC-004 – Đặt lại mật khẩu](#uc-004)
                - [3.2.3.1.5 UC-005 – Cập nhật hồ sơ cá nhân hóa](#uc-005)
                - [3.2.3.1.6 UC-006 – Chọn vị trí và bối cảnh thời tiết](#uc-006)
            - [3.2.3.2 Digital Wardrobe](#sec-3-2-3-2)
                - [3.2.3.2.1 UC-007 – Thêm trang phục](#uc-007)
                - [3.2.3.2.2 UC-008 – Xem và tìm trong tủ đồ](#uc-008)
                - [3.2.3.2.3 UC-009 – Sửa thông tin và gắn ảnh trang phục](#uc-009)
                - [3.2.3.2.4 UC-010 – Gỡ trang phục khỏi tủ](#uc-010)
            - [3.2.3.3 Outfit Recommendation & Personalization](#sec-3-2-3-3)
                - [3.2.3.3.1 UC-011 – Nhận gợi ý phối đồ](#uc-011)
                - [3.2.3.3.2 UC-012 – Đổi một vị trí trong bộ](#uc-012)
                - [3.2.3.3.3 UC-013 – Phản hồi về bộ hoặc bài chia sẻ](#uc-013)
                - [3.2.3.3.4 UC-014 – Ghi nhận lần mặc](#uc-014)
            - [3.2.3.4 Wear History](#sec-3-2-3-4)
                - [3.2.3.4.1 UC-015 – Xem lịch sử mặc](#uc-015)
                - [3.2.3.4.2 UC-016 – Hiệu chỉnh một lần mặc](#uc-016)
                - [3.2.3.4.3 UC-017 – Gỡ một lần mặc](#uc-017)
            - [3.2.3.5 Wardrobe Intelligence](#sec-3-2-3-5)
                - [3.2.3.5.1 UC-018 – Xem mức khai thác tủ đồ](#uc-018)
                - [3.2.3.5.2 UC-019 – Xem mức bao phủ nhu cầu](#uc-019)
                - [3.2.3.5.3 UC-020 – Xác định khoảng trống tủ đồ](#uc-020)
            - [3.2.3.6 Strategic Shopping](#sec-3-2-3-6)
                - [3.2.3.6.1 UC-021 – Xem gợi ý mua sắm](#uc-021)
                - [3.2.3.6.2 UC-022 – Đánh giá một món ứng viên](#uc-022)
                - [3.2.3.6.3 UC-023 – Mở liên kết mua bên ngoài](#uc-023)
            - [3.2.3.7 Outfit Inspiration and Assisted Decisions](#sec-3-2-3-7)
                - [3.2.3.7.1 UC-024 – Xem và tương tác với cảm hứng cộng đồng](#uc-024)
                - [3.2.3.7.2 UC-025 – Chia sẻ có chọn lọc một bộ đồ](#uc-025)
                - [3.2.3.7.3 UC-026 – Sao chép bộ thành bản nháp riêng](#uc-026)
                - [3.2.3.7.4 UC-027 – Trao đổi với trợ lý phối đồ](#uc-027)
                - [3.2.3.7.5 UC-028 – Xem thử trên người mẫu chung](#uc-028)
                - [3.2.3.7.6 UC-029 – Tìm trong danh mục nội bộ](#uc-029)
                - [3.2.3.7.7 UC-030 – Xác nhận mặt hàng danh mục vào tủ](#uc-030)
                - [3.2.3.7.8 UC-031 – Duyệt và xác nhận nhiều trang phục](#uc-031)
    - [3.3 Thiết kế CSDL](#sec-3-3)
        - [3.3.1 Data View](#sec-3-3-1)
        - [3.3.2 Identity Data Model](#sec-3-3-2)
            - [3.3.2.1 Mô tả BC](#sec-3-3-2-1)
            - [3.3.2.2 Danh sách bảng](#sec-3-3-2-2)
            - [3.3.2.3 Data Dictionary](#sec-3-3-2-3)
            - [3.3.2.4 Quan hệ](#sec-3-3-2-4)
            - [3.3.2.5 Ý nghĩa nghiệp vụ](#sec-3-3-2-5)
        - [3.3.3 Personal Context Data Model](#sec-3-3-3)
            - [3.3.3.1 Mô tả BC](#sec-3-3-3-1)
            - [3.3.3.2 Danh sách bảng](#sec-3-3-3-2)
            - [3.3.3.3 Data Dictionary](#sec-3-3-3-3)
            - [3.3.3.4 Quan hệ](#sec-3-3-3-4)
            - [3.3.3.5 Ý nghĩa nghiệp vụ](#sec-3-3-3-5)
        - [3.3.4 Wardrobe Data Model](#sec-3-3-4)
            - [3.3.4.1 Mô tả BC](#sec-3-3-4-1)
            - [3.3.4.2 Danh sách bảng](#sec-3-3-4-2)
            - [3.3.4.3 Data Dictionary](#sec-3-3-4-3)
            - [3.3.4.4 Quan hệ](#sec-3-3-4-4)
            - [3.3.4.5 Ý nghĩa nghiệp vụ](#sec-3-3-4-5)
        - [3.3.5 Outfit Advice and Use Data Model](#sec-3-3-5)
            - [3.3.5.1 Mô tả BC](#sec-3-3-5-1)
            - [3.3.5.2 Danh sách bảng](#sec-3-3-5-2)
            - [3.3.5.3 Data Dictionary](#sec-3-3-5-3)
            - [3.3.5.4 Quan hệ](#sec-3-3-5-4)
            - [3.3.5.5 Ý nghĩa nghiệp vụ](#sec-3-3-5-5)
        - [3.3.6 Wardrobe Intelligence Data Model](#sec-3-3-6)
            - [3.3.6.1 Mô tả BC](#sec-3-3-6-1)
            - [3.3.6.2 Danh sách bảng](#sec-3-3-6-2)
            - [3.3.6.3 Data Dictionary](#sec-3-3-6-3)
            - [3.3.6.4 Quan hệ](#sec-3-3-6-4)
            - [3.3.6.5 Ý nghĩa nghiệp vụ](#sec-3-3-6-5)
        - [3.3.7 Product Measurement Data Model](#sec-3-3-7)
            - [3.3.7.1 Mô tả BC](#sec-3-3-7-1)
            - [3.3.7.2 Danh sách bảng](#sec-3-3-7-2)
            - [3.3.7.3 Data Dictionary](#sec-3-3-7-3)
            - [3.3.7.4 Quan hệ](#sec-3-3-7-4)
            - [3.3.7.5 Ý nghĩa nghiệp vụ](#sec-3-3-7-5)
    - [3.4 Thiết kế giao diện](#sec-3-4)
        - [3.4.1 Danh sách giao diện](#sec-3-4-1)
        - [3.4.2 Chi tiết giao diện](#sec-3-4-2)
            - [3.4.2.1 M01 – Đăng nhập](#screen-m01)
            - [3.4.2.2 M02 – Đăng ký](#screen-m02)
            - [3.4.2.3 M03 – Khôi phục mật khẩu](#screen-m03)
            - [3.4.2.4 M04 – Trang chủ](#screen-m04)
            - [3.4.2.5 M05 – Thao tác nhanh](#screen-m05)
            - [3.4.2.6 M06 – Tủ đồ](#screen-m06)
            - [3.4.2.7 M07 – Điều kiện lọc](#screen-m07)
            - [3.4.2.8 M08 – Chọn màu](#screen-m08)
            - [3.4.2.9 M09 – Chi tiết trang phục](#screen-m09)
            - [3.4.2.10 M10 – Sửa hồ sơ món](#screen-m10)
            - [3.4.2.11 M11 – Gỡ trang phục](#screen-m11)
            - [3.4.2.12 M12 – Chọn cách thêm](#screen-m12)
            - [3.4.2.13 M13 – Xác nhận món riêng](#screen-m13)
            - [3.4.2.14 M14 – Hàng đợi ảnh](#screen-m14)
            - [3.4.2.15 M15 – Duyệt từng mục nhập](#screen-m15)
            - [3.4.2.16 M16 – Tìm trong danh mục](#screen-m16)
            - [3.4.2.17 M17 – Xem trước mặt hàng](#screen-m17)
            - [3.4.2.18 M18 – Duyệt bộ phối](#screen-m18)
            - [3.4.2.19 M19 – Đổi một món theo dịp](#screen-m19)
            - [3.4.2.20 M20 – Tạo bộ trên hình mẫu](#screen-m20)
            - [3.4.2.21 M21 – Chọn món và sắp lớp](#screen-m21)
            - [3.4.2.22 M22 – Lưu bộ và xác nhận mặc](#screen-m22)
            - [3.4.2.23 M23 – Xác nhận chia sẻ](#screen-m23)
            - [3.4.2.24 M24 – Lưu và sao chép cảm hứng](#screen-m24)
            - [3.4.2.25 M25 – Trợ lý phối đồ](#screen-m25)
            - [3.4.2.26 M26 – Xem thử bộ](#screen-m26)
            - [3.4.2.27 M27 – Hồ sơ và lịch sử](#screen-m27)
            - [3.4.2.28 M28 – Cài đặt](#screen-m28)
            - [3.4.2.29 M29 – Phong cách và nhu cầu](#screen-m29)
            - [3.4.2.30 M30 – Vị trí và thời tiết](#screen-m30)
            - [3.4.2.31 M31 – Sửa lần mặc](#screen-m31)
            - [3.4.2.32 M32 – Kết thúc phiên](#screen-m32)
            - [3.4.2.33 M33 – Tổng hợp phân tích](#screen-m33)
            - [3.4.2.34 M34 – Giải thích chỉ báo](#screen-m34)
            - [3.4.2.35 M35 – Độ bao phủ](#screen-m35)
            - [3.4.2.36 M36 – Tỷ lệ món được sử dụng](#screen-m36)
            - [3.4.2.37 M37 – Ước lượng giá trị mặc lại](#screen-m37)
            - [3.4.2.38 M38 – Khả năng phối hợp](#screen-m38)
            - [3.4.2.39 M39 – Cơ cấu phong cách](#screen-m39)
            - [3.4.2.40 M40 – Mức luân phiên](#screen-m40)
            - [3.4.2.41 M41 – Món được phối nhiều](#screen-m41)
            - [3.4.2.42 M42 – Món có thể mặc lại](#screen-m42)
            - [3.4.2.43 M43 – Đặc trưng tủ đồ](#screen-m43)
            - [3.4.2.44 M44 – Gợi ý bổ sung](#screen-m44)
            - [3.4.2.45 M45 – Chi tiết khoảng trống](#screen-m45)
            - [3.4.2.46 M46 – Điều hướng mua sắm](#screen-m46)
            - [3.4.2.47 M47 – Đường dẫn không hợp lệ](#screen-m47)
- [Chương 4. XÂY DỰNG ỨNG DỤNG VÀ KIỂM THỬ CHƯƠNG TRÌNH](#sec-4)
    - [4.1 Yêu cầu phần cứng và phần mềm](#sec-4-1)
    - [4.2 Tổ chức thư mục của dự án](#sec-4-2)
        - [4.2.1 Cấu trúc kho dự án](#sec-4-2-1)
        - [4.2.2 Cấu trúc ứng dụng máy chủ](#sec-4-2-2)
        - [4.2.3 Cấu trúc ứng dụng di động](#sec-4-2-3)
        - [4.2.4 Truy vết thao tác tìm trang phục](#sec-4-2-4)
    - [4.3 Kiểm thử chương trình](#sec-4-3)
        - [4.3.1 Testing Strategy](#sec-4-3-1)
            - [4.3.1.1 Testing Pyramid](#sec-4-3-1-1)
            - [4.3.1.2 Testing Scope](#sec-4-3-1-2)
        - [4.3.2 Unit Testing](#sec-4-3-2)
            - [4.3.2.1 Framework](#sec-4-3-2-1)
            - [4.3.2.2 Structure](#sec-4-3-2-2)
            - [4.3.2.3 Example Tests](#sec-4-3-2-3)
            - [4.3.2.4 Coverage](#sec-4-3-2-4)
        - [4.3.3 Integration Testing](#sec-4-3-3)
            - [4.3.3.1 Hợp đồng API, xác thực và phân quyền](#sec-4-3-3-1)
            - [4.3.3.2 Tích hợp dữ liệu và giao dịch](#sec-4-3-3-2)
            - [4.3.3.3 Phụ thuộc bên ngoài](#sec-4-3-3-3)
        - [4.3.4 End-to-End Testing](#sec-4-3-4)
        - [4.3.5 Non-functional Testing](#sec-4-3-5)
        - [4.3.6 Kết quả kiểm thử chức năng](#sec-4-3-6)
            - [4.3.6.1 Account & Onboarding](#sec-4-3-6-1)
            - [4.3.6.2 Digital Wardrobe](#sec-4-3-6-2)
            - [4.3.6.3 Outfit Recommendation & Personalization](#sec-4-3-6-3)
            - [4.3.6.4 Wear History](#sec-4-3-6-4)
            - [4.3.6.5 Wardrobe Intelligence](#sec-4-3-6-5)
            - [4.3.6.6 Strategic Shopping](#sec-4-3-6-6)
            - [4.3.6.7 Outfit Inspiration and Assisted Decisions](#sec-4-3-6-7)
        - [4.3.7 Đánh giá kiểm thử](#sec-4-3-7)
- [Chương 5. KẾT LUẬN VÀ HƯỚNG PHÁT TRIỂN](#sec-5)
    - [5.1 Kết luận](#sec-5-1)
    - [5.2 Hướng phát triển](#sec-5-2)
- [Chương 6. TÀI LIỆU THAM KHẢO](#sec-6)

# DANH MỤC HÌNH

- [Hình 3.1. Phạm vi hệ thống và trách nhiệm của các mô-đun](#fig-3-01)
- [Hình 3.2. Tương tác khi đăng nhập và luân chuyển phiên](#fig-3-02)
- [Hình 3.3. Tương tác khi thêm món có ảnh hoặc nhập tay](#fig-3-03)
- [Hình 3.4. Tương tác khi xác nhận từng mục trong lô](#fig-3-04)
- [Hình 3.5. Tương tác khi chọn bộ và ghi nhận mặc](#fig-3-05)
- [Hình 3.6. Tương tác khi đánh giá tác dụng của một món dự định mua](#fig-3-06)
- [Hình 3.7. Phụ thuộc mã nguồn và vị trí các cổng giao tiếp](#fig-3-07)
- [Hình 3.8. Các vùng triển khai và kênh phân phối phiên bản](#fig-3-08)
- [Hình 3.9. Tổng quan các nhóm Use Case và tác nhân của CapsuleAI](#fig-3-09)
- [Hình 3.10. Sơ đồ Use Case nhóm Account & Onboarding](#fig-3-10)
- [Hình 3.11. Sơ đồ Use Case nhóm Digital Wardrobe](#fig-3-11)
- [Hình 3.12. Sơ đồ Use Case nhóm Outfit Recommendation & Personalization](#fig-3-12)
- [Hình 3.13. Sơ đồ Use Case nhóm Wear History](#fig-3-13)
- [Hình 3.14. Sơ đồ Use Case nhóm Wardrobe Intelligence](#fig-3-14)
- [Hình 3.15. Sơ đồ Use Case nhóm Strategic Shopping](#fig-3-15)
- [Hình 3.16. Sơ đồ Use Case nhóm Outfit Inspiration and Assisted Decisions](#fig-3-16)
- [Hình 3.17. Sơ đồ hoạt động UC-001 – Đăng ký tài khoản](#fig-3-17)
- [Hình 3.18. Sơ đồ tuần tự UC-001 – Đăng ký tài khoản](#fig-3-18)
- [Hình 3.19. Sơ đồ hoạt động UC-002 – Đăng nhập](#fig-3-19)
- [Hình 3.20. Sơ đồ tuần tự UC-002 – Đăng nhập](#fig-3-20)
- [Hình 3.21. Sơ đồ hoạt động UC-003 – Đăng xuất](#fig-3-21)
- [Hình 3.22. Sơ đồ tuần tự UC-003 – Đăng xuất](#fig-3-22)
- [Hình 3.23. Sơ đồ hoạt động UC-004 – Đặt lại mật khẩu](#fig-3-23)
- [Hình 3.24. Sơ đồ tuần tự UC-004 – Đặt lại mật khẩu](#fig-3-24)
- [Hình 3.25. Sơ đồ hoạt động UC-005 – Cập nhật hồ sơ cá nhân hóa](#fig-3-25)
- [Hình 3.26. Sơ đồ tuần tự UC-005 – Cập nhật hồ sơ cá nhân hóa](#fig-3-26)
- [Hình 3.27. Sơ đồ hoạt động UC-006 – Chọn vị trí và bối cảnh thời tiết](#fig-3-27)
- [Hình 3.28. Sơ đồ tuần tự UC-006 – Chọn vị trí và bối cảnh thời tiết](#fig-3-28)
- [Hình 3.29. Sơ đồ hoạt động UC-007 – Thêm trang phục](#fig-3-29)
- [Hình 3.30. Sơ đồ tuần tự UC-007 – Thêm trang phục](#fig-3-30)
- [Hình 3.31. Sơ đồ hoạt động UC-008 – Xem và tìm trong tủ đồ](#fig-3-31)
- [Hình 3.32. Sơ đồ tuần tự UC-008 – Xem và tìm trong tủ đồ](#fig-3-32)
- [Hình 3.33. Sơ đồ hoạt động UC-009 – Sửa thông tin và gắn ảnh trang phục](#fig-3-33)
- [Hình 3.34. Sơ đồ tuần tự UC-009 – Sửa thông tin và gắn ảnh trang phục](#fig-3-34)
- [Hình 3.35. Sơ đồ hoạt động UC-010 – Gỡ trang phục khỏi tủ](#fig-3-35)
- [Hình 3.36. Sơ đồ tuần tự UC-010 – Gỡ trang phục khỏi tủ](#fig-3-36)
- [Hình 3.37. Sơ đồ hoạt động UC-011 – Nhận gợi ý phối đồ](#fig-3-37)
- [Hình 3.38. Sơ đồ tuần tự UC-011 – Nhận gợi ý phối đồ](#fig-3-38)
- [Hình 3.39. Sơ đồ hoạt động UC-012 – Đổi một vị trí trong bộ](#fig-3-39)
- [Hình 3.40. Sơ đồ tuần tự UC-012 – Đổi một vị trí trong bộ](#fig-3-40)
- [Hình 3.41. Sơ đồ hoạt động UC-013 – Phản hồi về bộ hoặc bài chia sẻ](#fig-3-41)
- [Hình 3.42. Sơ đồ tuần tự UC-013 – Phản hồi về bộ hoặc bài chia sẻ](#fig-3-42)
- [Hình 3.43. Sơ đồ hoạt động UC-014 – Ghi nhận lần mặc](#fig-3-43)
- [Hình 3.44. Sơ đồ tuần tự UC-014 – Ghi nhận lần mặc](#fig-3-44)
- [Hình 3.45. Sơ đồ hoạt động UC-015 – Xem lịch sử mặc](#fig-3-45)
- [Hình 3.46. Sơ đồ tuần tự UC-015 – Xem lịch sử mặc](#fig-3-46)
- [Hình 3.47. Sơ đồ hoạt động UC-016 – Hiệu chỉnh một lần mặc](#fig-3-47)
- [Hình 3.48. Sơ đồ tuần tự UC-016 – Hiệu chỉnh một lần mặc](#fig-3-48)
- [Hình 3.49. Sơ đồ hoạt động UC-017 – Gỡ một lần mặc](#fig-3-49)
- [Hình 3.50. Sơ đồ tuần tự UC-017 – Gỡ một lần mặc](#fig-3-50)
- [Hình 3.51. Sơ đồ hoạt động UC-018 – Xem mức khai thác tủ đồ](#fig-3-51)
- [Hình 3.52. Sơ đồ tuần tự UC-018 – Xem mức khai thác tủ đồ](#fig-3-52)
- [Hình 3.53. Sơ đồ hoạt động UC-019 – Xem mức bao phủ nhu cầu](#fig-3-53)
- [Hình 3.54. Sơ đồ tuần tự UC-019 – Xem mức bao phủ nhu cầu](#fig-3-54)
- [Hình 3.55. Sơ đồ hoạt động UC-020 – Xác định khoảng trống tủ đồ](#fig-3-55)
- [Hình 3.56. Sơ đồ tuần tự UC-020 – Xác định khoảng trống tủ đồ](#fig-3-56)
- [Hình 3.57. Sơ đồ hoạt động UC-021 – Xem gợi ý mua sắm](#fig-3-57)
- [Hình 3.58. Sơ đồ tuần tự UC-021 – Xem gợi ý mua sắm](#fig-3-58)
- [Hình 3.59. Sơ đồ hoạt động UC-022 – Đánh giá một món ứng viên](#fig-3-59)
- [Hình 3.60. Sơ đồ tuần tự UC-022 – Đánh giá một món ứng viên](#fig-3-60)
- [Hình 3.61. Sơ đồ hoạt động UC-023 – Mở liên kết mua bên ngoài](#fig-3-61)
- [Hình 3.62. Sơ đồ tuần tự UC-023 – Mở liên kết mua bên ngoài](#fig-3-62)
- [Hình 3.63. Sơ đồ hoạt động UC-024 – Xem và tương tác với cảm hứng cộng đồng](#fig-3-63)
- [Hình 3.64. Sơ đồ tuần tự UC-024 – Xem và tương tác với cảm hứng cộng đồng](#fig-3-64)
- [Hình 3.65. Sơ đồ hoạt động UC-025 – Chia sẻ có chọn lọc một bộ đồ](#fig-3-65)
- [Hình 3.66. Sơ đồ tuần tự UC-025 – Chia sẻ có chọn lọc một bộ đồ](#fig-3-66)
- [Hình 3.67. Sơ đồ hoạt động UC-026 – Sao chép bộ thành bản nháp riêng](#fig-3-67)
- [Hình 3.68. Sơ đồ tuần tự UC-026 – Sao chép bộ thành bản nháp riêng](#fig-3-68)
- [Hình 3.69. Sơ đồ hoạt động UC-027 – Trao đổi với trợ lý phối đồ](#fig-3-69)
- [Hình 3.70. Sơ đồ tuần tự UC-027 – Trao đổi với trợ lý phối đồ](#fig-3-70)
- [Hình 3.71. Sơ đồ hoạt động UC-028 – Xem thử trên người mẫu chung](#fig-3-71)
- [Hình 3.72. Sơ đồ tuần tự UC-028 – Xem thử trên người mẫu chung](#fig-3-72)
- [Hình 3.73. Sơ đồ hoạt động UC-029 – Tìm trong danh mục nội bộ](#fig-3-73)
- [Hình 3.74. Sơ đồ tuần tự UC-029 – Tìm trong danh mục nội bộ](#fig-3-74)
- [Hình 3.75. Sơ đồ hoạt động UC-030 – Xác nhận mặt hàng danh mục vào tủ](#fig-3-75)
- [Hình 3.76. Sơ đồ tuần tự UC-030 – Xác nhận mặt hàng danh mục vào tủ](#fig-3-76)
- [Hình 3.77. Sơ đồ hoạt động UC-031 – Duyệt và xác nhận nhiều trang phục](#fig-3-77)
- [Hình 3.78. Sơ đồ tuần tự UC-031 – Duyệt và xác nhận nhiều trang phục](#fig-3-78)
- [Hình 3.79. ERD tổng quan theo các bảng đại diện và biên sở hữu](#fig-3-79)
- [Hình 3.80. ERD miền Identity sau khi chuyển lược đồ](#fig-3-80)
- [Hình 3.81. ERD hồ sơ, vị trí và căn cứ thời tiết](#fig-3-81)
- [Hình 3.82. ERD hồ sơ trang phục, ảnh và tác vụ dọn dẹp](#fig-3-82)
- [Hình 3.83. ERD nhập lô và nguồn danh mục đề xuất](#fig-3-83)
- [Hình 3.84. ERD đề xuất cho bộ phối, phản hồi và sự kiện mặc](#fig-3-84)
- [Hình 3.85. ERD đề xuất cho bài công bố, quan hệ xã hội và hội thoại](#fig-3-85)
- [Hình 3.86. ERD đề xuất cho bằng chứng đo lường có thời hạn](#fig-3-86)
- [Hình 3.87. Bản đồ điều hướng ứng dụng và các bảng thao tác](#fig-3-87)
- [Hình 3.88. Các đường khám phá từ phân tích tủ đến chi tiết ứng viên](#fig-3-88)
- [Hình 4.1. Kim tự tháp kiểm thử theo rủi ro của CapsuleAI](#fig-4-01)

# DANH MỤC ẢNH GIAO DIỆN

- [Ảnh 3.1. Thiết kế giao diện đăng nhập (M01)](#img-3-01)
- [Ảnh 3.2. Thiết kế giao diện đăng ký (M02)](#img-3-02)
- [Ảnh 3.3. Thiết kế giao diện khôi phục mật khẩu (M03)](#img-3-03)
- [Ảnh 3.4. Thiết kế giao diện trang chủ (M04)](#img-3-04)
- [Ảnh 3.5. Thiết kế giao diện thao tác nhanh (M05)](#img-3-05)
- [Ảnh 3.6. Thiết kế giao diện tủ đồ (M06)](#img-3-06)
- [Ảnh 3.7. Thiết kế giao diện điều kiện lọc (M07)](#img-3-07)
- [Ảnh 3.8. Thiết kế giao diện chọn màu (M08)](#img-3-08)
- [Ảnh 3.9. Thiết kế giao diện chi tiết trang phục (M09)](#img-3-09)
- [Ảnh 3.10. Thiết kế giao diện sửa hồ sơ món (M10)](#img-3-10)
- [Ảnh 3.11. Thiết kế giao diện gỡ trang phục (M11)](#img-3-11)
- [Ảnh 3.12. Thiết kế giao diện chọn cách thêm (M12)](#img-3-12)
- [Ảnh 3.13. Thiết kế giao diện xác nhận món riêng (M13)](#img-3-13)
- [Ảnh 3.14. Thiết kế giao diện hàng đợi ảnh (M14)](#img-3-14)
- [Ảnh 3.15. Thiết kế giao diện duyệt từng mục nhập (M15)](#img-3-15)
- [Ảnh 3.16. Thiết kế giao diện tìm trong danh mục (M16)](#img-3-16)
- [Ảnh 3.17. Thiết kế giao diện xem trước mặt hàng (M17)](#img-3-17)
- [Ảnh 3.18. Thiết kế giao diện duyệt bộ phối (M18)](#img-3-18)
- [Ảnh 3.19. Thiết kế giao diện đổi một món theo dịp (M19)](#img-3-19)
- [Ảnh 3.20. Thiết kế giao diện tạo bộ trên hình mẫu (M20)](#img-3-20)
- [Ảnh 3.21. Thiết kế giao diện chọn món và sắp lớp (M21)](#img-3-21)
- [Ảnh 3.22. Thiết kế giao diện lưu bộ và xác nhận mặc (M22)](#img-3-22)
- [Ảnh 3.23. Thiết kế giao diện xác nhận chia sẻ (M23)](#img-3-23)
- [Ảnh 3.24. Thiết kế giao diện lưu và sao chép cảm hứng (M24)](#img-3-24)
- [Ảnh 3.25. Thiết kế giao diện trợ lý phối đồ (M25)](#img-3-25)
- [Ảnh 3.26. Thiết kế giao diện xem thử bộ (M26)](#img-3-26)
- [Ảnh 3.27. Thiết kế giao diện hồ sơ và lịch sử (M27)](#img-3-27)
- [Ảnh 3.28. Thiết kế giao diện cài đặt (M28)](#img-3-28)
- [Ảnh 3.29. Thiết kế giao diện phong cách và nhu cầu (M29)](#img-3-29)
- [Ảnh 3.30. Thiết kế giao diện vị trí và thời tiết (M30)](#img-3-30)
- [Ảnh 3.31. Thiết kế giao diện sửa lần mặc (M31)](#img-3-31)
- [Ảnh 3.32. Thiết kế giao diện kết thúc phiên (M32)](#img-3-32)
- [Ảnh 3.33. Thiết kế giao diện tổng hợp phân tích (M33)](#img-3-33)
- [Ảnh 3.34. Thiết kế giao diện giải thích chỉ báo (M34)](#img-3-34)
- [Ảnh 3.35. Thiết kế giao diện độ bao phủ (M35)](#img-3-35)
- [Ảnh 3.36. Thiết kế giao diện tỷ lệ món được sử dụng (M36)](#img-3-36)
- [Ảnh 3.37. Thiết kế giao diện ước lượng giá trị mặc lại (M37)](#img-3-37)
- [Ảnh 3.38. Thiết kế giao diện khả năng phối hợp (M38)](#img-3-38)
- [Ảnh 3.39. Thiết kế giao diện cơ cấu phong cách (M39)](#img-3-39)
- [Ảnh 3.40. Thiết kế giao diện mức luân phiên (M40)](#img-3-40)
- [Ảnh 3.41. Thiết kế giao diện món được phối nhiều (M41)](#img-3-41)
- [Ảnh 3.42. Thiết kế giao diện món có thể mặc lại (M42)](#img-3-42)
- [Ảnh 3.43. Thiết kế giao diện đặc trưng tủ đồ (M43)](#img-3-43)
- [Ảnh 3.44. Thiết kế giao diện gợi ý bổ sung (M44)](#img-3-44)
- [Ảnh 3.45. Thiết kế giao diện chi tiết khoảng trống (M45)](#img-3-45)
- [Ảnh 3.46. Thiết kế giao diện điều hướng mua sắm (M46)](#img-3-46)
- [Ảnh 3.47. Thiết kế giao diện đường dẫn không hợp lệ (M47)](#img-3-47)

# DANH MỤC BẢNG

- [Bảng 1.1. So sánh các giải pháp quản lý tủ đồ](#tbl-1-01)
- [Bảng 1.2. Business Objectives](#tbl-1-02)
- [Bảng 1.3. Success Metrics](#tbl-1-03)
- [Bảng 1.4. Chức năng của người dùng và quyền truy cập](#tbl-1-04)
- [Bảng 1.5. Chức năng của chủ tủ đồ và quyết định cá nhân](#tbl-1-05)
- [Bảng 1.6. Chức năng của người xem, người chia sẻ và nguồn bổ trợ](#tbl-1-06)
- [Bảng 1.7. Thuộc tính được người dùng duyệt](#tbl-1-07)
- [Bảng 1.8. Nhóm và phân loại con của trang phục](#tbl-1-08)
- [Bảng 1.9. Thuộc tính chất lượng và tình huống kiểm định](#tbl-1-09)
- [Bảng 3.1. Phân định trách nhiệm và hợp đồng giữa các miền](#tbl-3-01)
- [Bảng 3.2. ADA-001 — Tổ chức lõi nghiệp vụ](#tbl-3-02)
- [Bảng 3.3. ADA-002 — Nền tảng chạy nghiệp vụ](#tbl-3-03)
- [Bảng 3.4. ADA-003 — Nơi lưu trạng thái chính](#tbl-3-04)
- [Bảng 3.5. ADA-004 — Biên xử lý hình ảnh](#tbl-3-05)
- [Bảng 3.6. ADA-005 — Hình thức nhận kết quả hỗ trợ](#tbl-3-06)
- [Bảng 3.7. ADA-006 — Cách kết nối dịch vụ ngoài](#tbl-3-07)
- [Bảng 3.8. ADA-007 — Lưu trữ và phân phối ảnh](#tbl-3-08)
- [Bảng 3.9. ADA-008 — Thẩm quyền của phiên và khôi phục](#tbl-3-09)
- [Bảng 3.10. ADA-009 — Chống lặp thao tác logic](#tbl-3-10)
- [Bảng 3.11. ADA-010 — Thời điểm tính lời khuyên](#tbl-3-11)
- [Bảng 3.12. ADA-011 — Chiến lược lưu đệm](#tbl-3-12)
- [Bảng 3.13. ADA-012 — Điều phối tác vụ nền](#tbl-3-13)
- [Bảng 3.14. ADA-013 — Bố trí tài nguyên thực thi](#tbl-3-14)
- [Bảng 3.15. ADA-014 — Khả năng quan sát](#tbl-3-15)
- [Bảng 3.16. ADA-015 — Kiến trúc bên trong mô-đun](#tbl-3-16)
- [Bảng 3.17. ADA-016 — Quyền sở hữu dữ liệu](#tbl-3-17)
- [Bảng 3.18. ADA-017 — Giao tiếp giữa các ngữ cảnh](#tbl-3-18)
- [Bảng 3.19. ADA-018 — Cô lập mô hình và chuyển đổi ngữ nghĩa](#tbl-3-19)
- [Bảng 3.20. Các quy tắc ràng buộc quyền sở hữu trong một PostgreSQL](#tbl-3-20)
- [Bảng 3.21. Bốn nhóm hoạt động bảo trì](#tbl-3-21)
- [Bảng 3.22. Các mẫu thiết kế và thành phần áp dụng](#tbl-3-22)
- [Bảng 3.23. Đối chiếu vấn đề nghiệp vụ với giải pháp kiến trúc](#tbl-3-23)
- [Bảng 3.24. Các ca sử dụng thuộc Account & Onboarding](#tbl-3-24)
- [Bảng 3.25. Các ca sử dụng thuộc Digital Wardrobe](#tbl-3-25)
- [Bảng 3.26. Các ca sử dụng thuộc Outfit Recommendation & Personalization](#tbl-3-26)
- [Bảng 3.27. Các ca sử dụng thuộc Wear History](#tbl-3-27)
- [Bảng 3.28. Các ca sử dụng thuộc Wardrobe Intelligence](#tbl-3-28)
- [Bảng 3.29. Các ca sử dụng thuộc Strategic Shopping](#tbl-3-29)
- [Bảng 3.30. Các ca sử dụng thuộc Outfit Inspiration and Assisted Decisions](#tbl-3-30)
- [Bảng 3.31. Đặc tả UC-001 – Đăng ký tài khoản](#tbl-3-31)
- [Bảng 3.32. Đặc tả UC-002 – Đăng nhập](#tbl-3-32)
- [Bảng 3.33. Đặc tả UC-003 – Đăng xuất](#tbl-3-33)
- [Bảng 3.34. Đặc tả UC-004 – Đặt lại mật khẩu](#tbl-3-34)
- [Bảng 3.35. Đặc tả UC-005 – Cập nhật hồ sơ cá nhân hóa](#tbl-3-35)
- [Bảng 3.36. Đặc tả UC-006 – Chọn vị trí và bối cảnh thời tiết](#tbl-3-36)
- [Bảng 3.37. Đặc tả UC-007 – Thêm trang phục](#tbl-3-37)
- [Bảng 3.38. Đặc tả UC-008 – Xem và tìm trong tủ đồ](#tbl-3-38)
- [Bảng 3.39. Đặc tả UC-009 – Sửa thông tin và gắn ảnh trang phục](#tbl-3-39)
- [Bảng 3.40. Đặc tả UC-010 – Gỡ trang phục khỏi tủ](#tbl-3-40)
- [Bảng 3.41. Đặc tả UC-011 – Nhận gợi ý phối đồ](#tbl-3-41)
- [Bảng 3.42. Đặc tả UC-012 – Đổi một vị trí trong bộ](#tbl-3-42)
- [Bảng 3.43. Đặc tả UC-013 – Phản hồi về bộ hoặc bài chia sẻ](#tbl-3-43)
- [Bảng 3.44. Đặc tả UC-014 – Ghi nhận lần mặc](#tbl-3-44)
- [Bảng 3.45. Đặc tả UC-015 – Xem lịch sử mặc](#tbl-3-45)
- [Bảng 3.46. Đặc tả UC-016 – Hiệu chỉnh một lần mặc](#tbl-3-46)
- [Bảng 3.47. Đặc tả UC-017 – Gỡ một lần mặc](#tbl-3-47)
- [Bảng 3.48. Đặc tả UC-018 – Xem mức khai thác tủ đồ](#tbl-3-48)
- [Bảng 3.49. Đặc tả UC-019 – Xem mức bao phủ nhu cầu](#tbl-3-49)
- [Bảng 3.50. Đặc tả UC-020 – Xác định khoảng trống tủ đồ](#tbl-3-50)
- [Bảng 3.51. Đặc tả UC-021 – Xem gợi ý mua sắm](#tbl-3-51)
- [Bảng 3.52. Đặc tả UC-022 – Đánh giá một món ứng viên](#tbl-3-52)
- [Bảng 3.53. Đặc tả UC-023 – Mở liên kết mua bên ngoài](#tbl-3-53)
- [Bảng 3.54. Đặc tả UC-024 – Xem và tương tác với cảm hứng cộng đồng](#tbl-3-54)
- [Bảng 3.55. Đặc tả UC-025 – Chia sẻ có chọn lọc một bộ đồ](#tbl-3-55)
- [Bảng 3.56. Đặc tả UC-026 – Sao chép bộ thành bản nháp riêng](#tbl-3-56)
- [Bảng 3.57. Đặc tả UC-027 – Trao đổi với trợ lý phối đồ](#tbl-3-57)
- [Bảng 3.58. Đặc tả UC-028 – Xem thử trên người mẫu chung](#tbl-3-58)
- [Bảng 3.59. Đặc tả UC-029 – Tìm trong danh mục nội bộ](#tbl-3-59)
- [Bảng 3.60. Đặc tả UC-030 – Xác nhận mặt hàng danh mục vào tủ](#tbl-3-60)
- [Bảng 3.61. Đặc tả UC-031 – Duyệt và xác nhận nhiều trang phục](#tbl-3-61)
- [Bảng 3.62. Các bảng của Identity](#tbl-3-62)
- [Bảng 3.63. Dữ liệu chính của Identity](#tbl-3-63)
- [Bảng 3.64. Từ điển dữ liệu identity_account](#tbl-3-64)
- [Bảng 3.65. Từ điển dữ liệu identity_session](#tbl-3-65)
- [Bảng 3.66. Từ điển dữ liệu identity_refresh_token](#tbl-3-66)
- [Bảng 3.67. Từ điển dữ liệu identity_password_reset](#tbl-3-67)
- [Bảng 3.68. Từ điển dữ liệu identity_password_reset_attempt](#tbl-3-68)
- [Bảng 3.69. Các bảng của Personal Context](#tbl-3-69)
- [Bảng 3.70. Dữ liệu chính của Personal Context](#tbl-3-70)
- [Bảng 3.71. Từ điển dữ liệu personal_context_preferences](#tbl-3-71)
- [Bảng 3.72. Từ điển dữ liệu personal_context_preferred_style](#tbl-3-72)
- [Bảng 3.73. Từ điển dữ liệu personal_context_common_need](#tbl-3-73)
- [Bảng 3.74. Từ điển dữ liệu personal_context_optional_context](#tbl-3-74)
- [Bảng 3.75. Từ điển dữ liệu personal_context_location](#tbl-3-75)
- [Bảng 3.76. Từ điển dữ liệu personal_context_weather_evidence](#tbl-3-76)
- [Bảng 3.77. Các bảng của Wardrobe](#tbl-3-77)
- [Bảng 3.78. Dữ liệu chính của Wardrobe](#tbl-3-78)
- [Bảng 3.79. Từ điển dữ liệu wardrobe_garment](#tbl-3-79)
- [Bảng 3.80. Từ điển dữ liệu wardrobe_garment_material](#tbl-3-80)
- [Bảng 3.81. Từ điển dữ liệu wardrobe_garment_style](#tbl-3-81)
- [Bảng 3.82. Từ điển dữ liệu wardrobe_photo_upload](#tbl-3-82)
- [Bảng 3.83. Từ điển dữ liệu wardrobe_garment_removal_cleanup](#tbl-3-83)
- [Bảng 3.84. Từ điển dữ liệu wardrobe_bulk_import_batch](#tbl-3-84)
- [Bảng 3.85. Từ điển dữ liệu wardrobe_bulk_import_item](#tbl-3-85)
- [Bảng 3.86. Từ điển đề xuất cho wardrobe_catalog_item](#tbl-3-86)
- [Bảng 3.87. Các bảng của Outfit Advice and Use](#tbl-3-87)
- [Bảng 3.88. Dữ liệu chính của Outfit Advice and Use](#tbl-3-88)
- [Bảng 3.89. Từ điển đề xuất cho outfit_advice_and_use_look](#tbl-3-89)
- [Bảng 3.90. Từ điển đề xuất cho outfit_advice_and_use_look_item](#tbl-3-90)
- [Bảng 3.91. Từ điển đề xuất cho outfit_advice_and_use_feedback](#tbl-3-91)
- [Bảng 3.92. Từ điển đề xuất cho outfit_advice_and_use_wear](#tbl-3-92)
- [Bảng 3.93. Từ điển đề xuất cho outfit_advice_and_use_wear_item](#tbl-3-93)
- [Bảng 3.94. Từ điển đề xuất cho outfit_advice_and_use_post](#tbl-3-94)
- [Bảng 3.95. Từ điển đề xuất cho outfit_advice_and_use_saved_post](#tbl-3-95)
- [Bảng 3.96. Từ điển đề xuất cho outfit_advice_and_use_follow](#tbl-3-96)
- [Bảng 3.97. Từ điển đề xuất cho outfit_advice_and_use_chat_turn](#tbl-3-97)
- [Bảng 3.98. Nguồn dữ liệu của Wardrobe Intelligence](#tbl-3-98)
- [Bảng 3.99. Dữ liệu dẫn xuất của mỗi lần đánh giá](#tbl-3-99)
- [Bảng 3.100. Ánh xạ nhu cầu sang các dịp đánh giá](#tbl-3-100)
- [Bảng 3.101. Các bảng của Product Measurement](#tbl-3-101)
- [Bảng 3.102. Dữ liệu chính của Product Measurement](#tbl-3-102)
- [Bảng 3.103. Từ điển đề xuất cho product_measurement_event](#tbl-3-103)
- [Bảng 3.104. Giao diện truy cập và điều hướng](#tbl-3-104)
- [Bảng 3.105. Giao diện tra cứu và quản lý món](#tbl-3-105)
- [Bảng 3.106. Giao diện số hóa và nhập danh mục](#tbl-3-106)
- [Bảng 3.107. Giao diện phối đồ, cảm hứng và tư vấn](#tbl-3-107)
- [Bảng 3.108. Giao diện hồ sơ và nhật ký](#tbl-3-108)
- [Bảng 3.109. Giao diện phân tích tủ đồ](#tbl-3-109)
- [Bảng 3.110. Giao diện khám phá, mua sắm và khôi phục điều hướng](#tbl-3-110)
- [Bảng 4.1. Điều kiện vận hành, biên dịch và kiểm chứng](#tbl-4-01)
- [Bảng 4.2. Đường đi của dữ liệu khi tra cứu tủ cá nhân](#tbl-4-02)
- [Bảng 4.3. Phạm vi của các nhóm kiểm thử](#tbl-4-03)
- [Bảng 4.4. Các điểm kiểm chứng đơn vị tiêu biểu](#tbl-4-04)
- [Bảng 4.5. Kiểm chứng tại biên HTTP và biên danh tính](#tbl-4-05)
- [Bảng 4.6. Tình huống kiểm tra ràng buộc, cạnh tranh và khôi phục](#tbl-4-06)
- [Bảng 4.7. Hành trình kiểm thử xuyên màn hình](#tbl-4-07)
- [Bảng 4.8. Phương pháp đánh giá các thuộc tính chất lượng](#tbl-4-08)
- [Bảng 4.9. Kịch bản và kết quả mong đợi – Account & Onboarding](#tbl-4-09)
- [Bảng 4.10. Kịch bản và kết quả mong đợi – Digital Wardrobe](#tbl-4-10)
- [Bảng 4.11. Kịch bản và kết quả mong đợi – Outfit Recommendation & Personalization](#tbl-4-11)
- [Bảng 4.12. Kịch bản và kết quả mong đợi – Wear History](#tbl-4-12)
- [Bảng 4.13. Kịch bản và kết quả mong đợi – Wardrobe Intelligence](#tbl-4-13)
- [Bảng 4.14. Kịch bản và kết quả mong đợi – Strategic Shopping](#tbl-4-14)
- [Bảng 4.15. Kịch bản và kết quả mong đợi – Outfit Inspiration and Assisted Decisions](#tbl-4-15)
- [Bảng 5.1. Đối chiếu đóng góp của đề tài với mục tiêu nghiệp vụ](#tbl-5-01)

# DANH MỤC TỪ VIẾT TẮT

| Từ viết tắt | Thuật ngữ | Diễn giải |
| --- | --- | --- |
| AI | Artificial Intelligence | Trí tuệ nhân tạo |
| API | Application Programming Interface | Giao diện lập trình ứng dụng |
| ASR | Architecturally Significant Requirement | Yêu cầu có ý nghĩa kiến trúc |
| BC | Bounded Context | Phạm vi mà mô hình nghiệp vụ có nghĩa nhất quán |
| CI/CD | Continuous Integration / Continuous Delivery | Tích hợp và chuyển giao liên tục |
| CSDL | Cơ sở dữ liệu | Kho dữ liệu có tổ chức |
| DTO | Data Transfer Object | Cấu trúc trao đổi dữ liệu qua biên |
| ERD | Entity–Relationship Diagram | Sơ đồ thực thể và quan hệ |
| GHCR | GitHub Container Registry | Kho lưu trữ ảnh đóng gói ứng dụng |
| HTTP / HTTPS | Hypertext Transfer Protocol / Secure | Giao thức trao đổi tài nguyên và biến thể có bảo vệ đường truyền |
| JDBC | Java Database Connectivity | Giao diện truy cập cơ sở dữ liệu từ Java |
| JWT | JSON Web Token | Chuỗi xác nhận quyền truy cập có chữ ký |
| PK / FK | Primary Key / Foreign Key | Khóa chính và khóa ngoại |
| REST | Representational State Transfer | Phong cách kiến trúc trao đổi biểu diễn tài nguyên |
| S3 | Simple Storage Service | Dịch vụ lưu trữ đối tượng của Amazon |
| SMTP | Simple Mail Transfer Protocol | Giao thức chuyển thư điện tử |
| SRS | Software Requirements Specification | Đặc tả yêu cầu phần mềm |
| UC | Use Case | Ca sử dụng |
| UI | User Interface | Giao diện người dùng |
| UML | Unified Modeling Language | Ngôn ngữ mô hình hóa thống nhất |

# LỜI NÓI ĐẦU

Khi chuẩn bị đi làm vào một ngày có mưa, người dùng có thể nhớ mình có áo sơ mi phù hợp nhưng khó hình dung ngay chiếc quần, đôi giày và áo khoác nào có thể mặc cùng. Trước một đôi giày đang được giới thiệu, người ấy lại cần trả lời một câu hỏi khác. Đôi giày này giúp tạo thêm được bao nhiêu bộ có thể sử dụng trong tuần? Cả hai quyết định đều cần thông tin về những món đã có và hoàn cảnh sử dụng.

CapsuleAI tổ chức thông tin đó thành tủ đồ số do người dùng xác nhận. Hệ thống đối chiếu gợi ý với bối cảnh, ghi nhận lần mặc khi người dùng chủ động báo và cho phép khảo sát tác dụng của một món giả định trước khi mua. Nhóm thực hiện quan tâm đặc biệt đến ranh giới giữa dự đoán, lựa chọn và sự kiện thực tế do người dùng cung cấp. Ranh giới này quyết định cách thiết kế dữ liệu, giao diện xác nhận và cơ chế phục hồi khi kết nối bị gián đoạn.

Chương 1 phân tích vấn đề và tiêu chí đánh giá. Chương 2 trình bày cơ sở công nghệ. Chương 3 mô tả kiến trúc, các ca sử dụng, dữ liệu và giao diện. Chương 4 trình bày môi trường xây dựng cùng phương pháp kiểm thử. Chương 5 tổng hợp đóng góp và hướng nghiên cứu mở rộng. Chương 6 liệt kê các tài liệu tham khảo.

<a id="sec-1"></a>

# Chương 1. TỔNG QUAN ĐỀ TÀI

<a id="sec-1-1"></a>

## 1.1 Động lực nghiên cứu và lý do chọn đề tài

Số món đồ tăng lên làm tăng số tổ hợp có thể hình dung, đồng thời làm tăng công sức kiểm tra từng lựa chọn. Một chiếc áo phù hợp về màu sắc vẫn có thể không thích hợp với thời tiết hoặc mức độ trang trọng của cuộc gặp. Khi thời gian chuẩn bị có hạn, việc lặp lại bộ đồ quen thuộc là một chiến lược ít rủi ro. Hệ quả là những món nằm ngoài tầm nhìn ít có cơ hội được cân nhắc.

Khó khăn thứ hai nằm ở cách đánh giá mức sử dụng. Cùng một chiếc áo có thể xuất hiện nhiều lần trong danh sách gợi ý nhưng chỉ được mặc một lần. Nếu tính lượt xem hoặc lượt thích như lần mặc, thống kê sẽ đánh giá quá cao mức khai thác. Ngược lại, khoảng trống trong lịch sử có thể chỉ phản ánh việc người dùng quên ghi nhận. Báo cáo sử dụng vì thế phải trình bày cả nguồn dữ liệu và giới hạn của phép đo [\[1\]](#ref-1).

Khó khăn thứ ba xuất hiện trước khi mua. Hai chiếc áo khoác có giá tương đương có thể mang lại giá trị khác nhau nếu một chiếc chỉ lặp lại công dụng sẵn có, trong khi chiếc còn lại kết hợp được với nhiều bộ đi làm. Nhóm thực hiện chọn bài toán liên kết ba quyết định số hóa, sử dụng và bổ sung tủ đồ. Cùng một hồ sơ đã xác nhận là cơ sở để giải thích gợi ý hôm nay và để so sánh với phương án mua giả định [\[2\]](#ref-2).

<a id="sec-1-2"></a>

## 1.2 Khảo sát hiện trạng

Nhóm thực hiện khảo sát các chức năng mà nhà cung cấp công bố, theo cùng một chuỗi thao tác từ nhập món đến xem lại việc sử dụng. Acloset trình bày cách tổ chức quần áo từ ảnh, phối đồ theo kế hoạch và thời tiết [\[3\]](#ref-3). Whering nhấn mạnh việc nhìn lại tủ đồ, tìm kiếm và trao đổi cảm hứng giữa bạn bè [\[4\]](#ref-4). Stylebook cho phép bố trí món trên một vùng phối tự do, lưu lịch mặc và tính chi phí cho mỗi lần mặc [\[5\]](#ref-5). Phạm vi khảo sát là mô tả công khai của sản phẩm, không bao gồm đo kiểm độc lập trên thiết bị.

<a id="tbl-1-01"></a>

**Bảng 1.1. So sánh các giải pháp quản lý tủ đồ**

| Tiêu chí | Acloset [\[3\]](#ref-3) | Whering [\[4\]](#ref-4) | Stylebook [\[5\]](#ref-5) | CapsuleAI [\[2\]](#ref-2) |
| --- | --- | --- | --- | --- |
| Nhập món | Ảnh và lịch sử mua sắm | Ảnh, kho mẫu, trang bán lẻ | Ảnh hoặc hình từ cửa hàng | Nhập tay, ảnh đơn, nhiều ảnh hoặc danh mục, xác nhận từng món |
| Tổ chức và tìm kiếm | Tủ số và thông tin phong cách | Tìm, lọc và xem tủ | Phân loại, ghi chú, tìm trong khi phối | Tên gọi Việt, mã và nhãn, lọc theo loại và màu |
| Hỗ trợ chọn bộ | Thời tiết, kế hoạch và món đã chọn | Gợi ý hằng ngày theo phong cách | Bố trí tự do, Outfit Shuffle | Kiểm tra tính hợp lệ, giải thích và đổi một vị trí |
| Theo dõi sử dụng | Lịch và Style Stats | Chi phí mỗi lần mặc, thống kê | Lịch, giá mua và số lần ghi nhận | Phân biệt lần mặc, phản hồi và sự kiện đã hiệu chỉnh |
| Cân nhắc mua | Thử hình với món quan tâm | Danh sách mong muốn và cảm hứng | Đưa món từ cửa hàng vào bản phối | So sánh số bộ hợp lệ trước và sau khi giả định thêm món |

Các công cụ trên cho thấy cần giảm công sức nhập món trước khi kỳ vọng người dùng duy trì nhật ký. Tuy nhiên, thông tin về số lần mặc trả lời câu hỏi hồi cứu, còn quyết định mua đòi hỏi một phép so sánh với tủ đồ hiện tại. Các trang được khảo sát không cung cấp đủ chi tiết để đối chiếu cách đếm số bộ tăng thêm trên cùng một tập điều kiện. Nhóm thực hiện vì vậy chọn công khai cơ sở so sánh, những bộ mới có thể tạo và trường hợp không đủ dữ liệu trong CapsuleAI. Giới hạn của nguồn công khai không cho phép kết luận sản phẩm khác thiếu chức năng tương ứng.

<a id="sec-1-3"></a>

## 1.3 Đối tượng và phạm vi nghiên cứu

<a id="sec-1-3-1"></a>

### 1.3.1 Đối tượng

Đối tượng sử dụng chính là người đi làm thường phải chọn trang phục trong thời gian ngắn. Người muốn tận dụng tủ đồ và người cân nhắc trước khi mua có thể sử dụng cùng hệ thống nhưng quan tâm lần lượt đến lịch sử và giá trị tăng thêm. Đối tượng nghiên cứu gồm hồ sơ trang phục, quan hệ giữa món và bộ, bối cảnh theo từng dịp, bằng chứng sử dụng và tác động của một món ứng viên lên tập bộ hợp lệ.

Mô hình ca sử dụng có một tác nhân chính là người dùng. Khách đăng ký và chủ tủ đồ đã đăng nhập là các trạng thái truy cập của tác nhân này. Dịch vụ thư điện tử, dịch vụ định vị thiết bị, nhà cung cấp thời tiết và đích mua sắm hỗ trợ các tương tác cụ thể [\[6\]](#ref-6).

<a id="sec-1-3-2"></a>

### 1.3.2 Phạm vi

Hệ thống phục vụ người dùng di động tại Việt Nam. Phạm vi bao gồm tài khoản, tủ đồ riêng, phối đồ, nhật ký mặc, phân tích nhu cầu, tư vấn mua, chia sẻ có chọn lọc, hội thoại với trợ lý, thử trên người mẫu chung, danh mục nội bộ và nhập nhiều ảnh. Người xem bài chia sẻ chỉ được tiếp cận phần nội dung được công bố. Bản sao thuộc người sao chép và không trao quyền đọc tủ nguồn.

CapsuleAI kết thúc hành trình mua sắm tại thao tác chuyển sang đích bên ngoài. Nhà bán lẻ tự quản lý giao dịch của mình. Việc mở liên kết không xác nhận đã mua. Khi thật sự sở hữu món đồ, người dùng thực hiện thao tác thêm và duyệt thông tin riêng biệt.

<a id="sec-1-4"></a>

## 1.4 Mục tiêu đề tài

<a id="sec-1-4-1"></a>

### 1.4.1 Business Objectives

Bốn mục tiêu nghiệp vụ [\[1\]](#ref-1) cùng sử dụng tủ đồ đã xác nhận làm căn cứ. Thời hạn được diễn đạt theo giai đoạn đánh giá của từng chỉ số. Các trị số trong hai bảng là mục tiêu kiểm định.

<a id="tbl-1-02"></a>

**Bảng 1.2. Business Objectives**

| ID | Mục tiêu | Chỉ tiêu đo lường | Thời hạn |
| --- | --- | --- | --- |
| BG-01 | Giảm công sức số hóa | Thời gian xử lý và xác nhận, số thao tác sửa, khả năng nhập tay | Kiểm định tích hợp và lần sử dụng đầu |
| BG-02 | Giảm công sức lựa chọn bộ | Độ trễ trả bộ, số lựa chọn hợp lệ, công sức tự báo cáo | Đánh giá hiệu năng và sử dụng lặp lại |
| BG-03 | Khai thác tốt hơn đồ đang sở hữu | Tỷ lệ món có lần mặc, số bộ phân biệt trong cùng kỳ | Các kỳ sử dụng lặp lại |
| BG-04 | Cải thiện quyết định mua | Độ xác thực của số bộ tăng thêm, mức xem giải thích và bản phối giả định | Kiểm định nghiệp vụ và khảo sát ban đầu |

<a id="sec-1-4-2"></a>

### 1.4.2 Success Metrics

<a id="tbl-1-03"></a>

**Bảng 1.3. Success Metrics**

| ID | Chỉ số thành công | Mục tiêu | Cửa sổ đo lường |
| --- | --- | --- | --- |
| MET-Q02 | Xử lý món sau khi tải ảnh | Phân vị 95 không quá 5 giây tới bản xem có thể duyệt | Kiểm định tích hợp |
| MET-Q03 | Nhận tập gợi ý đầu tiên | Phân vị 95 dưới 3 giây với đúng 100 món | Kiểm định hiệu năng |
| MET-Q04 | Số bộ hợp lệ phân biệt | Ít nhất ba nếu có đủ phương án | Mỗi tình huống phối |
| MET-Q05 | Khả năng tiếp tục nhập tay | Có đường nhập tay trong mọi tình huống lỗi hỗ trợ tiêu biểu | Kiểm định khả năng phục hồi |
| MET-Q06 | Truy cập chéo tài khoản | Không có lượt trái phép thành công trong bộ kiểm tra | Kiểm định quyền |
| MET-Q07 | Tính đúng đắn của phân tích | Đối chiếu được từng bộ tăng thêm và căn cứ bao phủ | Kiểm định miền |
| MET-E01 | Số món xác nhận và thời gian thiết lập | Lập đường cơ sở, giảm thao tác, không áp hạn ngạch món | Lần sử dụng đầu |
| MET-E02 | Nỗ lực chọn bộ | Đối chiếu tần suất yêu cầu với thời gian người dùng tự báo | Lần đầu và sử dụng lại |
| MET-E03 | Tương tác và lần mặc | Tách tỷ lệ phiên có ghi mặc, tổng sự kiện và phản hồi | Lần đầu và sử dụng lại |
| MET-E04 | Tỷ lệ khai thác và đa dạng bộ | Tăng tỷ lệ và số kết hợp quan sát được so với đường cơ sở | Các kỳ lặp lại |
| MET-E05 | Mức chỉnh sửa đề xuất | Đối chiếu theo thuộc tính, giảm số lần phải sửa | Kỳ khảo sát thao tác nhập |
| MET-E06 | Mức quan tâm đến khoảng trống và giá trị tăng thêm | Lập đường cơ sở cho lượt đọc giải thích và xem bộ mới | Đánh giá ban đầu |
| MET-E07 | Mức quay lại | Theo dõi từng nhóm có cùng kỳ bắt đầu | Các kỳ theo dõi tiếp theo |

Một phiên gợi ý có hai lần mặc có chủ đích đóng góp một phiên vào tử số tỷ lệ tham gia và hai sự kiện vào thống kê hoạt động. Gửi lại một thao tác sau khi mất mạng không làm tăng cả hai chỉ số. Khi tính tỷ lệ khai thác, phải xác định cùng kỳ, cùng phạm vi món và đếm mỗi món có ít nhất một lần mặc hợp lệ một lần. Không suy diễn xu hướng từ một mẫu số rỗng. Các chỉ số hành vi cần đường cơ sở thực tế trước khi đặt mục tiêu tăng trưởng [\[2\]](#ref-2), [\[7\]](#ref-7).

<a id="sec-1-5"></a>

## 1.5 Yêu cầu chức năng hệ thống

Người dùng khởi tạo các mục tiêu dưới đây. Hệ thống kiểm tra quyền cho từng đối tượng, phân biệt thao tác xem với thay đổi được xác nhận và cung cấp cách xem lại kết quả khi kết nối bị gián đoạn [\[6\]](#ref-6), [\[7\]](#ref-7).

<a id="sec-1-5-1"></a>

### 1.5.1 Người dùng và quyền truy cập

<a id="tbl-1-04"></a>

**Bảng 1.4. Chức năng của người dùng và quyền truy cập**

| Ca sử dụng | Nhóm chức năng | Điều kiện và kết quả |
| --- | --- | --- |
| [UC-001](#uc-001), [UC-002](#uc-002), [UC-003](#uc-003), [UC-004](#uc-004) | Đăng ký, đăng nhập, kết thúc phiên và khôi phục quyền | Chuẩn hóa email, bảo vệ mật khẩu, luân chuyển mã làm mới, thu hồi phiên đúng phạm vi. |
| [UC-005](#uc-005), [UC-006](#uc-006) | Khai báo hoàn cảnh | Có thể bỏ qua thuộc tính nhạy cảm, chọn vị trí thủ công và tiếp tục khi thiếu thời tiết. |

<a id="sec-1-5-2"></a>

### 1.5.2 Chủ tủ đồ và quyết định cá nhân

<a id="tbl-1-05"></a>

**Bảng 1.5. Chức năng của chủ tủ đồ và quyết định cá nhân**

| Ca sử dụng | Nhóm chức năng | Điều kiện và kết quả |
| --- | --- | --- |
| [UC-007](#uc-007), [UC-008](#uc-008), [UC-009](#uc-009), [UC-010](#uc-010) | Duy trì tủ đồ | Duyệt món trước khi lưu, lọc món hiện có, sửa theo phiên bản, gắn ảnh hoặc gỡ món có bảo toàn lịch sử. |
| [UC-011](#uc-011), [UC-012](#uc-012), [UC-013](#uc-013) | Lựa chọn bộ | Kiểm tra điều kiện bắt buộc trước xếp hạng, đổi một vị trí, ghi đúng đối tượng phản hồi. |
| [UC-014](#uc-014), [UC-015](#uc-015), [UC-016](#uc-016), [UC-017](#uc-017) | Nhật ký | Ghi các lần mặc độc lập, xem theo ngày địa phương ban đầu, sửa hoặc gỡ đúng sự kiện. |
| [UC-018](#uc-018), [UC-019](#uc-019), [UC-020](#uc-020) | Phân tích | Đo mức sử dụng và khả năng đáp ứng từng nhu cầu, giải thích nguyên nhân thiếu hụt. |
| [UC-021](#uc-021), [UC-022](#uc-022), [UC-023](#uc-023) | Cân nhắc mua | Xem ứng viên, so sánh số bộ tăng thêm, chuyển liên kết theo lựa chọn. |

<a id="sec-1-5-3"></a>

### 1.5.3 Người xem, người chia sẻ và nguồn bổ trợ

<a id="tbl-1-06"></a>

**Bảng 1.6. Chức năng của người xem, người chia sẻ và nguồn bổ trợ**

| Ca sử dụng | Nhóm chức năng | Điều kiện và kết quả |
| --- | --- | --- |
| [UC-024](#uc-024), [UC-025](#uc-025), [UC-026](#uc-026) | Cảm hứng cộng đồng | Xem, thích, theo dõi, lưu, công bố có chủ đích và sao chép thành bản nháp riêng. |
| [UC-027](#uc-027), [UC-028](#uc-028) | Hội thoại và xem thử | Duy trì một luồng trò chuyện, nhận diện nguồn thẻ và hiển thị bản thử trên người mẫu chung. |
| [UC-029](#uc-029), [UC-030](#uc-030), [UC-031](#uc-031) | Bổ sung tủ đồ | Tìm trong danh mục nội bộ, xác nhận bản riêng hoặc duyệt từng ảnh trong lô. |

Dịch vụ thư điện tử chuyển hướng dẫn khôi phục trong [UC-004](#uc-004). Dịch vụ định vị và thời tiết hỗ trợ [UC-006](#uc-006). Đích mua sắm tiếp nhận điều hướng trong [UC-023](#uc-023). Chỉ CapsuleAI kiểm soát việc ghi tủ đồ và lịch sử.

<a id="sec-1-6"></a>

## 1.6 Yêu cầu dữ liệu

<a id="sec-1-6-1"></a>

### 1.6.1 Hồ sơ trang phục và từ vựng kiểm soát

Mỗi món có danh tính riêng, kể cả khi hai món có thuộc tính trùng nhau. Mười ba thuộc tính sau tuân theo quy tắc khai báo [\[7\]](#ref-7), [\[8\]](#ref-8). Ảnh, nguồn hình thành, thời điểm và phiên bản thuộc phần quản lý hồ sơ.

<a id="tbl-1-07"></a>

**Bảng 1.7. Thuộc tính được người dùng duyệt**

| STT | Thuộc tính | Quy tắc |
| --- | --- | --- |
| 1 | Category | Một trong tám nhóm, bắt buộc. |
| 2 | Subtype | Một phân loại con thuộc nhóm đang chọn. |
| 3 | Color | Đúng một màu chủ đạo, kể cả Colorful. |
| 4 | Material | Tập chất liệu không trùng, có thể rỗng. |
| 5 | Pattern | Tối đa một họa tiết. |
| 6 | Style | Tập phong cách khác nhau, độc lập với sở thích người dùng. |
| 7 | Fit | Độ ôm, chỉ áp dụng cho Tops. |
| 8 | Neckline | Kiểu cổ, chỉ áp dụng cho Tops. |
| 9 | Sleeve Length | Độ dài tay áo của Tops. |
| 10 | Length | Độ dài theo danh sách riêng của Tops hoặc Pants. |
| 11 | Silhouette | Dáng quần, chỉ áp dụng cho Pants. |
| 12 | Brand | Nhãn hiệu tối đa 100 điểm mã Unicode. Giữ nguyên văn bản có nghĩa, để trống khi không biết. |
| 13 | Price | Giá mua ban đầu theo khai báo, gồm số thập phân không âm và mã tiền ISO 4217 viết hoa. |

<a id="tbl-1-08"></a>

**Bảng 1.8. Nhóm và phân loại con của trang phục**

| Nhóm | Mã | Các phân loại con |
| --- | --- | --- |
| Tops | `TOPS` | T-shirts, Long Sleeve T-shirts, Sleeveless T-shirts, Polo Shirts, Tanks & Camis, Crop Tops, Blouses, Shirts, Sweatshirts, Hoodies, Sweaters, Sweater Vests, Sports Tops, Bodysuits |
| Dresses/Jumpsuits | `DRESSES_JUMPSUITS` | Day Dress, T-Shirt Dress, Shirt Dress, Sweatshirt Dress, Sweater Dress, Jacket Dress, Suspender Dress, Jumpsuit, Party Dress, Mini Dress |
| Pants | `PANTS` | Jeans, Trousers, Dress Pants, Track Pants, Leggings, Shorts |
| Skirts | `SKIRTS` | Mini Skirts, Midi Skirts, Maxi Skirts |
| Outerwear | `OUTERWEAR` | Coats, Trench Coats, Fur Coats, Shearling Coats, Blazers, Jackets, Blousons, Varsity Jackets, Trucker Jackets, Biker Jackets, Cardigans, Zip Up Hoodies, Field Jackets, Sport Jackets, Fleece Jackets, Parkas, Down Jackets, Puffer Jackets, Vests |
| Shoes | `SHOES` | Sneakers, Slip Ons, Sports Shoes, Hiking Shoes, Boots, Combat Boots, Ugg Boots, Loafers & Loafer Mules, Boat Shoes & Moccasins, Flat Shoes, Heels, Sandals, Sandal Heels, Slides, Mule Heels |
| Bags | `BAGS` | Tote, Shoulder, Crossbody, Waist, Canvas, Backpacks, Duffel, Clutch, Briefcases, Drawstring, Suitcases |
| Headwear | `HEADWEAR` | Cap, Hats, Beanies, Berets, Fedoras, Sun Hats |

Giá có tối đa 12 chữ số phần nguyên. Hệ thống từ chối độ chính xác vượt quá đơn vị nhỏ nhất của loại tiền thay vì tự làm tròn. Giá bằng 0 mang nghĩa đã biết, khác với bỏ trống. Khi đổi nhóm, người dùng sửa hoặc xóa những giá trị không còn phù hợp. Chỉ Category và Color là điều kiện dữ liệu tối thiểu để lưu. Trạng thái NOT_EVALUATED khi lưu không cho biết món phù hợp hay không phù hợp với một dịp.

<a id="sec-1-6-2"></a>

### 1.6.2 Nguồn gốc, quyền đọc và vòng đời

Ảnh chờ thuộc chủ tải lên và có hạn 24 giờ. Ảnh gắn với món chỉ được đọc sau khi kiểm tra quyền. Việc gỡ món loại nó khỏi tủ hiện tại ngay khi được chấp nhận. Thông tin nhận dạng tối thiểu duy trì ý nghĩa của bộ trong lịch sử. Đối tượng ảnh và dữ liệu riêng dư thừa phải được xóa vật lý trong 30 ngày. Lần mặc bị gỡ có cùng giới hạn xóa dữ liệu áp dụng nhưng không làm mất những lần mặc khác.

Phản hồi lưu theo người, loại đích và nguồn. Bối cảnh gồm sở thích dài hạn, nhu cầu thường gặp và lựa chọn riêng cho lần đề nghị. Vị trí chỉ phục vụ hoàn cảnh đã chọn. Thông tin đo lường gắn người dùng được xóa, tổng hợp hoặc khử định danh trong 90 ngày. Dữ liệu cá nhân không được dùng để huấn luyện hay chia sẻ ngoài mục đích đã cho phép. Kết quả phân tích phụ thuộc vào cơ sở đầu vào và phải được tính lại hoặc đánh dấu hết hiệu lực khi cơ sở thay đổi [\[7\]](#ref-7), [\[9\]](#ref-9).

<a id="sec-1-7"></a>

## 1.7 Yêu cầu giao diện, phần cứng, phần mềm

Phạm vi sản phẩm bao gồm Android 10 trở lên và iOS 15 trở lên với kết nối mạng. Người dùng cần phân biệt trạng thái đang tải, không có dữ liệu, từ chối truy cập và lỗi dịch vụ bằng nội dung đọc được. Các minh họa ở mục 3.4 dùng khung điện thoại theo bố cục iPhone. Trên iPad, số cột tăng theo chiều rộng khả dụng. Các nhãn tiếng Anh được giữ theo giao diện. Yêu cầu đánh giá khả năng sử dụng tiếng Việt áp dụng riêng cho hành trình bản địa hóa.

Ứng dụng chỉ yêu cầu quyền máy ảnh, thư viện và vị trí tại thao tác liên quan. Từ chối máy ảnh không ngăn chọn ảnh có quyền truy cập hoặc nhập tay. Thiết bị cần hiển thị bản duyệt mà không che thao tác xác nhận khi phóng to chữ. Phía máy chủ cần môi trường chạy Java, kho quan hệ bền vững, kho ảnh riêng và kết nối bảo vệ tới dịch vụ ngoài. Điều kiện đo có thể lặp lại được trình bày tại mục 4.1.

<a id="sec-1-8"></a>

## 1.8 Yêu cầu phi chức năng

Các tình huống dưới đây chuyển yêu cầu chất lượng thành kích thích và phản ứng có thể quan sát. Mỗi thay đổi đều phải duy trì quyền riêng tư của người dùng và bản ghi đã được chấp nhận [\[7\]](#ref-7), [\[10\]](#ref-10).

<a id="tbl-1-09"></a>

**Bảng 1.9. Thuộc tính chất lượng và tình huống kiểm định**

| Thuộc tính chất lượng | Mục tiêu chất lượng | Ý nghĩa đối với hệ thống |
| --- | --- | --- |
| Bảo mật · ASR-SEC-001 | Khi tài khoản khác yêu cầu ảnh hoặc tủ riêng, số lần truy cập trái phép thành công bằng 0 trong bộ tình huống. | Kiểm tra cả phiên và chủ đối tượng, kể cả khi đã biết mã món. |
| Riêng tư · ASR-SEC-002 | Sau gỡ, ngừng sử dụng ngay. Giới hạn xóa dữ liệu thuộc diện phải xóa là 30 ngày, dữ liệu đo gắn người dùng là 90 ngày. | Duy trì công việc dọn dẹp có thể tiếp tục sau lỗi. |
| Tin cậy · ASR-REL-001 | Khi mất phản hồi sau ghi, thử lại cùng ý định chỉ tạo một hiệu lực. | Khóa và kết quả cùng bền vững qua khởi động lại. |
| Toàn vẹn khái niệm · ASR-CON-001 | Khi đổi thứ tự món hoặc đổi bối cảnh, chỉ đếm các tập duy nhất trên cùng cơ sở. | Kết quả chưa đủ căn cứ không được hiển thị như số 0. |
| Hiệu năng · ASR-PERF-001 | Sau nhận ảnh, p95 xử lý ≤ 5 giây. Với 100 món, p95 gợi ý < 3 giây. | Đo đến lúc có kết quả dùng được, tránh chỉ đo truy vấn. |
| Tương tác · ASR-INT-001 | Thời tiết không làm chậm đánh giá quá 2 giây. Mọi tình huống lỗi hỗ trợ nhập liệu đại diện đều có cách nhập tay. | Cô lập lỗi phụ thuộc, giữ điều kiện hợp lệ còn áp dụng. |
| Khả dụng và phục hồi · ASR-REL-002 | Sau sự cố có thể phục hồi bằng khởi động lại, chức năng cốt lõi hoạt động trong 5 phút. | Đối chiếu hồ sơ trước và sau, không làm mất thao tác đã ghi. |
| Khả dụng với người dùng · ASR-USE-001 | Ít nhất 5 người đại diện, mục tiêu ≥ 80% hoàn tất không trợ giúp cho từng tác vụ. Không còn trở ngại nghiêm trọng. | Kiểm tra thông báo, điều hướng và khả năng khắc phục sai sót. |
| Tiếp cận | Khi phóng chữ đến 200%, thao tác chính vẫn dùng được. Vùng chạm khoảng 48 dp trên Android và 44 pt trên iOS. | Kiểm tra bằng TalkBack và VoiceOver, không chỉ dựa vào màu. |
| Khả năng mở rộng | 20 người đăng nhập hoạt động đồng thời không gây lẫn chủ, hỏng trạng thái hoặc trùng hiệu lực. | Kiểm tra tranh chấp bên cạnh đo thời gian xử lý. |
| Kiểm thử và hỗ trợ · ASR-TEST-001 | Khi điều tra một yêu cầu, đối chiếu được kết quả, thời lượng và nguyên nhân giới hạn mà không lộ bí mật. | Tách dữ liệu kiểm chứng khỏi nội dung cá nhân. |
| Bảo trì | Khi thay nhà cung cấp, hợp đồng nghiệp vụ ổn định và kiểm tra biên phụ thuộc vẫn đạt. | Cô lập phần chuyển đổi ở bộ thích nghi. |

<a id="sec-2"></a>

# Chương 2. CƠ SỞ LÝ THUYẾT

<a id="sec-2-1"></a>

## 2.1 Các ngôn ngữ lập trình và công cụ sử dụng

Một lần thêm áo có thể đi qua màn hình, giao thức truyền dữ liệu, cơ chế xác thực, bộ kiểm tra ảnh và giao dịch lưu hồ sơ. Nhóm thực hiện lựa chọn công nghệ theo nhiệm vụ ở từng biên. Các phiên bản được đối chiếu với cấu hình xây dựng và khai báo phụ thuộc của hai ứng dụng [\[11\]](#ref-11).

<a id="sec-2-1-1"></a>

### 2.1.1 Java 21 và Spring Boot 4.1.1

#### Giới thiệu

Java biểu diễn các kiểu nghiệp vụ như số tiền có đơn vị tiền tệ và tập chất liệu. Spring Boot tập hợp cấu hình, bộ xử lý HTTP và các thành phần truy cập hạ tầng trong một ứng dụng chạy độc lập [\[12\]](#ref-12).

#### Ưu điểm

Kiểu dữ liệu tường minh giúp phát hiện trường hợp truyền nhầm mã thuộc tính. Cấu hình phụ thuộc tập trung tạo điều kiện thay đổi bộ lưu trữ khi kiểm thử.

#### Nhược điểm

Quá trình khởi tạo ngữ cảnh ứng dụng tốn tài nguyên hơn một kiểm thử quy tắc thuần Java. Phụ thuộc vào lớp khung trong mô hình còn làm tăng chi phí thay đổi.

#### Lý do lựa chọn

Quy tắc lưu áo cần dùng chung cho nhập tay, danh mục và nhập lô. Java giữ quy tắc trong lớp miền, còn Spring ghép các thành phần giao tiếp khi khởi động.

<a id="sec-2-1-2"></a>

### 2.1.2 Spring Security, JWT và quản lý phiên

#### Giới thiệu

Spring Security xử lý yêu cầu mang mã truy cập Bearer. Sau khi xác minh JWT, hệ thống đối chiếu phiên bền vững để xác định người đang sử dụng [\[13\]](#ref-13).

#### Ưu điểm

Cùng một chuỗi kiểm tra bảo vệ cả phản hồi JSON và luồng ảnh. Đăng xuất có hiệu lực với phiên tương ứng ngay cả khi JWT còn hạn.

#### Nhược điểm

Kiểm tra phiên tạo thêm truy vấn và khiến quyền truy cập phụ thuộc vào khả năng đọc trạng thái phiên. Nhiều yêu cầu làm mới đồng thời có thể dùng lại mã đã tiêu thụ.

#### Lý do lựa chọn

Tủ đồ và ảnh cá nhân cần thu hồi quyền chủ động. Ứng dụng phối hợp một lần làm mới cho cùng phiên, còn máy chủ quản lý việc luân chuyển và phát hiện dùng lại.

<a id="sec-2-1-3"></a>

### 2.1.3 Spring JDBC và JdbcClient

#### Giới thiệu

JDBC chuyển câu lệnh cùng tham số đến PostgreSQL. JdbcClient hỗ trợ khai báo truy vấn, truyền giá trị và ánh xạ kết quả sang kiểu của ứng dụng [\[14\]](#ref-14).

#### Ưu điểm

Điều kiện chủ sở hữu, trạng thái hiện tại và phiên bản xuất hiện ngay trong câu lệnh cập nhật. Có thể kiểm tra thứ tự khóa và số dòng bị tác động.

#### Nhược điểm

Nhóm thực hiện phải đồng bộ ánh xạ cột và kiểu Java, kể cả khi truy vấn tổng hợp nhiều tập giá trị. Lỗi cú pháp cần được phát hiện trên cơ sở dữ liệu thực.

#### Lý do lựa chọn

Tác vụ sửa món cần phân biệt không đổi, sai phiên bản và mất quyền. Truy vấn tường minh giúp kiểm soát chính xác lúc thay thế các dòng chất liệu, phong cách.

<a id="sec-2-1-4"></a>

### 2.1.4 PostgreSQL và Flyway

#### Giới thiệu

PostgreSQL quản lý một cơ sở dữ liệu quan hệ với các lược đồ theo miền. Flyway duy trì thứ tự phiên bản của các thay đổi cấu trúc [\[15\]](#ref-15), [\[16\]](#ref-16).

#### Ưu điểm

Giao dịch bảo vệ đồng thời món, liên kết ảnh và kết quả xác nhận. Ràng buộc duy nhất tác động cả khi hai yêu cầu đến từ hai luồng khác nhau.

#### Nhược điểm

Truy vấn kéo dài có thể làm tăng thời gian giữ khóa. Thay đổi cột cần xét cả dữ liệu cũ và sự tương thích của ứng dụng khi chuyển phiên bản.

#### Lý do lựa chọn

Xác nhận từng ảnh trong lô cần đặc tính nguyên tử cục bộ. Việc nâng cấp bằng tập lệnh có thứ tự cho phép kiểm tra lại cả trường hợp chuyển bảng sang lược đồ riêng.

<a id="sec-2-1-5"></a>

### 2.1.5 Amazon Simple Storage Service

#### Giới thiệu

Amazon S3 lưu đối tượng ảnh theo khóa. Ứng dụng giữ siêu dữ liệu và quyền liên kết trong PostgreSQL. Chính sách chặn truy cập công khai hỗ trợ việc giữ ảnh riêng tư [\[17\]](#ref-17).

#### Ưu điểm

Luồng đọc ảnh tách khỏi truy vấn danh sách. Có thể dọn đối tượng bị bỏ dở mà không tải toàn bộ dữ liệu nhị phân vào giao dịch hồ sơ.

#### Nhược điểm

Ghi đối tượng và cam kết giao dịch có thể thành công độc lập. Một lần xóa theo khóa cũng cần được đánh giá theo chính sách lưu phiên bản và bản sao.

#### Lý do lựa chọn

Hệ thống ghi ý định trước khi tải và chỉ gắn ảnh đã sẵn sàng. Máy chủ cấp nội dung sau kiểm tra quyền, giữ khóa đối tượng ngoài giao diện người dùng.

<a id="sec-2-1-6"></a>

### 2.1.6 Thư giao dịch qua SMTP

#### Giới thiệu

SMTP là giao thức chuyển thư giữa các thành phần gửi và nhận thư [\[18\]](#ref-18). Dịch vụ thư giao dịch chuyển hướng dẫn khôi phục đến địa chỉ đã liên kết.

#### Ưu điểm

Tách khâu chuyển thư khỏi xác thực mật khẩu. Người dùng có thể quay lại thao tác từ hướng dẫn hợp lệ.

#### Nhược điểm

Máy chủ thư nhận yêu cầu không bảo đảm người dùng nhận được thư ngay. Thư đến muộn có thể mang liên kết đã bị thay thế.

#### Lý do lựa chọn

Hệ thống kiểm tra hiệu lực ở thời điểm dùng và cho phép yêu cầu hướng dẫn mới. Thông báo bên ngoài nhất quán với cả địa chỉ không có tài khoản.

<a id="sec-2-1-7"></a>

### 2.1.7 Open-Meteo và dữ liệu môi trường

#### Giới thiệu

Open-Meteo cung cấp điều kiện hiện tại theo tọa độ và thời điểm hiệu lực [\[19\]](#ref-19). OpenMeteoWeatherProvider ánh xạ thông tin mô phỏng khí tượng sang ngữ nghĩa thời tiết của ứng dụng.

#### Ưu điểm

Vị trí thủ công và vị trí do thiết bị cung cấp dùng chung một yêu cầu. Có thể kiểm tra độ mới dựa trên thời gian của dữ liệu.

#### Nhược điểm

Độ trễ mạng, dữ liệu cũ hoặc sai đơn vị có thể làm một phản hồi kỹ thuật thành công trở nên vô dụng.

#### Lý do lựa chọn

Hệ thống gửi điểm làm tròn cùng tham số cố định. Hạn chờ chung và trạng thái không có thời tiết giúp duy trì các điều kiện phối còn xác định được.

<a id="sec-2-1-8"></a>

### 2.1.8 REST và OpenAPI

#### Giới thiệu

Giao diện HTTP biểu diễn tài nguyên bằng JSON và truyền ảnh qua kênh nội dung thích hợp. OpenAPI 3.1.0 mô tả đường dẫn, yêu cầu, phản hồi và yêu cầu xác thực [\[20\]](#ref-20).

#### Ưu điểm

Hợp đồng ghi rõ các giá trị có thể bỏ qua, điều kiện phiên bản và mã lỗi. Có thể đối chiếu thao tác công bố với trình xử lý thực tế.

#### Nhược điểm

Cấu trúc thông điệp tự nó không biểu đạt đầy đủ sự cạnh tranh giữa hai thiết bị hoặc ảnh hưởng của một phản hồi bị mất.

#### Lý do lựa chọn

Cùng một ca thêm món có thể cần nhiều thao tác HTTP. Đặc tả phối hợp với sơ đồ tuần tự để giải thích thời điểm bản ghi trở thành dữ liệu sở hữu.

<a id="sec-2-1-9"></a>

### 2.1.9 TypeScript, React Native và Expo

#### Giới thiệu

TypeScript diễn đạt kiểu thuộc tính và tham số điều hướng. React Native 0.88.1 tổ chức giao diện từ thành phần gốc của thiết bị [\[21\]](#ref-21). Dự án sử dụng Expo SDK 58 cùng các tiện ích chọn ảnh và mở trang ngoài.

#### Ưu điểm

Mã màn hình có thể dùng chung hợp đồng kiểu với các hàm kiểm tra. Các khả năng máy ảnh và thư viện được gọi theo thao tác của người dùng.

#### Nhược điểm

Kiểu tĩnh không xác nhận nội dung nhận qua mạng. Quyền hệ điều hành, vùng an toàn và kích thước chữ khác nhau theo thiết bị.

#### Lý do lựa chọn

Tách màn hình duyệt món khỏi khâu chọn ảnh giúp cùng một biểu mẫu phục vụ nhiều nguồn. Nhóm thực hiện kiểm tra riêng các nhánh từ chối quyền và quay lại ứng dụng.

<a id="sec-2-1-10"></a>

### 2.1.10 Expo Router

#### Giới thiệu

Expo Router ánh xạ tệp trong thư mục app thành tuyến, dùng bố cục lồng nhau để tổ chức ngăn xếp và thẻ điều hướng [\[22\]](#ref-22).

#### Ưu điểm

Có thể truy vết từ một tuyến động đến màn hình chi tiết. Bộ lọc toàn màn hình duy trì đường quay lại tủ đồ.

#### Nhược điểm

Tham số tuyến có thể không hợp lệ hoặc trỏ đến món vừa bị gỡ. Cấu trúc tệp không tự kiểm tra quyền đọc.

#### Lý do lựa chọn

Mã món được truyền qua tuyến item/[id]. Màn hình kiểm tra tham số và tải trạng thái hiện hành thay vì đưa toàn bộ hồ sơ riêng vào địa chỉ.

<a id="sec-2-1-11"></a>

### 2.1.11 TanStack Query và Zustand

#### Giới thiệu

TanStack Query v5 điều phối dữ liệu đọc theo khóa truy vấn và làm mất hiệu lực dữ liệu cần tải lại [\[23\]](#ref-23). Zustand v5 quản lý trạng thái tương tác như bảng thao tác nhanh và tiến trình chọn ảnh.

#### Ưu điểm

Danh sách có thể được làm mới độc lập với việc mở bảng chọn. Tiến trình nhập vẫn có thể được đưa về thanh phụ khi người dùng đổi màn hình.

#### Nhược điểm

Hai nơi cùng lưu bản sao hồ sơ dễ dẫn đến khác biệt. Khóa truy vấn thiếu phạm vi tài khoản có thể làm lộ dữ liệu khi đổi người dùng.

#### Lý do lựa chọn

Máy chủ giữ kết quả đã chấp nhận. Ứng dụng phân biệt lựa chọn tạm thời với dữ liệu đọc được và xóa trạng thái riêng theo vòng đời phiên.

<a id="sec-2-1-12"></a>

### 2.1.12 Zod và Uniwind

#### Giới thiệu

Zod v4 kiểm tra giá trị nhận lúc chạy tại biên dữ liệu. Uniwind đưa các quy ước màu, khoảng cách và kiểu chữ vào thành phần React Native [\[11\]](#ref-11).

#### Ưu điểm

Phản hồi sai cấu trúc được nhận diện trước khi hiển thị. Nút, nhãn và trạng thái được chọn có hình thức nhất quán giữa nhiều màn hình.

#### Nhược điểm

Lược đồ kiểm tra phải theo kịp hợp đồng. Một lớp trình bày dùng chung có thể không phù hợp với mọi kích cỡ chữ và kiểu tương tác.

#### Lý do lựa chọn

Trình khách tách lỗi dữ liệu khỏi lỗi HTTP. Hệ thống thiết kế giữ màu xanh ngọc cho lựa chọn và vẫn dùng văn bản để thông báo lỗi hoặc thiếu thông tin.

<a id="sec-2-1-13"></a>

### 2.1.13 Maven và bộ công cụ kiểm thử

#### Giới thiệu

Maven Wrapper cố định công cụ xây dựng. JUnit Jupiter, AssertJ và Mockito hỗ trợ kiểm tra hành vi. Testcontainers cung cấp cơ sở dữ liệu cô lập và ArchUnit kiểm tra quan hệ phụ thuộc [\[11\]](#ref-11).

#### Ưu điểm

Có thể kiểm tra quy tắc miền nhanh, sau đó đối chiếu cạnh tranh thật với PostgreSQL. Ràng buộc phụ thuộc được kiểm tra lặp lại khi thay đổi mã.

#### Nhược điểm

Kiểm tra tích hợp cần môi trường chạy bộ chứa và thời gian khởi động. Các kiểm tra đơn vị riêng lẻ không chứng minh được thứ tự khóa.

#### Lý do lựa chọn

Nhóm thực hiện dùng Surefire cho nhóm kiểm tra nhanh và Failsafe cho kiểm tra tích hợp. Báo cáo bắt buộc giúp phát hiện trường hợp công cụ bỏ qua một nhóm quan trọng.

<a id="sec-2-1-14"></a>

### 2.1.14 Docker, GitHub Actions và GHCR

#### Giới thiệu

Docker đóng gói ứng dụng cùng môi trường chạy. GitHub Actions điều phối xác minh, xây dựng và kiểm tra ảnh bộ chứa. GitHub Container Registry lưu phiên bản phân phối [\[24\]](#ref-24).

#### Ưu điểm

Cùng tệp JAR đã kiểm tra đi vào ảnh đóng gói. Định danh nội dung giúp chọn lại bản phát hành cụ thể.

#### Nhược điểm

Kho ảnh cần phân quyền công bố và quản lý phiên bản. Một ảnh chạy được trong kiểm tra tối thiểu vẫn cần cấu hình dữ liệu và giám sát thích hợp ở nơi vận hành.

#### Lý do lựa chọn

Chuỗi công việc chỉ công bố ảnh đã qua kiểm tra. Tách việc phân phối khỏi quyết định đưa phiên bản vào môi trường phục vụ người dùng.

<a id="sec-2-2"></a>

## 2.2 Các mô hình AI áp dụng

<a id="sec-3"></a>

# Chương 3. PHÂN TÍCH VÀ THIẾT KẾ HỆ THỐNG

<a id="sec-3-1"></a>

## 3.1 Kiến trúc hệ thống

Quyết định đặt một dữ kiện ở đâu quan trọng nhất khi nhiều thao tác diễn ra cùng lúc. Một ảnh vừa tải có thể bị hủy, một món đang phối có thể bị gỡ và một yêu cầu ghi nhận mặc có thể đến hai lần. Kiến trúc phân chia trách nhiệm theo bên có quyền xác nhận từng dữ kiện và chỉ cho phép các thành phần khác sử dụng dữ kiện qua hợp đồng xác định [\[25\]](#ref-25).

<a id="sec-3-1-1"></a>

### 3.1.1 Logical View

Trong phạm vi nào một thông tin có giá trị quyết định? Tủ đồ xác định món nào còn thuộc người dùng. Miền phối đồ quyết định bộ nào hợp lệ cho yêu cầu cụ thể. Một ứng viên có thể tạo thêm nhiều bộ giả định mà vẫn nằm ngoài danh sách sở hữu. Hình dưới thể hiện năm ngữ cảnh nghiệp vụ và khả năng đo lường hỗ trợ trong cùng khối ứng dụng.

<a id="fig-3-01"></a>

![Phạm vi hệ thống và trách nhiệm của các mô-đun](assets/diagrams/logical.svg)

**Hình 3.1. Phạm vi hệ thống và trách nhiệm của các mô-đun**

<a id="tbl-3-01"></a>

**Bảng 3.1. Phân định trách nhiệm và hợp đồng giữa các miền**

| Thành phần | Thông tin có thẩm quyền | Hợp đồng và giới hạn |
| --- | --- | --- |
| Identity | Tài khoản, phiên, khôi phục | AuthenticatedAccount chuyển danh tính đã xác minh. Miền khác không nhận mật khẩu hoặc mã làm mới. |
| Personal Context | Phong cách, nhu cầu, khai báo tùy chọn, vị trí và thời tiết | CurrentPersonalContext.find trả DeclaredPersonalContext hoặc trạng thái vắng mặt cho phong cách và nhu cầu. Dữ liệu vị trí có cơ sở phiên bản và thời điểm riêng. |
| Wardrobe | Món, ảnh riêng, chỉ mục danh mục và xác nhận từng mục nhập | Cung cấp thông tin món hiện tại và dấu nhận diện tối thiểu khi đã gỡ. Danh mục chỉ cung cấp dữ kiện tham khảo. |
| Outfit Advice and Use | Bộ phối, tính hợp lệ, phản hồi, lần mặc và tương tác về bộ | Cung cấp bộ phân biệt trên một bối cảnh. Bản công bố là biểu diễn giới hạn của bộ, độc lập với hồ sơ tủ. |
| Wardrobe Intelligence | Bằng chứng khai thác, mức bao phủ, thiếu hụt và giá trị tăng thêm | Nhận dữ liệu do miền sở hữu công bố. Trả cơ sở tính và trạng thái đủ hay thiếu bằng chứng. |
| Product Measurement | Sự kiện đo đã tối thiểu hóa | Nhận thông tin cần thiết để tổng hợp. Lỗi tiếp nhận không đảo ngược nghiệp vụ chính. |

Đối với các chức năng mở rộng, thiết kế trong báo cáo đặt danh mục cùng miền quản lý mô tả trang phục, còn cảm hứng, hội thoại và bản xem thử đi cùng miền sử dụng bộ. Cách phân bổ này giới hạn dữ liệu đi qua biên. Chẳng hạn, bản xem thử chỉ cần biểu diễn được phép của bộ đã chọn. Trợ lý không được cấp quyền ghi vào tủ đồ khi người dùng gửi ảnh. Hợp đồng thời tiết chuyển kết quả theo vị trí đã chọn, độc lập với hợp đồng đọc phong cách.

<a id="sec-3-1-2"></a>

### 3.1.2 Runtime View

<a id="sec-3-1-2-1"></a>

#### 3.1.2.1 Đăng nhập và luân chuyển phiên

Việc đăng nhập tạo phiên riêng cho thiết bị. Mỗi lần làm mới tiêu thụ một mã duy nhất trong giao dịch. Khi phát hiện mã đã bị dùng lại, hệ thống thu hồi phiên liên quan. Nếu phản hồi làm mới thất lạc, gửi lại mã cũ có thể dẫn đến yêu cầu đăng nhập lại.

<a id="fig-3-02"></a>

![Tương tác khi đăng nhập và luân chuyển phiên](assets/diagrams/runtime-1.svg)

**Hình 3.2. Tương tác khi đăng nhập và luân chuyển phiên**

<a id="sec-3-1-2-2"></a>

#### 3.1.2.2 Thêm món có ảnh hoặc nhập tay

Dữ liệu ảnh đi qua khâu kiểm tra trước khi liên kết. Ghi ảnh lên S3 nằm ngoài giao dịch lưu món. Người dùng có thể bỏ qua ảnh. Nếu mất phản hồi xác nhận, khóa thao tác cũ cho phép xem lại kết quả mà không tạo thêm món.

<a id="fig-3-03"></a>

![Tương tác khi thêm món có ảnh hoặc nhập tay](assets/diagrams/runtime-2.svg)

**Hình 3.3. Tương tác khi thêm món có ảnh hoặc nhập tay**

<a id="sec-3-1-2-3"></a>

#### 3.1.2.3 Xác nhận từng mục trong lô

Lô có tối đa 20 mục, mỗi chủ có tối đa ba lô hoạt động. Tổng dung lượng tối đa theo giới hạn từng ảnh là 300.000.000 byte cho 20 ảnh. Lô có thời hạn bảy ngày, còn ảnh chờ có thời hạn riêng. Ứng dụng đưa từng ảnh lên tuần tự và giữ thông tin sửa nháp phía trình khách.

<a id="fig-3-04"></a>

![Tương tác khi xác nhận từng mục trong lô](assets/diagrams/runtime-3.svg)

**Hình 3.4. Tương tác khi xác nhận từng mục trong lô**

<a id="sec-3-1-2-4"></a>

#### 3.1.2.4 Chọn bộ và ghi nhận mặc

Bước xem lựa chọn chỉ đọc. Khi người dùng thực hiện Wear This Today, hệ thống xác minh lại quyền và tính hợp lệ vì tủ đồ có thể đổi sau lúc gợi ý. Lịch sử ghi theo ngày địa phương của sự kiện. Việc đánh giá thích hay không thích có đích và giao dịch riêng.

<a id="fig-3-05"></a>

![Tương tác khi chọn bộ và ghi nhận mặc](assets/diagrams/runtime-4.svg)

**Hình 3.5. Tương tác khi chọn bộ và ghi nhận mặc**

<a id="sec-3-1-2-5"></a>

#### 3.1.2.5 Đánh giá tác dụng của một món dự định mua

Hai phép đánh giá sử dụng cùng thời tiết, ưu tiên, định danh món và phiên bản quy tắc. Mọi biến động làm mất khả năng so sánh phải được chỉ ra. Việc xem ứng viên không bắt đầu giao dịch ghi món.

<a id="fig-3-06"></a>

![Tương tác khi đánh giá tác dụng của một món dự định mua](assets/diagrams/runtime-5.svg)

**Hình 3.6. Tương tác khi đánh giá tác dụng của một món dự định mua**

Khi dừng lô, thao tác dừng lấy khóa độc quyền trên lô. Mục đã cam kết vẫn được giữ. Thao tác nhập chỉ được tiếp tục nếu kiểm tra trạng thái lô thành công. Việc cấp lại ảnh hết hạn không mở lại lô đã dừng.

<a id="sec-3-1-3"></a>

### 3.1.3 Implementation View

Ở thời điểm chạy, yêu cầu đi từ bộ điều khiển đến dịch vụ ứng dụng rồi tới PostgreSQL. Ở thời điểm biên dịch, bộ thích nghi JDBC phụ thuộc vào giao diện cổng do tầng ứng dụng khai báo. Hai chiều này khác nhau vì dịch vụ nghiệp vụ không cần biết thư viện nào thực thi câu truy vấn.

<a id="fig-3-07"></a>

![Phụ thuộc mã nguồn và vị trí các cổng giao tiếp](assets/diagrams/implementation.svg)

**Hình 3.7. Phụ thuộc mã nguồn và vị trí các cổng giao tiếp**

Ví dụ, WardrobeGarmentController nhận dữ liệu web và chuyển ngữ nghĩa lệnh cho ReviseGarmentService. Dịch vụ ghép các trường có mặt với hồ sơ cũ, kiểm tra toàn bộ GarmentProfile và yêu cầu cổng ghi có điều kiện. JdbcGarmentRepository thực hiện câu lệnh theo chủ, phiên bản và trạng thái còn sử dụng. Nếu kết quả không đổi, phiên bản không tăng. Phần cấu hình liên kết các lớp ngoài với giao diện bên trong. Đường ngắt nét giữa hai ứng dụng biểu thị sự phụ thuộc vào hợp đồng trao đổi.

<a id="sec-3-1-4"></a>

### 3.1.4 Deployment View

Bản triển khai phân tách vùng thiết bị không tin cậy, điểm nhận HTTPS, tiến trình nghiệp vụ, vùng dữ liệu và dịch vụ ngoài. Mũi tên nét đứt bên dưới mô tả phân phối phần mềm. Lưu lượng người dùng không đi qua kho ảnh bộ chứa.

<a id="fig-3-08"></a>

![Các vùng triển khai và kênh phân phối phiên bản](assets/diagrams/deployment.svg)

**Hình 3.8. Các vùng triển khai và kênh phân phối phiên bản**

Máy chủ nhận bí mật qua cấu hình vận hành và chỉ cấp quyền cần thiết cho dịch vụ. Kho ảnh riêng chặn truy cập công khai. Chính sách xóa yêu cầu kiểm tra vùng lưu không bật lưu phiên bản, không có khóa đối tượng hay bản sao khôi phục nằm ngoài kiểm soát. Việc sử dụng S3 không ràng buộc vị trí đặt tiến trình Java hay PostgreSQL. Vùng thực thi cần giám sát tài nguyên xử lý ảnh để áp lực giải mã không làm tê liệt đăng nhập hoặc xem tủ đồ.

<a id="sec-3-1-5"></a>

### 3.1.5 Architectural Decisions

Nhóm thực hiện so sánh phương án theo tác động đến luồng sử dụng và chi phí kiểm soát sai lệch. Mã ADA được giữ theo hồ sơ phân tích và quyết định lựa chọn [\[26\]](#ref-26), [\[27\]](#ref-27). Mỗi cột ứng với một phương án thực sự được xem xét.

<a id="sec-3-1-5-1"></a>

#### 3.1.5.1 ADA-001 — Tổ chức lõi nghiệp vụ

**Bối cảnh**

Một lần xác nhận lô đồng thời thay đổi trạng thái ảnh, món và mục nhập. Chia nhỏ quyền ghi có thể để lại một mục đã được nhận nhưng không có món tương ứng.

**Các phương án được xem xét**

A. Khối mô-đun · B. Khối phân tầng chung · C. Vi dịch vụ

**So sánh và đánh đổi**

<a id="tbl-3-02"></a>

**Bảng 3.2. ADA-001 — Tổ chức lõi nghiệp vụ**

| Tiêu chí | Khối mô-đun | Khối phân tầng chung | Vi dịch vụ |
| --- | --- | --- | --- |
| Thuận lợi | Giao dịch cục bộ và ranh giới rõ | Khởi tạo ít thành phần | Có thể mở rộng riêng |
| Đánh đổi | Cần kiểm tra phụ thuộc | Nghiệp vụ dễ truy cập chéo | Phải xử lý lỗi phân tán |

**Quyết định**

Nhóm thực hiện chọn phương án A (Khối mô-đun).

**Lý do lựa chọn**

Các thay đổi liên quan chặt chẽ có thể cam kết cùng nhau trong khi từng miền giữ quyền riêng đối với quy tắc của mình.

**Tác động**

Phát hành lõi theo cùng phiên bản, kiểm tra kiến trúc tự động và duy trì tiến trình xử lý ảnh riêng.

<a id="sec-3-1-5-2"></a>

#### 3.1.5.2 ADA-002 — Nền tảng chạy nghiệp vụ

**Bối cảnh**

Một yêu cầu đổi phiên phải phối hợp xác thực, kiểm tra mã đã dùng và cập nhật nhiều dòng theo cùng kết quả.

**Các phương án được xem xét**

A. Java với Spring Boot · B. Python cho lõi

**So sánh và đánh đổi**

<a id="tbl-3-03"></a>

**Bảng 3.3. ADA-002 — Nền tảng chạy nghiệp vụ**

| Tiêu chí | Java với Spring Boot | Python cho lõi |
| --- | --- | --- |
| Thuận lợi | Kiểu tường minh, hỗ trợ giao dịch và bảo mật | Thuận tiện chia sẻ hệ sinh thái xử lý ảnh |
| Đánh đổi | Cần cấu hình vòng đời thành phần | Cần tổ chức lại cơ chế phiên và giao dịch tương đương |

**Quyết định**

Nhóm thực hiện chọn phương án A (Java với Spring Boot).

**Lý do lựa chọn**

Dùng Java cho lõi giúp thống nhất trình xử lý HTTP, kiểm tra phiên và truy cập JDBC mà không buộc phần phân tích ảnh dùng chung môi trường chạy.

**Tác động**

Giữ biên DTO tách khỏi miền và kiểm tra tương thích khi thay đổi hợp đồng với tiến trình riêng.

<a id="sec-3-1-5-3"></a>

#### 3.1.5.3 ADA-003 — Nơi lưu trạng thái chính

**Bối cảnh**

Email chuẩn hóa phải duy nhất. Một thao tác thêm món phải tạo đồng thời hồ sơ và các tập giá trị liên quan.

**Các phương án được xem xét**

A. PostgreSQL · B. MongoDB · C. Kết hợp hai kho chính

**So sánh và đánh đổi**

<a id="tbl-3-04"></a>

**Bảng 3.4. ADA-003 — Nơi lưu trạng thái chính**

| Tiêu chí | PostgreSQL | MongoDB | Kết hợp hai kho chính |
| --- | --- | --- | --- |
| Thuận lợi | Khóa, ràng buộc và giao dịch quan hệ | Linh hoạt theo tài liệu | Tối ưu theo dạng dữ liệu |
| Đánh đổi | Phải quản lý phiên bản cấu trúc | Khó theo dõi quan hệ trải nhiều tài liệu | Phải phân xử sai lệch khi một kho lỗi |

**Quyết định**

Nhóm thực hiện chọn phương án A (PostgreSQL).

**Lý do lựa chọn**

Bản ghi quan hệ chứa đủ dữ kiện để phân xử hai lần xác nhận cạnh tranh. Không cần thêm một nơi lưu hồ sơ có cùng thẩm quyền.

**Tác động**

Mỗi miền có lược đồ riêng và thay đổi có phiên bản. Ảnh nhị phân tách khỏi cơ sở dữ liệu.

<a id="sec-3-1-5-4"></a>

#### 3.1.5.4 ADA-004 — Biên xử lý hình ảnh

**Bối cảnh**

Xử lý ảnh có tài nguyên và vòng đời riêng. Kết quả phải quay lại màn hình duyệt trước khi ảnh hưởng tủ đồ.

**Các phương án được xem xét**

A. Tiến trình Python riêng tư · B. Cùng tiến trình lõi · C. Dịch vụ bên ngoài quản lý

**So sánh và đánh đổi**

<a id="tbl-3-05"></a>

**Bảng 3.5. ADA-004 — Biên xử lý hình ảnh**

| Tiêu chí | Tiến trình Python riêng tư | Cùng tiến trình lõi | Dịch vụ bên ngoài quản lý |
| --- | --- | --- | --- |
| Thuận lợi | Cô lập phụ thuộc và tài nguyên | Ít giao tiếp qua mạng | Giảm công vận hành |
| Đánh đổi | Có chi phí truyền dữ liệu | Sự cố dễ ảnh hưởng yêu cầu khác | Phải kiểm soát việc chuyển ảnh ra ngoài |

**Quyết định**

Nhóm thực hiện chọn phương án A (Tiến trình Python riêng tư).

**Lý do lựa chọn**

Biên riêng cho phép giới hạn dữ liệu đầu vào và phân biệt rõ kết quả gợi ý với lệnh ghi đã xác nhận.

**Tác động**

Chỉ lõi được gọi năng lực phân tích. Khi kết quả không dùng được, giao diện vẫn cho nhập tay.

<a id="sec-3-1-5-5"></a>

#### 3.1.5.5 ADA-005 — Hình thức nhận kết quả hỗ trợ

**Bối cảnh**

Người dùng đang duyệt một món cần biết khi nào thông tin có thể sửa được và khi nào nên tiếp tục bằng tay.

**Các phương án được xem xét**

A. Đồng bộ có hạn chờ · B. Công việc bất đồng bộ bền vững · C. Kết hợp hai cách

**So sánh và đánh đổi**

<a id="tbl-3-06"></a>

**Bảng 3.6. ADA-005 — Hình thức nhận kết quả hỗ trợ**

| Tiêu chí | Đồng bộ có hạn chờ | Công việc bất đồng bộ bền vững | Kết hợp hai cách |
| --- | --- | --- | --- |
| Thuận lợi | Một kết quả rõ ràng cho mỗi yêu cầu | Có thể tiếp tục sau gián đoạn | Linh hoạt theo thời gian xử lý |
| Đánh đổi | Cần hạn chế số yêu cầu giữ tài nguyên | Tăng trạng thái chờ và xử lý kết quả muộn | Hai đường kết thúc cần đối soát |

**Quyết định**

Nhóm thực hiện chọn phương án A (Đồng bộ có hạn chờ).

**Lý do lựa chọn**

Một phản hồi hoàn chỉnh với giới hạn chờ cho phép chuyển ngay sang nhập tay nếu thiếu kết quả tin cậy.

**Tác động**

Kết quả về muộn không được ghi đè hồ sơ đã duyệt. Lô ảnh dùng cơ chế xác nhận từng mục độc lập.

<a id="sec-3-1-5-6"></a>

#### 3.1.5.6 ADA-006 — Cách kết nối dịch vụ ngoài

**Bối cảnh**

Một lỗi nhà cung cấp thời tiết phải được diễn đạt bằng ngôn ngữ bối cảnh mà người dùng hiểu được.

**Các phương án được xem xét**

A. Cổng và bộ thích nghi hẹp · B. Dùng trực tiếp SDK trong nghiệp vụ

**So sánh và đánh đổi**

<a id="tbl-3-07"></a>

**Bảng 3.7. ADA-006 — Cách kết nối dịch vụ ngoài**

| Tiêu chí | Cổng và bộ thích nghi hẹp | Dùng trực tiếp SDK trong nghiệp vụ |
| --- | --- | --- |
| Thuận lợi | Tách đơn vị, lỗi và định dạng | Giảm mã chuyển tiếp ban đầu |
| Đánh đổi | Cần duy trì ánh xạ | Đổi nhà cung cấp ảnh hưởng nhiều luồng |

**Quyết định**

Nhóm thực hiện chọn phương án A (Cổng và bộ thích nghi hẹp).

**Lý do lựa chọn**

Bộ thích nghi có thể từ chối thời điểm vô lý hay câu trả lời sai đơn vị trước khi chúng đi vào quy tắc sử dụng.

**Tác động**

Phải kiểm thử cả hợp đồng nội bộ và biên gọi thật. Không đưa dữ liệu thừa của nhà cung cấp vào hồ sơ.

<a id="sec-3-1-5-7"></a>

#### 3.1.5.7 ADA-007 — Lưu trữ và phân phối ảnh

**Bối cảnh**

Ảnh có dung lượng lớn và chỉ được hiển thị sau khi xác định người yêu cầu có quyền đối với món.

**Các phương án được xem xét**

A. Kho đối tượng riêng · B. Trường nhị phân trong CSDL · C. Hệ tệp bền vững riêng

**So sánh và đánh đổi**

<a id="tbl-3-08"></a>

**Bảng 3.8. ADA-007 — Lưu trữ và phân phối ảnh**

| Tiêu chí | Kho đối tượng riêng | Trường nhị phân trong CSDL | Hệ tệp bền vững riêng |
| --- | --- | --- | --- |
| Thuận lợi | Tách lưu ảnh và cấp quyền đọc | Chung giao dịch với hồ sơ | Truy cập đơn giản trên một máy |
| Đánh đổi | Phải đối soát hai tài nguyên | Tăng tải sao lưu và đọc | Khó chia sẻ và di chuyển |

**Quyết định**

Nhóm thực hiện chọn phương án A (Kho đối tượng riêng).

**Lý do lựa chọn**

Amazon S3 giữ đối tượng, còn máy chủ kiểm soát quyền và truyền nội dung. Cách này cho phép xem thông tin món ngay cả khi phần ảnh bị lỗi.

**Tác động**

Ghi nhận trạng thái chờ, xử lý đối tượng bỏ dở và xác minh nghĩa vụ xóa vật lý.

<a id="sec-3-1-5-8"></a>

#### 3.1.5.8 ADA-008 — Thẩm quyền của phiên và khôi phục

**Bối cảnh**

Sau khi đặt lại mật khẩu trên một thiết bị, các phiên khác của cùng tài khoản phải mất hiệu lực.

**Các phương án được xem xét**

A. CSDL chính · B. Redis bền vững riêng · C. CSDL và lớp tăng tốc Redis

**So sánh và đánh đổi**

<a id="tbl-3-09"></a>

**Bảng 3.9. ADA-008 — Thẩm quyền của phiên và khôi phục**

| Tiêu chí | CSDL chính | Redis bền vững riêng | CSDL và lớp tăng tốc Redis |
| --- | --- | --- | --- |
| Thuận lợi | Cùng giao dịch với thay đổi mật khẩu | Thao tác phiên chuyên biệt | Có thể giảm tải đọc |
| Đánh đổi | Thêm lần đọc kiểm tra phiên | Phải đồng bộ thu hồi với tài khoản | Nguy cơ giữ kết quả quyền cũ |

**Quyết định**

Nhóm thực hiện chọn phương án A (CSDL chính).

**Lý do lựa chọn**

Một nguồn kiểm tra duy nhất cho phép xử lý thu hồi toàn tài khoản trong cùng lần cam kết đặt lại mật khẩu.

**Tác động**

Kiểm tra phiên còn hiệu lực dù JWT chưa hết hạn và phân biệt đăng xuất một phiên với khôi phục tài khoản.

<a id="sec-3-1-5-9"></a>

#### 3.1.5.9 ADA-009 — Chống lặp thao tác logic

**Bối cảnh**

Mất gói trả lời sau cam kết khiến thiết bị không thể suy ra lần thêm đã thất bại.

**Các phương án được xem xét**

A. Điều phối trong CSDL · B. Chỉ ghi nhớ tạm thời · C. Sự kiện và bản chiếu độc lập

**So sánh và đánh đổi**

<a id="tbl-3-10"></a>

**Bảng 3.10. ADA-009 — Chống lặp thao tác logic**

| Tiêu chí | Điều phối trong CSDL | Chỉ ghi nhớ tạm thời | Sự kiện và bản chiếu độc lập |
| --- | --- | --- | --- |
| Thuận lợi | Khóa và hiệu lực cùng bền vững | Tra nhanh | Tách khâu xử lý |
| Đánh đổi | Cần quản lý dấu nhận diện tối thiểu | Mất thông tin khi tiến trình dừng | Có khoảng trễ khi đọc kết quả |

**Quyết định**

Nhóm thực hiện chọn phương án A (Điều phối trong CSDL).

**Lý do lựa chọn**

Khóa gắn chủ, nội dung và kết quả trong cùng giao dịch phân biệt gửi lại với ý định bổ sung một món giống hệt.

**Tác động**

So sánh dấu nội dung ban đầu kể cả sau sửa. Gửi lại sau khi gỡ không phục hồi món.

<a id="sec-3-1-5-10"></a>

#### 3.1.5.10 ADA-010 — Thời điểm tính lời khuyên

**Bối cảnh**

Một chiếc quần vừa bị gỡ có thể làm mất cơ sở của nhiều gợi ý và phép đếm mua sắm.

**Các phương án được xem xét**

A. Tính khi yêu cầu · B. Tính trước diện rộng · C. Kết hợp và kiểm tra căn cứ

**So sánh và đánh đổi**

<a id="tbl-3-11"></a>

**Bảng 3.11. ADA-010 — Thời điểm tính lời khuyên**

| Tiêu chí | Tính khi yêu cầu | Tính trước diện rộng | Kết hợp và kiểm tra căn cứ |
| --- | --- | --- | --- |
| Thuận lợi | Đọc đúng dữ liệu hiện hành | Trả kết quả nhanh khi trúng | Tái sử dụng có điều kiện |
| Đánh đổi | Tăng chi phí trên mỗi yêu cầu | Phải hủy nhiều kết quả sau thay đổi | Khó chứng minh khóa căn cứ đầy đủ |

**Quyết định**

Nhóm thực hiện chọn phương án A (Tính khi yêu cầu).

**Lý do lựa chọn**

Tính trên nguồn hiện tại với cùng quy tắc nhận diện bộ giúp số tăng thêm so sánh được với danh sách xem trước.

**Tác động**

Đo độ trễ toàn bộ thao tác, hiển thị kết quả cũ khi cơ sở thay đổi và yêu cầu đánh giá lại.

<a id="sec-3-1-5-11"></a>

#### 3.1.5.11 ADA-011 — Chiến lược lưu đệm

**Bối cảnh**

Một bản đệm thiếu phiên bản tủ hoặc dịp có thể trả về lời khuyên đã mất hiệu lực.

**Các phương án được xem xét**

A. Không dùng bộ đệm chuyên dụng · B. Đệm trong ứng dụng · C. Redis phân tán

**So sánh và đánh đổi**

<a id="tbl-3-12"></a>

**Bảng 3.12. ADA-011 — Chiến lược lưu đệm**

| Tiêu chí | Không dùng bộ đệm chuyên dụng | Đệm trong ứng dụng | Redis phân tán |
| --- | --- | --- | --- |
| Thuận lợi | Ít rủi ro trả dữ liệu cũ | Chi phí truy xuất thấp | Chia sẻ dữ liệu đệm |
| Đánh đổi | Đọc lại nguồn khi cần | Các tiến trình có thể khác nhau | Thêm hạ tầng và cơ chế loại bỏ |

**Quyết định**

Nhóm thực hiện chọn phương án A (Không dùng bộ đệm chuyên dụng).

**Lý do lựa chọn**

Chưa có căn cứ định lượng để chấp nhận chi phí bảo đảm nhất quán của một lớp đệm khác. Bằng chứng thời tiết có thời điểm riêng là dữ liệu miền.

**Tác động**

Theo dõi truy vấn và thời gian tính. Chỉ xem xét lưu đệm kết quả khi xác định được nút thắt và quy tắc hết hiệu lực.

<a id="sec-3-1-5-12"></a>

#### 3.1.5.12 ADA-012 — Điều phối tác vụ nền

**Bối cảnh**

Xóa ảnh có thể thất bại sau khi hành động gỡ khỏi tủ đã cam kết.

**Các phương án được xem xét**

A. Điều phối rõ trong lõi · B. Sự kiện trong tiến trình · C. Bộ môi giới thông điệp

**So sánh và đánh đổi**

<a id="tbl-3-13"></a>

**Bảng 3.13. ADA-012 — Điều phối tác vụ nền**

| Tiêu chí | Điều phối rõ trong lõi | Sự kiện trong tiến trình | Bộ môi giới thông điệp |
| --- | --- | --- | --- |
| Thuận lợi | Ghi việc cần làm cùng thay đổi chính | Giảm liên kết trực tiếp | Phân phối đến nhiều bên nhận |
| Đánh đổi | Phải quản lý thời điểm thử lại | Cần bảo đảm không mất tác vụ khi dừng | Thêm vận hành và xử lý bản lặp |

**Quyết định**

Nhóm thực hiện chọn phương án A (Điều phối rõ trong lõi).

**Lý do lựa chọn**

Bảng công việc có thời hạn giữ quyền xử lý đủ cho việc dọn ảnh, kể cả khi tiến trình dừng giữa hai bước.

**Tác động**

Không giữ giao dịch khi chờ mạng. Một tác vụ hết hạn giữ quyền có thể được nhận lại an toàn.

<a id="sec-3-1-5-13"></a>

#### 3.1.5.13 ADA-013 — Bố trí tài nguyên thực thi

**Bối cảnh**

Giải mã ảnh có thể chiếm tài nguyên của các thao tác đọc tủ và xác thực.

**Các phương án được xem xét**

A. Bố trí gọn có giám sát · B. Máy riêng cho từng tiến trình · C. Điều phối nhiều bản sao

**So sánh và đánh đổi**

<a id="tbl-3-14"></a>

**Bảng 3.14. ADA-013 — Bố trí tài nguyên thực thi**

| Tiêu chí | Bố trí gọn có giám sát | Máy riêng cho từng tiến trình | Điều phối nhiều bản sao |
| --- | --- | --- | --- |
| Thuận lợi | Phân tách tiến trình và dữ liệu bền vững | Cô lập tốt hơn | Mở rộng linh hoạt |
| Đánh đổi | Phải kiểm soát tranh chấp tài nguyên | Tăng công cấu hình mạng | Cần quản lý nhiều lớp hạ tầng |

**Quyết định**

Nhóm thực hiện chọn phương án A (Bố trí gọn có giám sát).

**Lý do lựa chọn**

Giới hạn tài nguyên từng tiến trình và giám sát phục hồi đáp ứng mục tiêu kiểm chứng với ít điểm lỗi vận hành.

**Tác động**

Giữ dữ liệu ngoài vòng đời bộ chứa. Đánh giá tách máy khi quan sát thấy tranh chấp kéo dài.

<a id="sec-3-1-5-14"></a>

#### 3.1.5.14 ADA-014 — Khả năng quan sát

**Bối cảnh**

Khi phản hồi xác nhận bị mất, nhóm vận hành cần lần theo yêu cầu mà không sao chép dữ liệu riêng.

**Các phương án được xem xét**

A. Nhật ký cấu trúc tối thiểu · B. Ghi văn bản tùy tình huống · C. Nền tảng truy vết toàn diện

**So sánh và đánh đổi**

<a id="tbl-3-15"></a>

**Bảng 3.15. ADA-014 — Khả năng quan sát**

| Tiêu chí | Nhật ký cấu trúc tối thiểu | Ghi văn bản tùy tình huống | Nền tảng truy vết toàn diện |
| --- | --- | --- | --- |
| Thuận lợi | Liên hệ lỗi, thời lượng và kết quả | Ít thiết lập | Phân tích sâu qua nhiều dịch vụ |
| Đánh đổi | Cần quy tắc loại bỏ trường nhạy cảm | Khó tổng hợp và kiểm tra quyền | Chi phí và bề mặt lộ dữ liệu lớn |

**Quyết định**

Nhóm thực hiện chọn phương án A (Nhật ký cấu trúc tối thiểu).

**Lý do lựa chọn**

Một số trường ổn định đủ để phân biệt nghẽn phụ thuộc, xung đột phiên bản và dọn ảnh chậm.

**Tác động**

Định nghĩa danh sách trường được ghi, giới hạn đọc và kiểm tra tình huống không rò rỉ trong lỗi.

<a id="sec-3-1-5-15"></a>

#### 3.1.5.15 ADA-015 — Kiến trúc bên trong mô-đun

**Bối cảnh**

Quy tắc lưu tối thiểu cần được kiểm tra độc lập với HTTP, bộ lưu ảnh và cách truy vấn.

**Các phương án được xem xét**

A. Phân tầng truyền thống · B. Clean Architecture thực dụng · C. Tổ chức theo khung ứng dụng

**So sánh và đánh đổi**

<a id="tbl-3-16"></a>

**Bảng 3.16. ADA-015 — Kiến trúc bên trong mô-đun**

| Tiêu chí | Phân tầng truyền thống | Clean Architecture thực dụng | Tổ chức theo khung ứng dụng |
| --- | --- | --- | --- |
| Thuận lợi | Dễ nhận diện vai trò | Phụ thuộc hướng vào chính sách | Ít lớp trung gian |
| Đánh đổi | Có thể kéo phụ thuộc hạ tầng vào dịch vụ | Cần cổng cho biên thực sự | Khó cô lập quy tắc khỏi khung |

**Quyết định**

Nhóm thực hiện chọn phương án B (Clean Architecture thực dụng).

**Lý do lựa chọn**

Quy tắc nhiều nguồn nhập được dùng chung trong miền, phần thích nghi lo xác thực định dạng và lưu trữ.

**Tác động**

Dùng kiểm tra kiến trúc để giữ miền độc lập. Chỉ mở cổng khi có tương tác cần thay thế hoặc kiểm chứng.

<a id="sec-3-1-5-16"></a>

#### 3.1.5.16 ADA-016 — Quyền sở hữu dữ liệu

**Bối cảnh**

Một truy vấn lấy trực tiếp sở thích từ bảng bên cạnh khiến thay đổi kiểu lưu lan sang miền phối đồ.

**Các phương án được xem xét**

A. Dùng chung bảng tự do · B. Một PostgreSQL, lược đồ theo chủ · C. CSDL riêng từng miền

**So sánh và đánh đổi**

<a id="tbl-3-17"></a>

**Bảng 3.17. ADA-016 — Quyền sở hữu dữ liệu**

| Tiêu chí | Dùng chung bảng tự do | Một PostgreSQL, lược đồ theo chủ | CSDL riêng từng miền |
| --- | --- | --- | --- |
| Thuận lợi | Truy vấn tổng hợp thuận tiện | Cô lập trách nhiệm với chi phí thấp | Tách vật lý mạnh |
| Đánh đổi | Mất kiểm soát chủ dữ liệu | Cần kiểm tra biên trong mã | Khó phối hợp thay đổi nguyên tử |

**Quyết định**

Nhóm thực hiện chọn phương án B (Một PostgreSQL, lược đồ theo chủ).

**Lý do lựa chọn**

Phân tách lược đồ trong cùng cơ sở dữ liệu cho phép tiến hóa cục bộ và giữ khả năng giao dịch khi phối hợp được thiết kế rõ.

**Tác động**

Không có khóa ngoại hoặc phép nối qua chủ. Quyền truy cập được kiểm tra tại mã và bộ kiểm thử kiến trúc.

<a id="sec-3-1-5-17"></a>

#### 3.1.5.17 ADA-017 — Giao tiếp giữa các ngữ cảnh

**Bối cảnh**

Phân tích bao phủ cần bối cảnh được hiểu đúng mà không phụ thuộc lớp cài đặt của miền khác.

**Các phương án được xem xét**

A. Gọi thẳng thành phần nội bộ · B. Hợp đồng công bố · C. Mô phỏng phân tán bằng mạng

**So sánh và đánh đổi**

<a id="tbl-3-18"></a>

**Bảng 3.18. ADA-017 — Giao tiếp giữa các ngữ cảnh**

| Tiêu chí | Gọi thẳng thành phần nội bộ | Hợp đồng công bố | Mô phỏng phân tán bằng mạng |
| --- | --- | --- | --- |
| Thuận lợi | Ngắn đường gọi | Thể hiện rõ ý nghĩa đồng bộ hoặc sự kiện | Tách giao thức sớm |
| Đánh đổi | Phụ thuộc vào chi tiết riêng | Cần duy trì tương thích | Tạo lỗi mạng không cần thiết |

**Quyết định**

Nhóm thực hiện chọn phương án B (Hợp đồng công bố).

**Lý do lựa chọn**

Lời gọi Java cục bộ phù hợp khi phải biết ngay cơ sở đánh giá. Sự kiện chỉ phù hợp khi có thể tách rời hiệu lực.

**Tác động**

Chủ cung cấp kiểu trả về tối thiểu, tránh gọi HTTP nội bộ và kiểm tra giao dịch nếu một tác vụ phối hợp nhiều chủ.

<a id="sec-3-1-5-18"></a>

#### 3.1.5.18 ADA-018 — Cô lập mô hình và chuyển đổi ngữ nghĩa

**Bối cảnh**

Một giá niêm yết có thể bị hiểu nhầm thành giá mua của người dùng nếu dùng chung một mô hình cho mọi nguồn.

**Các phương án được xem xét**

A. Chia sẻ thực thể riêng · B. Hợp đồng và lớp chống nhiễm · C. Thư viện mô hình phổ quát

**So sánh và đánh đổi**

<a id="tbl-3-19"></a>

**Bảng 3.19. ADA-018 — Cô lập mô hình và chuyển đổi ngữ nghĩa**

| Tiêu chí | Chia sẻ thực thể riêng | Hợp đồng và lớp chống nhiễm | Thư viện mô hình phổ quát |
| --- | --- | --- | --- |
| Thuận lợi | Giảm ánh xạ | Giữ đúng đơn vị và nguồn | Đồng nhất kiểu dữ liệu |
| Đánh đổi | Dễ truyền nhầm quyền và ý nghĩa | Cần kiểm tra ánh xạ | Khó biểu đạt khác biệt giữa miền |

**Quyết định**

Nhóm thực hiện chọn phương án B (Hợp đồng và lớp chống nhiễm).

**Lý do lựa chọn**

Lớp chuyển đổi giữ ý nghĩa của thông tin nguồn, như nhiệt độ có thời điểm hoặc mặt hàng tham khảo chưa thuộc tủ.

**Tác động**

Định nghĩa rõ dữ kiện vắng mặt và kiểm thử riêng trường hợp giá chưa biết, giá bằng không và giá ngoài cửa hàng.

<a id="sec-3-1-5-19"></a>

#### 3.1.5.19 Quy tắc sở hữu dữ liệu và quyết định cụ thể hóa

<a id="tbl-3-20"></a>

**Bảng 3.20. Các quy tắc ràng buộc quyền sở hữu trong một PostgreSQL**

| Mã | Quyết định | Cách kiểm chứng |
| --- | --- | --- |
| AR-01 | Mỗi chủ lưu dữ liệu có một lược đồ riêng. | Đối chiếu lược đồ, tiền tố bảng và tập lệnh nâng cấp. |
| AR-02 | Chỉ nối các bảng cùng chủ. | Kiểm tra câu SQL hoàn chỉnh trong bộ thích nghi. |
| AR-03 | Không truy cập trực tiếp kho riêng của miền khác. | Không đọc xuyên qua kho dữ liệu, mô hình riêng hay khung nhìn trung gian. |
| AR-04 | Khóa ngoại chỉ nằm trong lược đồ sở hữu. | Đọc danh mục quan hệ của PostgreSQL sau di trú. |
| AR-05 | Gọi hợp đồng công bố trong gói api. | Kiểm tra phụ thuộc vào kiểu công khai, không để lọt thực thể riêng. |
| AR-06 | Giao tiếp Java cục bộ trong lõi. | Kiểm tra không có yêu cầu HTTP vòng lại giữa mô-đun. |
| AR-07 | Giao dịch phối hợp phải có chủ đích. | Mỗi miền thực hiện phần ghi qua hợp đồng của mình. Kiểm tra hoàn tác khi một phần thất bại. |
| AR-08 | Tự động kiểm tra ranh giới. | Đối chiếu lớp đã biên dịch, câu SQL và cấu trúc sau di trú. Vai trò CSDL dùng chung không tự cô lập quyền. |

Quy tắc trên giải thích các lựa chọn cụ thể hơn trong hợp đồng [\[28\]](#ref-28). Tìm kiếm dùng chính sách m2 với tên tiếng Việt, con trỏ v2 ràng buộc điều kiện. Gắn ảnh dùng cùng phiên bản với sửa món. Lần xác nhận lô có khóa riêng theo mục. Vị trí và thuộc tính cá nhân tùy chọn có phiên bản độc lập với sở thích. Mỗi lựa chọn giới hạn phạm vi mà một thao tác có thể vô tình làm thay đổi dữ liệu khác.

<a id="sec-3-1-6"></a>

### 3.1.6 Observability & Operational Monitoring

Khi người dùng không thấy món vừa thêm, nguyên nhân có thể nằm ở lúc ghi, lúc gửi phản hồi hoặc lúc tải lại danh sách. Nhật ký vận hành liên hệ các bước bằng mã tương quan của yêu cầu, tên thao tác, loại kết quả, thời lượng và miền phát sinh lỗi. Người vận hành đối chiếu với trạng thái có thẩm quyền trước khi kết luận giao dịch thất bại. Mã tương quan phục vụ chẩn đoán, còn khóa thao tác ngăn nhân đôi hiệu lực qua nhiều yêu cầu.

Đối với thời tiết, cần phân biệt hết thời gian, hết khả năng tiếp nhận và dữ liệu không còn mới. Đối với ảnh, cần theo dõi tuổi công việc chưa hoàn tất, số lần thử và việc có thể tiếp tục sau khởi động lại. Công việc xóa ảnh của món đã gỡ còn tồn quá 21 ngày phải được cảnh báo để xử lý trước hạn 30 ngày. Số lượt gọi thành công tới kho ảnh không đủ chứng minh mọi bản sao đã được xóa.

Tín hiệu vận hành được giới hạn quyền đọc. Không ghi thân yêu cầu, nội dung ảnh, tọa độ, email, mật khẩu, mã phiên, mã khôi phục hoặc địa chỉ truy vấn chứa dữ liệu riêng. Đo lường sản phẩm lại quan tâm đến hành động được chấp nhận, chẳng hạn một lượt xem bản phối so với một lần báo mặc. Nếu kênh đo lường gặp lỗi, kết quả nghiệp vụ chính vẫn được giữ.

<a id="sec-3-1-7"></a>

### 3.1.7 Maintainability & Extensibility

<a id="tbl-3-21"></a>

**Bảng 3.21. Bốn nhóm hoạt động bảo trì**

| Hình thức | Tình huống CapsuleAI | Phạm vi sửa và chứng cứ hồi quy |
| --- | --- | --- |
| Corrective Maintenance | Bộ lọc trả một món nhiều lần do khớp hai chất liệu. | Sửa truy vấn theo điều kiện tồn tại. Kiểm tra toàn bộ các trang không trùng mã món. |
| Adaptive Maintenance | Nguồn thời tiết thay đổi đơn vị hoặc tên trường. | Chuyển đổi tại bộ thích nghi, đối chiếu thời điểm và trạng thái giới hạn dưới cùng hợp đồng. |
| Perfective Maintenance | Tủ có nhiều món khiến truy vấn từ khóa chiếm phần lớn thời gian. | Đo kế hoạch truy vấn đại diện, cân nhắc chỉ mục và đo lại chi phí ghi, không tự cắt bớt kết quả. |
| Preventive Maintenance | Một thành phần có thể phụ thuộc nhầm vào kho riêng của miền khác. | Duy trì kiểm tra phụ thuộc, ràng buộc lược đồ và đường nâng cấp trên dữ liệu đã có. |

Ví dụ, mở rộng thuộc tính cần xét đồng thời từ vựng, điều kiện theo nhóm, chuyển đổi hồ sơ đã lưu, biểu mẫu duyệt, tiêu chí tìm kiếm và bằng chứng hồi quy. Nếu chỉ thêm trường ở giao diện, giá trị có thể mất khi người dùng mở lại hồ sơ. Đối chiếu hai chiều từ giao diện đến cơ sở dữ liệu giúp phát hiện sớm sai lệch này.

<a id="sec-3-1-8"></a>

### 3.1.8 Evolutionary Readiness

Ba biên cần ổn định là quyền sở hữu hồ sơ đã xác nhận, danh tính duy nhất của thao tác và ý nghĩa của dữ liệu dẫn xuất. Một nhà cung cấp thời tiết mới có thể thay đổi dạng thông điệp nhưng vẫn phải cho biết thời điểm, đơn vị và khả năng sử dụng. Một phương thức nhập mới vẫn dẫn tới cùng điều kiện xác nhận mặt hàng.

Khối ứng dụng dùng chung một lần phát hành và một vai trò CSDL. Khi tải xử lý ảnh gây tranh chấp kéo dài, có thể tách tài nguyên chạy trước khi cân nhắc chia nhỏ miền nghiệp vụ. Khi chi phí tính lại chiếm phần chính của độ trễ, cần chứng minh có thể nhận biết đầy đủ phiên bản tủ, bối cảnh và quy tắc trước khi lưu đệm. Khi có nhiều bên nhận cần tiếp tục xử lý độc lập sau sự cố, chi phí điều phối bền vững mới có cơ sở để so với chi phí vận hành hàng đợi. Các thay đổi này phải duy trì quy tắc bảo mật và đối chiếu được kết quả cũ.

<a id="sec-3-1-9"></a>

### 3.1.9 Design Patterns Applied in the System

**Ports and Adapters.** Yêu cầu thông tin thời tiết phải được diễn đạt bằng địa điểm đã chọn. Cổng WeatherProvider trả kết quả có nghĩa trong miền. OpenMeteoWeatherProvider chịu trách nhiệm chuyển câu trả lời của nhà cung cấp thành dữ kiện có thời điểm hoặc lý do không thể sử dụng.

**Repository.** Khi đọc hồ sơ, dịch vụ cần một món cùng các tập chất liệu và phong cách nhất quán. GarmentRepository che giấu truy vấn gom các dòng con. JdbcGarmentRepository bảo vệ điều kiện chủ sở hữu và phiên bản khi cập nhật.

**Application Service và Transaction Script.** AcceptBulkImportItemService điều phối thứ tự kiểm tra lô, mục và ảnh. GarmentAcceptance dùng chung bước ghi hồ sơ với luồng nhập đơn. WardrobeTransactions tập trung ranh giới cam kết để kết quả nhận mục không tách rời món vừa tạo.

**Idempotent Receiver.** Yêu cầu tạo lại sau sự cố mang cùng khóa và dấu nội dung. Nơi tiếp nhận kiểm tra hiệu lực đã ghi của chủ yêu cầu trước khi cấp một kết quả mới. Trường hợp khóa giống nhưng nội dung khác bị từ chối. Riêng luân chuyển mã làm mới tuân theo quy tắc chống sử dụng lại mã.

**Anti-Corruption Layer.** Khi đọc mô tả trong danh mục, thành phần chuyển đổi chỉ mang theo thuộc tính có nghĩa đối với tủ. Giá chào bán và giá đã mua được tách riêng. Cùng nguyên tắc được dùng khi đối chiếu thời điểm dự báo với bối cảnh hiện hành.

<a id="tbl-3-22"></a>

**Bảng 3.22. Các mẫu thiết kế và thành phần áp dụng**

| Pattern | Applied Component | Architecture Benefit |
| --- | --- | --- |
| Ports and Adapters | WeatherProvider, OpenMeteoWeatherProvider | Cô lập giao thức ngoài. |
| Repository | GarmentRepository, JdbcGarmentRepository | Tập trung truy vấn thuộc chủ. |
| Application Service | AcceptBulkImportItemService, GarmentAcceptance | Duy trì một lần cam kết cho từng mục. |
| Idempotent Receiver | AddGarmentService và khóa tạo | Chịu được việc mất phản hồi. |
| Anti-Corruption Layer | Chuyển đổi nguồn danh mục và thời tiết | Không làm sai ngữ nghĩa dữ liệu. |

<a id="sec-3-1-10"></a>

### 3.1.10 Architectural Traceability Matrix

<a id="tbl-3-23"></a>

**Bảng 3.23. Đối chiếu vấn đề nghiệp vụ với giải pháp kiến trúc**

| Business Problem | Architecture Solution | Giá trị mang lại |
| --- | --- | --- |
| Người dùng sợ lộ ảnh khi chia sẻ | ADA-007, ADA-018, phân tách bản công bố và luồng đọc có kiểm tra | Người xem chỉ đọc phần được phép. |
| Mất kết nối sau khi lưu | ADA-003, ADA-009, khóa theo ý định | Xem lại kết quả mà không nhân đôi món. |
| Thiết bị khác vẫn giữ mã cũ | ADA-008, phiên có thể thu hồi | Chấm dứt đúng phiên hoặc toàn bộ phiên khi đặt lại mật khẩu. |
| Mất thời tiết làm gián đoạn lựa chọn | ADA-005, ADA-006, cổng có giới hạn | Giải thích thông tin thiếu và duy trì thao tác độc lập. |
| Bộ bị đếm nhiều lần do đảo thứ tự | ADA-010, định danh theo tập món | Căn cứ bao phủ và giá trị tăng thêm có thể kiểm chứng. |
| Lịch sử bị nhầm với tủ đang có | ADA-016–018, ảnh chụp dữ kiện tối thiểu và trạng thái hiện tại | Gỡ món không làm mất nghĩa nhật ký. |
| Xóa ảnh thất bại sau khi gỡ | ADA-012, ADA-014, công việc có thể nhận lại | Phát hiện tồn đọng và theo dõi hạn xóa. |
| Mất thông tin đã duyệt khi sửa đồng thời | ADA-001, ADA-002, ADA-015, kiểm tra phiên bản nguyên tử | Người dùng có cơ hội xem lại xung đột. |
| Tải xử lý ảnh ảnh hưởng truy cập tủ | ADA-004, ADA-011, ADA-013, phân tách tiến trình | Giới hạn cạnh tranh, ưu tiên đường đọc cốt lõi. |

<a id="sec-3-2"></a>

## 3.2 Thiết kế Use Case

<a id="sec-3-2-1"></a>

### 3.2.1 Sơ đồ Use Case

Bảy nhóm mục tiêu trong sơ đồ tổng quan được phân rã thành 31 ca sử dụng [\[6\]](#ref-6). Tác nhân “Người dùng” bao gồm cả người bắt đầu đăng ký. Các thao tác trung gian như kiểm tra phiên, tải ảnh và xác nhận được mô tả trong luồng của từng ca. Chỉ UC-023 mở rộng UC-021 tại điểm người dùng tự chọn mở liên kết. Quan hệ này có chiều từ ca mở rộng về ca cơ sở.

<a id="fig-3-09"></a>

![Tổng quan các nhóm Use Case và tác nhân của CapsuleAI](assets/diagrams/goals-0.svg)

**Hình 3.9. Tổng quan các nhóm Use Case và tác nhân của CapsuleAI**

**Account & Onboarding.** Đăng ký và khôi phục bảo vệ lối vào tủ riêng. Thiết lập vị trí cho phép người dùng quyết định có cung cấp bối cảnh hay không.

<a id="fig-3-10"></a>

![Sơ đồ Use Case nhóm Account & Onboarding](assets/diagrams/goals-1.svg)

**Hình 3.10. Sơ đồ Use Case nhóm Account & Onboarding**

**Digital Wardrobe.** Việc thêm, đọc, sửa và gỡ đều chịu ràng buộc chủ sở hữu.

<a id="fig-3-11"></a>

![Sơ đồ Use Case nhóm Digital Wardrobe](assets/diagrams/goals-2.svg)

**Hình 3.11. Sơ đồ Use Case nhóm Digital Wardrobe**

**Outfit Recommendation & Personalization.** Đổi món, phản hồi và xác nhận mặc là ba ý định riêng trên bộ đã chọn.

<a id="fig-3-12"></a>

![Sơ đồ Use Case nhóm Outfit Recommendation & Personalization](assets/diagrams/goals-3.svg)

**Hình 3.12. Sơ đồ Use Case nhóm Outfit Recommendation & Personalization**

**Wear History.** Mỗi lần mặc có danh tính riêng để hiệu chỉnh mà không ảnh hưởng các lần khác.

<a id="fig-3-13"></a>

![Sơ đồ Use Case nhóm Wear History](assets/diagrams/goals-4.svg)

**Hình 3.13. Sơ đồ Use Case nhóm Wear History**

**Wardrobe Intelligence.** Số lần sử dụng giải thích quá khứ, mức bao phủ cho biết khả năng đáp ứng nhu cầu.

<a id="fig-3-14"></a>

![Sơ đồ Use Case nhóm Wardrobe Intelligence](assets/diagrams/goals-5.svg)

**Hình 3.14. Sơ đồ Use Case nhóm Wardrobe Intelligence**

**Strategic Shopping.** Chỉ khi chọn mở liên kết, người dùng mới rời ứng dụng.

<a id="fig-3-15"></a>

![Sơ đồ Use Case nhóm Strategic Shopping](assets/diagrams/goals-6.svg)

**Hình 3.15. Sơ đồ Use Case nhóm Strategic Shopping**

**Outfit Inspiration and Assisted Decisions.** Nguồn của bộ quyết định hành động nào phù hợp. Thêm từ danh mục và nhập nhiều ảnh đều cần xác nhận.

<a id="fig-3-16"></a>

![Sơ đồ Use Case nhóm Outfit Inspiration and Assisted Decisions](assets/diagrams/goals-7.svg)

**Hình 3.16. Sơ đồ Use Case nhóm Outfit Inspiration and Assisted Decisions**

<a id="sec-3-2-2"></a>

### 3.2.2 Danh sách Use Case Domain

Các ca dưới đây thuộc phạm vi sản phẩm [\[2\]](#ref-2), [\[6\]](#ref-6), [\[7\]](#ref-7). Cột ưu tiên biểu thị vai trò trong luồng nghiệp vụ theo mục tiêu ở mục 1.4. “Cốt lõi” áp dụng cho truy cập, quản lý tủ và vòng ra quyết định chính. “Hỗ trợ” áp dụng cho khôi phục, hiệu chỉnh và các cách tương tác bổ trợ. Đây là phân loại phục vụ phân tích phụ thuộc. Tần suất trong đặc tả mô tả tình huống phát sinh nhu cầu, không phải số liệu quan sát.

<a id="tbl-3-24"></a>

**Bảng 3.24. Các ca sử dụng thuộc Account & Onboarding**

| Mã UC | Tên Use Case | Tác nhân chính | Ưu tiên |
| --- | --- | --- | --- |
| [UC-001](#uc-001) | Register Account | Người dùng | Cốt lõi |
| [UC-002](#uc-002) | Log In | Người dùng | Cốt lõi |
| [UC-003](#uc-003) | Log Out | Người dùng | Cốt lõi |
| [UC-004](#uc-004) | Reset Password | Người dùng | Hỗ trợ |
| [UC-005](#uc-005) | Update Personalization Profile | Người dùng | Cốt lõi |
| [UC-006](#uc-006) | Set Location Context | Người dùng | Hỗ trợ |

<a id="tbl-3-25"></a>

**Bảng 3.25. Các ca sử dụng thuộc Digital Wardrobe**

| Mã UC | Tên Use Case | Tác nhân chính | Ưu tiên |
| --- | --- | --- | --- |
| [UC-007](#uc-007) | Add Garment | Người dùng | Cốt lõi |
| [UC-008](#uc-008) | View Wardrobe | Người dùng | Cốt lõi |
| [UC-009](#uc-009) | Edit Garment | Người dùng | Cốt lõi |
| [UC-010](#uc-010) | Remove Garment | Người dùng | Cốt lõi |

<a id="tbl-3-26"></a>

**Bảng 3.26. Các ca sử dụng thuộc Outfit Recommendation & Personalization**

| Mã UC | Tên Use Case | Tác nhân chính | Ưu tiên |
| --- | --- | --- | --- |
| [UC-011](#uc-011) | Get Outfit Recommendations | Người dùng | Cốt lõi |
| [UC-012](#uc-012) | Shuffle Garment Slot | Người dùng | Cốt lõi |
| [UC-013](#uc-013) | Provide Outfit Feedback | Người dùng | Cốt lõi |
| [UC-014](#uc-014) | Record Wear Event | Người dùng | Cốt lõi |

<a id="tbl-3-27"></a>

**Bảng 3.27. Các ca sử dụng thuộc Wear History**

| Mã UC | Tên Use Case | Tác nhân chính | Ưu tiên |
| --- | --- | --- | --- |
| [UC-015](#uc-015) | View Wear History | Người dùng | Cốt lõi |
| [UC-016](#uc-016) | Correct Wear Event | Người dùng | Hỗ trợ |
| [UC-017](#uc-017) | Remove Wear Event | Người dùng | Hỗ trợ |

<a id="tbl-3-28"></a>

**Bảng 3.28. Các ca sử dụng thuộc Wardrobe Intelligence**

| Mã UC | Tên Use Case | Tác nhân chính | Ưu tiên |
| --- | --- | --- | --- |
| [UC-018](#uc-018) | View Wardrobe Utilization | Người dùng | Cốt lõi |
| [UC-019](#uc-019) | View Wardrobe Coverage | Người dùng | Cốt lõi |
| [UC-020](#uc-020) | View Wardrobe Gaps | Người dùng | Cốt lõi |

<a id="tbl-3-29"></a>

**Bảng 3.29. Các ca sử dụng thuộc Strategic Shopping**

| Mã UC | Tên Use Case | Tác nhân chính | Ưu tiên |
| --- | --- | --- | --- |
| [UC-021](#uc-021) | View Shopping Recommendations | Người dùng | Cốt lõi |
| [UC-022](#uc-022) | Evaluate Candidate Garment | Người dùng | Cốt lõi |
| [UC-023](#uc-023) | Open External Shopping Link | Người dùng | Hỗ trợ |

<a id="tbl-3-30"></a>

**Bảng 3.30. Các ca sử dụng thuộc Outfit Inspiration and Assisted Decisions**

| Mã UC | Tên Use Case | Tác nhân chính | Ưu tiên |
| --- | --- | --- | --- |
| [UC-024](#uc-024) | Browse and interact with outfit inspiration | Người dùng | Hỗ trợ |
| [UC-025](#uc-025) | Explicitly share a selected outfit | Người dùng | Hỗ trợ |
| [UC-026](#uc-026) | Duplicate shared inspiration as an independent outfit draft | Người dùng | Hỗ trợ |
| [UC-027](#uc-027) | Consult the single-thread AI Chat Stylist | Người dùng | Hỗ trợ |
| [UC-028](#uc-028) | Preview a selected look on a generic model | Người dùng | Hỗ trợ |
| [UC-029](#uc-029) | Search the internal garment catalog | Người dùng | Hỗ trợ |
| [UC-030](#uc-030) | Confirm a catalog item into the owned closet | Người dùng | Hỗ trợ |
| [UC-031](#uc-031) | Review and confirm bulk garment import | Người dùng | Hỗ trợ |

<a id="sec-3-2-3"></a>

### 3.2.3 Đặc tả chi tiết Use Case Domain

Trong từng bảng, A1 chỉ một lựa chọn hoặc một kết quả nghiệp vụ khác, E1 chỉ tình huống cần xử lý để tránh trả kết quả sai. Sơ đồ hoạt động diễn giải điểm quyết định. Sơ đồ tuần tự chỉ ra bên chịu trách nhiệm khi yêu cầu đi qua các ranh giới. Tên kho chỉ vai trò lưu trữ trong miền. Các tương tác với miền khác đi qua hợp đồng công bố [\[25\]](#ref-25), [\[27\]](#ref-27).

<a id="sec-3-2-3-1"></a>

#### 3.2.3.1 Account & Onboarding

<a id="uc-001"></a>

##### 3.2.3.1.1 UC-001 – Đăng ký tài khoản

<a id="tbl-3-31"></a>

**Bảng 3.31. Đặc tả UC-001 – Đăng ký tài khoản**

| Attribute | Detail |
| --- | --- |
| Use Case ID | UC-001 |
| Use Case Name | Register Account |
| Actors | Người dùng |
| Description | Đăng ký tài khoản. Không tự mở phiên sau khi ghi hồ sơ. |
| Preconditions | Có địa chỉ email, không cần tên hiển thị. |
| Trigger | Nhập email, mật khẩu và xác nhận. |
| Postconditions | Thành công — Có thể đăng nhập và thiết lập hồ sơ.<br>Ngoại lệ — Không tạo tài khoản khi bị từ chối hoặc hủy. Tài khoản trùng địa chỉ vẫn nguyên trạng. |
| Priority | Cốt lõi |
| Frequency of Use | Một lần cho mỗi tài khoản. |
| Normal Course of Events | 1. Mở biểu mẫu đăng ký.<br>2. Nhập email, mật khẩu, xác nhận và tên hiển thị nếu muốn.<br>3. Chuẩn hóa email, kiểm tra xác nhận. Email khả dụng và dữ liệu hợp lệ.<br>4. Ghi tài khoản với mật khẩu đã băm.<br>5. Có thể đăng nhập và thiết lập hồ sơ. |
| Alternative Courses | A1 (bước 2). Không nhập tên hiển thị, tiếp tục kiểm tra thông tin bắt buộc. Tiếp tục bước 3. |
| Exceptions | E1 (bước 3). Trùng email hoặc xác nhận sai. Không tạo tài khoản. Kết thúc lượt xử lý. |
| Includes | Không có. |
| Extends | Không có. |
| Special Requirements | Mật khẩu dài 12–128 ký tự Unicode, giữ nguyên khoảng trắng. Email bỏ khoảng trắng ngoài và so sánh không phân biệt hoa thường. |
| Assumptions | Người dùng có thể truy cập địa chỉ email đã khai báo. |
| Notes & Issues | Đăng ký đồng thời hai email chỉ khác chữ hoa. Chỉ một tài khoản được tạo. |

**Sơ đồ hoạt động.** Không tự mở phiên sau khi ghi hồ sơ.

<a id="fig-3-17"></a>

![Sơ đồ hoạt động UC-001 – Đăng ký tài khoản](assets/diagrams/uc-001-activity.svg)

**Hình 3.17. Sơ đồ hoạt động UC-001 – Đăng ký tài khoản**

**Sơ đồ tuần tự.** Tính duy nhất của email phải được bảo vệ cả khi hai lần đăng ký cùng vượt qua bước kiểm tra ban đầu.

<a id="fig-3-18"></a>

![Sơ đồ tuần tự UC-001 – Đăng ký tài khoản](assets/diagrams/uc-001-sequence.svg)

**Hình 3.18. Sơ đồ tuần tự UC-001 – Đăng ký tài khoản**

<a id="uc-002"></a>

##### 3.2.3.1.2 UC-002 – Đăng nhập

<a id="tbl-3-32"></a>

**Bảng 3.32. Đặc tả UC-002 – Đăng nhập**

| Attribute | Detail |
| --- | --- |
| Use Case ID | UC-002 |
| Use Case Name | Log In |
| Actors | Người dùng |
| Description | Đăng nhập. Mỗi lần đổi mã làm mới tiêu thụ mã cũ. Một mã đã thay thế không cấp thêm cặp mã. |
| Preconditions | Có tài khoản. |
| Trigger | Gửi email và mật khẩu. |
| Postconditions | Thành công — Thiết bị truy cập đúng tủ cá nhân.<br>Ngoại lệ — Không cấp quyền đọc dữ liệu riêng và không thay đổi hồ sơ khi đăng nhập hoặc gia hạn thất bại. |
| Priority | Cốt lõi |
| Frequency of Use | Khi bắt đầu hoặc khôi phục truy cập. |
| Normal Course of Events | 1. Gửi email và mật khẩu.<br>2. Kiểm tra dữ liệu bắt buộc, tra tài khoản.<br>3. Đối chiếu mật khẩu và tài khoản. Thông tin xác thực đúng.<br>4. Tạo phiên và cấp cặp mã.<br>5. Thiết bị truy cập đúng tủ cá nhân. |
| Alternative Courses | A1 (bước 2). Nếu đã có phiên, kiểm tra mã truy cập và làm mới khi cần. Nếu phiên dùng được, đến bước 5. Nếu cần đăng nhập, trở về bước 1. |
| Exceptions | E1 (bước 3). Sai thông tin hoặc phiên không thể gia hạn. Dừng truy cập riêng. Kết thúc lượt xử lý. |
| Includes | Không có. |
| Extends | Không có. |
| Special Requirements | JWT có hạn 15 phút. Phiên tối đa 30 ngày, đổi mã không kéo dài hạn gốc. |
| Assumptions | Người dùng có thể truy cập địa chỉ email đã khai báo. |
| Notes & Issues | Dùng lại mã làm mới đã luân chuyển. Thu hồi phiên liên quan và yêu cầu đăng nhập lại. |

**Sơ đồ hoạt động.** Mỗi lần đổi mã làm mới tiêu thụ mã cũ. Một mã đã thay thế không cấp thêm cặp mã.

<a id="fig-3-19"></a>

![Sơ đồ hoạt động UC-002 – Đăng nhập](assets/diagrams/uc-002-activity.svg)

**Hình 3.19. Sơ đồ hoạt động UC-002 – Đăng nhập**

**Sơ đồ tuần tự.** Chỉ sau khi tài khoản được đối chiếu thành công, thiết bị mới nhận thông tin của phiên mới.

<a id="fig-3-20"></a>

![Sơ đồ tuần tự UC-002 – Đăng nhập](assets/diagrams/uc-002-sequence.svg)

**Hình 3.20. Sơ đồ tuần tự UC-002 – Đăng nhập**

<a id="uc-003"></a>

##### 3.2.3.1.3 UC-003 – Đăng xuất

<a id="tbl-3-33"></a>

**Bảng 3.33. Đặc tả UC-003 – Đăng xuất**

| Attribute | Detail |
| --- | --- |
| Use Case ID | UC-003 |
| Use Case Name | Log Out |
| Actors | Người dùng |
| Description | Đăng xuất. Phân biệt việc che màn hình với xác nhận thu hồi phía máy chủ. |
| Preconditions | Có phiên trên thiết bị. |
| Trigger | Chọn đăng xuất tài khoản đang dùng. |
| Postconditions | Thành công — Trở về màn hình truy cập tài khoản.<br>Ngoại lệ — Không xóa tủ, bộ hay lịch sử. Màn hình riêng vẫn bị che nếu chưa xác minh được việc thu hồi. |
| Priority | Cốt lõi |
| Frequency of Use | Khi kết thúc sử dụng. |
| Normal Course of Events | 1. Chọn đăng xuất tài khoản đang dùng.<br>2. Ngừng cho thao tác trên vùng riêng.<br>3. Xác định đúng phiên hiện tại. Xác định được trạng thái phiên.<br>4. Thu hồi phiên, che nội dung riêng.<br>5. Trở về màn hình truy cập tài khoản. |
| Alternative Courses | A1 (bước 3). Phiên đã hết hạn thì kết thúc truy cập mà không ghi lặp. Kết thúc ở bước 5. |
| Exceptions | E1 (bước 4). Chưa xác định được kết quả thu hồi. Che dữ liệu và yêu cầu kiểm tra lại. Kết thúc lượt xử lý. |
| Includes | Không có. |
| Extends | Không có. |
| Special Requirements | Đăng xuất chỉ tác động phiên hiện tại. Đổi người dùng phải loại bỏ nội dung riêng của tài khoản trước. |
| Assumptions | Người dùng thao tác trong phạm vi tài khoản của mình. |
| Notes & Issues | Đăng xuất trên A trong khi B có phiên riêng. A mất quyền, B tiếp tục dùng phiên hợp lệ. |

**Sơ đồ hoạt động.** Phân biệt việc che màn hình với xác nhận thu hồi phía máy chủ.

<a id="fig-3-21"></a>

![Sơ đồ hoạt động UC-003 – Đăng xuất](assets/diagrams/uc-003-activity.svg)

**Hình 3.21. Sơ đồ hoạt động UC-003 – Đăng xuất**

**Sơ đồ tuần tự.** Thiết bị đóng vùng riêng trước khi cần xác nhận kết quả thu hồi từ Identity.

<a id="fig-3-22"></a>

![Sơ đồ tuần tự UC-003 – Đăng xuất](assets/diagrams/uc-003-sequence.svg)

**Hình 3.22. Sơ đồ tuần tự UC-003 – Đăng xuất**

<a id="uc-004"></a>

##### 3.2.3.1.4 UC-004 – Đặt lại mật khẩu

<a id="tbl-3-34"></a>

**Bảng 3.34. Đặc tả UC-004 – Đặt lại mật khẩu**

| Attribute | Detail |
| --- | --- |
| Use Case ID | UC-004 |
| Use Case Name | Reset Password |
| Actors | Người dùng, Dịch vụ thư điện tử |
| Description | Đặt lại mật khẩu. Đổi thành công không tự cấp phiên mới. |
| Preconditions | Có quyền mở luồng khôi phục. |
| Trigger | Yêu cầu hướng dẫn qua email. |
| Postconditions | Thành công — Đăng nhập lại bằng mật khẩu mới.<br>Ngoại lệ — Mật khẩu cũ còn hiệu lực khi yêu cầu bị từ chối. Việc gửi thư không thay đổi thông tin đăng nhập. |
| Priority | Hỗ trợ |
| Frequency of Use | Khi quên mật khẩu. |
| Normal Course of Events | 1. Yêu cầu hướng dẫn qua email.<br>2. Gửi hướng dẫn cho tài khoản phù hợp, nhận liên kết do người dùng mở.<br>3. Kiểm tra liên kết và mật khẩu mới. Liên kết dùng được và dữ liệu đúng.<br>4. Đổi mật khẩu, tiêu thụ mã và thu hồi các phiên đang hoạt động.<br>5. Đăng nhập lại bằng mật khẩu mới. |
| Alternative Courses | A1 (bước 2). Dùng liên kết sẵn có hoặc yêu cầu cấp lại nếu không nhận thư. Trở về bước 3 khi có liên kết mới. |
| Exceptions | E1 (bước 3). Liên kết hết hạn, đã dùng hoặc bị thay thế. Giữ mật khẩu cũ. Kết thúc lượt xử lý. |
| Includes | Không có. |
| Extends | Không có. |
| Special Requirements | Thông báo giống nhau với email đã đăng ký và chưa đăng ký. Giới hạn theo email và địa chỉ mạng. Liên kết dùng một lần trong 30 phút. |
| Assumptions | Người dùng có thể truy cập địa chỉ email đã khai báo. |
| Notes & Issues | Dùng liên kết cũ sau khi cấp liên kết mới. Từ chối liên kết cũ, giữ nguyên thông tin xác thực. |

**Sơ đồ hoạt động.** Đổi thành công không tự cấp phiên mới.

<a id="fig-3-23"></a>

![Sơ đồ hoạt động UC-004 – Đặt lại mật khẩu](assets/diagrams/uc-004-activity.svg)

**Hình 3.23. Sơ đồ hoạt động UC-004 – Đặt lại mật khẩu**

**Sơ đồ tuần tự.** Quyền khôi phục được chuyển qua thư. Phản hồi gửi về màn hình yêu cầu giữ nguyên cho mọi địa chỉ.

<a id="fig-3-24"></a>

![Sơ đồ tuần tự UC-004 – Đặt lại mật khẩu](assets/diagrams/uc-004-sequence.svg)

**Hình 3.24. Sơ đồ tuần tự UC-004 – Đặt lại mật khẩu**

<a id="uc-005"></a>

##### 3.2.3.1.5 UC-005 – Cập nhật hồ sơ cá nhân hóa

<a id="tbl-3-35"></a>

**Bảng 3.35. Đặc tả UC-005 – Cập nhật hồ sơ cá nhân hóa**

| Attribute | Detail |
| --- | --- |
| Use Case ID | UC-005 |
| Use Case Name | Update Personalization Profile |
| Actors | Người dùng |
| Description | Cập nhật hồ sơ cá nhân hóa. Không phát tán thông tin cơ thể sang các hợp đồng chỉ cần phong cách. |
| Preconditions | Có phiên, hồ sơ có thể trống. |
| Trigger | Khai báo phong cách, nhu cầu hoặc thông tin cá nhân. |
| Postconditions | Thành công — Hồ sơ phản ánh khai báo đã duyệt.<br>Ngoại lệ — Hồ sơ đã duyệt gần nhất được giữ khi hủy hoặc từ chối. Khi mất phản hồi, đối chiếu phiên bản trước khi xác nhận đã lưu. |
| Priority | Cốt lõi |
| Frequency of Use | Khi thiết lập hoặc đổi nhu cầu. |
| Normal Course of Events | 1. Khai báo phong cách, nhu cầu hoặc thông tin cá nhân.<br>2. Nạp khai báo hiện tại và tách trường có thay đổi.<br>3. Đọc phiên bản, kiểm tra từng trường. Phiên bản và khai báo phù hợp.<br>4. Ghi phần thay đổi và giữ phần bỏ qua.<br>5. Hồ sơ phản ánh khai báo đã duyệt. |
| Alternative Courses | A1 (bước 2). Bỏ qua thông tin nhạy cảm hoặc chủ động xóa một trường. Trở lại bước 3. |
| Exceptions | E1 (bước 3). Giá trị sai hoặc xung đột phiên bản. Tải lại hồ sơ. Kết thúc lượt xử lý. |
| Includes | Không có. |
| Extends | Không có. |
| Special Requirements | Điểm 0 khác với chưa khai báo. Giới tính và dáng người chỉ ảnh hưởng mềm, không giới hạn nhóm trang phục. |
| Assumptions | Người dùng thao tác trong phạm vi tài khoản của mình. |
| Notes & Issues | Gửi null cho dáng người và bỏ qua giới tính. Dáng người vắng mặt, các trường còn lại được giữ. |

**Sơ đồ hoạt động.** Không phát tán thông tin cơ thể sang các hợp đồng chỉ cần phong cách.

<a id="fig-3-25"></a>

![Sơ đồ hoạt động UC-005 – Cập nhật hồ sơ cá nhân hóa](assets/diagrams/uc-005-activity.svg)

**Hình 3.25. Sơ đồ hoạt động UC-005 – Cập nhật hồ sơ cá nhân hóa**

**Sơ đồ tuần tự.** Phiên bản gắn với phần hồ sơ được sửa, vì vậy các thay đổi độc lập không ghi đè lẫn nhau.

<a id="fig-3-26"></a>

![Sơ đồ tuần tự UC-005 – Cập nhật hồ sơ cá nhân hóa](assets/diagrams/uc-005-sequence.svg)

**Hình 3.26. Sơ đồ tuần tự UC-005 – Cập nhật hồ sơ cá nhân hóa**

<a id="uc-006"></a>

##### 3.2.3.1.6 UC-006 – Chọn vị trí và bối cảnh thời tiết

<a id="tbl-3-36"></a>

**Bảng 3.36. Đặc tả UC-006 – Chọn vị trí và bối cảnh thời tiết**

| Attribute | Detail |
| --- | --- |
| Use Case ID | UC-006 |
| Use Case Name | Set Location Context |
| Actors | Người dùng, Dịch vụ định vị, Nhà cung cấp thời tiết |
| Description | Chọn vị trí và bối cảnh thời tiết. Khi đọc lại vị trí mới, loại phản hồi cũ dù đến sau. |
| Preconditions | Có quyền với hồ sơ, không bắt buộc cho phép định vị. |
| Trigger | Chọn vị trí thiết bị hoặc thành phố. |
| Postconditions | Thành công — Hiển thị địa điểm, điều kiện và thời điểm.<br>Ngoại lệ — Không tạo vị trí suy đoán. Nếu đã lưu điểm nhưng không có thời tiết thì giữ điểm và bỏ dữ kiện không phù hợp. |
| Priority | Hỗ trợ |
| Frequency of Use | Khi chọn nơi hoặc đánh giá lại. |
| Normal Course of Events | 1. Chọn vị trí thiết bị hoặc thành phố.<br>2. Xin quyền nếu cần, cho xác nhận điểm tham chiếu.<br>3. Ghi điểm làm tròn, kiểm tra độ mới. Có thời tiết trong hạn chờ.<br>4. Gắn dữ kiện với phiên bản vị trí.<br>5. Hiển thị địa điểm, điều kiện và thời điểm. |
| Alternative Courses | A1 (bước 2). Từ chối định vị thì chọn thủ công hoặc bỏ qua vị trí. Nếu chọn tay, tiếp tục bước 3. Nếu bỏ qua, kết thúc. |
| Exceptions | E1 (bước 3). Không có dữ liệu đúng hạn. Giữ vị trí đã lưu và báo thiếu thời tiết. Kết thúc lượt xử lý. |
| Includes | Không có. |
| Extends | Không có. |
| Special Requirements | Làm tròn hai chữ số thập phân. Đúng 30 phút còn dùng được, cũ hơn phải làm mới. Tổng thời gian chờ tối đa 2 giây. |
| Assumptions | Người dùng thao tác trong phạm vi tài khoản của mình. |
| Notes & Issues | Đổi vị trí khi phản hồi cũ đang về. Không gắn dữ kiện cũ với địa điểm mới. |

**Sơ đồ hoạt động.** Khi đọc lại vị trí mới, loại phản hồi cũ dù đến sau.

<a id="fig-3-27"></a>

![Sơ đồ hoạt động UC-006 – Chọn vị trí và bối cảnh thời tiết](assets/diagrams/uc-006-activity.svg)

**Hình 3.27. Sơ đồ hoạt động UC-006 – Chọn vị trí và bối cảnh thời tiết**

**Sơ đồ tuần tự.** Lưu vị trí kết thúc trước khi chờ nhà cung cấp. Một phản hồi cũ không được phép khôi phục điểm đã thay đổi.

<a id="fig-3-28"></a>

![Sơ đồ tuần tự UC-006 – Chọn vị trí và bối cảnh thời tiết](assets/diagrams/uc-006-sequence.svg)

**Hình 3.28. Sơ đồ tuần tự UC-006 – Chọn vị trí và bối cảnh thời tiết**

<a id="sec-3-2-3-2"></a>

#### 3.2.3.2 Digital Wardrobe

<a id="uc-007"></a>

##### 3.2.3.2.1 UC-007 – Thêm trang phục

<a id="tbl-3-37"></a>

**Bảng 3.37. Đặc tả UC-007 – Thêm trang phục**

| Attribute | Detail |
| --- | --- |
| Use Case ID | UC-007 |
| Use Case Name | Add Garment |
| Actors | Người dùng |
| Description | Thêm trang phục. Gợi ý chỉ hỗ trợ nhập liệu. Việc tải ảnh không tạo món. |
| Preconditions | Có quyền thêm vào tủ riêng. |
| Trigger | Chụp, chọn ảnh hoặc nhập tay. |
| Postconditions | Thành công — Món xuất hiện một lần trong tủ.<br>Ngoại lệ — Không có món mới khi hủy hoặc khi hồ sơ bị từ chối. Tách trạng thái ảnh chờ khỏi trạng thái sở hữu. |
| Priority | Cốt lõi |
| Frequency of Use | Mỗi lần bổ sung món. |
| Normal Course of Events | 1. Chụp, chọn ảnh hoặc nhập tay.<br>2. Tiếp nhận ảnh nếu có, trình bày biểu mẫu thuộc tính.<br>3. Cho duyệt thông tin và sửa đề xuất. Đã xác nhận nhóm và đúng một màu.<br>4. Ghi món cùng thuộc tính và ảnh nếu có.<br>5. Món xuất hiện một lần trong tủ. |
| Alternative Courses | A1 (bước 2). Thiếu ảnh hoặc hỗ trợ không dùng được thì nhập tay. Tiếp tục bước 3 với dữ liệu nhập tay. |
| Exceptions | E1 (bước 3). Ảnh không hợp lệ hoặc thuộc tính sai nhóm. Cho chọn lại hay sửa. Kết thúc lượt xử lý. |
| Includes | Không có. |
| Extends | Không có. |
| Special Requirements | JPEG, PNG, HEIC hoặc HEIF tối đa 15.000.000 byte, cạnh ngắn ít nhất 512 px. Được thay ảnh đang chờ hoặc hủy trước khi lưu. |
| Assumptions | Người dùng thao tác trong phạm vi tài khoản của mình. |
| Notes & Issues | Ảnh cạnh ngắn 511 px rồi nhập tay nhóm và màu. Từ chối ảnh nhưng lưu được món không ảnh sau xác nhận. |

**Sơ đồ hoạt động.** Gợi ý chỉ hỗ trợ nhập liệu. Việc tải ảnh không tạo món.

<a id="fig-3-29"></a>

![Sơ đồ hoạt động UC-007 – Thêm trang phục](assets/diagrams/uc-007-activity.svg)

**Hình 3.29. Sơ đồ hoạt động UC-007 – Thêm trang phục**

**Sơ đồ tuần tự.** Ảnh hợp lệ cung cấp một tham chiếu chờ. Chỉ xác nhận cuối cùng mới cho phép gắn ảnh với món.

<a id="fig-3-30"></a>

![Sơ đồ tuần tự UC-007 – Thêm trang phục](assets/diagrams/uc-007-sequence.svg)

**Hình 3.30. Sơ đồ tuần tự UC-007 – Thêm trang phục**

<a id="uc-008"></a>

##### 3.2.3.2.2 UC-008 – Xem và tìm trong tủ đồ

<a id="tbl-3-38"></a>

**Bảng 3.38. Đặc tả UC-008 – Xem và tìm trong tủ đồ**

| Attribute | Detail |
| --- | --- |
| Use Case ID | UC-008 |
| Use Case Name | View Wardrobe |
| Actors | Người dùng |
| Description | Xem và tìm trong tủ đồ. Con trỏ chỉ có nghĩa trong cùng tập điều kiện. |
| Preconditions | Có phiên, tủ có thể rỗng. |
| Trigger | Mở Closet và chọn điều kiện. |
| Postconditions | Thành công — Có thể xem chi tiết rồi trở lại kết quả.<br>Ngoại lệ — Dữ liệu tủ giữ nguyên. Thông báo lỗi tải tách biệt với kết quả không có món khớp. |
| Priority | Cốt lõi |
| Frequency of Use | Khi tra cứu món. |
| Normal Course of Events | 1. Mở Closet và chọn điều kiện.<br>2. Chuẩn hóa từ khóa và đọc nhóm bộ lọc.<br>3. Lọc theo chủ, điều kiện và con trỏ. Đọc được trang đúng điều kiện.<br>4. Trả danh sách và con trỏ kế tiếp.<br>5. Có thể xem chi tiết rồi trở lại kết quả. |
| Alternative Courses | A1 (bước 4). Không khớp thì xóa điều kiện. Tủ thật sự rỗng thì mở chức năng thêm. Thử lại từ bước 1 hoặc kết thúc ở trạng thái trống. |
| Exceptions | E1 (bước 3). Sai con trỏ hoặc mất quyền. Không báo tủ rỗng. Kết thúc lượt xử lý. |
| Includes | Không có. |
| Extends | Không có. |
| Special Requirements | Cụm tìm NFC tối đa 100 điểm mã, phân biệt dấu, không phân biệt hoa thường. OR trong nhóm, AND giữa nhóm. Sắp giảm theo thời điểm và mã. |
| Assumptions | Người dùng thao tác trong phạm vi tài khoản của mình. |
| Notes & Issues | Tìm ÁO THUN rồi đổi màu với con trỏ cũ. Khớp bí danh có dấu, từ chối con trỏ khác điều kiện. |

**Sơ đồ hoạt động.** Con trỏ chỉ có nghĩa trong cùng tập điều kiện.

<a id="fig-3-31"></a>

![Sơ đồ hoạt động UC-008 – Xem và tìm trong tủ đồ](assets/diagrams/uc-008-activity.svg)

**Hình 3.31. Sơ đồ hoạt động UC-008 – Xem và tìm trong tủ đồ**

**Sơ đồ tuần tự.** Bộ lọc và con trỏ phải cùng mô tả một phạm vi truy vấn theo chủ.

<a id="fig-3-32"></a>

![Sơ đồ tuần tự UC-008 – Xem và tìm trong tủ đồ](assets/diagrams/uc-008-sequence.svg)

**Hình 3.32. Sơ đồ tuần tự UC-008 – Xem và tìm trong tủ đồ**

<a id="uc-009"></a>

##### 3.2.3.2.3 UC-009 – Sửa thông tin và gắn ảnh trang phục

<a id="tbl-3-39"></a>

**Bảng 3.39. Đặc tả UC-009 – Sửa thông tin và gắn ảnh trang phục**

| Attribute | Detail |
| --- | --- |
| Use Case ID | UC-009 |
| Use Case Name | Edit Garment |
| Actors | Người dùng |
| Description | Sửa thông tin và gắn ảnh trang phục. Gắn ảnh cho món không ảnh khác với thay ảnh của món đã gắn. |
| Preconditions | Chủ tài khoản đã đọc phiên bản món. |
| Trigger | Mở chi tiết và sửa thuộc tính. |
| Postconditions | Thành công — Chi tiết phản ánh phần đã duyệt.<br>Ngoại lệ — Giữ hồ sơ được chấp nhận trước đó khi thao tác bị từ chối. Nếu chưa rõ kết quả thì đọc lại phiên bản. |
| Priority | Cốt lõi |
| Frequency of Use | Khi hoàn thiện hồ sơ. |
| Normal Course of Events | 1. Mở chi tiết và sửa thuộc tính.<br>2. Tải món hiện hành và tách các trường cần sửa.<br>3. Đối chiếu phiên bản và hồ sơ sau ghép. Món còn hiện hành và dữ liệu hợp lệ.<br>4. Ghi thay đổi theo phiên bản.<br>5. Chi tiết phản ánh phần đã duyệt. |
| Alternative Courses | A1 (bước 2). Với món không ảnh, xác nhận ảnh READY cùng chủ. Khóa món trước ảnh. Tiếp tục bước 3. |
| Exceptions | E1 (bước 3). Món bị gỡ, ảnh hết hạn hoặc phiên bản cũ. Không ghi đè. Kết thúc lượt xử lý. |
| Includes | Không có. |
| Extends | Không có. |
| Special Requirements | Bỏ qua giữ nguyên, null xóa giá trị tùy chọn. Sửa không đổi và gắn lại đúng cặp đã nhận không tăng phiên bản. |
| Assumptions | Người dùng thao tác trong phạm vi tài khoản của mình. |
| Notes & Issues | Hai thiết bị gắn hai ảnh khác nhau vào cùng món trống. Chỉ nhận một liên kết, không thay ảnh đã gắn. |

**Sơ đồ hoạt động.** Gắn ảnh cho món không ảnh khác với thay ảnh của món đã gắn.

<a id="fig-3-33"></a>

![Sơ đồ hoạt động UC-009 – Sửa thông tin và gắn ảnh trang phục](assets/diagrams/uc-009-activity.svg)

**Hình 3.33. Sơ đồ hoạt động UC-009 – Sửa thông tin và gắn ảnh trang phục**

**Sơ đồ tuần tự.** Điều kiện phiên bản được kiểm tra lại khi ghi để bảo vệ thao tác trên thiết bị khác.

<a id="fig-3-34"></a>

![Sơ đồ tuần tự UC-009 – Sửa thông tin và gắn ảnh trang phục](assets/diagrams/uc-009-sequence.svg)

**Hình 3.34. Sơ đồ tuần tự UC-009 – Sửa thông tin và gắn ảnh trang phục**

<a id="uc-010"></a>

##### 3.2.3.2.4 UC-010 – Gỡ trang phục khỏi tủ

<a id="tbl-3-40"></a>

**Bảng 3.40. Đặc tả UC-010 – Gỡ trang phục khỏi tủ**

| Attribute | Detail |
| --- | --- |
| Use Case ID | UC-010 |
| Use Case Name | Remove Garment |
| Actors | Người dùng |
| Description | Gỡ trang phục khỏi tủ. Gửi lại không tính lại thời hạn dọn dẹp. |
| Preconditions | Đã đọc món hiện hành và phiên bản. |
| Trigger | Chọn gỡ và xác nhận đúng món. |
| Postconditions | Thành công — Loại món khỏi tủ và đánh giá hiện tại.<br>Ngoại lệ — Không đổi mốc gỡ đầu khi gửi lại. Nếu không rõ thao tác đã ghi hay chưa thì đọc lại trạng thái của món. |
| Priority | Cốt lõi |
| Frequency of Use | Khi thôi sở hữu. |
| Normal Course of Events | 1. Chọn gỡ một món.<br>2. Xem ảnh hưởng của việc gỡ và xác nhận hoặc hủy.<br>3. Đối chiếu chủ và trạng thái. Mục tiêu đúng với bản đã duyệt.<br>4. Ghi mốc gỡ và công việc dọn dẹp.<br>5. Loại món khỏi tủ và đánh giá hiện tại. |
| Alternative Courses | A1 (bước 2). Hủy trước xác nhận giữ nguyên tủ. Đã gỡ thì trả ALREADY_REMOVED. Kết thúc và đọc lại danh sách. |
| Exceptions | E1 (bước 3). Xung đột phải đọc lại. Nếu mất phản hồi thì tra đúng mục tiêu. Kết thúc lượt xử lý. |
| Includes | Không có. |
| Extends | Không có. |
| Special Requirements | Giữ lịch sử tối thiểu với nhãn Removed from wardrobe. Đánh dấu kết quả bị ảnh hưởng là cũ hoặc tính lại. Hạn xóa vật lý tính từ lần gỡ đầu. |
| Assumptions | Người dùng thao tác trong phạm vi tài khoản của mình. |
| Notes & Issues | Gửi lại sau cam kết bị mất phản hồi. Không tạo lại món, không đổi mốc xóa và không xóa lần mặc. |

**Sơ đồ hoạt động.** Gửi lại không tính lại thời hạn dọn dẹp.

<a id="fig-3-35"></a>

![Sơ đồ hoạt động UC-010 – Gỡ trang phục khỏi tủ](assets/diagrams/uc-010-activity.svg)

**Hình 3.35. Sơ đồ hoạt động UC-010 – Gỡ trang phục khỏi tủ**

**Sơ đồ tuần tự.** Thời điểm ngừng tham gia tủ có hiệu lực ngay khi ghi nhận việc gỡ. Xóa đối tượng ảnh được đối soát riêng.

<a id="fig-3-36"></a>

![Sơ đồ tuần tự UC-010 – Gỡ trang phục khỏi tủ](assets/diagrams/uc-010-sequence.svg)

**Hình 3.36. Sơ đồ tuần tự UC-010 – Gỡ trang phục khỏi tủ**

<a id="sec-3-2-3-3"></a>

#### 3.2.3.3 Outfit Recommendation & Personalization

<a id="uc-011"></a>

##### 3.2.3.3.1 UC-011 – Nhận gợi ý phối đồ

<a id="tbl-3-41"></a>

**Bảng 3.41. Đặc tả UC-011 – Nhận gợi ý phối đồ**

| Attribute | Detail |
| --- | --- |
| Use Case ID | UC-011 |
| Use Case Name | Get Outfit Recommendations |
| Actors | Người dùng |
| Description | Nhận gợi ý phối đồ. Kiểm tra tính hợp lệ trước khi dùng sở thích để xếp hạng. |
| Preconditions | Có quyền đọc tủ và bối cảnh. |
| Trigger | Chọn dịp, yêu cầu gợi ý. |
| Postconditions | Thành công — Người dùng xem từng món trong bộ.<br>Ngoại lệ — Tủ, phản hồi và nhật ký giữ nguyên. Nếu không đủ căn cứ thì không khẳng định không có bộ hợp lệ. |
| Priority | Cốt lõi |
| Frequency of Use | Khi chuẩn bị chọn đồ. |
| Normal Course of Events | 1. Chọn dịp, yêu cầu gợi ý.<br>2. Thu nhận sở thích, nhu cầu và thời tiết khả dụng.<br>3. Đối chiếu món còn sở hữu với bối cảnh. Có tổ hợp thỏa điều kiện bắt buộc.<br>4. Xếp hạng bộ hợp lệ, giải thích lý do.<br>5. Người dùng xem từng món trong bộ. |
| Alternative Courses | A1 (bước 4). Nếu chỉ có một hoặc hai bộ thì trả đúng số đó. Tiếp tục bước 5. |
| Exceptions | E1 (bước 3). Thiếu căn cứ phải nêu giới hạn. Đánh giá đủ mà không có bộ phải báo riêng. Kết thúc lượt xử lý. |
| Includes | Không có. |
| Extends | Không có. |
| Special Requirements | Khi đủ, trả ít nhất ba bộ khác nhau. Hoán vị cùng tập mã chỉ là một bộ. Thiếu thời tiết chỉ bỏ điều kiện môi trường không xác định được. |
| Assumptions | Người dùng thao tác trong phạm vi tài khoản của mình. |
| Notes & Issues | Hai bộ hợp lệ và một hoán vị của bộ đầu. Trả hai bộ, không bù bằng phương án trùng. |

**Sơ đồ hoạt động.** Kiểm tra tính hợp lệ trước khi dùng sở thích để xếp hạng.

<a id="fig-3-37"></a>

![Sơ đồ hoạt động UC-011 – Nhận gợi ý phối đồ](assets/diagrams/uc-011-activity.svg)

**Hình 3.37. Sơ đồ hoạt động UC-011 – Nhận gợi ý phối đồ**

**Sơ đồ tuần tự.** Hai hợp đồng đọc cung cấp nhu cầu và danh sách món. Phản hồi phải nêu rõ nếu không đủ ba lựa chọn.

<a id="fig-3-38"></a>

![Sơ đồ tuần tự UC-011 – Nhận gợi ý phối đồ](assets/diagrams/uc-011-sequence.svg)

**Hình 3.38. Sơ đồ tuần tự UC-011 – Nhận gợi ý phối đồ**

<a id="uc-012"></a>

##### 3.2.3.3.2 UC-012 – Đổi một vị trí trong bộ

<a id="tbl-3-42"></a>

**Bảng 3.42. Đặc tả UC-012 – Đổi một vị trí trong bộ**

| Attribute | Detail |
| --- | --- |
| Use Case ID | UC-012 |
| Use Case Name | Shuffle Garment Slot |
| Actors | Người dùng |
| Description | Đổi một vị trí trong bộ. Đối chiếu toàn bộ bộ đồ sau thay thế. |
| Preconditions | Có bộ hiện tại và bối cảnh còn hiệu lực. |
| Trigger | Chọn vị trí và yêu cầu Shuffle. |
| Postconditions | Thành công — Hiển thị bộ mới cùng bối cảnh.<br>Ngoại lệ — Không phát sinh phản hồi hay thay đổi hồ sơ. Bộ cũ chỉ được dùng tiếp nếu còn hợp lệ. |
| Priority | Cốt lõi |
| Frequency of Use | Có thể lặp trong phiên chọn. |
| Normal Course of Events | 1. Chọn vị trí và yêu cầu Shuffle.<br>2. Xác định mã món và các vị trí cần giữ.<br>3. Cố định các món còn lại và dịp. Có món khác tương thích.<br>4. Thay đúng vị trí được chọn.<br>5. Hiển thị bộ mới cùng bối cảnh. |
| Alternative Courses | A1 (bước 3). Không tìm thấy món khác thì giữ bộ và giải thích. Kết thúc với bộ ban đầu. |
| Exceptions | E1 (bước 3). Món nguồn bị gỡ hoặc bối cảnh đổi. Yêu cầu đánh giá lại. Kết thúc lượt xử lý. |
| Includes | Không có. |
| Extends | Không có. |
| Special Requirements | Shuffle không tạo phản hồi hoặc lần mặc. Mỗi lần đổi mới xuất phát từ bộ đang hiển thị. |
| Assumptions | Người dùng thao tác trong phạm vi tài khoản của mình. |
| Notes & Issues | Chỉ có chính món đang chọn đáp ứng điều kiện. Bộ gốc được giữ, không nhận là đã thay. |

**Sơ đồ hoạt động.** Đối chiếu toàn bộ bộ đồ sau thay thế.

<a id="fig-3-39"></a>

![Sơ đồ hoạt động UC-012 – Đổi một vị trí trong bộ](assets/diagrams/uc-012-activity.svg)

**Hình 3.39. Sơ đồ hoạt động UC-012 – Đổi một vị trí trong bộ**

**Sơ đồ tuần tự.** Miền phối đồ giữ nguyên các vị trí chưa chọn và đánh giá lại tổ hợp sau khi đổi.

<a id="fig-3-40"></a>

![Sơ đồ tuần tự UC-012 – Đổi một vị trí trong bộ](assets/diagrams/uc-012-sequence.svg)

**Hình 3.40. Sơ đồ tuần tự UC-012 – Đổi một vị trí trong bộ**

<a id="uc-013"></a>

##### 3.2.3.3.3 UC-013 – Phản hồi về bộ hoặc bài chia sẻ

<a id="tbl-3-43"></a>

**Bảng 3.43. Đặc tả UC-013 – Phản hồi về bộ hoặc bài chia sẻ**

| Attribute | Detail |
| --- | --- |
| Use Case ID | UC-013 |
| Use Case Name | Provide Outfit Feedback |
| Actors | Người dùng |
| Description | Phản hồi về bộ hoặc bài chia sẻ. Không suy ra lần mặc từ hành động yêu thích. |
| Preconditions | Có quyền với đúng đối tượng nguồn. |
| Trigger | Chọn Like trên gợi ý hoặc bài chia sẻ. |
| Postconditions | Thành công — Hiển thị phản hồi đang có hiệu lực.<br>Ngoại lệ — Khi bị từ chối, lựa chọn có hiệu lực gần nhất vẫn được giữ cho đúng đích. |
| Priority | Cốt lõi |
| Frequency of Use | Theo từng gợi ý hoặc bài. |
| Normal Course of Events | 1. Chọn Like trên gợi ý hoặc bài chia sẻ.<br>2. Xác định thao tác đặt, đổi hoặc bỏ lựa chọn.<br>3. Xác định người, nguồn và mã đích. Hành động được phép cho đích.<br>4. Đặt trạng thái phản hồi duy nhất.<br>5. Hiển thị phản hồi đang có hiệu lực. |
| Alternative Courses | A1 (bước 2). Đổi hoặc xóa phản hồi. Chỉ gợi ý Today và Chat cho phép Dislike. Tiếp tục bước 3 với hành động mới. |
| Exceptions | E1 (bước 3). Đích không còn truy cập được hoặc hành động bị cấm. Không đổi trạng thái. Kết thúc lượt xử lý. |
| Includes | Không có. |
| Extends | Không có. |
| Special Requirements | Phản hồi không ấn định trọng số hay thời hạn suy giảm. Cùng bộ ở hai nguồn vẫn có hai đích riêng. |
| Assumptions | Người dùng thao tác trong phạm vi tài khoản của mình. |
| Notes & Issues | Gửi Dislike cho bài cộng đồng đã Like. Từ chối yêu cầu và giữ Like trước đó. |

**Sơ đồ hoạt động.** Không suy ra lần mặc từ hành động yêu thích.

<a id="fig-3-41"></a>

![Sơ đồ hoạt động UC-013 – Phản hồi về bộ hoặc bài chia sẻ](assets/diagrams/uc-013-activity.svg)

**Hình 3.41. Sơ đồ hoạt động UC-013 – Phản hồi về bộ hoặc bài chia sẻ**

**Sơ đồ tuần tự.** Kho phản hồi nhận cả loại nguồn và mã đích. Quyền chọn Dislike còn phụ thuộc nguồn.

<a id="fig-3-42"></a>

![Sơ đồ tuần tự UC-013 – Phản hồi về bộ hoặc bài chia sẻ](assets/diagrams/uc-013-sequence.svg)

**Hình 3.42. Sơ đồ tuần tự UC-013 – Phản hồi về bộ hoặc bài chia sẻ**

<a id="uc-014"></a>

##### 3.2.3.3.4 UC-014 – Ghi nhận lần mặc

<a id="tbl-3-44"></a>

**Bảng 3.44. Đặc tả UC-014 – Ghi nhận lần mặc**

| Attribute | Detail |
| --- | --- |
| Use Case ID | UC-014 |
| Use Case Name | Record Wear Event |
| Actors | Người dùng |
| Description | Ghi nhận lần mặc. Thao tác do người dùng xác nhận là căn cứ duy nhất để ghi lần mặc. |
| Preconditions | Có bộ hợp lệ gồm các món hiện thuộc tủ. |
| Trigger | Chọn Wear this today →. |
| Postconditions | Thành công — Một lần mặc tự khai được ghi nhận.<br>Ngoại lệ — Khi bị từ chối, không có lần mặc mới. Nếu mất phản hồi, đối soát khóa ý định trước khi kết luận. |
| Priority | Cốt lõi |
| Frequency of Use | Mỗi lần chủ động báo mặc. |
| Normal Course of Events | 1. Chọn Wear this today →.<br>2. Chốt bộ được chọn và thời điểm người dùng xác nhận.<br>3. Kiểm tra lại bộ và khóa ý định. Bộ hợp lệ và thao tác mới.<br>4. Ghi thời điểm, múi giờ và bộ.<br>5. Một lần mặc tự khai được ghi nhận. |
| Alternative Courses | A1 (bước 3). Gửi lại cùng ý định thì trả sự kiện đã có. Ý định mới cùng ngày tạo sự kiện khác. Trả kết quả cũ tại bước 5 hoặc bắt đầu một ý định mới. |
| Exceptions | E1 (bước 3). Bộ giả định hoặc chứa món đã gỡ. Không ghi mặc. Kết thúc lượt xử lý. |
| Includes | Không có. |
| Extends | Không có. |
| Special Requirements | Lưu thời điểm tuyệt đối, ngày giờ địa phương và múi giờ hoặc độ lệch. Ghi dịp nếu có. Không dùng bộ và ngày làm khóa duy nhất. |
| Assumptions | Người dùng thao tác trong phạm vi tài khoản của mình. |
| Notes & Issues | Gửi hai lần cùng khóa rồi chủ động báo mặc lại với khóa mới. Nhật ký có đúng hai sự kiện. |

**Sơ đồ hoạt động.** Thao tác do người dùng xác nhận là căn cứ duy nhất để ghi lần mặc.

<a id="fig-3-43"></a>

![Sơ đồ hoạt động UC-014 – Ghi nhận lần mặc](assets/diagrams/uc-014-activity.svg)

**Hình 3.43. Sơ đồ hoạt động UC-014 – Ghi nhận lần mặc**

**Sơ đồ tuần tự.** Tra cứu khóa ý định trước khi ghi cho phép phân biệt gửi lại và mặc lại.

<a id="fig-3-44"></a>

![Sơ đồ tuần tự UC-014 – Ghi nhận lần mặc](assets/diagrams/uc-014-sequence.svg)

**Hình 3.44. Sơ đồ tuần tự UC-014 – Ghi nhận lần mặc**

<a id="sec-3-2-3-4"></a>

#### 3.2.3.4 Wear History

<a id="uc-015"></a>

##### 3.2.3.4.1 UC-015 – Xem lịch sử mặc

<a id="tbl-3-45"></a>

**Bảng 3.45. Đặc tả UC-015 – Xem lịch sử mặc**

| Attribute | Detail |
| --- | --- |
| Use Case ID | UC-015 |
| Use Case Name | View Wear History |
| Actors | Người dùng |
| Description | Xem lịch sử mặc. Đổi múi giờ khi xem không di chuyển sự kiện. |
| Preconditions | Có quyền đối với nhật ký riêng. |
| Trigger | Mở lịch và chọn ngày. |
| Postconditions | Thành công — Đọc được diễn biến đúng ngày.<br>Ngoại lệ — Các lần mặc đã ghi vẫn tồn tại. Mất quyền truy cập không được diễn giải thành lịch sử trống. |
| Priority | Cốt lõi |
| Frequency of Use | Khi xem lại nhật ký. |
| Normal Course of Events | 1. Mở lịch và chọn ngày.<br>2. Xác định chủ lịch sử và khoảng ngày.<br>3. Truy vấn theo ngày địa phương gốc. Có bản ghi còn hiệu lực.<br>4. Trình bày từng lần và chi tiết bộ.<br>5. Đọc được diễn biến đúng ngày. |
| Alternative Courses | A1 (bước 3). Không có lần mặc thì hiển thị trạng thái trống theo ngày. Kết thúc ở ngày đã chọn. |
| Exceptions | E1 (bước 3). Tải thất bại hoặc mất quyền. Không suy diễn lịch sử rỗng. Kết thúc lượt xử lý. |
| Includes | Không có. |
| Extends | Không có. |
| Special Requirements | Giữ thông tin tối thiểu về món đã gỡ và phân biệt nhiều lần mặc cùng bộ trong ngày. |
| Assumptions | Người dùng thao tác trong phạm vi tài khoản của mình. |
| Notes & Issues | Chuyển thiết bị sang múi giờ khác rồi mở lại lịch. Ngày gốc và từng lần mặc vẫn giữ nguyên. |

**Sơ đồ hoạt động.** Đổi múi giờ khi xem không di chuyển sự kiện.

<a id="fig-3-45"></a>

![Sơ đồ hoạt động UC-015 – Xem lịch sử mặc](assets/diagrams/uc-015-activity.svg)

**Hình 3.45. Sơ đồ hoạt động UC-015 – Xem lịch sử mặc**

**Sơ đồ tuần tự.** Nhật ký sử dụng ngày gốc làm tiêu chí, kể cả khi múi giờ thiết bị đã thay đổi.

<a id="fig-3-46"></a>

![Sơ đồ tuần tự UC-015 – Xem lịch sử mặc](assets/diagrams/uc-015-sequence.svg)

**Hình 3.46. Sơ đồ tuần tự UC-015 – Xem lịch sử mặc**

<a id="uc-016"></a>

##### 3.2.3.4.2 UC-016 – Hiệu chỉnh một lần mặc

<a id="tbl-3-46"></a>

**Bảng 3.46. Đặc tả UC-016 – Hiệu chỉnh một lần mặc**

| Attribute | Detail |
| --- | --- |
| Use Case ID | UC-016 |
| Use Case Name | Correct Wear Event |
| Actors | Người dùng |
| Description | Hiệu chỉnh một lần mặc. Việc sửa không phát sinh một lần mặc thứ hai. |
| Preconditions | Đã chọn sự kiện của mình còn hiệu lực. |
| Trigger | Sửa bộ, dịp hoặc giờ địa phương. |
| Postconditions | Thành công — Nhật ký và thống kê phản ánh hiệu chỉnh.<br>Ngoại lệ — Giờ, dịp và các thành phần đã được chấp nhận không đổi khi hiệu chỉnh sai. |
| Priority | Hỗ trợ |
| Frequency of Use | Khi phát hiện ghi nhận sai. |
| Normal Course of Events | 1. Sửa bộ, dịp hoặc giờ địa phương.<br>2. Nạp phiên bản và thông tin giờ gốc.<br>3. Đối chiếu ngày gốc và thời điểm hiện tại. Cùng ngày gốc và không ở tương lai.<br>4. Cập nhật đúng sự kiện được chọn.<br>5. Nhật ký và thống kê phản ánh hiệu chỉnh. |
| Alternative Courses | A1 (bước 2). Chỉ sửa dịp thì giữ bộ và thời điểm, có thể hủy trước khi lưu. Tiếp tục bước 3 nếu lưu, nếu hủy thì kết thúc. |
| Exceptions | E1 (bước 3). Giờ ở tương lai hoặc ngoài ngày gốc. Giữ bản ghi được chấp nhận trước đó. Kết thúc lượt xử lý. |
| Includes | Không có. |
| Extends | Không có. |
| Special Requirements | Kiểm tra theo múi giờ của sự kiện. Sửa lịch sử không phục hồi quyền sở hữu món. |
| Assumptions | Người dùng thao tác trong phạm vi tài khoản của mình. |
| Notes & Issues | Sửa 23 giờ 55 thành 0 giờ 05 ngày kế. Từ chối thay đổi và không sinh sự kiện mới. |

**Sơ đồ hoạt động.** Việc sửa không phát sinh một lần mặc thứ hai.

<a id="fig-3-47"></a>

![Sơ đồ hoạt động UC-016 – Hiệu chỉnh một lần mặc](assets/diagrams/uc-016-activity.svg)

**Hình 3.47. Sơ đồ hoạt động UC-016 – Hiệu chỉnh một lần mặc**

**Sơ đồ tuần tự.** Mốc giờ mới được đối chiếu với dữ liệu gốc trước khi thay đổi sự kiện.

<a id="fig-3-48"></a>

![Sơ đồ tuần tự UC-016 – Hiệu chỉnh một lần mặc](assets/diagrams/uc-016-sequence.svg)

**Hình 3.48. Sơ đồ tuần tự UC-016 – Hiệu chỉnh một lần mặc**

<a id="uc-017"></a>

##### 3.2.3.4.3 UC-017 – Gỡ một lần mặc

<a id="tbl-3-47"></a>

**Bảng 3.47. Đặc tả UC-017 – Gỡ một lần mặc**

| Attribute | Detail |
| --- | --- |
| Use Case ID | UC-017 |
| Use Case Name | Remove Wear Event |
| Actors | Người dùng |
| Description | Gỡ một lần mặc. Đối soát kết quả trước khi gửi lại thao tác. |
| Preconditions | Đã xác định đúng sự kiện của chủ tài khoản. |
| Trigger | Chọn xóa và xác nhận lần mặc. |
| Postconditions | Thành công — Chỉ sự kiện đã chọn mất hiệu lực.<br>Ngoại lệ — Khi hủy hoặc từ chối, lần mặc vẫn có hiệu lực. Chưa xác định kết quả thì phải đọc lại trước khi cập nhật thống kê. |
| Priority | Hỗ trợ |
| Frequency of Use | Khi muốn rút lại báo cáo. |
| Normal Course of Events | 1. Chọn lần mặc muốn xóa.<br>2. Kiểm tra bộ, thời điểm và xác nhận hoặc hủy.<br>3. Kiểm tra sự kiện còn hiệu lực. Đúng sự kiện chưa bị thay đổi.<br>4. Loại khỏi lịch sử và thống kê.<br>5. Chỉ sự kiện đã chọn mất hiệu lực. |
| Alternative Courses | A1 (bước 2). Hủy trước khi ghi thì giữ mọi sự kiện. Kết thúc và giữ lịch sử. |
| Exceptions | E1 (bước 4). Sự kiện đã thay đổi hoặc việc ghi chưa rõ kết quả. Đọc lại theo mã. Kết thúc lượt xử lý. |
| Includes | Không có. |
| Extends | Không có. |
| Special Requirements | Loại dữ liệu cá nhân áp dụng trong 30 ngày. Không xóa bộ hay món và không gỡ các lần khác cùng ngày. |
| Assumptions | Người dùng thao tác trong phạm vi tài khoản của mình. |
| Notes & Issues | Gỡ một trong hai lần cùng bộ và ngày. Còn một lần hợp lệ trong lịch và thống kê. |

**Sơ đồ hoạt động.** Đối soát kết quả trước khi gửi lại thao tác.

<a id="fig-3-49"></a>

![Sơ đồ hoạt động UC-017 – Gỡ một lần mặc](assets/diagrams/uc-017-activity.svg)

**Hình 3.49. Sơ đồ hoạt động UC-017 – Gỡ một lần mặc**

**Sơ đồ tuần tự.** Chỉ bản ghi người dùng đã duyệt mới là đích của yêu cầu gỡ.

<a id="fig-3-50"></a>

![Sơ đồ tuần tự UC-017 – Gỡ một lần mặc](assets/diagrams/uc-017-sequence.svg)

**Hình 3.50. Sơ đồ tuần tự UC-017 – Gỡ một lần mặc**

<a id="sec-3-2-3-5"></a>

#### 3.2.3.5 Wardrobe Intelligence

<a id="uc-018"></a>

##### 3.2.3.5.1 UC-018 – Xem mức khai thác tủ đồ

<a id="tbl-3-48"></a>

**Bảng 3.48. Đặc tả UC-018 – Xem mức khai thác tủ đồ**

| Attribute | Detail |
| --- | --- |
| Use Case ID | UC-018 |
| Use Case Name | View Wardrobe Utilization |
| Actors | Người dùng |
| Description | Xem mức khai thác tủ đồ. Tần suất phản ánh hành vi được báo cáo. |
| Preconditions | Có quyền với tủ và lịch sử. |
| Trigger | Chọn khoảng xem thống kê. |
| Postconditions | Thành công — Hiển thị chỉ báo cùng giới hạn ghi chép.<br>Ngoại lệ — Không sửa nhật ký và không suy ra số lần mặc thực tế từ việc thiếu báo cáo. |
| Priority | Cốt lõi |
| Frequency of Use | Theo kỳ xem lại tủ. |
| Normal Course of Events | 1. Chọn khoảng xem thống kê.<br>2. Đối chiếu khoảng ngày với món đang xét.<br>3. Tổng hợp các sự kiện còn hiệu lực. Có bằng chứng sử dụng.<br>4. Tính tần suất, lần gần nhất và độ đa dạng.<br>5. Hiển thị chỉ báo cùng giới hạn ghi chép. |
| Alternative Courses | A1 (bước 3). Không có sự kiện thì giải thích cách bắt đầu ghi nhận. Kết thúc tại trang thống kê. |
| Exceptions | E1 (bước 3). Nguồn lịch sử lỗi hoặc chưa phản ánh lần sửa. Không công bố thống kê như hiện hành. Kết thúc lượt xử lý. |
| Includes | Không có. |
| Extends | Không có. |
| Special Requirements | Món không có báo cáo được mô tả là chưa ghi nhận mặc. Nhiều bản ghi có chủ đích vẫn là các sự kiện riêng. |
| Assumptions | Người dùng thao tác trong phạm vi tài khoản của mình. |
| Notes & Issues | Một món có hai báo cáo, món khác không có báo cáo. Phân biệt hai lần được báo với việc không có dữ liệu. |

**Sơ đồ hoạt động.** Tần suất phản ánh hành vi được báo cáo.

<a id="fig-3-51"></a>

![Sơ đồ hoạt động UC-018 – Xem mức khai thác tủ đồ](assets/diagrams/uc-018-activity.svg)

**Hình 3.51. Sơ đồ hoạt động UC-018 – Xem mức khai thác tủ đồ**

**Sơ đồ tuần tự.** Khi không truy vấn được nguồn sự kiện, không được thay thế kết quả bằng một tập rỗng.

<a id="fig-3-52"></a>

![Sơ đồ tuần tự UC-018 – Xem mức khai thác tủ đồ](assets/diagrams/uc-018-sequence.svg)

**Hình 3.52. Sơ đồ tuần tự UC-018 – Xem mức khai thác tủ đồ**

<a id="uc-019"></a>

##### 3.2.3.5.2 UC-019 – Xem mức bao phủ nhu cầu

<a id="tbl-3-49"></a>

**Bảng 3.49. Đặc tả UC-019 – Xem mức bao phủ nhu cầu**

| Attribute | Detail |
| --- | --- |
| Use Case ID | UC-019 |
| Use Case Name | View Wardrobe Coverage |
| Actors | Người dùng |
| Description | Xem mức bao phủ nhu cầu. Chỉ chấm điểm khi có mẫu số xác định. |
| Preconditions | Có quyền đọc tủ và các ưu tiên. |
| Trigger | Mở mục Capsule coverage. |
| Postconditions | Thành công — Hiển thị điểm cùng nhu cầu đủ và thiếu.<br>Ngoại lệ — Không công bố điểm 0 khi thiếu căn cứ hoặc khi thay đổi ưu tiên làm kết quả cũ mất hiệu lực. |
| Priority | Cốt lõi |
| Frequency of Use | Khi nhu cầu hoặc tủ thay đổi. |
| Normal Course of Events | 1. Mở mục Capsule coverage.<br>2. Đọc nhu cầu, mức ưu tiên và tủ hiện tại.<br>3. Lập tập bộ phân biệt cho mỗi nhu cầu. Có nhu cầu dương và đủ cơ sở tính.<br>4. Tổng hợp tỷ lệ theo trọng số.<br>5. Hiển thị điểm cùng nhu cầu đủ và thiếu. |
| Alternative Courses | A1 (bước 4). Đánh giá đầy đủ nhưng không có bộ nào thì giá trị 0 có nghĩa. Hiển thị kết quả tại bước 5. |
| Exceptions | E1 (bước 3). Không có ưu tiên dương hoặc thiếu căn cứ. Không xuất điểm phần trăm. Kết thúc lượt xử lý. |
| Includes | Không có. |
| Extends | Không có. |
| Special Requirements | Ba bộ đáp ứng trọn một nhu cầu. Cùng bộ có thể phù hợp nhiều nhu cầu nhưng chỉ đếm một lần trong từng nhu cầu. |
| Assumptions | Người dùng thao tác trong phạm vi tài khoản của mình. |
| Notes & Issues | Một nhu cầu mức 3 có hai bộ, một nhu cầu mức 1 có ba bộ. Điểm bằng 75%, nhu cầu mức 0 không vào mẫu số. |

**Sơ đồ hoạt động.** Chỉ chấm điểm khi có mẫu số xác định.

<a id="fig-3-53"></a>

![Sơ đồ hoạt động UC-019 – Xem mức bao phủ nhu cầu](assets/diagrams/uc-019-activity.svg)

**Hình 3.53. Sơ đồ hoạt động UC-019 – Xem mức bao phủ nhu cầu**

**Sơ đồ tuần tự.** Miền phân tích yêu cầu tập bộ hợp lệ trước khi áp dụng trọng số do người dùng khai báo.

<a id="fig-3-54"></a>

![Sơ đồ tuần tự UC-019 – Xem mức bao phủ nhu cầu](assets/diagrams/uc-019-sequence.svg)

**Hình 3.54. Sơ đồ tuần tự UC-019 – Xem mức bao phủ nhu cầu**

<a id="uc-020"></a>

##### 3.2.3.5.3 UC-020 – Xác định khoảng trống tủ đồ

<a id="tbl-3-50"></a>

**Bảng 3.50. Đặc tả UC-020 – Xác định khoảng trống tủ đồ**

| Attribute | Detail |
| --- | --- |
| Use Case ID | UC-020 |
| Use Case Name | View Wardrobe Gaps |
| Actors | Người dùng |
| Description | Xác định khoảng trống tủ đồ. Phân biệt thiếu trang phục với thiếu dữ liệu để phân tích. |
| Preconditions | Có quyền xem căn cứ bao phủ. |
| Trigger | Chọn nhu cầu cần phân tích. |
| Postconditions | Thành công — Biết nhu cầu nào được cải thiện.<br>Ngoại lệ — Không sinh khoảng trống từ dữ liệu không đầy đủ và không thay đổi nhu cầu đã khai. |
| Priority | Cốt lõi |
| Frequency of Use | Sau khi xem mức bao phủ. |
| Normal Course of Events | 1. Chọn nhu cầu cần phân tích.<br>2. Xác định tập nhu cầu có trọng số dương.<br>3. Đối chiếu mức đáp ứng và nguyên nhân. Có thiếu hụt được chứng minh.<br>4. Mô tả công dụng còn thiếu và ví dụ.<br>5. Biết nhu cầu nào được cải thiện. |
| Alternative Courses | A1 (bước 3). Đủ nhu cầu hoặc không có ứng viên thích hợp thì dừng ở phần giải thích. Kết thúc, không tạo gợi ý ép buộc. |
| Exceptions | E1 (bước 3). Căn cứ cũ hoặc thiếu. Yêu cầu đánh giá lại trước khi kết luận. Kết thúc lượt xử lý. |
| Includes | Không có. |
| Extends | Không có. |
| Special Requirements | Khoảng trống là công dụng chưa được đáp ứng. Giày trung tính dễ phối là một ví dụ, không bắt buộc phải mua giày trắng. |
| Assumptions | Người dùng thao tác trong phạm vi tài khoản của mình. |
| Notes & Issues | Nhu cầu đã có ba bộ phân biệt phù hợp. Không kết luận thiếu chỉ vì chưa có một sản phẩm cụ thể. |

**Sơ đồ hoạt động.** Phân biệt thiếu trang phục với thiếu dữ liệu để phân tích.

<a id="fig-3-55"></a>

![Sơ đồ hoạt động UC-020 – Xác định khoảng trống tủ đồ](assets/diagrams/uc-020-activity.svg)

**Hình 3.55. Sơ đồ hoạt động UC-020 – Xác định khoảng trống tủ đồ**

**Sơ đồ tuần tự.** Một nhu cầu chỉ được gắn nhãn thiếu khi kết quả bao phủ còn đúng với tủ hiện hành.

<a id="fig-3-56"></a>

![Sơ đồ tuần tự UC-020 – Xác định khoảng trống tủ đồ](assets/diagrams/uc-020-sequence.svg)

**Hình 3.56. Sơ đồ tuần tự UC-020 – Xác định khoảng trống tủ đồ**

<a id="sec-3-2-3-6"></a>

#### 3.2.3.6 Strategic Shopping

<a id="uc-021"></a>

##### 3.2.3.6.1 UC-021 – Xem gợi ý mua sắm

<a id="tbl-3-51"></a>

**Bảng 3.51. Đặc tả UC-021 – Xem gợi ý mua sắm**

| Attribute | Detail |
| --- | --- |
| Use Case ID | UC-021 |
| Use Case Name | View Shopping Recommendations |
| Actors | Người dùng |
| Description | Xem gợi ý mua sắm. Quyết định mua thuộc người dùng. |
| Preconditions | Có quyền với phân tích tủ hiện tại. |
| Trigger | Mở nhóm ứng viên theo nhu cầu. |
| Postconditions | Thành công — Có thể so sánh hoặc bỏ qua.<br>Ngoại lệ — Không gán giá, liên kết hay số tăng thêm khi thiếu bằng chứng tương ứng. |
| Priority | Cốt lõi |
| Frequency of Use | Khi cân nhắc bổ sung. |
| Normal Course of Events | 1. Mở nhóm ứng viên theo nhu cầu.<br>2. Chọn công dụng còn thiếu có căn cứ.<br>3. Đối chiếu thuộc tính với công dụng thiếu. Có ứng viên có ích.<br>4. Trình bày lý do và điều kiện sử dụng.<br>5. Có thể so sánh hoặc bỏ qua. |
| Alternative Courses | A1 (bước 4). Thiếu thông tin thương mại thì chỉ hiện tư vấn có căn cứ. Tiếp tục bước 5. |
| Exceptions | E1 (bước 3). Phân tích cũ hoặc không truy xuất được. Nêu giới hạn thay vì khẳng định lợi ích. Kết thúc lượt xử lý. |
| Includes | Không có. |
| Extends | Được [UC-023](#uc-023) mở rộng. |
| Special Requirements | Giá chào bán, thương hiệu và điểm đến chỉ hiển thị khi có nguồn đáng tin. Liên kết là tùy chọn. |
| Assumptions | Người dùng thao tác trong phạm vi tài khoản của mình. |
| Notes & Issues | Ứng viên có lý do nhưng không có giá hoặc URL. Vẫn xem được lý do và không hiện liên kết giả. |

**Sơ đồ hoạt động.** Quyết định mua thuộc người dùng.

<a id="fig-3-57"></a>

![Sơ đồ hoạt động UC-021 – Xem gợi ý mua sắm](assets/diagrams/uc-021-activity.svg)

**Hình 3.57. Sơ đồ hoạt động UC-021 – Xem gợi ý mua sắm**

**Sơ đồ tuần tự.** Thành phần tư vấn cần giữ lý do lựa chọn ngay cả khi thiếu thông tin thương mại.

<a id="fig-3-58"></a>

![Sơ đồ tuần tự UC-021 – Xem gợi ý mua sắm](assets/diagrams/uc-021-sequence.svg)

**Hình 3.58. Sơ đồ tuần tự UC-021 – Xem gợi ý mua sắm**

<a id="uc-022"></a>

##### 3.2.3.6.2 UC-022 – Đánh giá một món ứng viên

<a id="tbl-3-52"></a>

**Bảng 3.52. Đặc tả UC-022 – Đánh giá một món ứng viên**

| Attribute | Detail |
| --- | --- |
| Use Case ID | UC-022 |
| Use Case Name | Evaluate Candidate Garment |
| Actors | Người dùng |
| Description | Đánh giá một món ứng viên. So sánh theo tập định danh, loại trùng trước khi đếm. |
| Preconditions | Ứng viên được xác định từ tư vấn hoặc khoảng trống. |
| Trigger | Chọn xem giá trị tăng thêm. |
| Postconditions | Thành công — Trình bày Wardrobe Multiplier cùng căn cứ.<br>Ngoại lệ — Tách trạng thái chưa đủ dữ liệu, không khả dụng và lỗi thời. Không đưa ứng viên vào tủ. |
| Priority | Cốt lõi |
| Frequency of Use | Mỗi ứng viên được cân nhắc. |
| Normal Course of Events | 1. Chọn xem giá trị tăng thêm.<br>2. Cố định bối cảnh và giả định thêm một ứng viên.<br>3. So sánh tập gốc và tập mở rộng. Đánh giá hoàn tất trên cùng cơ sở.<br>4. Đếm hiệu tập và liệt kê bộ mới.<br>5. Trình bày Wardrobe Multiplier cùng căn cứ. |
| Alternative Courses | A1 (bước 4). Nếu đánh giá đủ và hiệu tập rỗng thì trả +0. Tiếp tục bước 5 với danh sách rỗng. |
| Exceptions | E1 (bước 3). Thiếu đầu vào, dịch vụ không sẵn sàng hoặc kết quả cũ. Không dùng số 0 thay thế. Kết thúc lượt xử lý. |
| Includes | Không có. |
| Extends | Không có. |
| Special Requirements | Ứng viên chỉ tồn tại trong phép so sánh. Phân biệt kết quả chính xác, bằng 0, chưa đủ, không khả dụng và lỗi thời. |
| Assumptions | Người dùng thao tác trong phạm vi tài khoản của mình. |
| Notes & Issues | Tập mở rộng có hai bộ mới và một hoán vị. Trả +2 cùng hai bản xem phân biệt, tủ không đổi. |

**Sơ đồ hoạt động.** So sánh theo tập định danh, loại trùng trước khi đếm.

<a id="fig-3-59"></a>

![Sơ đồ hoạt động UC-022 – Đánh giá một món ứng viên](assets/diagrams/uc-022-activity.svg)

**Hình 3.59. Sơ đồ hoạt động UC-022 – Đánh giá một món ứng viên**

**Sơ đồ tuần tự.** Hai tập được đánh giá trên cùng cơ sở. Hệ thống chỉ trả số tăng thêm sau khi kiểm tra tính đầy đủ.

<a id="fig-3-60"></a>

![Sơ đồ tuần tự UC-022 – Đánh giá một món ứng viên](assets/diagrams/uc-022-sequence.svg)

**Hình 3.60. Sơ đồ tuần tự UC-022 – Đánh giá một món ứng viên**

<a id="uc-023"></a>

##### 3.2.3.6.3 UC-023 – Mở liên kết mua bên ngoài

<a id="tbl-3-53"></a>

**Bảng 3.53. Đặc tả UC-023 – Mở liên kết mua bên ngoài**

| Attribute | Detail |
| --- | --- |
| Use Case ID | UC-023 |
| Use Case Name | Open External Shopping Link |
| Actors | Người dùng, Đích mua sắm bên ngoài |
| Description | Mở liên kết mua bên ngoài. Điểm mở rộng nằm trên tư vấn có liên kết sử dụng được. |
| Preconditions | Có gợi ý và đích bên ngoài được phép. |
| Trigger | Chủ động chọn mở liên kết. |
| Postconditions | Thành công — Có thể quay lại tư vấn ban đầu.<br>Ngoại lệ — Giữ tư vấn nếu còn hiệu lực. Không xác nhận đã mở trang hay đã mua khi chưa rõ kết quả. |
| Priority | Hỗ trợ |
| Frequency of Use | Khi người dùng muốn xem nguồn mua. |
| Normal Course of Events | 1. Chủ động chọn mở liên kết.<br>2. Thông báo sẽ rời phạm vi CapsuleAI.<br>3. Kiểm tra liên kết và lựa chọn chuyển trang. Đích có thể mở.<br>4. Chuyển quyền hiển thị sang trang ngoài.<br>5. Có thể quay lại tư vấn ban đầu. |
| Alternative Courses | A1 (bước 2). Ở lại màn hình tư vấn hoặc trở về sau khi xem. Kết thúc tại tư vấn. |
| Exceptions | E1 (bước 3). Đích hết hiệu lực hoặc mở không thành công. Giữ lại nội dung tư vấn. Kết thúc lượt xử lý. |
| Includes | Không có. |
| Extends | Mở rộng [UC-021](#uc-021) khi chủ động mở liên kết. |
| Special Requirements | Chỉ quan sát được yêu cầu mở hoặc kết quả điều hướng. Không ghi nhận giao dịch mua, món sở hữu hay lần mặc. |
| Assumptions | Người dùng thao tác trong phạm vi tài khoản của mình. |
| Notes & Issues | Hủy điều hướng hoặc quay lại từ nhà bán lẻ. Tư vấn vẫn xem được, không tạo bất kỳ món nào. |

**Sơ đồ hoạt động.** Điểm mở rộng nằm trên tư vấn có liên kết sử dụng được.

<a id="fig-3-61"></a>

![Sơ đồ hoạt động UC-023 – Mở liên kết mua bên ngoài](assets/diagrams/uc-023-activity.svg)

**Hình 3.61. Sơ đồ hoạt động UC-023 – Mở liên kết mua bên ngoài**

**Sơ đồ tuần tự.** Sau khi chuyển đến trang ngoài, ứng dụng không có căn cứ để kết luận giao dịch thành công.

<a id="fig-3-62"></a>

![Sơ đồ tuần tự UC-023 – Mở liên kết mua bên ngoài](assets/diagrams/uc-023-sequence.svg)

**Hình 3.62. Sơ đồ tuần tự UC-023 – Mở liên kết mua bên ngoài**

<a id="sec-3-2-3-7"></a>

#### 3.2.3.7 Outfit Inspiration and Assisted Decisions

<a id="uc-024"></a>

##### 3.2.3.7.1 UC-024 – Xem và tương tác với cảm hứng cộng đồng

<a id="tbl-3-54"></a>

**Bảng 3.54. Đặc tả UC-024 – Xem và tương tác với cảm hứng cộng đồng**

| Attribute | Detail |
| --- | --- |
| Use Case ID | UC-024 |
| Use Case Name | Browse and interact with outfit inspiration |
| Actors | Người dùng |
| Description | Xem và tương tác với cảm hứng cộng đồng. Lưu bài, theo dõi tác giả và sao chép có phạm vi tác dụng khác nhau. |
| Preconditions | Có quyền với nội dung được chia sẻ. |
| Trigger | Mở danh sách bài phối đồ. |
| Postconditions | Thành công — Người dùng chọn được hành động theo bài.<br>Ngoại lệ — Ngừng hiện phần mất quyền. Không suy ra việc thích, lưu hay theo dõi từ một lượt xem thất bại. |
| Priority | Hỗ trợ |
| Frequency of Use | Mỗi phiên xem cảm hứng. |
| Normal Course of Events | 1. Mở danh sách bài phối đồ.<br>2. Đọc danh sách bài theo quyền của người xem.<br>3. Kiểm tra phạm vi hiển thị từng bài. Có nội dung được phép xem.<br>4. Hiển thị bộ và tác giả.<br>5. Người dùng chọn được hành động theo bài. |
| Alternative Courses | A1 (bước 4). Có thể Like, Follow, Save look, sao chép hoặc xem thử theo quyền riêng của mỗi thao tác. Sau thao tác, trở lại danh sách ở bước 5. |
| Exceptions | E1 (bước 3). Bài bị thu hồi hoặc tải lỗi. Ngừng mở bản riêng, cho tải lại danh sách. Kết thúc lượt xử lý. |
| Includes | Không có. |
| Extends | Không có. |
| Special Requirements | Phân biệt danh sách trống, đang tải, lỗi và mất quyền. Không hỗ trợ Dislike, bình luận hay tin nhắn cá nhân trong bài. |
| Assumptions | Người dùng thao tác trong phạm vi tài khoản của mình. |
| Notes & Issues | Mở bài được phép rồi yêu cầu ảnh gốc riêng của tác giả. Đọc được phần công bố, không đọc được ảnh gốc. |

**Sơ đồ hoạt động.** Lưu bài, theo dõi tác giả và sao chép có phạm vi tác dụng khác nhau.

<a id="fig-3-63"></a>

![Sơ đồ hoạt động UC-024 – Xem và tương tác với cảm hứng cộng đồng](assets/diagrams/uc-024-activity.svg)

**Hình 3.63. Sơ đồ hoạt động UC-024 – Xem và tương tác với cảm hứng cộng đồng**

**Sơ đồ tuần tự.** Quyền đọc được đánh giá theo từng bài trước khi trả biểu diễn cho người xem.

<a id="fig-3-64"></a>

![Sơ đồ tuần tự UC-024 – Xem và tương tác với cảm hứng cộng đồng](assets/diagrams/uc-024-sequence.svg)

**Hình 3.64. Sơ đồ tuần tự UC-024 – Xem và tương tác với cảm hứng cộng đồng**

<a id="uc-025"></a>

##### 3.2.3.7.2 UC-025 – Chia sẻ có chọn lọc một bộ đồ

<a id="tbl-3-55"></a>

**Bảng 3.55. Đặc tả UC-025 – Chia sẻ có chọn lọc một bộ đồ**

| Attribute | Detail |
| --- | --- |
| Use Case ID | UC-025 |
| Use Case Name | Explicitly share a selected outfit |
| Actors | Người dùng |
| Description | Chia sẻ có chọn lọc một bộ đồ. Từ chối công bố nếu không chứng minh được thẩm quyền. |
| Preconditions | Có quyền công bố bộ đã chọn. |
| Trigger | Chọn bộ, xem trước nội dung và đối tượng nhận. |
| Postconditions | Thành công — Đối tượng được phép xem đúng bài.<br>Ngoại lệ — Không công khai thêm thông tin khi hủy hoặc khi quyền công bố bị từ chối. |
| Priority | Hỗ trợ |
| Frequency of Use | Khi chủ động chia sẻ. |
| Normal Course of Events | 1. Chọn bộ, xem trước nội dung và đối tượng nhận.<br>2. Thu hẹp dữ liệu về đúng phần được chia sẻ.<br>3. Xác minh tác giả và phạm vi cho phép. Người dùng xác nhận đúng bản công bố.<br>4. Lưu biểu diễn chia sẻ và người tạo.<br>5. Đối tượng được phép xem đúng bài. |
| Alternative Courses | A1 (bước 2). Hủy trước công bố thì giữ nguyên phạm vi riêng tư. Kết thúc, giữ bộ riêng. |
| Exceptions | E1 (bước 3). Mất quyền với bộ hoặc đối tượng không được phép. Từ chối công bố. Kết thúc lượt xử lý. |
| Includes | Không có. |
| Extends | Không có. |
| Special Requirements | Chỉ đưa thông tin đã duyệt ra ngoài, không cấp quyền truy cập cả tủ, ảnh gốc hay hồ sơ cá nhân. |
| Assumptions | Người dùng thao tác trong phạm vi tài khoản của mình. |
| Notes & Issues | Xác nhận bộ có món liên kết ảnh riêng. Bài chia sẻ không chứa khóa hoặc đường đọc ảnh riêng. |

**Sơ đồ hoạt động.** Từ chối công bố nếu không chứng minh được thẩm quyền.

<a id="fig-3-65"></a>

![Sơ đồ hoạt động UC-025 – Chia sẻ có chọn lọc một bộ đồ](assets/diagrams/uc-025-activity.svg)

**Hình 3.65. Sơ đồ hoạt động UC-025 – Chia sẻ có chọn lọc một bộ đồ**

**Sơ đồ tuần tự.** Phần công bố là kết quả của lựa chọn phạm vi. Các tham chiếu riêng bị loại trước khi trả mã bài.

<a id="fig-3-66"></a>

![Sơ đồ tuần tự UC-025 – Chia sẻ có chọn lọc một bộ đồ](assets/diagrams/uc-025-sequence.svg)

**Hình 3.66. Sơ đồ tuần tự UC-025 – Chia sẻ có chọn lọc một bộ đồ**

<a id="uc-026"></a>

##### 3.2.3.7.3 UC-026 – Sao chép bộ thành bản nháp riêng

<a id="tbl-3-56"></a>

**Bảng 3.56. Đặc tả UC-026 – Sao chép bộ thành bản nháp riêng**

| Attribute | Detail |
| --- | --- |
| Use Case ID | UC-026 |
| Use Case Name | Duplicate shared inspiration as an independent outfit draft |
| Actors | Người dùng |
| Description | Sao chép bộ thành bản nháp riêng. Không sao chép phản hồi, tác giả hay quyền của bài nguồn. |
| Preconditions | Được xem bài nguồn. |
| Trigger | Chọn Edit trên ý tưởng đã chia sẻ. |
| Postconditions | Thành công — Có thể sửa mà không tác động bản gốc.<br>Ngoại lệ — Không tạo bản nháp khi bài nguồn bị thu hồi trước khi sao chép. Bản gốc giữ nguyên. |
| Priority | Hỗ trợ |
| Frequency of Use | Theo từng ý tưởng muốn chỉnh sửa. |
| Normal Course of Events | 1. Chọn Edit trên ý tưởng đã chia sẻ.<br>2. Tách phần hiển thị được phép sử dụng lại.<br>3. Kiểm tra bài và phần được sao chép. Nguồn còn truy cập được.<br>4. Tạo bản nháp độc lập cho người xem.<br>5. Có thể sửa mà không tác động bản gốc. |
| Alternative Courses | A1 (bước 2). Hủy chỉnh sửa thì trở lại bài nguồn. Kết thúc tại bài nguồn. |
| Exceptions | E1 (bước 3). Bài mất quyền trước khi sao chép. Không tạo bản riêng từ dữ liệu bị thu hồi. Kết thúc lượt xử lý. |
| Includes | Không có. |
| Extends | Không có. |
| Special Requirements | Món trong bản sao không mặc nhiên thuộc tủ người xem. Lưu ý tưởng và ghi mặc là các hành động độc lập. |
| Assumptions | Người dùng thao tác trong phạm vi tài khoản của mình. |
| Notes & Issues | Thay một món trong bản sao rồi xem bài nguồn. Bản gốc không đổi và tủ cá nhân không tăng số món. |

**Sơ đồ hoạt động.** Không sao chép phản hồi, tác giả hay quyền của bài nguồn.

<a id="fig-3-67"></a>

![Sơ đồ hoạt động UC-026 – Sao chép bộ thành bản nháp riêng](assets/diagrams/uc-026-activity.svg)

**Hình 3.67. Sơ đồ hoạt động UC-026 – Sao chép bộ thành bản nháp riêng**

**Sơ đồ tuần tự.** Mã bản sao phải thuộc về người mở, tách khỏi danh tính bài nguồn.

<a id="fig-3-68"></a>

![Sơ đồ tuần tự UC-026 – Sao chép bộ thành bản nháp riêng](assets/diagrams/uc-026-sequence.svg)

**Hình 3.68. Sơ đồ tuần tự UC-026 – Sao chép bộ thành bản nháp riêng**

<a id="uc-027"></a>

##### 3.2.3.7.4 UC-027 – Trao đổi với trợ lý phối đồ

<a id="tbl-3-57"></a>

**Bảng 3.57. Đặc tả UC-027 – Trao đổi với trợ lý phối đồ**

| Attribute | Detail |
| --- | --- |
| Use Case ID | UC-027 |
| Use Case Name | Consult the single-thread AI Chat Stylist |
| Actors | Người dùng |
| Description | Trao đổi với trợ lý phối đồ. Đổi tài khoản phải cách ly ngữ cảnh trò chuyện. |
| Preconditions | Có phiên và quyền với hội thoại của mình. |
| Trigger | Nhập câu hỏi hoặc chọn gợi ý tiếp nối. |
| Postconditions | Thành công — Tiếp tục trong cùng một luồng.<br>Ngoại lệ — Không gắn câu trả lời của lượt khác, không tự động thêm trang phục từ nội dung đã gửi. |
| Priority | Hỗ trợ |
| Frequency of Use | Theo lượt trong một cuộc trò chuyện. |
| Normal Course of Events | 1. Nhập câu hỏi hoặc chọn gợi ý tiếp nối.<br>2. Đọc mạch trao đổi riêng và nguồn của từng thẻ.<br>3. Xác định bối cảnh được phép và câu hỏi. Có phản hồi phù hợp yêu cầu.<br>4. Gắn câu trả lời và thẻ với lượt hỏi.<br>5. Tiếp tục trong cùng một luồng. |
| Alternative Courses | A1 (bước 2). Đính kèm ảnh trang phục để chuyển sang quy trình duyệt thêm món. Trở lại hội thoại khi kết thúc nhập món. |
| Exceptions | E1 (bước 3). Phản hồi không khả dụng. Giữ nội dung câu hỏi để thử lại. Kết thúc lượt xử lý. |
| Includes | Không có. |
| Extends | Không có. |
| Special Requirements | Thẻ phân biệt món thuộc tủ, danh mục và cảm hứng. Chọn thẻ không phải Like hay ghi mặc. Gợi ý do trợ lý tạo cho phép Like và Dislike. |
| Assumptions | Người dùng thao tác trong phạm vi tài khoản của mình. |
| Notes & Issues | Đính kèm ảnh rồi hủy khi duyệt món. Không tạo quyền sở hữu từ ảnh hoặc lời đáp. |

**Sơ đồ hoạt động.** Đổi tài khoản phải cách ly ngữ cảnh trò chuyện.

<a id="fig-3-69"></a>

![Sơ đồ hoạt động UC-027 – Trao đổi với trợ lý phối đồ](assets/diagrams/uc-027-activity.svg)

**Hình 3.69. Sơ đồ hoạt động UC-027 – Trao đổi với trợ lý phối đồ**

**Sơ đồ tuần tự.** Lượt trả lời phải gắn với đúng câu hỏi và giữ loại nguồn của các thẻ gợi ý.

<a id="fig-3-70"></a>

![Sơ đồ tuần tự UC-027 – Trao đổi với trợ lý phối đồ](assets/diagrams/uc-027-sequence.svg)

**Hình 3.70. Sơ đồ tuần tự UC-027 – Trao đổi với trợ lý phối đồ**

<a id="uc-028"></a>

##### 3.2.3.7.5 UC-028 – Xem thử trên người mẫu chung

<a id="tbl-3-58"></a>

**Bảng 3.58. Đặc tả UC-028 – Xem thử trên người mẫu chung**

| Attribute | Detail |
| --- | --- |
| Use Case ID | UC-028 |
| Use Case Name | Preview a selected look on a generic model |
| Actors | Người dùng |
| Description | Xem thử trên người mẫu chung. Giữ đường trở lại bộ ban đầu khi ảnh không dùng được. |
| Preconditions | Được phép xem bộ đã chọn. |
| Trigger | Chọn Try-On cho bộ cụ thể. |
| Postconditions | Thành công — Xem được bộ trên người mẫu chung.<br>Ngoại lệ — Không dùng ảnh trả về sai bộ và không phát sinh lần mặc. |
| Priority | Hỗ trợ |
| Frequency of Use | Khi muốn xem hình dung tổng thể. |
| Normal Course of Events | 1. Chọn Try-On cho bộ cụ thể.<br>2. Xác định bộ và nguồn đã chọn.<br>3. Chuyển biểu diễn tối thiểu của bộ. Kết quả khớp lựa chọn hiện tại.<br>4. Trình bày hình minh họa kèm giới hạn.<br>5. Xem được bộ trên người mẫu chung. |
| Alternative Courses | A1 (bước 4). Lưu bộ hoặc quay lại. Chỉ ghi mặc nếu thỏa điều kiện của tủ hiện tại. Kết thúc tại bộ đã chọn. |
| Exceptions | E1 (bước 3). Phản hồi về muộn sau khi đổi bộ. Không dùng ảnh của lựa chọn trước. Kết thúc lượt xử lý. |
| Includes | Không có. |
| Extends | Không có. |
| Special Requirements | Hình minh họa không bảo đảm vừa vặn, không yêu cầu ảnh chân dung. Bộ cảm hứng giữ nguyên ý nghĩa chưa sở hữu. |
| Assumptions | Người dùng thao tác trong phạm vi tài khoản của mình. |
| Notes & Issues | Yêu cầu ghi mặc một bộ có món chưa sở hữu. Không tạo sự kiện. Vẫn cho lưu ý tưởng nếu có quyền. |

**Sơ đồ hoạt động.** Giữ đường trở lại bộ ban đầu khi ảnh không dùng được.

<a id="fig-3-71"></a>

![Sơ đồ hoạt động UC-028 – Xem thử trên người mẫu chung](assets/diagrams/uc-028-activity.svg)

**Hình 3.71. Sơ đồ hoạt động UC-028 – Xem thử trên người mẫu chung**

**Sơ đồ tuần tự.** Khi nhận hình, hệ thống kiểm tra lại bộ mà người dùng đang xem.

<a id="fig-3-72"></a>

![Sơ đồ tuần tự UC-028 – Xem thử trên người mẫu chung](assets/diagrams/uc-028-sequence.svg)

**Hình 3.72. Sơ đồ tuần tự UC-028 – Xem thử trên người mẫu chung**

<a id="uc-029"></a>

##### 3.2.3.7.6 UC-029 – Tìm trong danh mục nội bộ

<a id="tbl-3-59"></a>

**Bảng 3.59. Đặc tả UC-029 – Tìm trong danh mục nội bộ**

| Attribute | Detail |
| --- | --- |
| Use Case ID | UC-029 |
| Use Case Name | Search the internal garment catalog |
| Actors | Người dùng |
| Description | Tìm trong danh mục nội bộ. Không trộn kết quả với tìm kiếm trong tủ riêng. |
| Preconditions | Có quyền sử dụng danh mục. |
| Trigger | Nhập từ khóa hoặc đổi bộ lọc danh mục. |
| Postconditions | Thành công — Người dùng có thể mở bản xem trước.<br>Ngoại lệ — Không thay đổi tủ, không coi lỗi truy vấn là bằng chứng mặt hàng không tồn tại. |
| Priority | Hỗ trợ |
| Frequency of Use | Khi tìm mẫu có sẵn. |
| Normal Course of Events | 1. Nhập từ khóa hoặc đổi bộ lọc danh mục.<br>2. Xác định đang tìm trong danh mục chung.<br>3. Đối chiếu nguồn và tiêu chí tìm. Có kết quả phù hợp.<br>4. Trình bày mô tả và hình được phép.<br>5. Người dùng có thể mở bản xem trước. |
| Alternative Courses | A1 (bước 3). Không khớp thì đổi điều kiện hoặc xóa bộ lọc. Quay về bước 1. |
| Exceptions | E1 (bước 3). Nguồn lỗi hoặc bị từ chối. Giữ tủ riêng và cho thử lại nếu phù hợp. Kết thúc lượt xử lý. |
| Includes | Không có. |
| Extends | Không có. |
| Special Requirements | Kết quả thuộc nguồn tham khảo. Chọn mặt hàng chỉ khởi đầu ý định thêm. |
| Assumptions | Người dùng thao tác trong phạm vi tài khoản của mình. |
| Notes & Issues | Tìm thấy mặt hàng khi tủ cá nhân rỗng. Có thể xem nguồn, tủ vẫn rỗng. |

**Sơ đồ hoạt động.** Không trộn kết quả với tìm kiếm trong tủ riêng.

<a id="fig-3-73"></a>

![Sơ đồ hoạt động UC-029 – Tìm trong danh mục nội bộ](assets/diagrams/uc-029-activity.svg)

**Hình 3.73. Sơ đồ hoạt động UC-029 – Tìm trong danh mục nội bộ**

**Sơ đồ tuần tự.** Việc đọc nguồn danh mục không phát sinh yêu cầu tạo hồ sơ sở hữu.

<a id="fig-3-74"></a>

![Sơ đồ tuần tự UC-029 – Tìm trong danh mục nội bộ](assets/diagrams/uc-029-sequence.svg)

**Hình 3.74. Sơ đồ tuần tự UC-029 – Tìm trong danh mục nội bộ**

<a id="uc-030"></a>

##### 3.2.3.7.7 UC-030 – Xác nhận mặt hàng danh mục vào tủ

<a id="tbl-3-60"></a>

**Bảng 3.60. Đặc tả UC-030 – Xác nhận mặt hàng danh mục vào tủ**

| Attribute | Detail |
| --- | --- |
| Use Case ID | UC-030 |
| Use Case Name | Confirm a catalog item into the owned closet |
| Actors | Người dùng |
| Description | Xác nhận mặt hàng danh mục vào tủ. Tái gửi cùng xác nhận không nhân đôi món. |
| Preconditions | Có mặt hàng tham khảo truy cập được. |
| Trigger | Chọn thêm từ bản xem danh mục. |
| Postconditions | Thành công — Có một món thuộc quyền người dùng.<br>Ngoại lệ — Không tạo món khi thiếu xác nhận. Nếu mất phản hồi, đối chiếu yêu cầu cũ trước khi tiếp tục. |
| Priority | Hỗ trợ |
| Frequency of Use | Mỗi lần chọn thêm từ mẫu. |
| Normal Course of Events | 1. Chọn thêm từ bản xem danh mục.<br>2. Đọc bản tham khảo và cho người dùng duyệt.<br>3. Cho sửa thuộc tính từ bản tham khảo. Người dùng xác nhận nhóm và một màu.<br>4. Ghi hồ sơ riêng cùng dấu nguồn.<br>5. Có một món thuộc quyền người dùng. |
| Alternative Courses | A1 (bước 2). Thiếu dữ liệu thì bổ sung thủ công hoặc hủy. Nếu bổ sung, tiếp tục bước 3. Nếu hủy, kết thúc. |
| Exceptions | E1 (bước 3). Nguồn không còn hợp lệ hoặc chưa rõ kết quả. Kiểm tra ý định trước khi thử lại. Kết thúc lượt xử lý. |
| Includes | Không có. |
| Extends | Không có. |
| Special Requirements | Giữ các thuộc tính hợp lệ đã duyệt, kể cả tập chất liệu và phong cách. Giá niêm yết không phải giá mua. Cập nhật nguồn không ghi đè hồ sơ. |
| Assumptions | Người dùng thao tác trong phạm vi tài khoản của mình. |
| Notes & Issues | Đổi giá và màu ở danh mục sau khi xác nhận. Món đã lưu giữ màu được duyệt và giá do người dùng khai. |

**Sơ đồ hoạt động.** Tái gửi cùng xác nhận không nhân đôi món.

<a id="fig-3-75"></a>

![Sơ đồ hoạt động UC-030 – Xác nhận mặt hàng danh mục vào tủ](assets/diagrams/uc-030-activity.svg)

**Hình 3.75. Sơ đồ hoạt động UC-030 – Xác nhận mặt hàng danh mục vào tủ**

**Sơ đồ tuần tự.** Giá trị người dùng xác nhận được ghi thành hồ sơ riêng. Kết quả trả về mang mã của món trong tủ.

<a id="fig-3-76"></a>

![Sơ đồ tuần tự UC-030 – Xác nhận mặt hàng danh mục vào tủ](assets/diagrams/uc-030-sequence.svg)

**Hình 3.76. Sơ đồ tuần tự UC-030 – Xác nhận mặt hàng danh mục vào tủ**

<a id="uc-031"></a>

##### 3.2.3.7.8 UC-031 – Duyệt và xác nhận nhiều trang phục

<a id="tbl-3-61"></a>

**Bảng 3.61. Đặc tả UC-031 – Duyệt và xác nhận nhiều trang phục**

| Attribute | Detail |
| --- | --- |
| Use Case ID | UC-031 |
| Use Case Name | Review and confirm bulk garment import |
| Actors | Người dùng |
| Description | Duyệt và xác nhận nhiều trang phục. Mỗi mục được xác nhận độc lập, có thể mở lại lô để đối soát. |
| Preconditions | Có quyền truy cập ảnh và tủ riêng. |
| Trigger | Chọn nhiều ảnh và tạo lô nhận diện được. |
| Postconditions | Thành công — Biết kết quả riêng của từng mục.<br>Ngoại lệ — Giữ các mục đã nhận. Mục lỗi có kết quả riêng và không làm mất các món hợp lệ khác. |
| Priority | Hỗ trợ |
| Frequency of Use | Khi số hóa nhiều món. |
| Normal Course of Events | 1. Chọn nhiều ảnh và tạo lô nhận diện được.<br>2. Tải ảnh theo từng mục và trình bày hàng đợi.<br>3. Kiểm tra ảnh, mã mục và phiên bản. Mục sẵn sàng và đã được xác nhận.<br>4. Ghi món, gắn ảnh và chốt mục cùng giao dịch.<br>5. Biết kết quả riêng của từng mục. |
| Alternative Courses | A1 (bước 2). Sửa từng hồ sơ, chọn lại ảnh hết hạn hoặc dừng phần còn lại. Tiếp tục bước 3 với từng mục còn lại hoặc kết thúc. |
| Exceptions | E1 (bước 4). Một mục lỗi hoặc mất phản hồi. Đối soát theo mã mục, không hủy món đã nhận. Kết thúc lượt xử lý. |
| Includes | Không có. |
| Extends | Không có. |
| Special Requirements | Không nhận hàng loạt chỉ vì tải xong. Mã mục độc lập với thứ tự. Lô lưu trạng thái, thông tin sửa nháp do trình khách giữ. |
| Assumptions | Người dùng thao tác trong phạm vi tài khoản của mình. |
| Notes & Issues | Ba mục gồm một ảnh lỗi và một phản hồi bị mất sau cam kết. Hai món hợp lệ được giữ đúng một lần khi đối soát, mục lỗi cho sửa. |

**Sơ đồ hoạt động.** Mỗi mục được xác nhận độc lập, có thể mở lại lô để đối soát.

<a id="fig-3-77"></a>

![Sơ đồ hoạt động UC-031 – Duyệt và xác nhận nhiều trang phục](assets/diagrams/uc-031-activity.svg)

**Hình 3.77. Sơ đồ hoạt động UC-031 – Duyệt và xác nhận nhiều trang phục**

**Sơ đồ tuần tự.** Mỗi yêu cầu xác nhận trả về kết quả cho đúng mục. Nếu gặp gián đoạn, thiết bị truy vấn lại định danh đó.

<a id="fig-3-78"></a>

![Sơ đồ tuần tự UC-031 – Duyệt và xác nhận nhiều trang phục](assets/diagrams/uc-031-sequence.svg)

**Hình 3.78. Sơ đồ tuần tự UC-031 – Duyệt và xác nhận nhiều trang phục**

<a id="sec-3-3"></a>

## 3.3 Thiết kế CSDL

<a id="sec-3-3-1"></a>

### 3.3.1 Data View

Nếu một món đã gỡ biến mất cả khỏi nhật ký thì lịch sử trở nên khó hiểu. Nếu nhật ký tiếp tục cung cấp món ấy cho bộ mới thì gợi ý lại sai. Vì vậy, thiết kế tách dữ liệu có thẩm quyền, bằng chứng về sự kiện đã xảy ra và kết quả tính tại thời điểm truy vấn. Data View trong tài liệu kiến trúc [\[25\]](#ref-25) mô hình hóa ba vai trò này. Sơ đồ quan hệ dưới đây thu gọn theo các thực thể đại diện.

Một cơ sở dữ liệu PostgreSQL phục vụ các miền. Tập lệnh V1–V15 [\[29\]](#ref-29) xác định 18 bảng nghiệp vụ, gồm 5 bảng Identity, 6 bảng Personal Context và 7 bảng Wardrobe. V1 kiểm tra nền, V2–V5 xác lập tài khoản, phiên và vòng đời mã. V6 chuyển nguyên ba bảng sang lược đồ identity, giữ tên và các phụ thuộc. V7 bổ sung khôi phục. Các thay đổi V8–V15 xác định hồ sơ món, ảnh, dữ liệu cá nhân, tác vụ gỡ và nhập lô. Bảng quản trị của Flyway nằm ngoài mô hình nghiệp vụ.

Đối với dữ liệu bổ sung để bao quát toàn bộ ca sử dụng, nhóm thực hiện trình bày phương án thiết kế quan hệ riêng, ghi rõ phạm vi đề xuất. Các tên đề xuất thể hiện trách nhiệm lưu trữ theo mục 3.1, không đại diện cho đối tượng do V1–V15 tạo.

<a id="fig-3-79"></a>

![ERD tổng quan theo các bảng đại diện và biên sở hữu](assets/diagrams/data-overview.svg)

**Hình 3.79. ERD tổng quan theo các bảng đại diện và biên sở hữu**

**Quy ước.** Nét liền chỉ quan hệ có khóa ngoại vật lý trong cùng miền. Nét đứt chỉ đối chiếu định danh hoặc nguồn logic, không có ràng buộc FK. Hai vạch biểu thị đúng một, vòng tròn và vạch biểu thị không hoặc một, chân quạ biểu thị nhiều. Đầu có vòng tròn cho phép vắng mặt. Bảng đo lường không tham gia truy vấn tài khoản. Các sơ đồ chi tiết chỉ liệt kê cột liên quan đến định danh và vòng đời.

Trong từ điển, PK là khóa chính, FK là khóa ngoại, UQ là ràng buộc duy nhất, CK là điều kiện CHECK. Dấu gạch ngang ở cột mặc định nghĩa là không khai báo DEFAULT. Các mốc TIMESTAMPTZ xác định thời điểm tuyệt đối. Mã chủ sở hữu được lấy từ phiên đã xác thực. Mọi truy vấn cá nhân phải kiểm tra đồng thời chủ và đối tượng. Khi cần tham chiếu ngoài miền, bên gọi chuyển định danh qua hợp đồng công bố và xử lý cả trường hợp không có kết quả. Không dùng FK, phép nối hay khung nhìn xuyên lược đồ.

<a id="sec-3-3-2"></a>

### 3.3.2 Identity Data Model

<a id="sec-3-3-2-1"></a>

#### 3.3.2.1 Mô tả BC

Identity kiểm soát thông tin đăng nhập và hiệu lực của phiên. Việc lưu vết mã đã dùng giúp phân biệt một lần xoay mã hợp lệ với việc sử dụng lại. Bảng hạn mức có thể ghi nhận yêu cầu không khớp tài khoản nào.

<a id="fig-3-80"></a>

![ERD miền Identity sau khi chuyển lược đồ](assets/diagrams/erd-identity.svg)

**Hình 3.80. ERD miền Identity sau khi chuyển lược đồ**

<a id="sec-3-3-2-2"></a>

#### 3.3.2.2 Danh sách bảng

<a id="tbl-3-62"></a>

**Bảng 3.62. Các bảng của Identity**

| Bảng | Mục đích |
| --- | --- |
| identity_account | Quản lý tài khoản. |
| identity_session | Quản lý vòng đời phiên. |
| identity_refresh_token | Theo dõi xoay mã. |
| identity_password_reset | Cấp quyền đặt lại có hạn. |
| identity_password_reset_attempt | Giới hạn yêu cầu theo cửa sổ. |

<a id="sec-3-3-2-3"></a>

#### 3.3.2.3 Data Dictionary

<a id="tbl-3-63"></a>

**Bảng 3.63. Dữ liệu chính của Identity**

| Bảng | Cột chính | Ghi chú nghiệp vụ |
| --- | --- | --- |
| identity_account | id, email, password_hash | Email chuẩn hóa là khóa tra cứu. |
| identity_session | account_id, established_at, expires_at | Phiên có thể kết thúc sớm. |
| identity_refresh_token | session_id, token_hash, consumed_at | Chỉ một mã hiện hành mỗi phiên. |
| identity_password_reset | account_id, token_hash, expires_at | Yêu cầu mới vô hiệu hóa mã mở cũ. |
| identity_password_reset_attempt | scope, subject_hash, window_start | Đếm độc lập với việc email có tồn tại. |

<a id="tbl-3-64"></a>

**Bảng 3.64. Từ điển dữ liệu identity_account**

| Cột | Kiểu | Cho NULL | Mặc định | Ràng buộc | Ý nghĩa |
| --- | --- | --- | --- | --- | --- |
| id | UUID | Không | — | PK | Định danh duy nhất của bản ghi |
| email | TEXT | Không | — | UQ, CK | Địa chỉ đăng nhập chuẩn hóa |
| password_hash | TEXT | Không | — | CK | Giá trị băm của mật khẩu |
| display_name | TEXT | Có | — | — | Tên hiển thị do chủ tài khoản chọn |
| created_at | TIMESTAMPTZ | Không | — | — | Thời điểm tạo |

**Khóa và tính duy nhất.** `UQ (email)`.

**Điều kiện toàn vẹn.** Email và giá trị băm phải có độ dài dương. Quy tắc chuẩn hóa được áp dụng trước khi ghi.

<a id="tbl-3-65"></a>

**Bảng 3.65. Từ điển dữ liệu identity_session**

| Cột | Kiểu | Cho NULL | Mặc định | Ràng buộc | Ý nghĩa |
| --- | --- | --- | --- | --- | --- |
| id | UUID | Không | — | PK | Định danh duy nhất của bản ghi |
| account_id | UUID | Không | — | FK → identity_account (id) | Tài khoản nhận phiên hoặc mã khôi phục |
| established_at | TIMESTAMPTZ | Không | — | CK | Mốc mở phiên |
| expires_at | TIMESTAMPTZ | Không | — | CK | Hạn sử dụng tính từ lúc cấp hoặc tạo |
| revoked_at | TIMESTAMPTZ | Có | — | CK | Thời điểm thu hồi |
| revocation_reason | TEXT | Có | — | CK | Căn cứ thu hồi phiên |

**Điều kiện toàn vẹn.** Hạn lớn hơn mốc mở và cách tối đa 720 giờ. Thời điểm và lý do thu hồi cùng có hoặc cùng vắng. Thu hồi từ lúc mở trở đi với LOGOUT, REFRESH_TOKEN_REUSE hoặc PASSWORD_RESET.

**Chỉ mục phục vụ truy vấn.**

- `ix_identity_session_account (account_id)`.

<a id="tbl-3-66"></a>

**Bảng 3.66. Từ điển dữ liệu identity_refresh_token**

| Cột | Kiểu | Cho NULL | Mặc định | Ràng buộc | Ý nghĩa |
| --- | --- | --- | --- | --- | --- |
| id | UUID | Không | — | PK | Định danh duy nhất của bản ghi |
| session_id | UUID | Không | — | FK → identity_session (id) | Phiên sở hữu mã làm mới |
| token_hash | TEXT | Không | — | UQ, CK | Giá trị băm dùng tra cứu mã |
| issued_at | TIMESTAMPTZ | Không | — | CK | Mốc cấp mã |
| consumed_at | TIMESTAMPTZ | Có | — | CK | Thời điểm sử dụng duy nhất |

**Khóa và tính duy nhất.** `UQ (token_hash)`.

**Điều kiện toàn vẹn.** Dấu băm gồm 64 ký tự thập lục phân viết thường. Thời điểm tiêu thụ từ lúc cấp trở đi.

**Chỉ mục phục vụ truy vấn.**

- `ix_identity_refresh_token_session (session_id)`.
- `UNIQUE ux_identity_refresh_token_current (session_id) WHERE consumed_at IS NULL`.

<a id="tbl-3-67"></a>

**Bảng 3.67. Từ điển dữ liệu identity_password_reset**

| Cột | Kiểu | Cho NULL | Mặc định | Ràng buộc | Ý nghĩa |
| --- | --- | --- | --- | --- | --- |
| id | UUID | Không | — | PK | Định danh duy nhất của bản ghi |
| account_id | UUID | Không | — | FK → identity.identity_account (id) | Tài khoản nhận phiên hoặc mã khôi phục |
| token_hash | TEXT | Không | — | UQ, CK | Giá trị băm dùng tra cứu mã |
| issued_at | TIMESTAMPTZ | Không | — | CK | Mốc cấp mã |
| expires_at | TIMESTAMPTZ | Không | — | CK | Hạn sử dụng tính từ lúc cấp hoặc tạo |
| consumed_at | TIMESTAMPTZ | Có | — | CK | Thời điểm sử dụng duy nhất |
| replaced_at | TIMESTAMPTZ | Có | — | CK | Mốc thay bằng yêu cầu khác |

**Khóa và tính duy nhất.** `UQ (token_hash)`.

**Điều kiện toàn vẹn.** Cùng định dạng băm 64 ký tự. Thời hạn dương và tối đa 30 phút. Mốc dùng và mốc thay thế không thể đồng thời có giá trị, mỗi mốc phải từ lúc cấp trở đi.

**Chỉ mục phục vụ truy vấn.**

- `UNIQUE ux_identity_password_reset_open_per_account (account_id) WHERE consumed_at IS NULL AND replaced_at IS NULL`.
- `ix_identity_password_reset_account (account_id)`.
- `ix_identity_password_reset_ended ((COALESCE(consumed_at, replaced_at, expires_at)))`.

<a id="tbl-3-68"></a>

**Bảng 3.68. Từ điển dữ liệu identity_password_reset_attempt**

| Cột | Kiểu | Cho NULL | Mặc định | Ràng buộc | Ý nghĩa |
| --- | --- | --- | --- | --- | --- |
| scope | TEXT | Không | — | PK, CK | Loại giới hạn tần suất |
| subject_hash | TEXT | Không | — | PK, CK | Dấu băm đối tượng áp hạn mức |
| window_start | TIMESTAMPTZ | Không | — | PK | Đầu cửa sổ đếm |
| attempts | INTEGER | Không | — | CK | Số lượt trong cửa sổ |

**Khóa và tính duy nhất.** `PK (scope, subject_hash, window_start)`.

**Điều kiện toàn vẹn.** Phạm vi REQUEST_PER_EMAIL, REQUEST_PER_CLIENT hoặc VERIFICATION_PER_CLIENT. Dấu băm 64 ký tự thập lục phân viết thường, bộ đếm dương.

**Chỉ mục phục vụ truy vấn.**

- `ix_identity_password_reset_attempt_window (window_start)`.

<a id="sec-3-3-2-4"></a>

#### 3.3.2.4 Quan hệ

Mỗi tài khoản có thể mở nhiều phiên, mỗi phiên có nhiều mã nối tiếp. Chỉ mục duy nhất có điều kiện chặn hai mã hiện hành trên một phiên và hai yêu cầu khôi phục mở trên một tài khoản. Chỉ mục theo tài khoản hỗ trợ thu hồi đồng loạt. Biểu thức COALESCE lấy mốc kết thúc phục vụ dọn mã, còn window_start giới hạn phạm vi dọn bộ đếm.

<a id="sec-3-3-2-5"></a>

#### 3.3.2.5 Ý nghĩa nghiệp vụ

Khi hai lần gia hạn cạnh tranh, thao tác đổi mã phải quyết định trên trạng thái đã khóa. Việc phát hiện dùng lại có thể thu hồi cả phiên. Thay mật khẩu phải đồng thời tiêu thụ quyền đặt lại và vô hiệu hóa các phiên còn hoạt động. Phiên đã thu hồi hoặc đã hết hạn giữ lịch sử và lý do kết thúc trước đó. Thông báo yêu cầu khôi phục giữ cùng cách diễn đạt cho mọi email.

<a id="sec-3-3-3"></a>

### 3.3.3 Personal Context Data Model

<a id="sec-3-3-3-1"></a>

#### 3.3.3.1 Mô tả BC

Ba gốc dữ liệu có phiên bản riêng. Một lần thay đổi vị trí không làm lỗi thời biểu mẫu phong cách. Người dùng có thể xóa thông tin tự nguyện mà vẫn duy trì nhu cầu đã khai.

<a id="fig-3-81"></a>

![ERD hồ sơ, vị trí và căn cứ thời tiết](assets/diagrams/erd-personal.svg)

**Hình 3.81. ERD hồ sơ, vị trí và căn cứ thời tiết**

<a id="sec-3-3-3-2"></a>

#### 3.3.3.2 Danh sách bảng

<a id="tbl-3-69"></a>

**Bảng 3.69. Các bảng của Personal Context**

| Bảng | Mục đích |
| --- | --- |
| personal_context_preferences | Gốc sở thích. |
| personal_context_preferred_style | Phong cách ưa thích. |
| personal_context_common_need | Nhu cầu thường gặp. |
| personal_context_optional_context | Ngữ cảnh tự nguyện. |
| personal_context_location | Điểm tham chiếu hiện tại. |
| personal_context_weather_evidence | Dữ kiện gần nhất. |

<a id="sec-3-3-3-3"></a>

#### 3.3.3.3 Data Dictionary

<a id="tbl-3-70"></a>

**Bảng 3.70. Dữ liệu chính của Personal Context**

| Bảng | Cột chính | Ghi chú nghiệp vụ |
| --- | --- | --- |
| personal_context_preferences | owner_account_id, revision | Một phiên bản cho cả hai tập con. |
| personal_context_preferred_style | owner_account_id, style | Không đồng nhất với phong cách của từng món. |
| personal_context_common_need | need, priority | Vắng bản ghi khác với chọn 0. |
| personal_context_optional_context | gender_context, body_shape | Có thể xóa riêng từng giá trị. |
| personal_context_location | latitude, longitude, source | Đổi điểm làm mất căn cứ thời tiết cũ. |
| personal_context_weather_evidence | location_revision, observed_at, retrieved_at | Tách thời điểm dữ kiện và thời điểm nhận. |

<a id="tbl-3-71"></a>

**Bảng 3.71. Từ điển dữ liệu personal_context_preferences**

| Cột | Kiểu | Cho NULL | Mặc định | Ràng buộc | Ý nghĩa |
| --- | --- | --- | --- | --- | --- |
| owner_account_id | UUID | Không | — | PK | Mã tài khoản sở hữu |
| revision | BIGINT | Không | — | CK | Phiên bản dùng kiểm soát ghi đè |
| created_at | TIMESTAMPTZ | Không | — | CK | Thời điểm tạo |
| updated_at | TIMESTAMPTZ | Không | — | CK | Lần cập nhật gần nhất |

**Điều kiện toàn vẹn.** Phiên bản từ 1, thời điểm cập nhật không sớm hơn thời điểm tạo.

<a id="tbl-3-72"></a>

**Bảng 3.72. Từ điển dữ liệu personal_context_preferred_style**

| Cột | Kiểu | Cho NULL | Mặc định | Ràng buộc | Ý nghĩa |
| --- | --- | --- | --- | --- | --- |
| owner_account_id | UUID | Không | — | PK, FK → personal_context.personal_context_preferences (owner_account_id) (xóa dây chuyền) | Mã tài khoản sở hữu |
| style | TEXT | Không | — | PK, CK | Một phong cách |

**Khóa và tính duy nhất.** `PK (owner_account_id, style)`.

**Điều kiện toàn vẹn.** Chấp nhận MINIMAL, CASUAL, SMART_CASUAL, CLASSIC, STREETWEAR, SPORTY hoặc FORMAL.

<a id="tbl-3-73"></a>

**Bảng 3.73. Từ điển dữ liệu personal_context_common_need**

| Cột | Kiểu | Cho NULL | Mặc định | Ràng buộc | Ý nghĩa |
| --- | --- | --- | --- | --- | --- |
| owner_account_id | UUID | Không | — | PK, FK → personal_context.personal_context_preferences (owner_account_id) (xóa dây chuyền) | Mã tài khoản sở hữu |
| need | TEXT | Không | — | PK, CK | Nhu cầu thường gặp |
| priority | SMALLINT | Không | — | CK | Trọng số tự khai |

**Khóa và tính duy nhất.** `PK (owner_account_id, need)`.

**Điều kiện toàn vẹn.** Mức nguyên từ 0 đến 3. Mã nhu cầu thuộc sáu nhóm ở mục 3.3.6.

<a id="tbl-3-74"></a>

**Bảng 3.74. Từ điển dữ liệu personal_context_optional_context**

| Cột | Kiểu | Cho NULL | Mặc định | Ràng buộc | Ý nghĩa |
| --- | --- | --- | --- | --- | --- |
| owner_account_id | UUID | Không | — | PK | Mã tài khoản sở hữu |
| gender_context | TEXT | Có | — | CK | Bối cảnh giới tự nguyện |
| body_shape | TEXT | Có | — | CK | Dáng người tự khai |
| revision | BIGINT | Không | — | CK | Phiên bản dùng kiểm soát ghi đè |
| created_at | TIMESTAMPTZ | Không | — | CK | Thời điểm tạo |
| updated_at | TIMESTAMPTZ | Không | — | CK | Lần cập nhật gần nhất |

**Điều kiện toàn vẹn.** Phiên bản từ 1, thời điểm cập nhật không sớm hơn thời điểm tạo. Giới gồm WOMAN, MAN, NON_BINARY, ANOTHER_GENDER. Dáng gồm RECTANGLE, TRIANGLE, INVERTED_TRIANGLE, HOURGLASS, ROUND.

<a id="tbl-3-75"></a>

**Bảng 3.75. Từ điển dữ liệu personal_context_location**

| Cột | Kiểu | Cho NULL | Mặc định | Ràng buộc | Ý nghĩa |
| --- | --- | --- | --- | --- | --- |
| owner_account_id | UUID | Không | — | PK | Mã tài khoản sở hữu |
| latitude | NUMERIC(4, 2) | Có | — | CK | Vĩ độ theo độ |
| longitude | NUMERIC(5, 2) | Có | — | CK | Kinh độ theo độ |
| label | TEXT | Có | — | CK | Nhãn vị trí hiển thị |
| source | TEXT | Có | — | CK | Nguồn chọn vị trí |
| revision | BIGINT | Không | — | CK | Phiên bản dùng kiểm soát ghi đè |
| created_at | TIMESTAMPTZ | Không | — | CK | Thời điểm tạo |
| updated_at | TIMESTAMPTZ | Không | — | CK | Lần cập nhật gần nhất |

**Điều kiện toàn vẹn.** Phiên bản từ 1, thời điểm cập nhật không sớm hơn thời điểm tạo. Vĩ độ từ −90 đến 90, kinh độ từ −180 đến 180. Hai tọa độ và nguồn DEVICE hoặc MANUAL cùng có hoặc cùng vắng. Nhãn dài 1–80 ký tự khi có, bắt buộc nếu chọn tay và phải rỗng khi xóa điểm.

<a id="tbl-3-76"></a>

**Bảng 3.76. Từ điển dữ liệu personal_context_weather_evidence**

| Cột | Kiểu | Cho NULL | Mặc định | Ràng buộc | Ý nghĩa |
| --- | --- | --- | --- | --- | --- |
| owner_account_id | UUID | Không | — | PK, FK → personal_context.personal_context_location (owner_account_id) (xóa dây chuyền) | Mã tài khoản sở hữu |
| location_revision | BIGINT | Không | — | CK | Phiên bản vị trí làm căn cứ |
| observed_at | TIMESTAMPTZ | Không | — | — | Thời điểm hiệu lực của dữ kiện |
| retrieved_at | TIMESTAMPTZ | Không | — | — | Thời điểm hệ thống nhận dữ kiện |
| temperature_celsius | NUMERIC(6, 2) | Không | — | — | Nhiệt độ, °C |
| apparent_temperature_celsius | NUMERIC(6, 2) | Có | — | — | Nhiệt độ cảm nhận, °C |
| relative_humidity_percent | SMALLINT | Có | — | CK | Độ ẩm tương đối, % |
| precipitation_millimetres | NUMERIC(7, 2) | Có | — | CK | Lượng giáng thủy, mm |
| wind_speed_kilometres_per_hour | NUMERIC(6, 2) | Có | — | CK | Vận tốc gió, km/h |
| weather_code | SMALLINT | Không | — | CK | Mã hiện tượng |
| provider | TEXT | Không | — | CK | Nguồn dữ kiện |
| basis | TEXT | Không | — | CK | Căn cứ mô hình hoặc quan trắc |

**Điều kiện toàn vẹn.** Phiên bản dương. Độ ẩm từ 0 đến 100, giáng thủy và gió không âm, mã 0–99. Nguồn OPEN_METEO, căn cứ MODELLED hoặc OBSERVED.

<a id="sec-3-3-3-4"></a>

#### 3.3.3.4 Quan hệ

Mỗi gốc sở thích có từ không đến nhiều dòng phong cách và nhu cầu. Các PK ghép bắt đầu bằng mã chủ, phù hợp đọc toàn tập mà không cần thêm chỉ mục. Một vị trí có tối đa một dòng thời tiết. FK đảm bảo gốc tồn tại, nghiệp vụ kiểm tra thêm location_revision để tránh ghép dữ kiện cũ với điểm mới.

<a id="sec-3-3-3-5"></a>

#### 3.3.3.5 Ý nghĩa nghiệp vụ

Sau khi cam kết vị trí làm tròn hai chữ số, hệ thống áp dụng một hạn chờ chung 2 giây. Dữ kiện hiện tại của Open-Meteo thuộc loại MODELLED. Hệ thống đối chiếu current.time, không lấy thời điểm nhận để làm mới dữ kiện. Mốc đúng 30 phút còn hợp lệ. Dữ kiện cũ hơn hoặc vượt quá 5 phút về tương lai không được dùng. Hợp đồng CurrentPersonalContext.find chỉ cung cấp phong cách và nhu cầu thường gặp. Thông tin vị trí, cơ thể và thời tiết được giới hạn theo đúng mục đích sử dụng.

<a id="sec-3-3-4"></a>

### 3.3.4 Wardrobe Data Model

<a id="sec-3-3-4-1"></a>

#### 3.3.4.1 Mô tả BC

Wardrobe quản lý vòng đời món và ảnh riêng. Bản xem danh mục chỉ cung cấp dữ liệu tham khảo. Hai sơ đồ tách phần sở hữu khỏi hàng đợi, cùng dùng wardrobe_garment làm điểm nối. Tên bảng có tiền tố wardrobe_ trong lược đồ wardrobe.

<a id="fig-3-82"></a>

![ERD hồ sơ trang phục, ảnh và tác vụ dọn dẹp](assets/diagrams/erd-garment.svg)

**Hình 3.82. ERD hồ sơ trang phục, ảnh và tác vụ dọn dẹp**

<a id="fig-3-83"></a>

![ERD nhập lô và nguồn danh mục đề xuất](assets/diagrams/erd-import.svg)

**Hình 3.83. ERD nhập lô và nguồn danh mục đề xuất**

Đường đứt từ danh mục đến món biểu thị nguồn sao chép lúc xác nhận. Mỗi lần nhập một mặt hàng có thể tạo hồ sơ riêng. Bảng món không có khóa ngoại trỏ về danh mục.

<a id="sec-3-3-4-2"></a>

#### 3.3.4.2 Danh sách bảng

<a id="tbl-3-77"></a>

**Bảng 3.77. Các bảng của Wardrobe**

| Bảng | Mục đích |
| --- | --- |
| wardrobe_garment | Lưu hồ sơ đã duyệt. |
| wardrobe_garment_material | Lưu tập chất liệu. |
| wardrobe_garment_style | Lưu tập phong cách. |
| wardrobe_photo_upload | Quản lý ảnh trước và sau khi gắn. |
| wardrobe_garment_removal_cleanup | Theo dõi nghĩa vụ xóa. |
| wardrobe_bulk_import_batch | Quản lý một lô. |
| wardrobe_bulk_import_item | Theo dõi từng quyết định. |
| wardrobe_catalog_item | Đề xuất lưu bản tham khảo chung. |

<a id="sec-3-3-4-3"></a>

#### 3.3.4.3 Data Dictionary

<a id="tbl-3-78"></a>

**Bảng 3.78. Dữ liệu chính của Wardrobe**

| Bảng | Cột chính | Ghi chú nghiệp vụ |
| --- | --- | --- |
| wardrobe_garment | owner_account_id, creation_key, revision | Tách danh tính món và yêu cầu tạo. |
| wardrobe_garment_material | garment_id, material | Một dòng cho một giá trị. |
| wardrobe_garment_style | garment_id, style | Không lặp phong cách trên một món. |
| wardrobe_photo_upload | upload_key, object_key, status, garment_id | Chỉ lưu siêu dữ liệu trong PostgreSQL. |
| wardrobe_garment_removal_cleanup | garment_id, purge_deadline, next_attempt_at | Theo dõi riêng phần dữ liệu và đối tượng. |
| wardrobe_bulk_import_batch | owner_account_id, creation_key, expires_at | Có thể mở lại cùng lô sau gián đoạn. |
| wardrobe_bulk_import_item | batch_id, queue_position, acceptance_key, revision | Vị trí không thay cho định danh. |
| wardrobe_catalog_item | id, revision, attributes | Sao chép giá trị được duyệt, không truyền quyền. |

<a id="tbl-3-79"></a>

**Bảng 3.79. Từ điển dữ liệu wardrobe_garment**

| Cột | Kiểu | Cho NULL | Mặc định | Ràng buộc | Ý nghĩa |
| --- | --- | --- | --- | --- | --- |
| id | UUID | Không | — | PK | Định danh duy nhất của bản ghi |
| owner_account_id | UUID | Không | — | — | Mã tài khoản sở hữu |
| creation_key | UUID | Không | — | — | Khóa chống tạo lặp của chủ |
| creation_fingerprint | TEXT | Không | — | CK | Dấu nội dung yêu cầu tạo |
| category | TEXT | Không | — | CK | Nhóm trang phục |
| subtype | TEXT | Có | — | CK | Phân nhóm phù hợp nhóm chính |
| color | TEXT | Không | — | CK | Một màu đại diện |
| pattern | TEXT | Có | — | CK | Họa tiết |
| fit | TEXT | Có | — | CK | Độ ôm của áo |
| neckline | TEXT | Có | — | CK | Kiểu cổ áo |
| sleeve_length | TEXT | Có | — | CK | Độ dài tay áo |
| length | TEXT | Có | — | CK | Độ dài theo nhóm áo hoặc quần |
| silhouette | TEXT | Có | — | CK | Dáng quần |
| brand | TEXT | Có | — | CK | Nhãn hiệu |
| price_amount | NUMERIC | Có | — | CK | Số tiền mua do người dùng khai |
| price_currency | TEXT | Có | — | CK | Đơn vị tiền của giá mua |
| value_provenance | TEXT | Không | — | CK | Nguồn giá trị đã xác nhận |
| created_at | TIMESTAMPTZ | Không | — | CK | Thời điểm tạo |
| removed_at | TIMESTAMPTZ | Có | — | CK | Mốc gỡ khỏi tủ |
| revision | BIGINT | Không | 1 | CK | Phiên bản dùng kiểm soát ghi đè |
| minimized_at | TIMESTAMPTZ | Có | — | CK | Thời điểm thu gọn hồ sơ |

**Khóa và tính duy nhất.** `UQ (owner_account_id, creation_key)`.

**Điều kiện toàn vẹn.** Dấu tạo gồm 64 ký tự thập lục phân viết thường, phiên bản dương. Nhóm, phân nhóm, màu, họa tiết và các trường hình dáng tuân theo từ vựng tại mục 1.6. Độ ôm, cổ và tay chỉ dành cho áo. Độ dài phụ thuộc áo hoặc quần, dáng chỉ dành cho quần. Nhãn hiệu dài 1–100 ký tự, có ký tự khác khoảng trắng. Hai phần giá cùng có hoặc cùng vắng. Số tiền từ 0 đến dưới 10¹² với tối đa 4 chữ số thập phân, mã gồm ba chữ cái in hoa. Nguồn USER_ENTERED. Mốc gỡ không trước lúc tạo. Khi thu gọn phải có mốc gỡ, thời điểm thu gọn từ đó trở đi và các trường mô tả tùy chọn đã được xóa.

**Chỉ mục phục vụ truy vấn.**

- `ix_wardrobe_garment_owner_current (owner_account_id, created_at DESC, id DESC) WHERE removed_at IS NULL`.

<a id="tbl-3-80"></a>

**Bảng 3.80. Từ điển dữ liệu wardrobe_garment_material**

| Cột | Kiểu | Cho NULL | Mặc định | Ràng buộc | Ý nghĩa |
| --- | --- | --- | --- | --- | --- |
| garment_id | UUID | Không | — | PK, FK → wardrobe.wardrobe_garment (id) (xóa dây chuyền) | Mã món thuộc tủ |
| material | TEXT | Không | — | PK, CK | Một chất liệu đã chọn |

**Khóa và tính duy nhất.** `PK (garment_id, material)`.

**Điều kiện toàn vẹn.** Mỗi mã là một trong 28 chất liệu của tập cho phép, gồm cả OTHER_MATERIALS.

<a id="tbl-3-81"></a>

**Bảng 3.81. Từ điển dữ liệu wardrobe_garment_style**

| Cột | Kiểu | Cho NULL | Mặc định | Ràng buộc | Ý nghĩa |
| --- | --- | --- | --- | --- | --- |
| garment_id | UUID | Không | — | PK, FK → wardrobe.wardrobe_garment (id) (xóa dây chuyền) | Mã món thuộc tủ |
| style | TEXT | Không | — | PK, CK | Một phong cách |

**Khóa và tính duy nhất.** `PK (garment_id, style)`.

**Điều kiện toàn vẹn.** Mã thuộc tập 17 phong cách trang phục theo V8.

<a id="tbl-3-82"></a>

**Bảng 3.82. Từ điển dữ liệu wardrobe_photo_upload**

| Cột | Kiểu | Cho NULL | Mặc định | Ràng buộc | Ý nghĩa |
| --- | --- | --- | --- | --- | --- |
| id | UUID | Không | — | PK | Định danh duy nhất của bản ghi |
| owner_account_id | UUID | Không | — | — | Mã tài khoản sở hữu |
| upload_key | UUID | Không | — | — | Khóa chống gửi lặp ảnh |
| content_sha256 | TEXT | Không | — | CK | Dấu nội dung ảnh gửi lên |
| object_key | TEXT | Không | — | UQ, CK | Khóa đối tượng ảnh riêng |
| status | TEXT | Không | — | CK | Trạng thái trong vòng đời |
| content_type | TEXT | Có | — | CK | Loại nội dung sau chuẩn hóa |
| width | INTEGER | Có | — | CK | Chiều rộng ảnh lưu, pixel |
| height | INTEGER | Có | — | CK | Chiều cao ảnh lưu, pixel |
| garment_id | UUID | Có | — | FK → wardrobe.wardrobe_garment (id), UQ, CK | Mã món thuộc tủ |
| created_at | TIMESTAMPTZ | Không | — | CK | Thời điểm tạo |
| expires_at | TIMESTAMPTZ | Không | — | CK | Hạn sử dụng tính từ lúc cấp hoặc tạo |
| ready_at | TIMESTAMPTZ | Có | — | CK | Mốc sẵn sàng để gắn |
| attached_at | TIMESTAMPTZ | Có | — | CK | Mốc gắn với món |
| discarded_at | TIMESTAMPTZ | Có | — | CK | Mốc loại ảnh |
| next_cleanup_at | TIMESTAMPTZ | Có | — | CK | Lần dọn ảnh kế tiếp |
| cleanup_attempts | INTEGER | Không | 0 | CK | Số lần thử dọn ảnh |
| object_deleted_at | TIMESTAMPTZ | Có | — | CK | Mốc xác nhận xóa đối tượng |

**Khóa và tính duy nhất.** `UQ (owner_account_id, upload_key)`. `UQ (object_key)`. `UQ (garment_id)`.

**Điều kiện toàn vẹn.** Trạng thái RECEIVING, READY, ATTACHED hoặc DISCARDED. Dấu băm gồm 64 ký tự thập lục phân viết thường. Khóa dạng photos/ và 36 ký tự gồm chữ số thập lục phân viết thường hoặc gạch nối, đuôi .jpg. READY và ATTACHED đòi hỏi image/jpeg, kích thước dương và mốc sẵn sàng. Cặp mã món và mốc gắn đầy đủ tương ứng ATTACHED. Cặp mốc loại và lịch dọn đầy đủ tương ứng DISCARDED. Chỉ ghi mốc xóa cho ảnh đã loại. Hạn sau lúc tạo và số lần thử không âm.

**Chỉ mục phục vụ truy vấn.**

- `ix_wardrobe_photo_upload_pending_expiry (expires_at) WHERE status IN ('RECEIVING', 'READY')`.
- `ix_wardrobe_photo_upload_cleanup_due (next_cleanup_at) WHERE status = 'DISCARDED' AND object_deleted_at IS NULL`.

<a id="tbl-3-83"></a>

**Bảng 3.83. Từ điển dữ liệu wardrobe_garment_removal_cleanup**

| Cột | Kiểu | Cho NULL | Mặc định | Ràng buộc | Ý nghĩa |
| --- | --- | --- | --- | --- | --- |
| garment_id | UUID | Không | — | PK, FK → wardrobe.wardrobe_garment (id) | Mã món thuộc tủ |
| owner_account_id | UUID | Không | — | — | Mã tài khoản sở hữu |
| removed_at | TIMESTAMPTZ | Không | — | CK | Mốc gỡ khỏi tủ |
| purge_deadline | TIMESTAMPTZ | Không | — | CK | Hạn hoàn tất dọn dữ liệu |
| photo_upload_id | UUID | Có | — | CK | Mã lượt tải ảnh |
| photo_object_key | TEXT | Có | — | CK | Khóa đối tượng cần xóa |
| next_attempt_at | TIMESTAMPTZ | Không | — | — | Lần xử lý tiếp theo |
| attempts | INTEGER | Không | 0 | CK | Số lần thử dọn dẹp |
| data_minimized_at | TIMESTAMPTZ | Có | — | CK | Mốc thu gọn dữ liệu |
| object_deleted_at | TIMESTAMPTZ | Có | — | CK | Mốc xác nhận xóa đối tượng |
| completed_at | TIMESTAMPTZ | Có | — | CK | Thời điểm hoàn tất công việc |

**Điều kiện toàn vẹn.** Hạn sau lúc gỡ. Mã và khóa ảnh cùng có hoặc cùng vắng. Khóa theo khuôn dạng ảnh riêng. Mốc xóa ảnh đòi hỏi có khóa. Chỉ hoàn tất khi dữ liệu đã thu gọn và mọi ảnh liên quan đã xóa. Số lần thử không âm.

**Chỉ mục phục vụ truy vấn.**

- `ix_wardrobe_garment_removal_cleanup_due (next_attempt_at) WHERE completed_at IS NULL`.

<a id="tbl-3-84"></a>

**Bảng 3.84. Từ điển dữ liệu wardrobe_bulk_import_batch**

| Cột | Kiểu | Cho NULL | Mặc định | Ràng buộc | Ý nghĩa |
| --- | --- | --- | --- | --- | --- |
| id | UUID | Không | — | PK | Định danh duy nhất của bản ghi |
| owner_account_id | UUID | Không | — | — | Mã tài khoản sở hữu |
| creation_key | UUID | Không | — | — | Khóa chống tạo lặp của chủ |
| item_count | SMALLINT | Không | — | CK | Số mục khi tạo lô |
| status | TEXT | Không | — | CK | Trạng thái trong vòng đời |
| created_at | TIMESTAMPTZ | Không | — | CK | Thời điểm tạo |
| expires_at | TIMESTAMPTZ | Không | — | CK | Hạn sử dụng tính từ lúc cấp hoặc tạo |
| stopped_at | TIMESTAMPTZ | Có | — | CK | Mốc chủ động dừng lô |

**Khóa và tính duy nhất.** `UQ (owner_account_id, creation_key)`.

**Điều kiện toàn vẹn.** Từ 1 đến 100 mục. OPEN hoặc STOPPED. Có mốc dừng khi và chỉ khi đã dừng. Hạn sau lúc tạo và không dừng trước lúc tạo.

**Chỉ mục phục vụ truy vấn.**

- `ix_wardrobe_bulk_import_batch_owner_open (owner_account_id, expires_at) WHERE status = 'OPEN'`.

<a id="tbl-3-85"></a>

**Bảng 3.85. Từ điển dữ liệu wardrobe_bulk_import_item**

| Cột | Kiểu | Cho NULL | Mặc định | Ràng buộc | Ý nghĩa |
| --- | --- | --- | --- | --- | --- |
| id | UUID | Không | — | PK | Định danh duy nhất của bản ghi |
| batch_id | UUID | Không | — | FK → wardrobe.wardrobe_bulk_import_batch (id) (xóa dây chuyền) | Lô chứa mục |
| queue_position | SMALLINT | Không | — | CK | Thứ tự hiển thị trong lô |
| acceptance_key | UUID | Không | — | UQ | Khóa duy nhất của lần chấp nhận mục |
| status | TEXT | Không | — | CK | Trạng thái trong vòng đời |
| photo_upload_id | UUID | Có | — | CK | Mã lượt tải ảnh |
| garment_id | UUID | Có | — | FK → wardrobe.wardrobe_garment (id), CK | Mã món thuộc tủ |
| revision | BIGINT | Không | — | CK | Phiên bản dùng kiểm soát ghi đè |
| updated_at | TIMESTAMPTZ | Không | — | — | Lần cập nhật gần nhất |

**Khóa và tính duy nhất.** `UQ (batch_id, queue_position)`. `UQ (acceptance_key)`.

**Điều kiện toàn vẹn.** Thứ tự 1–100, phiên bản dương. Có mã ảnh khi và chỉ khi REVIEWABLE. Có mã món khi và chỉ khi ACCEPTED. Hai trạng thái còn lại là AWAITING_PHOTO và CANCELED.

**Chỉ mục phục vụ truy vấn.**

- `UNIQUE uq_wardrobe_bulk_import_item_linked_photo (photo_upload_id) WHERE photo_upload_id IS NOT NULL`.
- `UNIQUE uq_wardrobe_bulk_import_item_garment (garment_id) WHERE garment_id IS NOT NULL`.

<a id="tbl-3-86"></a>

**Bảng 3.86. Từ điển đề xuất cho wardrobe_catalog_item**

| Cột | Kiểu | Cho NULL | Mặc định | Ràng buộc | Ý nghĩa |
| --- | --- | --- | --- | --- | --- |
| id | UUID | Không | — | PK | Định danh tham khảo |
| title | TEXT | Không | — | CK khác rỗng | Tên dùng để tìm |
| attributes | JSONB | Không | — | CK kiểu đối tượng | Thuộc tính gợi ý theo từ vựng |
| image_ref | TEXT | Có | — | — | Ảnh danh mục được phép hiển thị |
| revision | BIGINT | Không | — | CK ≥ 1 | Phiên bản tại lúc duyệt |
| withdrawn_at | TIMESTAMPTZ | Có | — | — | Mốc ngừng cung cấp |

Đề xuất chỉ mục tìm theo tên chuẩn hóa trên tập chưa rút. Khi người dùng chọn kết quả, giao diện giữ mã và phiên bản nguồn đến lúc duyệt. Khi ghi hồ sơ, hệ thống kiểm tra lại các thuộc tính, không tự điền giá mua từ giá hiển thị.

<a id="sec-3-3-4-4"></a>

#### 3.3.4.4 Quan hệ

Mỗi món có nhiều nhất một ảnh gắn và một tác vụ gỡ. Các tập phong cách, chất liệu có thể rỗng. Xóa vật lý dòng cha kéo theo dòng con có ON DELETE CASCADE. Gỡ nghiệp vụ chỉ đặt mốc, nên việc thu gọn còn phải xử lý rõ ràng các tập con. Truy vấn Closet bám chỉ mục theo chủ trên các món chưa gỡ, sắp created_at rồi id giảm dần. Các chỉ mục có điều kiện khác tách lịch quét ảnh hết hạn, lịch dọn ảnh bị loại và công việc gỡ còn tồn đọng.

Một lô có nhiều mục. Cặp lô và thứ tự là duy nhất. Chỉ mục riêng phần giữ mỗi lượt ảnh đang liên kết hoặc món đã nhận thuộc tối đa một mục. photo_upload_id của mục và cặp thông tin ảnh trong tác vụ dọn là tham chiếu do nghiệp vụ kiểm tra. Hệ thống đối chiếu chủ, trạng thái, hạn và phiên bản thay vì suy ra quyền từ việc biết mã.

<a id="sec-3-3-4-5"></a>

#### 3.3.4.5 Ý nghĩa nghiệp vụ

**Vòng đời ảnh.** Hệ thống giữ chỗ theo chủ và khóa tải, kiểm tra tệp, chuẩn hóa ảnh rồi ghi đối tượng riêng lên Amazon S3. Khi hoàn tất, siêu dữ liệu chuyển sang READY. Ảnh chờ có hạn 24 giờ. Chọn lại ảnh trước khi xác nhận làm mất hiệu lực liên kết chờ cũ. Gắn ảnh vào món chưa có ảnh đòi hỏi xác nhận riêng hoặc xác nhận cùng thay đổi thuộc tính. Không dùng thao tác này để ghi đè âm thầm một ảnh đã gắn. Khi đọc, hệ thống xác thực phiên, kiểm tra chủ, món hiện hành và liên kết rồi mới trả nội dung ảnh. Khóa lưu trữ không phải quyền tải.

**Nhập lô.** Chính sách BulkImportPolicy mặc định giới hạn 20 mục mỗi lô và 3 lô hoạt động mỗi chủ, thời hạn 7 ngày. Giới hạn này chặt hơn trần 100 của CSDL. Các ảnh được đưa vào hàng đợi lần lượt. Bản sửa nháp thuộc trình khách. Khi xác nhận một mục, hệ thống kiểm tra lô, khóa mục, đối chiếu phiên bản và ảnh, sau đó ghi món, gắn ảnh và chuyển mục sang ACCEPTED trong cùng giao dịch. Nếu không nhận được phản hồi, trình khách đọc lại mục theo mã trước khi quyết định thử lại. Dừng lô không thu hồi món đã nhận.

**Gỡ và đối soát.** Tại thời điểm gỡ, món mất quyền tham gia truy vấn hiện hành. Hệ thống ghi trách nhiệm dọn trong cùng giao dịch. Thao tác xóa đối tượng có thể thử lại độc lập, với mốc cảnh báo 21 ngày và hạn xóa vật lý 30 ngày tính từ lần gỡ đầu. Bản thu gọn giữ mã, chủ, khóa và dấu yêu cầu tạo, nhóm, màu, nguồn, phiên bản cùng các mốc cần thiết. Gửi lại đúng yêu cầu tạo món đã gỡ nhận 410. Dùng lại khóa với nội dung khác nhận 422 [\[28\]](#ref-28).

<a id="sec-3-3-5"></a>

### 3.3.5 Outfit Advice and Use Data Model

<a id="sec-3-3-5-1"></a>

#### 3.3.5.1 Mô tả BC

Trong lược đồ outfit_advice_and_use, nhóm thực hiện đề xuất lưu những gì cần nhận diện lại sau một thao tác. Khóa của phản hồi chỉ đích đã trình bày, khóa lần mặc chỉ sự kiện. Mã bộ không thay thế hai khóa này. Bản nháp hoặc bộ lưu có thể chứa tham chiếu chưa sở hữu. Khi ghi mặc phải kiểm tra lại từng món.

<a id="fig-3-84"></a>

![ERD đề xuất cho bộ phối, phản hồi và sự kiện mặc](assets/diagrams/erd-wear.svg)

**Hình 3.84. ERD đề xuất cho bộ phối, phản hồi và sự kiện mặc**

<a id="fig-3-85"></a>

![ERD đề xuất cho bài công bố, quan hệ xã hội và hội thoại](assets/diagrams/erd-social.svg)

**Hình 3.85. ERD đề xuất cho bài công bố, quan hệ xã hội và hội thoại**

Đích của phản hồi được giải nghĩa theo loại. Với hội thoại, mã đích xác định một gợi ý trong lượt trả lời. Với cộng đồng, mã đích xác định bài công bố. Quan hệ đứt nét ở hai sơ đồ chỉ có hiệu lực khi đúng loại nguồn.

<a id="sec-3-3-5-2"></a>

#### 3.3.5.2 Danh sách bảng

<a id="tbl-3-87"></a>

**Bảng 3.87. Các bảng của Outfit Advice and Use**

| Bảng | Mục đích |
| --- | --- |
| outfit_advice_and_use_look | Giữ bộ được định danh. |
| outfit_advice_and_use_look_item | Lưu thành phần bộ. |
| outfit_advice_and_use_feedback | Giữ phản hồi hiện hành. |
| outfit_advice_and_use_wear | Ghi nhận một lần mặc. |
| outfit_advice_and_use_wear_item | Giữ thành phần lịch sử. |
| outfit_advice_and_use_post | Công bố có chọn lọc. |
| outfit_advice_and_use_saved_post | Đánh dấu một bài. |
| outfit_advice_and_use_follow | Theo dõi tác giả. |
| outfit_advice_and_use_chat_turn | Duy trì một luồng trao đổi. |

<a id="sec-3-3-5-3"></a>

#### 3.3.5.3 Data Dictionary

<a id="tbl-3-88"></a>

**Bảng 3.88. Dữ liệu chính của Outfit Advice and Use**

| Bảng | Cột chính | Ghi chú nghiệp vụ |
| --- | --- | --- |
| outfit_advice_and_use_look | id, kind, revision | Phân biệt đề xuất, bản nháp và bộ lưu. |
| outfit_advice_and_use_look_item | look_id, position, source_ref | Cho phép đổi một vị trí. |
| outfit_advice_and_use_feedback | owner_account_id, target_kind, target_ref | Một lựa chọn trên mỗi đích. |
| outfit_advice_and_use_wear | intent_key, worn_at, local_date | Cho phép lặp lại có chủ đích. |
| outfit_advice_and_use_wear_item | wear_id, garment_id | Không phụ thuộc bản ghi ảnh. |
| outfit_advice_and_use_post | creator_id, audience, projection | Tách khỏi bộ riêng. |
| outfit_advice_and_use_saved_post | owner_account_id, post_id | Không tự sao chép bộ. |
| outfit_advice_and_use_follow | owner_account_id, creator_id | Độc lập với việc thích bài. |
| outfit_advice_and_use_chat_turn | owner_account_id, turn_no | Xếp lượt theo từng người. |

Trong các từ điển sau, đích FK được viết gọn bằng hậu tố bảng sau tiền tố outfit_advice_and_use_. Bên ghi cung cấp định danh và thời điểm cho những trường không có giá trị mặc định.

<a id="tbl-3-89"></a>

**Bảng 3.89. Từ điển đề xuất cho outfit_advice_and_use_look**

| Cột | Kiểu | Cho NULL | Mặc định | Ràng buộc | Ý nghĩa |
| --- | --- | --- | --- | --- | --- |
| id | UUID | Không | — | PK | Mã duy nhất |
| owner_account_id | UUID | Không | — | Tham chiếu | Chủ dữ liệu |
| kind | TEXT | Không | — | CK | TODAY, CHAT, DRAFT hoặc SAVED |
| occasion | TEXT | Có | — | CK theo dịp | Bối cảnh khi chọn |
| revision | BIGINT | Không | — | CK ≥ 1 | Phiên bản chống sửa lặp |
| created_at | TIMESTAMPTZ | Không | — | — | Thời điểm tạo |

Chỉ mục theo chủ, loại và thời điểm hỗ trợ mở lại bộ. Các tổ hợp thử trong quá trình đánh giá không cần lưu thành bộ. Khi sửa bản sao, giữ nguyên định danh nguồn của phản hồi cũ.

<a id="tbl-3-90"></a>

**Bảng 3.90. Từ điển đề xuất cho outfit_advice_and_use_look_item**

| Cột | Kiểu | Cho NULL | Mặc định | Ràng buộc | Ý nghĩa |
| --- | --- | --- | --- | --- | --- |
| look_id | UUID | Không | — | PK, FK → look.id | Bộ chứa |
| position | SMALLINT | Không | — | PK, CK > 0 | Thứ tự vị trí |
| source_kind | TEXT | Không | — | CK | OWNED, CATALOG hoặc SHARED |
| source_ref | UUID | Không | — | Tham chiếu | Mã trong đúng loại nguồn |
| display_data | JSONB | Không | — | CK kiểu đối tượng | Mô tả tối thiểu được phép |

UQ trên look_id, source_kind và source_ref tránh lặp cùng món. Khi xóa bộ nháp, xóa theo các dòng con. Một vị trí SHARED không cho phép truy cập kho ảnh của tác giả.

<a id="tbl-3-91"></a>

**Bảng 3.91. Từ điển đề xuất cho outfit_advice_and_use_feedback**

| Cột | Kiểu | Cho NULL | Mặc định | Ràng buộc | Ý nghĩa |
| --- | --- | --- | --- | --- | --- |
| owner_account_id | UUID | Không | — | PK | Người phản hồi |
| target_kind | TEXT | Không | — | PK, CK | TODAY, CHAT hoặc POST |
| target_ref | UUID | Không | — | PK | Mã gợi ý hoặc bài |
| reaction | TEXT | Không | — | CK | LIKE hoặc DISLIKE |
| updated_at | TIMESTAMPTZ | Không | — | — | Lần thay đổi |

CK liên cột chỉ cho phép LIKE với POST. Bỏ lựa chọn xóa dòng đang có. Mã gợi ý trong CHAT gắn với thẻ cụ thể, không dùng toàn bộ hội thoại làm đích.

<a id="tbl-3-92"></a>

**Bảng 3.92. Từ điển đề xuất cho outfit_advice_and_use_wear**

| Cột | Kiểu | Cho NULL | Mặc định | Ràng buộc | Ý nghĩa |
| --- | --- | --- | --- | --- | --- |
| id | UUID | Không | — | PK | Mã duy nhất |
| owner_account_id | UUID | Không | — | Tham chiếu | Chủ dữ liệu |
| intent_key | UUID | Không | — | UQ cùng chủ | Chống gửi trùng |
| worn_at | TIMESTAMPTZ | Không | — | — | Thời điểm tuyệt đối |
| local_date | DATE | Không | — | — | Ngày gốc tại nơi ghi |
| local_time | TIME | Không | — | — | Giờ địa phương |
| zone_ref | TEXT | Không | — | CK khác rỗng | Vùng giờ hoặc độ lệch gốc |
| occasion | TEXT | Có | — | CK theo dịp | Dịp nếu biết |
| revision | BIGINT | Không | — | CK ≥ 1 | Phiên bản chống sửa lặp |
| removed_at | TIMESTAMPTZ | Có | — | — | Mốc ngừng tính |

Chỉ mục trên chủ, ngày địa phương và thời điểm cho các dòng còn hiệu lực phục vụ lịch. Kiểm tra giờ hợp lệ trong ngày gốc, đối chiếu thời điểm tuyệt đối với đồng hồ khi ghi. Giữ lần mặc lặp lại khi có ý định mới.

<a id="tbl-3-93"></a>

**Bảng 3.93. Từ điển đề xuất cho outfit_advice_and_use_wear_item**

| Cột | Kiểu | Cho NULL | Mặc định | Ràng buộc | Ý nghĩa |
| --- | --- | --- | --- | --- | --- |
| wear_id | UUID | Không | — | PK, FK → wear.id | Sự kiện |
| garment_id | UUID | Không | — | PK, tham chiếu | Món khi ghi mặc |
| category | TEXT | Không | — | CK theo nhóm | Nhóm gốc |
| color | TEXT | Không | — | CK theo màu | Màu gốc |

Chỉ mục đảo garment_id, wear_id hỗ trợ đếm số lần mặc của từng món sau khi giới hạn chủ. Xóa vật lý sự kiện kéo theo các dòng con. Không lưu bản sao ảnh.

<a id="tbl-3-94"></a>

**Bảng 3.94. Từ điển đề xuất cho outfit_advice_and_use_post**

| Cột | Kiểu | Cho NULL | Mặc định | Ràng buộc | Ý nghĩa |
| --- | --- | --- | --- | --- | --- |
| id | UUID | Không | — | PK | Mã duy nhất |
| creator_id | UUID | Không | — | Tham chiếu | Chủ bài |
| audience | TEXT | Không | — | CK theo quyền | Phạm vi được xác nhận |
| projection | JSONB | Không | — | CK kiểu đối tượng | Nội dung đã duyệt |
| created_at | TIMESTAMPTZ | Không | — | — | Thời điểm tạo |
| withdrawn_at | TIMESTAMPTZ | Có | — | CK ≥ created_at | Mốc thu hồi |

Chỉ mục thời gian trên bài còn hiệu lực hỗ trợ phân trang. Khi mở lại bài phải xét quyền hiện tại. Chỉ đưa vào projection thông tin tác giả và thành phần bộ được công bố.

<a id="tbl-3-95"></a>

**Bảng 3.95. Từ điển đề xuất cho outfit_advice_and_use_saved_post**

| Cột | Kiểu | Cho NULL | Mặc định | Ràng buộc | Ý nghĩa |
| --- | --- | --- | --- | --- | --- |
| owner_account_id | UUID | Không | — | PK | Người lưu |
| post_id | UUID | Không | — | PK, FK → post.id | Bài tham chiếu |
| created_at | TIMESTAMPTZ | Không | — | — | Thời điểm tạo |

PK ghép loại bỏ lưu trùng. Nếu bài bị thu hồi, danh sách lưu không cho đọc lại nội dung qua tham chiếu cũ.

<a id="tbl-3-96"></a>

**Bảng 3.96. Từ điển đề xuất cho outfit_advice_and_use_follow**

| Cột | Kiểu | Cho NULL | Mặc định | Ràng buộc | Ý nghĩa |
| --- | --- | --- | --- | --- | --- |
| owner_account_id | UUID | Không | — | PK | Người theo dõi |
| creator_id | UUID | Không | — | PK, CK khác chủ | Tác giả được chọn |
| created_at | TIMESTAMPTZ | Không | — | — | Thời điểm tạo |

PK theo cặp tài khoản phục vụ tra cứu trạng thái. Quan hệ theo dõi không cấp quyền xem tủ.

<a id="tbl-3-97"></a>

**Bảng 3.97. Từ điển đề xuất cho outfit_advice_and_use_chat_turn**

| Cột | Kiểu | Cho NULL | Mặc định | Ràng buộc | Ý nghĩa |
| --- | --- | --- | --- | --- | --- |
| id | UUID | Không | — | PK | Mã duy nhất |
| owner_account_id | UUID | Không | — | Tham chiếu | Chủ dữ liệu |
| turn_no | BIGINT | Không | — | CK > 0 | Thứ tự lượt |
| question | TEXT | Không | — | CK khác rỗng | Yêu cầu đã gửi |
| response | JSONB | Có | — | CK kiểu đối tượng | Câu trả lời và mã thẻ |
| state | TEXT | Không | — | CK | PENDING, ANSWERED hoặc FAILED |
| created_at | TIMESTAMPTZ | Không | — | — | Thời điểm tạo |

UQ trên chủ và số lượt. Chỉ lượt ANSWERED có phản hồi hoàn chỉnh. Mở lại hội thoại đọc theo cùng chủ và thứ tự, không tạo thêm một luồng riêng cho từng câu hỏi.

<a id="sec-3-3-5-4"></a>

#### 3.3.5.4 Quan hệ

Một bộ nháp có thể rỗng trong lúc tạo. Một lần mặc phải có ít nhất một dòng thành phần và toàn bộ bộ phải hợp lệ tại lúc ghi. Một bài có thể được nhiều người lưu. Khi sao chép, hệ thống tạo bộ nháp độc lập từ phần được phép sao chép. Mã tác giả và mã món chỉ được đối chiếu qua hợp đồng sở hữu.

<a id="sec-3-3-5-5"></a>

#### 3.3.5.5 Ý nghĩa nghiệp vụ

Khi món bị gỡ, lịch sử trình bày mô tả tối thiểu với nhãn Removed from wardrobe. Khi chính lần mặc bị gỡ, thống kê loại ngay sự kiện đó và thực hiện nghĩa vụ thu gọn dữ liệu tương ứng. Hình xem trên người mẫu chung gắn với lựa chọn nhất thời. Phản hồi đến sau khi đổi bộ không được thay hình của lựa chọn mới.

<a id="sec-3-3-6"></a>

### 3.3.6 Wardrobe Intelligence Data Model

<a id="sec-3-3-6-1"></a>

#### 3.3.6.1 Mô tả BC

Miền này trả lời hai câu hỏi khác nhau. Tủ đáp ứng nhu cầu nào và một món giả định làm tăng bao nhiêu lựa chọn hợp lệ. Đầu vào của hai phép tính phải thống nhất về tủ, nhu cầu và điều kiện đánh giá [\[9\]](#ref-9).

<a id="sec-3-3-6-2"></a>

#### 3.3.6.2 Danh sách bảng

<a id="tbl-3-98"></a>

**Bảng 3.98. Nguồn dữ liệu của Wardrobe Intelligence**

| Bảng | Mục đích |
| --- | --- |
| Không có bảng nghiệp vụ riêng | Tính theo yêu cầu từ hợp đồng đọc tủ, bối cảnh và đánh giá bộ. Không lưu các hoán vị thành dòng dữ liệu. |

<a id="sec-3-3-6-3"></a>

#### 3.3.6.3 Data Dictionary

<a id="tbl-3-99"></a>

**Bảng 3.99. Dữ liệu dẫn xuất của mỗi lần đánh giá**

| Bảng | Cột chính | Ghi chú nghiệp vụ |
| --- | --- | --- |
| Tập đầu vào logic | Tập món, phiên bản, nhu cầu, trọng số | Đóng phạm vi so sánh. |
| Kết quả bao phủ | Số bộ từng nhu cầu, tỷ lệ và điểm | Vắng điểm nếu thiếu căn cứ. |
| Kết quả ứng viên | Món giả định, tập bộ mới, số tăng thêm | Tách kết quả chính xác bằng 0 khỏi trạng thái thiếu dữ liệu. |

<a id="tbl-3-100"></a>

**Bảng 3.100. Ánh xạ nhu cầu sang các dịp đánh giá**

| Mã nhu cầu | Nhóm nhu cầu | Dịp |
| --- | --- | --- |
| EVERYDAY_CASUAL | Everyday / Casual | EVERYDAY, DATE, SOCIAL_EVENT |
| WORK_PROFESSIONAL | Work / Professional | WORK |
| SCHOOL_UNIVERSITY | School / University | SCHOOL_UNIVERSITY |
| FORMAL_SPECIAL_EVENT | Formal / Special Event | FORMAL_EVENT |
| TRAVEL | Travel | TRAVEL |
| SPORT_ACTIVE | Sport / Active | SPORT_ACTIVITY |

<a id="sec-3-3-6-4"></a>

#### 3.3.6.4 Quan hệ

Với nhu cầu i, gọi nᵢ là số bộ phân biệt hợp lệ. Một bộ phù hợp nhiều dịp trong cùng nhu cầu chỉ được đếm một lần. Cùng bộ có thể đóng góp cho nhiều nhu cầu khác nhau. Trọng số wᵢ thuộc 0, 1, 2, 3. Chỉ nhu cầu có trọng số dương tham gia tổng. Dịp chọn cho hôm nay không sửa các ưu tiên thường gặp.

<a id="sec-3-3-6-5"></a>

#### 3.3.6.5 Ý nghĩa nghiệp vụ

**Wardrobe Coverage Score.** Khi có đủ căn cứ đánh giá và tổng trọng số dương, mức đáp ứng Cᵢ = min(nᵢ / 3, 1). Điểm bao phủ bằng 100 × Σ(wᵢ × Cᵢ) / Σwᵢ. Ví dụ, nhu cầu hằng ngày trọng số 3 có hai bộ, nhu cầu đi làm trọng số 1 có ba bộ, các nhu cầu còn lại có trọng số 0. Điểm bằng 100 × (3 × 2/3 + 1 × 1) / 4 = 75%. Hệ thống tính bằng tỷ lệ gốc trước khi làm tròn để trình bày. Thiếu căn cứ hợp lệ hoặc tổng trọng số bằng 0 khiến điểm không xác định.

**Khoảng trống và Wardrobe Multiplier.** Giả sử thiếu lựa chọn giày trung tính cho sinh hoạt hằng ngày. Giày thể thao màu trắng là một ứng viên. Gọi A là tập bộ hợp lệ hiện tại và B là tập sau khi giả định thêm ứng viên trong cùng điều kiện. Số tăng thêm N = |B ∖ A|. Nếu hai bộ mới chỉ khác nhau ở thứ tự liệt kê, kết quả là +1. Chỉ hiển thị +0 khi so sánh hoàn tất và không có bộ mới. Khi tủ thay đổi, phải đánh giá lại hoặc chỉ rõ kết quả cũ. Mở liên kết bên ngoài không làm thay đổi A.

<a id="sec-3-3-7"></a>

### 3.3.7 Product Measurement Data Model

<a id="sec-3-3-7-1"></a>

#### 3.3.7.1 Mô tả BC

Năng lực hỗ trợ này nhận sự kiện tối thiểu cho mục tiêu đo lường [\[7\]](#ref-7). Truy vấn vận hành không lấy bảng đo lường làm nguồn quyết định quyền sở hữu, phản hồi hay lịch sử.

<a id="fig-3-86"></a>

![ERD đề xuất cho bằng chứng đo lường có thời hạn](assets/diagrams/erd-measure.svg)

**Hình 3.86. ERD đề xuất cho bằng chứng đo lường có thời hạn**

<a id="sec-3-3-7-2"></a>

#### 3.3.7.2 Danh sách bảng

<a id="tbl-3-101"></a>

**Bảng 3.101. Các bảng của Product Measurement**

| Bảng | Mục đích |
| --- | --- |
| product_measurement_event | Ghi một tương tác đủ điều kiện. |

<a id="sec-3-3-7-3"></a>

#### 3.3.7.3 Data Dictionary

<a id="tbl-3-102"></a>

**Bảng 3.102. Dữ liệu chính của Product Measurement**

| Bảng | Cột chính | Ghi chú nghiệp vụ |
| --- | --- | --- |
| product_measurement_event | id, subject_ref, event_kind, occurred_at | Mã giả danh vẫn là thông tin có liên kết cá nhân. |

<a id="tbl-3-103"></a>

**Bảng 3.103. Từ điển đề xuất cho product_measurement_event**

| Cột | Kiểu | Cho NULL | Mặc định | Ràng buộc | Ý nghĩa |
| --- | --- | --- | --- | --- | --- |
| id | UUID | Không | — | PK | Mã sự kiện chống lặp |
| subject_ref | UUID | Không | — | Tham chiếu | Mã giả danh theo mục đích |
| event_kind | TEXT | Không | — | CK theo danh sách | Loại tương tác cần đo |
| occurred_at | TIMESTAMPTZ | Không | — | — | Thời điểm xảy ra |
| erase_by | TIMESTAMPTZ | Không | — | CK thời hạn | Hạn bỏ liên kết |

Hạn sau thời điểm phát sinh và không quá 90 ngày. Chỉ mục trên erase_by phục vụ quét hạn. Chỉ mục trên event_kind, occurred_at hỗ trợ tổng hợp theo cửa sổ.

<a id="sec-3-3-7-4"></a>

#### 3.3.7.4 Quan hệ

Một chủ thể có thể phát sinh nhiều tương tác. Hệ thống nhận bằng chứng từ miền phát sinh, loại sự kiện trùng theo mã và không nối ngược sang bảng danh tính.

<a id="sec-3-3-7-5"></a>

#### 3.3.7.5 Ý nghĩa nghiệp vụ

Trước hoặc tại hạn 90 ngày, xóa dữ kiện còn liên kết hoặc tổng hợp và khử định danh. Một lượt mở liên kết phản ánh sự quan tâm đến tư vấn. Không diễn giải chỉ báo này thành doanh số. Không ghi ảnh, nội dung hội thoại, địa chỉ email hoặc thông tin cơ thể vào sự kiện.

<a id="sec-3-4"></a>

## 3.4 Thiết kế giao diện

<a id="sec-3-4-1"></a>

### 3.4.1 Danh sách giao diện

Bốn thẻ Home, Closet, Insight, Profile tổ chức giao diện theo câu hỏi người dùng cần trả lời. Actions mở bảng thao tác nhanh, tuyến dự phòng actions không có nội dung độc lập. Trình điều hướng gốc trong DA2-FE/src/app/_layout.tsx mở nhóm add dưới dạng hộp thoại, còn closet-filters và chat chiếm toàn màn hình. Bên trong mỗi nhóm, thao tác quay lại khôi phục nơi xuất phát [\[30\]](#ref-30).

Bản đồ thứ nhất trình bày các ngả điều hướng chính của Expo Router. Mũi tên liền là chuyển màn hình, đường đứt là mở thành phần trên ngữ cảnh hiện hành. Ký hiệu M đi cùng số để đối chiếu với danh sách. Các hộp hệ thống như cấp quyền chọn ảnh chỉ xuất hiện khi cần.

<a id="fig-3-87"></a>

![Bản đồ điều hướng ứng dụng và các bảng thao tác](assets/diagrams/navigation.svg)

**Hình 3.87. Bản đồ điều hướng ứng dụng và các bảng thao tác**

Từ trang Insight, người dùng có thể đi sâu từ một chỉ báo đến nhóm món, một bộ thử hoặc danh mục. Khi chuyển từ phân tích sang Closet, điều kiện khởi tạo phải phản ánh đúng nhóm vừa chọn.

<a id="fig-3-88"></a>

![Các đường khám phá từ phân tích tủ đến chi tiết ứng viên](assets/diagrams/nav-insight.svg)

**Hình 3.88. Các đường khám phá từ phân tích tủ đến chi tiết ứng viên**

Các bảng dùng ba loại ký hiệu trong phần mô tả. Tuyến ghi đường dẫn logic và tên thành phần đích. Lớp phủ ghi tên thành phần dùng lại. Tương tác nghiệp vụ diễn tả yêu cầu từ ca sử dụng bằng cùng quy ước giao diện. Ký hiệu [id] trong đường dẫn thay cho định danh đang chọn.

<a id="tbl-3-104"></a>

**Bảng 3.104. Giao diện truy cập và điều hướng**

| STT | Tên màn hình | Miêu tả màn hình |
| --- | --- | --- |
| [M01](#screen-m01) | Đăng nhập | Khôi phục quyền vào tủ riêng. Tương tác nghiệp vụ. |
| [M02](#screen-m02) | Đăng ký | Tạo tài khoản có thể đăng nhập. Tương tác nghiệp vụ. |
| [M03](#screen-m03) | Khôi phục mật khẩu | Lấy lại quyền truy cập bằng liên kết dùng một lần. Tương tác nghiệp vụ. |
| [M04](#screen-m04) | Trang chủ | Chọn bộ theo bối cảnh và mở nội dung phối đồ. Tuyến `/` → `HomeScreen`. |
| [M05](#screen-m05) | Thao tác nhanh | Chọn lối vào từ thanh điều hướng. Lớp phủ `QuickActionsOverlay`. |

<a id="tbl-3-105"></a>

**Bảng 3.105. Giao diện tra cứu và quản lý món**

| STT | Tên màn hình | Miêu tả màn hình |
| --- | --- | --- |
| [M06](#screen-m06) | Tủ đồ | Tìm trong các món thuộc tài khoản hiện tại. Tuyến `/closet` → `ClosetScreen`. |
| [M07](#screen-m07) | Điều kiện lọc | Thu hẹp danh sách theo nhiều nhóm điều kiện. Tuyến `/closet-filters` → `ClosetFiltersScreen`. |
| [M08](#screen-m08) | Chọn màu | Tìm màu nhanh khi lọc hoặc hiệu chỉnh. Tuyến `/closet-filters/colors` → `ClosetFilterColorsScreen`. |
| [M09](#screen-m09) | Chi tiết trang phục | Xem một món và các bộ liên quan. Tuyến `/item/[id]` → `ItemDetailScreen`. |
| [M10](#screen-m10) | Sửa hồ sơ món | Hiệu chỉnh toàn bộ hoặc một thuộc tính có kiểm soát. Lớp phủ `EditAttributesSheet`. |
| [M11](#screen-m11) | Gỡ trang phục | Ngăn gỡ nhầm món đang xem. Lớp phủ `DeleteConfirmDialog`. |

<a id="tbl-3-106"></a>

**Bảng 3.106. Giao diện số hóa và nhập danh mục**

| STT | Tên màn hình | Miêu tả màn hình |
| --- | --- | --- |
| [M12](#screen-m12) | Chọn cách thêm | Phân biệt thêm bằng ảnh, chọn nhiều ảnh và tham khảo danh mục. Lớp phủ `AddMethodSheet`. |
| [M13](#screen-m13) | Xác nhận món riêng | Cho người dùng quyết định nội dung hồ sơ trước khi lưu. Tương tác nghiệp vụ. |
| [M14](#screen-m14) | Hàng đợi ảnh | Theo dõi trạng thái của từng ảnh đã chọn. Tuyến `/add/processing` → `ProcessingScreen`. |
| [M15](#screen-m15) | Duyệt từng mục nhập | Kiểm tra các chi tiết của mục được chọn trong lô. Lớp phủ `ProcessingGarmentInspector`. |
| [M16](#screen-m16) | Tìm trong danh mục | Chọn nguồn tham khảo độc lập với tủ riêng. Tuyến `/add/catalog` → `CatalogSearchScreen`. |
| [M17](#screen-m17) | Xem trước mặt hàng | Xác định mặt hàng và kiểm tra thuộc tính trước khi đưa vào tủ. Tuyến `/add/catalog-preview/[id]` → `CatalogPreviewScreen`. |

<a id="tbl-3-107"></a>

**Bảng 3.107. Giao diện phối đồ, cảm hứng và tư vấn**

| STT | Tên màn hình | Miêu tả màn hình |
| --- | --- | --- |
| [M18](#screen-m18) | Duyệt bộ phối | Xem trọn bộ, nguồn và từng thành phần. Tuyến `/outfit/[id]` → `OutfitFeedScreen`. |
| [M19](#screen-m19) | Đổi một món theo dịp | Tìm phương án thay thế mà vẫn giữ bối cảnh và phần còn lại của bộ. Tương tác nghiệp vụ. |
| [M20](#screen-m20) | Tạo bộ trên hình mẫu | Sắp xếp các món riêng hoặc tinh chỉnh ý tưởng đã sao chép. Tuyến `/outfit/create` → `CreateOutfitScreen`. |
| [M21](#screen-m21) | Chọn món và sắp lớp | Bổ sung món vào vùng được chọn trong trình tạo bộ. Lớp phủ `ZonePickerSheet`. |
| [M22](#screen-m22) | Lưu bộ và xác nhận mặc | Phân tách lưu ý tưởng và khai báo đã mặc. Tuyến `/outfit/save` → `SaveOutfitScreen`. |
| [M23](#screen-m23) | Xác nhận chia sẻ | Giới hạn phạm vi của một lần công bố. Tương tác nghiệp vụ. |
| [M24](#screen-m24) | Lưu và sao chép cảm hứng | Chọn giữa đánh dấu bài và tạo bản phối riêng. Tương tác nghiệp vụ. |
| [M25](#screen-m25) | Trợ lý phối đồ | Trao đổi với trợ lý trong một mạch hội thoại. Tuyến `/chat` → `ChatScreen`. |
| [M26](#screen-m26) | Xem thử bộ | Quan sát hình dung tổng thể trên người mẫu chung. Tuyến `/try-on/[id]` → `TryOnScreen`. |

<a id="tbl-3-108"></a>

**Bảng 3.108. Giao diện hồ sơ và nhật ký**

| STT | Tên màn hình | Miêu tả màn hình |
| --- | --- | --- |
| [M27](#screen-m27) | Hồ sơ và lịch sử | Đọc hoạt động cá nhân và truy cập cài đặt. Tuyến `/profile` → `ProfileScreen`. |
| [M28](#screen-m28) | Cài đặt | Chọn thông tin cá nhân hóa và tùy chọn thời tiết. Tuyến `/settings` → `SettingsScreen`. |
| [M29](#screen-m29) | Phong cách và nhu cầu | Khai báo phong cách và mức quan trọng của từng nhu cầu. Tương tác nghiệp vụ. |
| [M30](#screen-m30) | Vị trí và thời tiết | Quyết định nguồn vị trí cho gợi ý thời tiết. Tương tác nghiệp vụ. |
| [M31](#screen-m31) | Sửa lần mặc | Xem lại và hiệu chỉnh đúng sự kiện trong ngày gốc. Tương tác nghiệp vụ. |
| [M32](#screen-m32) | Kết thúc phiên | Bảo vệ nội dung khi đổi người sử dụng thiết bị. Tương tác nghiệp vụ. |

<a id="tbl-3-109"></a>

**Bảng 3.109. Giao diện phân tích tủ đồ**

| STT | Tên màn hình | Miêu tả màn hình |
| --- | --- | --- |
| [M33](#screen-m33) | Tổng hợp phân tích | Đi từ chỉ báo tủ đồ đến các nhóm nguyên nhân. Tuyến `/insights` → `InsightsScreen`. |
| [M34](#screen-m34) | Giải thích chỉ báo | Đọc ý nghĩa của các chỉ báo trước khi so sánh. Lớp phủ `AboutInsightSheet`. |
| [M35](#screen-m35) | Độ bao phủ | Phân biệt mức đáp ứng nhu cầu và gợi ý khám phá các nhóm món. Tuyến `/insights/capsule` → `CapsuleCoverageScreen`. |
| [M36](#screen-m36) | Tỷ lệ món được sử dụng | Xem phần tủ có ghi mặc trong 30 ngày. Tuyến `/insights/active-closet` → `ActiveClosetScreen`. |
| [M37](#screen-m37) | Ước lượng giá trị mặc lại | Diễn giải giá trị tham khảo của các lần tái sử dụng. Tuyến `/insights/rewear-savings` → `RewearSavingsScreen`. |
| [M38](#screen-m38) | Khả năng phối hợp | Xem mức linh hoạt của các món trong nhiều bộ. Tuyến `/insights/mix-and-match` → `MixAndMatchScreen`. |
| [M39](#screen-m39) | Cơ cấu phong cách | So sánh phân bố phong cách trong tủ. Tuyến `/insights/style-mix` → `StyleMixScreen`. |

<a id="tbl-3-110"></a>

**Bảng 3.110. Giao diện khám phá, mua sắm và khôi phục điều hướng**

| STT | Tên màn hình | Miêu tả màn hình |
| --- | --- | --- |
| [M40](#screen-m40) | Mức luân phiên | Xác định khi số lần mặc tập trung vào ít món. Tuyến `/insights/rotation-balance` → `RotationBalanceScreen`. |
| [M41](#screen-m41) | Món được phối nhiều | Tìm món được kết hợp thường xuyên. Tuyến `/insights/most-paired` → `MostPairedScreen`. |
| [M42](#screen-m42) | Món có thể mặc lại | Tìm những món ít xuất hiện trong ghi chép gần đây. Tuyến `/insights/ready-to-wear` → `ReadyToWearScreen`. |
| [M43](#screen-m43) | Đặc trưng tủ đồ | Khám phá đặc điểm màu và thành phần tủ. Tuyến `/insights/wardrobe-dna` → `WardrobeDnaScreen`. |
| [M44](#screen-m44) | Gợi ý bổ sung | So sánh công dụng của các ứng viên trước khi chọn. Tuyến `/insights/add-next` → `AddNextScreen`. |
| [M45](#screen-m45) | Chi tiết khoảng trống | Đối chiếu gợi ý với các bộ hiện có và bộ mới. Tuyến `/insights/gap/[id]` → `GapDetailScreen`. |
| [M46](#screen-m46) | Điều hướng mua sắm | Chủ động rời ứng dụng khi có điểm đến thích hợp. Tương tác nghiệp vụ. |
| [M47](#screen-m47) | Đường dẫn không hợp lệ | Khôi phục điều hướng khi không tìm thấy trang. Tuyến `/+not-found` → `NotFoundScreen`. |

<a id="sec-3-4-2"></a>

### 3.4.2 Chi tiết giao diện

Các minh họa dựng theo bố cục điện thoại, màu xanh chủ đạo, nền sáng, thẻ bo góc và ảnh trang phục trong bộ thiết kế CapsuleAI [\[30\]](#ref-30). Nội dung ví dụ giúp phân biệt các trạng thái. Các con số minh họa không phải kết quả thực nghiệm. Tên điều khiển giữ ngôn ngữ hiển thị. Các nhãn hỗ trợ như Body slot hoặc Season thuộc lớp trình bày, không mở rộng tập 13 thuộc tính chuẩn.

Với lưới trang phục, useResponsiveLayout lấy chiều rộng cửa sổ và gọi computeResponsiveLayout. Dưới 768 đơn vị bố cục, lưới có ba cột. Từ 768 đến dưới 1024, lưới có bốn cột. Từ 1024 trở lên, lưới có năm cột. Trên máy tính bảng, các khối nội dung cần căn giữa giới hạn chiều rộng ở 720 đơn vị. Thay đổi hướng thiết bị không làm mất điều kiện tìm kiếm.

Khi nạp dữ liệu, màn hình duy trì chỉ báo cho đến khi nhận kết quả, phân biệt danh sách rỗng với lỗi và cho phép quay lại. Khi thao tác ghi chưa rõ kết quả, phải kiểm tra trạng thái có thẩm quyền trước khi lặp lại. Các mục dưới đây mô tả thêm hành vi riêng của từng màn hình.

<a id="screen-m01"></a>

#### 3.4.2.1 M01 – Đăng nhập

<a id="img-3-01"></a>

![Thiết kế giao diện đăng nhập (M01)](assets/screens/m01.png)

**Ảnh 3.1. Thiết kế giao diện đăng nhập (M01)**

**Mục đích chính**

Khôi phục quyền vào tủ riêng.

**Luồng tham chiếu (Use Case)**

[UC-002](#uc-002), [UC-004](#uc-004).

**Các Control chính**

Email, Password, Sign in, Forgot password?, Create account. Chỉ gửi khi đủ hai trường.

**Màn hình con / Component phụ**

Trường bảo mật, chỉ báo đang gửi và thông báo lỗi chung.

**Mô tả sử dụng và xử lý sự kiện**

Mở ứng dụng kiểm tra hiệu lực phiên. Khi cần xác thực, người dùng nhập email và giữ nguyên mật khẩu. Sai thông tin không tiết lộ trường nào đúng. Sau xác thực, mở Home và nạp dữ liệu của đúng chủ.

<a id="screen-m02"></a>

#### 3.4.2.2 M02 – Đăng ký

<a id="img-3-02"></a>

![Thiết kế giao diện đăng ký (M02)](assets/screens/m02.png)

**Ảnh 3.2. Thiết kế giao diện đăng ký (M02)**

**Mục đích chính**

Tạo tài khoản có thể đăng nhập.

**Luồng tham chiếu (Use Case)**

[UC-001](#uc-001).

**Các Control chính**

Email, Display name, Password, Confirm password, Create account. Tên hiển thị tùy chọn.

**Màn hình con / Component phụ**

Chỉ báo độ dài và lỗi không trùng khớp.

**Mô tả sử dụng và xử lý sự kiện**

Đối chiếu hai lần nhập trước khi gửi. Địa chỉ trùng cần được xử lý trước khi đăng ký lại. Sau khi ghi thành công, chuyển sang đăng nhập. Quay lại trước khi gửi không tạo tài khoản.

<a id="screen-m03"></a>

#### 3.4.2.3 M03 – Khôi phục mật khẩu

<a id="img-3-03"></a>

![Thiết kế giao diện khôi phục mật khẩu (M03)](assets/screens/m03.png)

**Ảnh 3.3. Thiết kế giao diện khôi phục mật khẩu (M03)**

**Mục đích chính**

Lấy lại quyền truy cập bằng liên kết dùng một lần.

**Luồng tham chiếu (Use Case)**

[UC-004](#uc-004).

**Các Control chính**

Email, Send link, New password, Confirm password, Reset password. Nhóm mật khẩu mở khi theo liên kết.

**Màn hình con / Component phụ**

Hai trạng thái của cùng quy trình và vùng thông báo.

**Mô tả sử dụng và xử lý sự kiện**

Yêu cầu hợp lệ nhận thông báo chung. Liên kết quá hạn, đã dùng hoặc bị thay thế cho phép yêu cầu lại. Khi đổi thành công, các phiên cũ hết hiệu lực và giao diện trở về đăng nhập.

<a id="screen-m04"></a>

#### 3.4.2.4 M04 – Trang chủ

<a id="img-3-04"></a>

![Thiết kế giao diện trang chủ (M04)](assets/screens/m04.png)

**Ảnh 3.4. Thiết kế giao diện trang chủ (M04)**

**Mục đích chính**

Chọn bộ theo bối cảnh và mở nội dung phối đồ.

**Luồng tham chiếu (Use Case)**

[UC-011](#uc-011), [UC-012](#uc-012), [UC-013](#uc-013), [UC-014](#uc-014), [UC-024](#uc-024).

**Các Control chính**

Open profile, Today’s outfits và thẻ bộ. Add First Item xuất hiện khi tủ trống.

**Màn hình con / Component phụ**

OutfitPinCard, WeatherStrip, HomeEmptyState và thanh thẻ chính.

**Mô tả sử dụng và xử lý sự kiện**

Trong khi tải hiển thị Loading today’s outfits… Chọn thẻ mở bộ theo mã. No suggestions phân biệt với Your closet is empty. Khi thiếu thời tiết, giữ căn cứ có thật của gợi ý. Chọn ảnh đại diện mở Profile.

<a id="screen-m05"></a>

#### 3.4.2.5 M05 – Thao tác nhanh

<a id="img-3-05"></a>

![Thiết kế giao diện thao tác nhanh (M05)](assets/screens/m05.png)

**Ảnh 3.5. Thiết kế giao diện thao tác nhanh (M05)**

**Mục đích chính**

Chọn lối vào từ thanh điều hướng.

**Luồng tham chiếu (Use Case)**

[UC-007](#uc-007), [UC-011](#uc-011), [UC-027](#uc-027), [UC-029](#uc-029), [UC-031](#uc-031).

**Các Control chính**

Camera, Add, Chat, Create Outfit. Chạm vùng ngoài để đóng.

**Màn hình con / Component phụ**

QuickActionsPanel hiển thị các ô thao tác trên nền mờ.

**Mô tả sử dụng và xử lý sự kiện**

Camera yêu cầu quyền khi cần. Add mở lựa chọn nguồn. Chat và Create Outfit chuyển tới hai màn hình riêng. Đóng bảng trả về đúng thẻ ban đầu.

<a id="screen-m06"></a>

#### 3.4.2.6 M06 – Tủ đồ

<a id="img-3-06"></a>

![Thiết kế giao diện tủ đồ (M06)](assets/screens/m06.png)

**Ảnh 3.6. Thiết kế giao diện tủ đồ (M06)**

**Mục đích chính**

Tìm trong các món thuộc tài khoản hiện tại.

**Luồng tham chiếu (Use Case)**

[UC-007](#uc-007), [UC-008](#uc-008), [UC-009](#uc-009), [UC-010](#uc-010).

**Các Control chính**

Search your closet, Open filters, Add item, Clear. Chọn thẻ món để xem chi tiết.

**Màn hình con / Component phụ**

Ô tìm, các thẻ lọc, lưới ảnh và ClosetEmptyFiltered.

**Mô tả sử dụng và xử lý sự kiện**

Nhập từ khóa kết hợp bộ lọc. Nếu không khớp, No items match those filters cho phép Clear filters. Khi tải lỗi, Try again thử lại cùng điều kiện. Sau khi sửa hoặc gỡ, làm mới lưới và loại trang cũ không còn phù hợp.

<a id="screen-m07"></a>

#### 3.4.2.7 M07 – Điều kiện lọc

<a id="img-3-07"></a>

![Thiết kế giao diện điều kiện lọc (M07)](assets/screens/m07.png)

**Ảnh 3.7. Thiết kế giao diện điều kiện lọc (M07)**

**Mục đích chính**

Thu hẹp danh sách theo nhiều nhóm điều kiện.

**Luồng tham chiếu (Use Case)**

[UC-008](#uc-008).

**Các Control chính**

Filters, Reset all, BODY SLOT, COLOUR, MATERIAL, PATTERN, SEASON, STYLE, SORT BY, Clear all và nút Show kèm số món.

**Màn hình con / Component phụ**

Phần chi tiết áo, quần và đường dẫn xem toàn bộ màu.

**Mô tả sử dụng và xử lý sự kiện**

Chọn nhiều giá trị cùng loại để mở rộng tập khớp. Kết hợp nhóm khác làm hẹp tập. Nhóm chi tiết chỉ áp dụng khi phù hợp loại món. Nhấn Show để quay về danh sách. Clear all bỏ các điều kiện.

<a id="screen-m08"></a>

#### 3.4.2.8 M08 – Chọn màu

<a id="img-3-08"></a>

![Thiết kế giao diện chọn màu (M08)](assets/screens/m08.png)

**Ảnh 3.8. Thiết kế giao diện chọn màu (M08)**

**Mục đích chính**

Tìm màu nhanh khi lọc hoặc hiệu chỉnh.

**Luồng tham chiếu (Use Case)**

[UC-008](#uc-008), [UC-009](#uc-009).

**Các Control chính**

Colours, Search colours, Clear, Done. Tìm kiếm có nút xóa chuỗi.

**Màn hình con / Component phụ**

ColorSwatchGrid và dạng nhúng trong trình sửa thuộc tính.

**Mô tả sử dụng và xử lý sự kiện**

Gõ để giới hạn bảng màu. Clear bỏ phần chọn. Khi lọc, Done kèm số kết quả đưa người dùng về điều kiện. Khi sửa món, chỉ giữ một màu hợp lệ và chờ xác nhận biểu mẫu ngoài.

<a id="screen-m09"></a>

#### 3.4.2.9 M09 – Chi tiết trang phục

<a id="img-3-09"></a>

![Thiết kế giao diện chi tiết trang phục (M09)](assets/screens/m09.png)

**Ảnh 3.9. Thiết kế giao diện chi tiết trang phục (M09)**

**Mục đích chính**

Xem một món và các bộ liên quan.

**Luồng tham chiếu (Use Case)**

[UC-008](#uc-008), [UC-009](#uc-009), [UC-010](#uc-010).

**Các Control chính**

Back, Delete, Edit all và từng dòng trong Attributes.

**Màn hình con / Component phụ**

ItemAttributesCard, Outfits with this item và hộp xác nhận xóa.

**Mô tả sử dụng và xử lý sự kiện**

Khi tải hiện Loading item… Chạm thuộc tính mở bảng sửa, chọn bộ đi tới chi tiết bộ. Nếu mất quyền hoặc mã không còn sử dụng được, Item not found cho phép Go back, không tiếp tục hiển thị ảnh riêng cũ.

<a id="screen-m10"></a>

#### 3.4.2.10 M10 – Sửa hồ sơ món

<a id="img-3-10"></a>

![Thiết kế giao diện sửa hồ sơ món (M10)](assets/screens/m10.png)

**Ảnh 3.10. Thiết kế giao diện sửa hồ sơ món (M10)**

**Mục đích chính**

Hiệu chỉnh toàn bộ hoặc một thuộc tính có kiểm soát.

**Luồng tham chiếu (Use Case)**

[UC-009](#uc-009).

**Các Control chính**

Edit attributes, Cancel, Save, Reset all. BODY SLOT và COLOUR hỗ trợ chọn nhóm và màu phù hợp.

**Màn hình con / Component phụ**

PropertyEditSheet, ColorPickerSheet và ItemDetailEditSections.

**Mô tả sử dụng và xử lý sự kiện**

Mở một dòng để tìm lựa chọn hoặc sửa cả nhóm. Chuyển loại yêu cầu kiểm tra thuộc tính phụ thuộc. Save chỉ ghi khi hợp lệ. Cancel bỏ bản chỉnh. Nếu phiên bản cũ phải tải lại trước khi áp dụng thay đổi.

<a id="screen-m11"></a>

#### 3.4.2.11 M11 – Gỡ trang phục

<a id="img-3-11"></a>

![Thiết kế giao diện gỡ trang phục (M11)](assets/screens/m11.png)

**Ảnh 3.11. Thiết kế giao diện gỡ trang phục (M11)**

**Mục đích chính**

Ngăn gỡ nhầm món đang xem.

**Luồng tham chiếu (Use Case)**

[UC-010](#uc-010).

**Các Control chính**

Delete this item?, Cancel và Delete. Chỉ hành động xác nhận mới gỡ món.

**Màn hình con / Component phụ**

Hộp thoại xác nhận theo nền tảng và thông báo lỗi.

**Mô tả sử dụng và xử lý sự kiện**

Cancel giữ nguyên chi tiết. Sau khi xác nhận thành công, trở lại tủ. Nếu mất phản hồi, kiểm tra lại mục tiêu. Gỡ một món không xóa các lần mặc khác liên quan đến món đó.

<a id="screen-m12"></a>

#### 3.4.2.12 M12 – Chọn cách thêm

<a id="img-3-12"></a>

![Thiết kế giao diện chọn cách thêm (M12)](assets/screens/m12.png)

**Ảnh 3.12. Thiết kế giao diện chọn cách thêm (M12)**

**Mục đích chính**

Phân biệt thêm bằng ảnh, chọn nhiều ảnh và tham khảo danh mục.

**Luồng tham chiếu (Use Case)**

[UC-007](#uc-007), [UC-029](#uc-029), [UC-031](#uc-031).

**Các Control chính**

Add garments, Capture image, Select from photo library, Search the catalog, Cancel.

**Màn hình con / Component phụ**

MethodRow, bộ chọn ảnh hệ thống và hộp xin quyền.

**Mô tả sử dụng và xử lý sự kiện**

Chọn nguồn trước khi mở camera, thư viện hoặc danh mục. Từ chối quyền không làm thay đổi tủ và người dùng có thể chọn đường nhập khác. Hủy đưa về ngữ cảnh gọi bảng.

<a id="screen-m13"></a>

#### 3.4.2.13 M13 – Xác nhận món riêng

<a id="img-3-13"></a>

![Thiết kế giao diện xác nhận món riêng (M13)](assets/screens/m13.png)

**Ảnh 3.13. Thiết kế giao diện xác nhận món riêng (M13)**

**Mục đích chính**

Cho người dùng quyết định nội dung hồ sơ trước khi lưu.

**Luồng tham chiếu (Use Case)**

[UC-007](#uc-007), [UC-009](#uc-009).

**Các Control chính**

Category, Colour, Material, Style, Price, Currency, Save, Cancel. Bắt buộc nhóm và đúng một màu.

**Màn hình con / Component phụ**

Khung ảnh tùy chọn, chọn giá trị theo nhóm và cặp số tiền, tiền tệ.

**Mô tả sử dụng và xử lý sự kiện**

Người dùng thay ảnh đang chờ hoặc nhập tay nếu không có kết quả thích hợp. Sửa dự đoán, kiểm tra giá và xác nhận. Giữ dữ liệu khi gửi lỗi. Gửi lại cùng ý định không tạo bản thứ hai.

<a id="screen-m14"></a>

#### 3.4.2.14 M14 – Hàng đợi ảnh

<a id="img-3-14"></a>

![Thiết kế giao diện hàng đợi ảnh (M14)](assets/screens/m14.png)

**Ảnh 3.14. Thiết kế giao diện hàng đợi ảnh (M14)**

**Mục đích chính**

Theo dõi trạng thái của từng ảnh đã chọn.

**Luồng tham chiếu (Use Case)**

[UC-007](#uc-007), [UC-031](#uc-031).

**Các Control chính**

Processing, Collapse, Done, Retry, View in Closet, Add more garments. Điều khiển phụ thuộc trạng thái từng mục.

**Màn hình con / Component phụ**

ProcessingGarmentRow, ProcessingBottomAccessory, ProcessingGarmentInspector và thông báo OK hoặc View Closet.

**Mô tả sử dụng và xử lý sự kiện**

Thu gọn vẫn giữ lô có thể mở lại. Retry chỉ áp dụng mục lỗi. Khi duyệt, mỗi món phải được xác nhận trước khi tính vào số đã lưu. Chỉ dùng Saved to Closet cho kết quả đã ghi. Mở chi tiết bằng cách chạm đúng hàng.

<a id="screen-m15"></a>

#### 3.4.2.15 M15 – Duyệt từng mục nhập

<a id="img-3-15"></a>

![Thiết kế giao diện duyệt từng mục nhập (M15)](assets/screens/m15.png)

**Ảnh 3.15. Thiết kế giao diện duyệt từng mục nhập (M15)**

**Mục đích chính**

Kiểm tra các chi tiết của mục được chọn trong lô.

**Luồng tham chiếu (Use Case)**

[UC-007](#uc-007), [UC-009](#uc-009), [UC-031](#uc-031).

**Các Control chính**

Detected details, Category, Body slot, Colour, Season, Material, Pattern, Fit, Style, Edit attributes, Done.

**Màn hình con / Component phụ**

Ảnh đã xử lý, chỉ báo Background removed và trạng thái Saved to closet cho mục đã ghi.

**Mô tả sử dụng và xử lý sự kiện**

Kiểm tra dữ liệu hiển thị trước khi chấp nhận từng mục. Nếu cần sửa, mở Edit attributes. Đóng phần xem bằng Done không thay thế sự đồng ý nhập lô. Ảnh hết hạn yêu cầu chọn lại. Mục đã nhận có thể xem trong tủ.

<a id="screen-m16"></a>

#### 3.4.2.16 M16 – Tìm trong danh mục

<a id="img-3-16"></a>

![Thiết kế giao diện tìm trong danh mục (M16)](assets/screens/m16.png)

**Ảnh 3.16. Thiết kế giao diện tìm trong danh mục (M16)**

**Mục đích chính**

Chọn nguồn tham khảo độc lập với tủ riêng.

**Luồng tham chiếu (Use Case)**

[UC-029](#uc-029).

**Các Control chính**

Add item, Search the catalog, Clear search và thẻ kết quả.

**Màn hình con / Component phụ**

Ô nhập với ví dụ white shirt và lưới mặt hàng.

**Mô tả sử dụng và xử lý sự kiện**

Tìm theo từ khóa, xem kết quả rồi chọn một mặt hàng. No matches in the catalog cho phép xóa chuỗi và tìm lại. Lỗi nguồn không cho thêm từ dữ liệu thiếu. Đóng màn hình giữ tủ như cũ.

<a id="screen-m17"></a>

#### 3.4.2.17 M17 – Xem trước mặt hàng

<a id="img-3-17"></a>

![Thiết kế giao diện xem trước mặt hàng (M17)](assets/screens/m17.png)

**Ảnh 3.17. Thiết kế giao diện xem trước mặt hàng (M17)**

**Mục đích chính**

Xác định mặt hàng và kiểm tra thuộc tính trước khi đưa vào tủ.

**Luồng tham chiếu (Use Case)**

[UC-029](#uc-029), [UC-030](#uc-030).

**Các Control chính**

Preview, Back to search results, Add to Closet. Chỉ xác nhận khi mặt hàng hợp lệ.

**Màn hình con / Component phụ**

Nhãn Catalog, ảnh CATALOG IMAGE · CUT OUT và các dòng Category, Colour, Season, Pattern.

**Mô tả sử dụng và xử lý sự kiện**

Trở lại danh sách nếu chọn nhầm. Khi quyết định thêm, kiểm tra các trường bắt buộc và cho bổ sung giá trị thiếu. Sau khi chấp nhận, mở Closet. Mất phản hồi yêu cầu đối soát trước khi gửi lại.

<a id="screen-m18"></a>

#### 3.4.2.18 M18 – Duyệt bộ phối

<a id="img-3-18"></a>

![Thiết kế giao diện duyệt bộ phối (M18)](assets/screens/m18.png)

**Ảnh 3.18. Thiết kế giao diện duyệt bộ phối (M18)**

**Mục đích chính**

Xem trọn bộ, nguồn và từng thành phần.

**Luồng tham chiếu (Use Case)**

[UC-011](#uc-011), [UC-013](#uc-013), [UC-024](#uc-024), [UC-026](#uc-026), [UC-028](#uc-028).

**Các Control chính**

Back, Remix, Follow, Following, Try on me và biểu tượng phản hồi theo nguồn.

**Màn hình con / Component phụ**

OutfitFeedItem và OutfitLookVisual, trang bộ kế tiếp khi vuốt.

**Mô tả sử dụng và xử lý sự kiện**

Chọn món có quyền xem để mở chi tiết. Try on me chuyển tới bản thử của bộ đang xem. Với bài cộng đồng, chỉ cho Like. Đích không khả dụng hiển thị No outfits available hoặc lỗi Couldn’t load outfits kèm Go back.

<a id="screen-m19"></a>

#### 3.4.2.19 M19 – Đổi một món theo dịp

<a id="img-3-19"></a>

![Thiết kế giao diện đổi một món theo dịp (M19)](assets/screens/m19.png)

**Ảnh 3.19. Thiết kế giao diện đổi một món theo dịp (M19)**

**Mục đích chính**

Tìm phương án thay thế mà vẫn giữ bối cảnh và phần còn lại của bộ.

**Luồng tham chiếu (Use Case)**

[UC-011](#uc-011), [UC-012](#uc-012), [UC-013](#uc-013), [UC-014](#uc-014).

**Các Control chính**

Occasion, Shuffle, Like, Dislike, Wear this today →. Chỉ đổi khi đã chọn vị trí.

**Màn hình con / Component phụ**

Thẻ món đang chọn, dải bối cảnh và thông báo không tìm thấy phương án.

**Mô tả sử dụng và xử lý sự kiện**

Chọn giày rồi yêu cầu đổi. Nếu không có đôi khác phù hợp, giữ nguyên bộ. Đổi dịp yêu cầu xét lại bộ. Chỉ xác nhận mặc mới tạo sự kiện. Phản hồi nhắm tới gợi ý đang hiển thị.

<a id="screen-m20"></a>

#### 3.4.2.20 M20 – Tạo bộ trên hình mẫu

<a id="img-3-20"></a>

![Thiết kế giao diện tạo bộ trên hình mẫu (M20)](assets/screens/m20.png)

**Ảnh 3.20. Thiết kế giao diện tạo bộ trên hình mẫu (M20)**

**Mục đích chính**

Sắp xếp các món riêng hoặc tinh chỉnh ý tưởng đã sao chép.

**Luồng tham chiếu (Use Case)**

[UC-011](#uc-011), [UC-026](#uc-026).

**Các Control chính**

Create Outfit, Allow layering, Clear outfit, Shuffle outfit suggestion và Save kèm số món khi có lựa chọn.

**Màn hình con / Component phụ**

MannequinCanvas, MannequinZoneHotspot, ActiveLayerPill và ZonePickerSheet.

**Mô tả sử dụng và xử lý sự kiện**

Chọn vùng cơ thể để mở bộ chọn, sắp lớp và xem lại hình mẫu. Save cần ít nhất một món và mở bước đặt tên. Khi tải tủ lỗi, Retry đọc lại. Lưu bản phối không chứng minh đủ điều kiện ghi mặc.

<a id="screen-m21"></a>

#### 3.4.2.21 M21 – Chọn món và sắp lớp

<a id="img-3-21"></a>

![Thiết kế giao diện chọn món và sắp lớp (M21)](assets/screens/m21.png)

**Ảnh 3.21. Thiết kế giao diện chọn món và sắp lớp (M21)**

**Mục đích chính**

Bổ sung món vào vùng được chọn trong trình tạo bộ.

**Luồng tham chiếu (Use Case)**

[UC-008](#uc-008), [UC-026](#uc-026).

**Các Control chính**

All, Clear, Done, Browse, Layers và các thẻ nhóm. Số lớp phụ thuộc phần đã chọn.

**Màn hình con / Component phụ**

ZoneGarmentCard và danh sách lớp có thể đổi vị trí.

**Mô tả sử dụng và xử lý sự kiện**

Chạm món để thêm hoặc bỏ chọn. Chuyển Layers để kiểm tra thứ tự. Clear xóa lựa chọn của vùng. Khi nhóm rỗng, No garments in this category yet. cho phép chuyển nhóm khác. Done trở lại khung phối.

<a id="screen-m22"></a>

#### 3.4.2.22 M22 – Lưu bộ và xác nhận mặc

<a id="img-3-22"></a>

![Thiết kế giao diện lưu bộ và xác nhận mặc (M22)](assets/screens/m22.png)

**Ảnh 3.22. Thiết kế giao diện lưu bộ và xác nhận mặc (M22)**

**Mục đích chính**

Phân tách lưu ý tưởng và khai báo đã mặc.

**Luồng tham chiếu (Use Case)**

[UC-014](#uc-014), [UC-026](#uc-026).

**Các Control chính**

Outfit title, Occasion, Save Outfit, Save & Wear Today, Back to Studio. Khóa gửi khi đang lưu hoặc không có món.

**Màn hình con / Component phụ**

SaveOutfitPreviewCard, các nút chọn dịp và thông báo lỗi.

**Mô tả sử dụng và xử lý sự kiện**

Có thể chấp nhận tên gợi ý. Save Outfit chỉ lưu bộ. Save & Wear Today còn yêu cầu bộ hợp lệ và xác nhận ý định mặc. Thành công mở bộ theo mã. Nếu No pieces selected yet, quay về trình tạo. Khi lỗi giữ lựa chọn để thử lại.

<a id="screen-m23"></a>

#### 3.4.2.23 M23 – Xác nhận chia sẻ

<a id="img-3-23"></a>

![Thiết kế giao diện xác nhận chia sẻ (M23)](assets/screens/m23.png)

**Ảnh 3.23. Thiết kế giao diện xác nhận chia sẻ (M23)**

**Mục đích chính**

Giới hạn phạm vi của một lần công bố.

**Luồng tham chiếu (Use Case)**

[UC-025](#uc-025).

**Các Control chính**

Audience, Preview, Share, Cancel. Share cần bộ hợp lệ và phạm vi đã chọn.

**Màn hình con / Component phụ**

Bản xem nội dung công khai tách khỏi thông tin cá nhân.

**Mô tả sử dụng và xử lý sự kiện**

Xem lại hình và thông tin tác giả được phép. Cancel giữ bộ riêng. Khi xác nhận, kiểm tra quyền lần cuối. Nếu dữ liệu nguồn thay đổi thì yêu cầu xem lại trước khi gửi.

<a id="screen-m24"></a>

#### 3.4.2.24 M24 – Lưu và sao chép cảm hứng

<a id="img-3-24"></a>

![Thiết kế giao diện lưu và sao chép cảm hứng (M24)](assets/screens/m24.png)

**Ảnh 3.24. Thiết kế giao diện lưu và sao chép cảm hứng (M24)**

**Mục đích chính**

Chọn giữa đánh dấu bài và tạo bản phối riêng.

**Luồng tham chiếu (Use Case)**

[UC-013](#uc-013), [UC-024](#uc-024), [UC-026](#uc-026).

**Các Control chính**

Like, Follow, Save look, Edit. Không có Dislike trên bài cộng đồng.

**Màn hình con / Component phụ**

Thẻ tác giả, phần công bố và bản xem trước bản sao.

**Mô tả sử dụng và xử lý sự kiện**

Save look giữ tham chiếu bài theo quyền. Edit khởi tạo bản nháp riêng từ phần được phép sao chép và đưa vào trình phối. Khi bài mất quyền, dừng đọc. Không tự thêm các món của người đăng vào tủ.

<a id="screen-m25"></a>

#### 3.4.2.25 M25 – Trợ lý phối đồ

<a id="img-3-25"></a>

![Thiết kế giao diện trợ lý phối đồ (M25)](assets/screens/m25.png)

**Ảnh 3.25. Thiết kế giao diện trợ lý phối đồ (M25)**

**Mục đích chính**

Trao đổi với trợ lý trong một mạch hội thoại.

**Luồng tham chiếu (Use Case)**

[UC-007](#uc-007), [UC-013](#uc-013), [UC-027](#uc-027), [UC-028](#uc-028).

**Các Control chính**

AI Stylist, New chat, Ask your stylist…, Attach a photo, Send message, Try again. Chỉ gửi khi có nội dung phù hợp.

**Màn hình con / Component phụ**

Khung nhập tránh bàn phím, câu gợi ý tiếp nối và thẻ bộ theo nguồn.

**Mô tả sử dụng và xử lý sự kiện**

Chọn câu gợi ý hoặc nhập yêu cầu. Nút đính kèm mở lựa chọn thêm ảnh. New chat đặt lại phần soạn và cuộc trao đổi, không tạo danh sách nhiều luồng. Khi lỗi khởi tạo, Try again tải lại. Phản hồi nhắm đúng thẻ gợi ý.

<a id="screen-m26"></a>

#### 3.4.2.26 M26 – Xem thử bộ

<a id="img-3-26"></a>

![Thiết kế giao diện xem thử bộ (M26)](assets/screens/m26.png)

**Ảnh 3.26. Thiết kế giao diện xem thử bộ (M26)**

**Mục đích chính**

Quan sát hình dung tổng thể trên người mẫu chung.

**Luồng tham chiếu (Use Case)**

[UC-028](#uc-028).

**Các Control chính**

Try-On, Back, Go back, Notify Me. Nút thông báo tách biệt với hành động lưu hay ghi mặc.

**Màn hình con / Component phụ**

AvatarPreview và trạng thái Preparing your try-on…

**Mô tả sử dụng và xử lý sự kiện**

Chỉ yêu cầu bản thử cho đúng bộ đã chọn. Khi không tìm được bộ, Outfit not found dẫn trở lại. Nếu đổi lựa chọn trước khi có phản hồi, bỏ kết quả cũ. Hình minh họa không xác nhận kích cỡ hoặc quyền sở hữu.

<a id="screen-m27"></a>

#### 3.4.2.27 M27 – Hồ sơ và lịch sử

<a id="img-3-27"></a>

![Thiết kế giao diện hồ sơ và lịch sử (M27)](assets/screens/m27.png)

**Ảnh 3.27. Thiết kế giao diện hồ sơ và lịch sử (M27)**

**Mục đích chính**

Đọc hoạt động cá nhân và truy cập cài đặt.

**Luồng tham chiếu (Use Case)**

[UC-005](#uc-005), [UC-015](#uc-015), [UC-018](#uc-018).

**Các Control chính**

Items, Outfits worn, Day streak, Preferences, History kèm số mục, Open settings.

**Màn hình con / Component phụ**

ProfileHeader, HistoryGrid, HistoryEmptyState.

**Mô tả sử dụng và xử lý sự kiện**

Kéo để tải lại khi có lỗi. Nếu chưa có lần mặc, No outfits logged yet và See Today’s Suggestions dẫn về gợi ý. Chọn một sự kiện để xem theo ngày gốc. Biểu tượng cài đặt mở Settings.

<a id="screen-m28"></a>

#### 3.4.2.28 M28 – Cài đặt

<a id="img-3-28"></a>

![Thiết kế giao diện cài đặt (M28)](assets/screens/m28.png)

**Ảnh 3.28. Thiết kế giao diện cài đặt (M28)**

**Mục đích chính**

Chọn thông tin cá nhân hóa và tùy chọn thời tiết.

**Luồng tham chiếu (Use Case)**

[UC-005](#uc-005), [UC-006](#uc-006).

**Các Control chính**

Settings, Style preferences, Location, Temperature unit, Weather-aware suggestions và Version.

**Màn hình con / Component phụ**

ListRow, nút chuyển trạng thái và các nhóm Preferences, App, About.

**Mô tả sử dụng và xử lý sự kiện**

Chọn hàng để thay giá trị. Đổi đơn vị chỉ đổi cách hiển thị. Khi tắt gợi ý phụ thuộc thời tiết, không coi việc thiếu dữ liệu là điều kiện bất lợi. Kéo tải lại sau lỗi, Back trở về hồ sơ.

<a id="screen-m29"></a>

#### 3.4.2.29 M29 – Phong cách và nhu cầu

<a id="img-3-29"></a>

![Thiết kế giao diện phong cách và nhu cầu (M29)](assets/screens/m29.png)

**Ảnh 3.29. Thiết kế giao diện phong cách và nhu cầu (M29)**

**Mục đích chính**

Khai báo phong cách và mức quan trọng của từng nhu cầu.

**Luồng tham chiếu (Use Case)**

[UC-005](#uc-005).

**Các Control chính**

Style preferences, Common needs, các mức 0–3 và Save. Cho phép bỏ qua trường tự nguyện.

**Màn hình con / Component phụ**

Bộ chọn nhiều phong cách, thang ưu tiên và nhóm thuộc tính cá nhân.

**Mô tả sử dụng và xử lý sự kiện**

Chọn ưu tiên khác nhau cho đi làm và đi chơi. Bỏ qua giữ nguyên trường hiện có, xóa cần thao tác riêng. Kiểm tra phiên bản khi xác nhận. Nếu xung đột, tải lại để so sánh trước khi sửa.

<a id="screen-m30"></a>

#### 3.4.2.30 M30 – Vị trí và thời tiết

<a id="img-3-30"></a>

![Thiết kế giao diện vị trí và thời tiết (M30)](assets/screens/m30.png)

**Ảnh 3.30. Thiết kế giao diện vị trí và thời tiết (M30)**

**Mục đích chính**

Quyết định nguồn vị trí cho gợi ý thời tiết.

**Luồng tham chiếu (Use Case)**

[UC-006](#uc-006).

**Các Control chính**

Location, Use device location, Search city, Save, Clear. Chỉ lưu lựa chọn hợp lệ.

**Màn hình con / Component phụ**

Hộp quyền của thiết bị, nhãn thành phố và thẻ thời tiết có thời điểm.

**Mô tả sử dụng và xử lý sự kiện**

Xin quyền khi chọn thiết bị. Nếu bị từ chối, tìm thành phố hoặc bỏ qua. Sau khi xác nhận, giữ lựa chọn dù nguồn thời tiết không trả lời. Khi xóa vị trí, bỏ căn cứ cũ.

<a id="screen-m31"></a>

#### 3.4.2.31 M31 – Sửa lần mặc

<a id="img-3-31"></a>

![Thiết kế giao diện sửa lần mặc (M31)](assets/screens/m31.png)

**Ảnh 3.31. Thiết kế giao diện sửa lần mặc (M31)**

**Mục đích chính**

Xem lại và hiệu chỉnh đúng sự kiện trong ngày gốc.

**Luồng tham chiếu (Use Case)**

[UC-015](#uc-015), [UC-016](#uc-016), [UC-017](#uc-017).

**Các Control chính**

Wear history, Time, Occasion, Save changes, Remove. Không cho đổi ngày gốc hoặc ghi giờ tương lai.

**Màn hình con / Component phụ**

Bộ chọn giờ, danh sách món và hộp xác nhận gỡ.

**Mô tả sử dụng và xử lý sự kiện**

Chọn đúng lần khi có nhiều sự kiện cùng ngày. Sửa giờ, dịp hoặc thành phần hợp lệ. Khi xung đột, đọc lại sự kiện. Xác nhận Remove chỉ tác động lần đã chọn. Hủy giữ nguyên lịch và thống kê.

<a id="screen-m32"></a>

#### 3.4.2.32 M32 – Kết thúc phiên

<a id="img-3-32"></a>

![Thiết kế giao diện kết thúc phiên (M32)](assets/screens/m32.png)

**Ảnh 3.32. Thiết kế giao diện kết thúc phiên (M32)**

**Mục đích chính**

Bảo vệ nội dung khi đổi người sử dụng thiết bị.

**Luồng tham chiếu (Use Case)**

[UC-003](#uc-003).

**Các Control chính**

Sign out, Cancel và xác nhận tài khoản hiện hành.

**Màn hình con / Component phụ**

Hộp xác nhận và trạng thái chờ thu hồi.

**Mô tả sử dụng và xử lý sự kiện**

Hủy giữ phiên đang dùng. Khi đăng xuất, che dữ liệu riêng và giải phóng phần lưu tạm theo tài khoản. Nếu mất mạng, không thông báo đã thu hồi khi chưa có kết quả. Sau khi kết thúc, hiển thị đăng nhập.

<a id="screen-m33"></a>

#### 3.4.2.33 M33 – Tổng hợp phân tích

<a id="img-3-33"></a>

![Thiết kế giao diện tổng hợp phân tích (M33)](assets/screens/m33.png)

**Ảnh 3.33. Thiết kế giao diện tổng hợp phân tích (M33)**

**Mục đích chính**

Đi từ chỉ báo tủ đồ đến các nhóm nguyên nhân.

**Luồng tham chiếu (Use Case)**

[UC-018](#uc-018), [UC-019](#uc-019), [UC-020](#uc-020), [UC-021](#uc-021).

**Các Control chính**

Insight, About Insight scoring, Capsule Coverage, Active Closet, Rewear Savings, Mix & Match, Style Mix, Details, See all.

**Màn hình con / Component phụ**

Thẻ bao phủ, lưới chỉ số, Rotation Balance, Most paired, Wardrobe DNA và nhóm gợi ý.

**Mô tả sử dụng và xử lý sự kiện**

Khi Analyzing your wardrobe… kết thúc, mở từng thẻ để xem căn cứ. Nếu thiếu dữ liệu, Build your capsule baseline cung cấp Browse starter catalog. Chỉ báo sử dụng và khả năng phối được trình bày riêng.

<a id="screen-m34"></a>

#### 3.4.2.34 M34 – Giải thích chỉ báo

<a id="img-3-34"></a>

![Thiết kế giao diện giải thích chỉ báo (M34)](assets/screens/m34.png)

**Ảnh 3.34. Thiết kế giao diện giải thích chỉ báo (M34)**

**Mục đích chính**

Đọc ý nghĩa của các chỉ báo trước khi so sánh.

**Luồng tham chiếu (Use Case)**

[UC-018](#uc-018), [UC-019](#uc-019).

**Các Control chính**

About Insight và Done. Mở từ biểu tượng thông tin.

**Màn hình con / Component phụ**

Tóm tắt từ trang Insight và bảng trượt.

**Mô tả sử dụng và xử lý sự kiện**

Mở bảng để xem khái niệm và căn cứ hiện hành. Đóng bằng Done trở lại đúng vị trí cuộn. Việc đọc giải thích không thay đổi dữ liệu tủ.

<a id="screen-m35"></a>

#### 3.4.2.35 M35 – Độ bao phủ

<a id="img-3-35"></a>

![Thiết kế giao diện độ bao phủ (M35)](assets/screens/m35.png)

**Ảnh 3.35. Thiết kế giao diện độ bao phủ (M35)**

**Mục đích chính**

Phân biệt mức đáp ứng nhu cầu và gợi ý khám phá các nhóm món.

**Luồng tham chiếu (Use Case)**

[UC-019](#uc-019), [UC-020](#uc-020).

**Các Control chính**

Capsule coverage, All slots, Missing kèm số lượng, Add, Add next và Browse all combinations.

**Màn hình con / Component phụ**

Capsule summary, Body slots, MetricsCapsuleSlotRow và CapsuleCompleteState.

**Mô tả sử dụng và xử lý sự kiện**

Đổi bộ lọc để xem nhóm quan tâm. Chọn nhóm hiện có mở tủ, Add chuyển tới danh mục có điều kiện. Không thiếu vị trí hiển thị không tự chứng minh điểm bao phủ tối đa. Thiếu căn cứ phải giải thích thay vì hiển thị điểm 0.

<a id="screen-m36"></a>

#### 3.4.2.36 M36 – Tỷ lệ món được sử dụng

<a id="img-3-36"></a>

![Thiết kế giao diện tỷ lệ món được sử dụng (M36)](assets/screens/m36.png)

**Ảnh 3.36. Thiết kế giao diện tỷ lệ món được sử dụng (M36)**

**Mục đích chính**

Xem phần tủ có ghi mặc trong 30 ngày.

**Luồng tham chiếu (Use Case)**

[UC-018](#uc-018).

**Các Control chính**

Active Closet, worn in 30d, Idle pieces và Rotation balance.

**Màn hình con / Component phụ**

Thanh tỷ lệ và danh sách món không có ghi nhận trong kỳ.

**Mô tả sử dụng và xử lý sự kiện**

Chạm món để xem chi tiết. Chọn Rotation balance để xem mức tập trung. Khi toàn bộ món có ghi nhận, 100% active closet thay phần danh sách rỗi. Thiếu lịch sử khác với lỗi tải.

<a id="screen-m37"></a>

#### 3.4.2.37 M37 – Ước lượng giá trị mặc lại

<a id="img-3-37"></a>

![Thiết kế giao diện ước lượng giá trị mặc lại (M37)](assets/screens/m37.png)

**Ảnh 3.37. Thiết kế giao diện ước lượng giá trị mặc lại (M37)**

**Mục đích chính**

Diễn giải giá trị tham khảo của các lần tái sử dụng.

**Luồng tham chiếu (Use Case)**

[UC-018](#uc-018).

**Các Control chính**

Rewear Savings, Browse Closet, Profile & history và thẻ món.

**Màn hình con / Component phụ**

Dòng estimated saved vs buying new và Avg. new-item spend avoided per rewear.

**Mô tả sử dụng và xử lý sự kiện**

Mở món đóng góp để xem lịch sử liên quan. Có thể về tủ hoặc hồ sơ. Khi thiếu giá trị tham chiếu, nêu giới hạn. Khoản ước tính không đại diện cho một giao dịch hoặc số tiền đã thực thu.

<a id="screen-m38"></a>

#### 3.4.2.38 M38 – Khả năng phối hợp

<a id="img-3-38"></a>

![Thiết kế giao diện khả năng phối hợp (M38)](assets/screens/m38.png)

**Ảnh 3.38. Thiết kế giao diện khả năng phối hợp (M38)**

**Mục đích chính**

Xem mức linh hoạt của các món trong nhiều bộ.

**Luồng tham chiếu (Use Case)**

[UC-011](#uc-011), [UC-018](#uc-018), [UC-019](#uc-019).

**Các Control chính**

Mix & Match, See all, Today's looks, Build an outfit.

**Màn hình con / Component phụ**

Wardrobe Versatility, Versatility by category và Top paired pieces.

**Mô tả sử dụng và xử lý sự kiện**

So sánh theo nhóm, mở món hoặc xem toàn bộ danh sách. Today's looks trở về gợi ý. Số bộ có thể phối không phải số lần đã mặc. Khi lỗi, giữ đường quay về và nạp lại dữ liệu.

<a id="screen-m39"></a>

#### 3.4.2.39 M39 – Cơ cấu phong cách

<a id="img-3-39"></a>

![Thiết kế giao diện cơ cấu phong cách (M39)](assets/screens/m39.png)

**Ảnh 3.39. Thiết kế giao diện cơ cấu phong cách (M39)**

**Mục đích chính**

So sánh phân bố phong cách trong tủ.

**Luồng tham chiếu (Use Case)**

[UC-005](#uc-005), [UC-008](#uc-008), [UC-018](#uc-018).

**Các Control chính**

Style Mix, Dominant Style, Style breakdown và nút Browse theo mục chọn.

**Màn hình con / Component phụ**

Thẻ phong cách nổi bật và từng hàng MetricsStyleSliceRow.

**Mô tả sử dụng và xử lý sự kiện**

Chọn lát phân bố để cập nhật ngữ cảnh rồi mở Closet theo phong cách. No style mix data yet cung cấp đường đến danh mục. Dữ liệu quan sát không tự sửa phong cách ưa thích.

<a id="screen-m40"></a>

#### 3.4.2.40 M40 – Mức luân phiên

<a id="img-3-40"></a>

![Thiết kế giao diện mức luân phiên (M40)](assets/screens/m40.png)

**Ảnh 3.40. Thiết kế giao diện mức luân phiên (M40)**

**Mục đích chính**

Xác định khi số lần mặc tập trung vào ít món.

**Luồng tham chiếu (Use Case)**

[UC-018](#uc-018).

**Các Control chính**

Rotation balance, Rotation tiers, Show highlights, Ready to re-wear và See all.

**Màn hình con / Component phụ**

Wear distribution, dải mức sử dụng và nhóm món nổi bật.

**Mô tả sử dụng và xử lý sự kiện**

Chọn một mức để lọc món. Xóa lọc trở lại nhóm nổi bật. See all mở danh sách cần xem lại. Dữ liệu rỗng không đồng nghĩa mọi món đều có tần suất như nhau.

<a id="screen-m41"></a>

#### 3.4.2.41 M41 – Món được phối nhiều

<a id="img-3-41"></a>

![Thiết kế giao diện món được phối nhiều (M41)](assets/screens/m41.png)

**Ảnh 3.41. Thiết kế giao diện món được phối nhiều (M41)**

**Mục đích chính**

Tìm món được kết hợp thường xuyên.

**Luồng tham chiếu (Use Case)**

[UC-008](#uc-008), [UC-018](#uc-018).

**Các Control chính**

Most paired, All và thẻ lọc theo nhóm.

**Màn hình con / Component phụ**

Danh sách hình, tên và nhóm của từng món.

**Mô tả sử dụng và xử lý sự kiện**

Đổi thẻ để giới hạn danh sách, chọn dòng để mở chi tiết. Khi No pieces match this filter, quay về All. Khi nguồn lỗi, không thay bằng danh sách rỗng.

<a id="screen-m42"></a>

#### 3.4.2.42 M42 – Món có thể mặc lại

<a id="img-3-42"></a>

![Thiết kế giao diện món có thể mặc lại (M42)](assets/screens/m42.png)

**Ảnh 3.42. Thiết kế giao diện món có thể mặc lại (M42)**

**Mục đích chính**

Tìm những món ít xuất hiện trong ghi chép gần đây.

**Luồng tham chiếu (Use Case)**

[UC-008](#uc-008), [UC-018](#uc-018).

**Các Control chính**

Ready to re-wear, All và thẻ nhóm.

**Màn hình con / Component phụ**

Danh sách món kèm tóm tắt thời gian.

**Mô tả sử dụng và xử lý sự kiện**

Chọn món để xem lại. Khi bộ lọc rỗng, trở về All. Everything is in rotation! biểu thị không còn mục thỏa tiêu chí trên tập đầy đủ. Không suy diễn người dùng chưa từng mặc một món ngoài đời.

<a id="screen-m43"></a>

#### 3.4.2.43 M43 – Đặc trưng tủ đồ

<a id="img-3-43"></a>

![Thiết kế giao diện đặc trưng tủ đồ (M43)](assets/screens/m43.png)

**Ảnh 3.43. Thiết kế giao diện đặc trưng tủ đồ (M43)**

**Mục đích chính**

Khám phá đặc điểm màu và thành phần tủ.

**Luồng tham chiếu (Use Case)**

[UC-008](#uc-008), [UC-018](#uc-018), [UC-019](#uc-019).

**Các Control chính**

Wardrobe DNA, Color palette và nút Explore theo màu chọn.

**Màn hình con / Component phụ**

Your Style Signature, Fabrics & Seasons và Closet composition.

**Mô tả sử dụng và xử lý sự kiện**

Chọn mẫu màu để cập nhật nhóm tương ứng. Nhấn Explore để vào Closet theo điều kiện. Khi thiếu dữ liệu, giữ thông tin có căn cứ, không gán thêm thuộc tính cho món gốc.

<a id="screen-m44"></a>

#### 3.4.2.44 M44 – Gợi ý bổ sung

<a id="img-3-44"></a>

![Thiết kế giao diện gợi ý bổ sung (M44)](assets/screens/m44.png)

**Ảnh 3.44. Thiết kế giao diện gợi ý bổ sung (M44)**

**Mục đích chính**

So sánh công dụng của các ứng viên trước khi chọn.

**Luồng tham chiếu (Use Case)**

[UC-020](#uc-020), [UC-021](#uc-021), [UC-022](#uc-022).

**Các Control chính**

Add next, Preview và các thẻ đề xuất.

**Màn hình con / Component phụ**

Capsule unlock potential và FeaturedGapCard.

**Mô tả sử dụng và xử lý sự kiện**

Chọn thẻ mở khoảng trống tương ứng. Nếu No closet pieces yet, người dùng có thể xem danh mục. Nếu không có thiếu hụt đủ căn cứ, không tạo khuyến nghị mua bắt buộc.

<a id="screen-m45"></a>

#### 3.4.2.45 M45 – Chi tiết khoảng trống

<a id="img-3-45"></a>

![Thiết kế giao diện chi tiết khoảng trống (M45)](assets/screens/m45.png)

**Ảnh 3.45. Thiết kế giao diện chi tiết khoảng trống (M45)**

**Mục đích chính**

Đối chiếu gợi ý với các bộ hiện có và bộ mới.

**Luồng tham chiếu (Use Case)**

[UC-020](#uc-020), [UC-021](#uc-021), [UC-022](#uc-022), [UC-028](#uc-028), [UC-029](#uc-029), [UC-030](#uc-030).

**Các Control chính**

Wardrobe gap, Pairs with your closet, Retry, Try on, Search catalog, Already own.

**Màn hình con / Component phụ**

GapLookPreviewCard, nút lưu quan tâm và trạng thái Capsule updated.

**Mô tả sử dụng và xử lý sự kiện**

Đọc lý do rồi xem các bộ phân biệt. Retry tải lại khi căn cứ thay đổi. Search catalog mang theo tiêu chí. Already own đòi hỏi xác nhận sở hữu trước khi cập nhật. Recommendation not found cho phép quay lại. Thử bộ không tự thêm món.

<a id="screen-m46"></a>

#### 3.4.2.46 M46 – Điều hướng mua sắm

<a id="img-3-46"></a>

![Thiết kế giao diện điều hướng mua sắm (M46)](assets/screens/m46.png)

**Ảnh 3.46. Thiết kế giao diện điều hướng mua sắm (M46)**

**Mục đích chính**

Chủ động rời ứng dụng khi có điểm đến thích hợp.

**Luồng tham chiếu (Use Case)**

[UC-021](#uc-021), [UC-022](#uc-022), [UC-023](#uc-023).

**Các Control chính**

Open link, Cancel. Chỉ cho mở khi có liên kết dùng được.

**Màn hình con / Component phụ**

Thông báo chuyển sang trang ngoài và phần tóm tắt giá trị tăng thêm.

**Mô tả sử dụng và xử lý sự kiện**

Đọc tư vấn, chọn tiếp tục hoặc hủy. Nếu điều hướng thất bại, vẫn giữ thông tin ứng viên. Trở về từ trang ngoài không tự ghi giao dịch, thêm món hoặc ghi mặc.

<a id="screen-m47"></a>

#### 3.4.2.47 M47 – Đường dẫn không hợp lệ

<a id="img-3-47"></a>

![Thiết kế giao diện đường dẫn không hợp lệ (M47)](assets/screens/m47.png)

**Ảnh 3.47. Thiết kế giao diện đường dẫn không hợp lệ (M47)**

**Mục đích chính**

Khôi phục điều hướng khi không tìm thấy trang.

**Luồng tham chiếu (Use Case)**

Khôi phục điều hướng chung, không phát sinh ca sử dụng riêng.

**Các Control chính**

Not found và Go to home screen!

**Màn hình con / Component phụ**

Thông báo This screen doesn't exist.

**Mô tả sử dụng và xử lý sự kiện**

Mở địa chỉ không khớp tuyến sẽ hiển thị lối về trang chủ. Điều hướng lại vẫn phải kiểm tra phiên. Trường hợp này độc lập với lỗi không còn quyền đọc một món trong tuyến hợp lệ.

<a id="sec-4"></a>

# Chương 4. XÂY DỰNG ỨNG DỤNG VÀ KIỂM THỬ CHƯƠNG TRÌNH

<a id="sec-4-1"></a>

## 4.1 Yêu cầu phần cứng và phần mềm

Một lần tải ảnh gây áp lực lên bộ nhớ, băng thông và tài nguyên giải mã, trong khi duyệt tủ phụ thuộc chủ yếu vào đường đọc có phân trang. Vì vậy, nhóm thực hiện tách điều kiện đo trên thiết bị khỏi tiêu chí chọn cấu hình máy chủ [\[7\]](#ref-7), [\[10\]](#ref-10), [\[11\]](#ref-11).

<a id="tbl-4-01"></a>

**Bảng 4.1. Điều kiện vận hành, biên dịch và kiểm chứng**

| Môi trường | Phần cứng và kết nối | Phần mềm và tiêu chí lựa chọn |
| --- | --- | --- |
| Thiết bị người dùng | Điện thoại có kết nối mạng. Camera, thư viện và định vị theo quyền. | Phạm vi sản phẩm từ Android 10 hoặc iOS 15. Không phụ thuộc việc luôn được cấp quyền chụp ảnh. |
| Thiết bị tham chiếu | Android tầm trung từ 6 GB RAM hoặc iPhone 11 trở lên. Wi-Fi ổn định hoặc 4G, tải xuống ≥ 20 Mbps, tải lên ≥ 5 Mbps, thời gian khứ hồi ≤ 100 ms. | Ghi phiên bản hệ điều hành, cấu hình thiết bị, phiên bản ứng dụng và mạng cho mỗi lần đo. Dùng thiết bị thật cho quyền, camera và trình đọc màn hình. |
| Máy chủ ứng dụng | Chọn số lõi, bộ nhớ và giới hạn xử lý ảnh đồng thời theo mức sử dụng cực đại khi kiểm chứng. Tách tải ảnh khỏi nhu cầu phục vụ truy vấn. | Môi trường thực thi Java 21, ảnh container chạy không đặc quyền. Kiểm tra khả năng đọc HEIC, HEIF và mức sử dụng bộ nhớ khi giải mã. |
| Lưu trữ | Dung lượng theo số hồ sơ, chỉ mục, lượt ghi, ảnh và bản sao lưu. Theo dõi độ trễ đĩa và khả năng phục hồi. | PostgreSQL 17 và lịch sử Flyway. Amazon S3 lưu ảnh riêng, không đưa ảnh vào bản sao CSDL. |
| Phụ thuộc ứng dụng | Kết nối ra ngoài có giới hạn chờ, đường truyền có bảo vệ. | Dịch vụ email giao dịch qua SMTP, Open-Meteo và năng lực xử lý hình ảnh qua hợp đồng riêng. Lỗi phụ thuộc có phạm vi ảnh hưởng giới hạn. |
| Máy biên dịch | Đủ bộ nhớ cho tiến trình biên dịch, bộ kiểm thử và container PostgreSQL độc lập. | JDK 21, Maven Wrapper, Docker, bộ công cụ HEIF. Ứng dụng di động dùng Node.js, pnpm và bộ công cụ Expo tương thích các phiên bản khóa. |
| Môi trường kiểm thử | Có thể tạo lại dữ liệu, cô lập tài khoản, kiểm soát thời gian và ngắt kết nối có chủ đích. | JUnit Jupiter, Testcontainers, PostgreSQL và thiết bị kiểm thử riêng. Cố định dữ liệu đầu vào qua các lần so sánh. |

**Đóng gói và phân phối.** Quy trình Backend CI/CD [\[31\]](#ref-31) chạy khi đẩy lên main hoặc khi có yêu cầu hợp nhất hướng tới main hay nhánh phát triển thuộc mẫu được cấu hình. Công việc kiểm chứng dùng Maven Wrapper với clean verify và kiểm tra sự hiện diện của báo cáo bắt buộc. Một tệp JAR thực thi duy nhất được chuyển cho công việc đóng gói. Dockerfile dùng eclipse-temurin:21-jre-noble và chạy bằng định danh không đặc quyền 10001. Ảnh tạo từ JAR này trải qua bước kiểm tra khởi động và các thao tác tối thiểu trong môi trường cô lập.

Chỉ lần đẩy đến main của kho gốc đủ điều kiện công bố lên GHCR. Quy trình đối chiếu định danh ảnh, gắn nhãn theo mã phiên bản nguồn và chỉ dịch chuyển nhãn main theo chiều tiến. Công bố ảnh kết thúc phần tự động hóa này. Việc chọn ảnh cho môi trường vận hành, cung cấp cấu hình bí mật, kiểm tra kết nối, di trú, theo dõi sức khỏe và quyết định quay lui thuộc trách nhiệm vận hành riêng. Gói di động được phân phối theo nền tảng, độc lập với ảnh máy chủ.

**Định cỡ.** Với chính sách 20 ảnh mỗi lô và 15.000.000 byte mỗi ảnh, tổng đầu vào cực đại của một lô mặc định là 300.000.000 byte. Không thể suy ra dung lượng bộ nhớ cần thiết chỉ từ con số này. Ảnh nén nhỏ vẫn có thể chiếm nhiều bộ nhớ khi giải mã. Cần đo bộ nhớ đỉnh, số yêu cầu đang xử lý, độ trễ hàng đợi, kết nối CSDL và tốc độ dọn ảnh hết hạn trong cùng phép thử.

<a id="sec-4-2"></a>

## 4.2 Tổ chức thư mục của dự án

Các cây sau trích những thư mục liên quan trực tiếp đến phạm vi báo cáo. Tên thư mục giữ nguyên để có thể đối chiếu từ một chức năng đến mã nguồn và bộ kiểm chứng của nó.

<a id="sec-4-2-1"></a>

### 4.2.1 Cấu trúc kho dự án

```text
CapsuleAI/
├── .github/workflows/backend-ci.yml
├── backend/
├── DA2-FE/
├── docs/
│   ├── 01-business/
│   ├── 02-product/
│   ├── 03-requirements/
│   ├── 04-architecture/
│   ├── 05-api/openapi.yaml
│   ├── 07-testing/test-strategy.md
│   └── engineering/
├── ops/ci/container-smoke-test.sh
└── compose.yaml
```

Các tài liệu nghiệp vụ xác định ý nghĩa của kết quả. Đặc tả yêu cầu xác định điều kiện và ngoại lệ. Tài liệu kiến trúc xác định miền sở hữu hành vi. Hợp đồng OpenAPI mô tả thông điệp tại biên HTTP. Cấu hình Compose mô tả cách ghép các tiến trình trong môi trường phát triển và kiểm chứng, còn tập lệnh trong ops/ci kiểm tra ảnh đóng gói.

<a id="sec-4-2-2"></a>

### 4.2.2 Cấu trúc ứng dụng máy chủ

```text
backend/
├── Dockerfile
├── pom.xml
├── mvnw
├── mvnw.cmd
└── src/
    ├── main/
    │   ├── java/com/capsuleai/
    │   │   ├── CapsuleAiApplication.java
    │   │   ├── identity/
    │   │   ├── personalcontext/
    │   │   ├── wardrobe/
    │   │   ├── outfitadviceanduse/
    │   │   ├── wardrobeintelligence/
    │   │   └── productmeasurement/
    │   └── resources/db/migration/
    └── test/java/com/capsuleai/
```

CapsuleAiApplication là điểm khởi động. Trong một miền như wardrobe, bộ thích nghi HTTP chuyển tham số thành yêu cầu ứng dụng. Tầng ứng dụng điều phối xác thực điều kiện, quy tắc miền và cổng lưu trữ. Bộ thích nghi JDBC hiện thực truy vấn cho chính miền đó. Cấu hình và tài nguyên di trú được đóng gói riêng với mã Java. Cây test phản ánh các ranh giới cần bảo vệ, kể cả chiều phụ thuộc giữa các gói.

<a id="sec-4-2-3"></a>

### 4.2.3 Cấu trúc ứng dụng di động

```text
DA2-FE/
├── design/
│   ├── final-v2.pen
│   └── garments/
├── package.json
└── src/
    ├── app/
    │   ├── _layout.tsx
    │   ├── (tabs)/
    │   ├── add/
    │   ├── closet-filters/
    │   ├── insights/
    │   ├── item/
    │   ├── outfit/
    │   └── try-on/
    ├── api/client.ts
    ├── components/
    ├── features/
    ├── hooks/
    ├── store/
    ├── types/
    ├── utils/
    └── global.css
```

app xác định cấu trúc điều hướng. features nhóm màn hình, truy vấn và thành phần theo hành trình. components chứa phần tử dùng lại. store giữ trạng thái tương tác, chẳng hạn điều kiện lọc và lựa chọn phối đồ. Các hợp đồng kiểu và kiểm tra dữ liệu ở biên giúp phát hiện phần tử không phù hợp trước khi trình bày.

<a id="sec-4-2-4"></a>

### 4.2.4 Truy vết thao tác tìm trang phục

Xét một người dùng tìm áo trắng trong Closet. Bảng sau đối chiếu hai đầu của cùng yêu cầu nghiệp vụ. Đường dẫn của hàm truy vấn giao diện và tài nguyên HTTP được diễn giải theo đúng vai trò tại từng biên [\[11\]](#ref-11), [\[28\]](#ref-28), [\[30\]](#ref-30).

<a id="tbl-4-02"></a>

**Bảng 4.2. Đường đi của dữ liệu khi tra cứu tủ cá nhân**

| Điểm quan sát | Thành phần | Trách nhiệm và điều kiện kiểm chứng |
| --- | --- | --- |
| Nhập liệu | src/app/(tabs)/closet.tsx → ClosetScreen | Đọc điều kiện từ useAppStore, cập nhật chuỗi tìm và nhóm lọc khi thao tác. |
| Dữ liệu trình bày | use-closet.ts, useClosetItems, filterClosetItems | Tách tập nhận về và các món phù hợp điều kiện trình bày. Không coi lọc ở giao diện là biện pháp phân quyền. |
| Biên dữ liệu di động | closet-api.ts, fetchClosetItems, apiFetch | Yêu cầu /api/closet. parseValidArrayItems và garmentItemSchema kiểm tra các phần tử trước khi dựng thẻ. |
| Biên hợp đồng máy chủ | GET /api/v1/wardrobe/garments, WardrobeGarmentController | Ánh xạ truy vấn, nhóm, màu, giới hạn và con trỏ bằng WardrobeSearchRequest. Chủ đến từ danh tính xác thực. |
| Điều phối | SearchWardrobeService và JdbcWardrobeSearchRepository | Giới hạn theo tài khoản, điều kiện, vị trí trang. Chỉ đọc món hiện hành từ wardrobe.wardrobe_garment và phần mô tả liên quan. |
| Trả kết quả | WardrobeResponse và lưới Closet | Đối chiếu mã, thứ tự, trường tùy chọn, con trỏ và trạng thái rỗng. Chọn món mở /item/[id]. |

Để kiểm chứng liên thông, cần theo dõi cùng một truy vấn ở hai biên, đối chiếu cách chuyển điều kiện tìm và cách ghép các trang trả về. Nếu chỉ lọc trang đầu trên thiết bị, một món phù hợp ở trang sau có thể bị bỏ sót. Một kiểm thử tích hợp phải đặt chính món đích sau ranh giới trang và thêm một món trùng mô tả của tài khoản khác.

<a id="sec-4-3"></a>

## 4.3 Kiểm thử chương trình

<a id="sec-4-3-1"></a>

### 4.3.1 Testing Strategy

<a id="sec-4-3-1-1"></a>

#### 4.3.1.1 Testing Pyramid

Kiểm thử đi cùng từng thay đổi nghiệp vụ. Với quy tắc có đầu ra rõ ràng như giới hạn số chữ số của giá hoặc tính duy nhất của một lần ghi mặc, nhóm thực hiện có thể viết trước tình huống thất bại, bổ sung xử lý tối thiểu để thỏa điều kiện rồi cải tiến cấu trúc trong khi giữ nguyên hành vi. Với luồng phụ thuộc thiết bị, kiểm tra tích hợp và thao tác trên màn hình bổ sung cho phép thử quy tắc.

Nguyên tắc lựa chọn là đặt kiểm thử ở mức thấp nhất vẫn quan sát được rủi ro [\[32\]](#ref-32). Tính hợp lệ của một mức giá có thể kiểm tra bằng giá trị đầu vào. Hai yêu cầu đồng thời giành cùng một ảnh lại cần giao dịch thực. Để phát hiện mất lựa chọn khi quay lại từ hộp quyền, phải đi qua giao diện. Bề rộng từng tầng trong hình minh họa phạm vi lựa chọn tương đối.

<a id="fig-4-01"></a>

![Kim tự tháp kiểm thử theo rủi ro của CapsuleAI](assets/diagrams/pyramid.svg)

**Hình 4.1. Kim tự tháp kiểm thử theo rủi ro của CapsuleAI**

<a id="sec-4-3-1-2"></a>

#### 4.3.1.2 Testing Scope

<a id="tbl-4-03"></a>

**Bảng 4.3. Phạm vi của các nhóm kiểm thử**

| Nhóm kiểm thử | Phạm vi | Dấu hiệu sai cần phát hiện |
| --- | --- | --- |
| Đơn vị miền | Giá, từ vựng, phiên, thời gian, số bộ phân biệt | Chấp nhận sai giá trị biên hoặc gán sai ý nghĩa cho số 0. |
| Dịch vụ ứng dụng | Quyền, trạng thái trước khi ghi, kết quả gửi lại | Ghi thêm khi cùng ý định hoặc ghi khi chưa có xác nhận. |
| Tích hợp | HTTP, JDBC, Flyway, PostgreSQL, ảnh, email và thời tiết | Hợp đồng lệch, khóa không đủ, dữ liệu riêng bị lộ hoặc cập nhật dở dang. |
| Kiến trúc | Phụ thuộc gói, lược đồ, truy vấn, FK | Truy cập trực tiếp kho riêng hoặc kết nối sai miền. |
| Giao diện và E2E | Quyền thiết bị, chuyển màn hình, thao tác lặp, tải lại | Mất ngữ cảnh, tự động ghi mặc, nhầm chủ khi đổi tài khoản. |
| Phi chức năng | Độ trễ, tải cạnh tranh, phục hồi, an toàn và khả năng tiếp cận | Kết quả đúng nhưng đến muộn, không thể sử dụng hoặc không thể đối soát. |

<a id="sec-4-3-2"></a>

### 4.3.2 Unit Testing

<a id="sec-4-3-2-1"></a>

#### 4.3.2.1 Framework

JUnit Jupiter tổ chức các tình huống Java. Maven Surefire chạy nhóm kiểm thử đơn vị. Với quy tắc không phụ thuộc hạ tầng, nhóm thực hiện dùng đối tượng miền và mốc thời gian xác định. ArchUnit kiểm tra cấu trúc phụ thuộc lớp. Ở giao diện, các hàm TypeScript lọc, sắp lớp và chuẩn bị dữ liệu lưu được kiểm tra tách khỏi thao tác chạm.

<a id="sec-4-3-2-2"></a>

#### 4.3.2.2 Structure

Một ca kiểm thử chuẩn bị trạng thái gốc, thực hiện đúng hành động cần quan sát và đối chiếu cả giá trị trả về lẫn tác động phải vắng mặt. Với thời hạn, dùng ba điểm ngay trước, đúng tại và ngay sau ranh giới. Với nghiệp vụ chỉnh sửa, cần tách giá trị bị bỏ qua, giá trị được xóa và giá trị được gửi lại không đổi.

<a id="sec-4-3-2-3"></a>

#### 4.3.2.3 Example Tests

<a id="tbl-4-04"></a>

**Bảng 4.4. Các điểm kiểm chứng đơn vị tiêu biểu**

| Tệp kiểm thử | Quy tắc được kiểm tra | Rủi ro nghiệp vụ |
| --- | --- | --- |
| EmailAddressTest.java và PasswordPolicyTest.java | Chuẩn hóa email, kiểm tra độ dài và cách xử lý ký tự. | Vô tình đổi bí mật hoặc tạo định danh trùng. |
| RefreshRotationPolicyTest.java | Quyết định theo tình trạng mã và phiên. | Cấp quyền từ mã cũ. |
| WeatherFreshnessTest.java | Giới hạn tuổi dữ kiện và sai lệch về tương lai. | Hiển thị thời tiết không còn thích hợp. |
| ApprovedGarmentVocabularyTest.java và PurchasePriceTest.java | Phạm vi giá trị hợp lệ và biểu diễn số tiền. | Nhập sai loại món hoặc hiểu sai giá. |
| GarmentAcceptanceTest.java và PhotoUploadTest.java | Điều kiện nhận hồ sơ và vòng đời ảnh. | Gắn ảnh chưa đủ điều kiện hoặc ghi trùng. |
| BulkImportBatchTest.java | Trạng thái lô và hành vi trên từng mục. | Nhận thêm sau khi dừng. |
| closet-filter-matchers.test.ts và layering.test.ts | So khớp điều kiện và thao tác trên lớp trang phục. | Bỏ sót món hoặc đổi nhầm thứ tự. |
| save-outfit.test.ts và route-params.test.ts | Dữ liệu chuẩn bị lưu bộ và tham số chuyển màn hình. | Mở sai đích hoặc truyền sai dữ liệu. |

<a id="sec-4-3-2-4"></a>

#### 4.3.2.4 Coverage

Độ bao phủ kịch bản được đối chiếu bằng quyết định nghiệp vụ, các nhánh và dữ liệu biên trong mục 4.3.6. Một phép tính có thể chạy qua mọi dòng mà vẫn đếm trùng hai hoán vị. Cần kiểm tra tính bất biến khi đổi thứ tự đầu vào. Độ bao phủ dòng và nhánh là phép đo khác, đòi hỏi báo cáo của công cụ đo gắn với đúng bản dựng.

<a id="sec-4-3-3"></a>

### 4.3.3 Integration Testing

Các phép thử tích hợp nối những thành phần mà kiểm thử đơn vị không thể đại diện đầy đủ. Với PostgreSQL, Testcontainers cung cấp một CSDL độc lập. Flyway thiết lập lược đồ trước khi chạy. Maven Failsafe đảm nhiệm nhóm tích hợp. Khi kiểm tra cạnh tranh, cần các giao dịch độc lập và đọc kết quả sau cam kết bằng một phiên khác.

<a id="sec-4-3-3-1"></a>

#### 4.3.3.1 Hợp đồng API, xác thực và phân quyền

<a id="tbl-4-05"></a>

**Bảng 4.5. Kiểm chứng tại biên HTTP và biên danh tính**

| Kiểm thử | Điều kiện trước | Tác động tại biên | Kết quả cần đối chiếu |
| --- | --- | --- | --- |
| IdentityOpenApiContractIT | Có hợp đồng OpenAPI và dữ liệu yêu cầu mẫu. | Đối chiếu thao tác Identity, cấu trúc phản hồi và tình huống lỗi. | Mã trạng thái, trường bắt buộc, kiểu dữ liệu và nội dung lỗi phù hợp hợp đồng. |
| AccessTokenSecurityIT | Có tài nguyên cần đăng nhập. | Gửi yêu cầu thiếu mã hoặc mã không hợp lệ. | Không lộ dữ liệu, không ghi thay đổi từ yêu cầu bị từ chối. |
| SessionAuthorityOutageIT | Mã truy cập còn thời hạn nhưng không xác định được trạng thái phiên. | Gọi thao tác riêng trong thời gian mất nguồn thẩm quyền. | Không cấp quyền chỉ dựa vào nội dung mã. Phân biệt lỗi phụ thuộc với yêu cầu đăng nhập sai. |
| WardrobeAccessAfterPasswordResetIT | Có phiên và món thuộc tài khoản. | Đổi mật khẩu rồi dùng lại quyền truy cập trước đó. | Phiên cũ không đọc được tủ. Chủ đăng nhập lại vẫn thấy đúng dữ liệu. |
| BrowseWardrobeApiIT và GarmentDetailApiIT | Hai chủ có món cùng màu, chỉ một chủ có ảnh. | Tìm theo màu rồi thử mở mã món ngoài phạm vi. | Danh sách và chi tiết không để lộ dữ liệu của chủ khác. |
| LocationContextApiIT | Hồ sơ có vị trí và phiên bản hiện hành. | Gửi thay đổi hợp lệ rồi thử sửa với phiên bản trước. | Vị trí được chấp nhận tồn tại độc lập với kết quả thời tiết, yêu cầu cũ không ghi đè. |

<a id="sec-4-3-3-2"></a>

#### 4.3.3.2 Tích hợp dữ liệu và giao dịch

<a id="tbl-4-06"></a>

**Bảng 4.6. Tình huống kiểm tra ràng buộc, cạnh tranh và khôi phục**

| Điểm kiểm chứng | Dữ liệu ban đầu | Thao tác | Bất biến sau giao dịch |
| --- | --- | --- | --- |
| IdentitySchemaRelocationIT | Trạng thái trước V6 có ba bảng Identity. | Chuyển lược đồ, đọc lại dữ liệu và ràng buộc. | Bảng nằm trong identity, liên kết phiên và mã vẫn hợp lệ. |
| DatabaseSchemaOwnershipIT và PersistenceOwnershipSqlTest | Có cấu trúc sau di trú và câu SQL của các bộ thích nghi. | Đối chiếu lược đồ, bảng, FK và truy vấn với chủ sở hữu. | Không có FK và phép nối xuyên miền. Không truy cập bảng riêng qua tên thay thế. |
| ConcurrentRegistrationIT | Email chuẩn hóa chưa tồn tại. | Hai yêu cầu đăng ký trùng địa chỉ cùng cạnh tranh. | Một tài khoản duy nhất. Không có bản ghi cấp quyền thừa. |
| ConcurrentRefreshIT | Một mã làm mới đang có hiệu lực. | Hai giao dịch tiêu thụ cùng mã. | Không đồng thời tạo hai mã hiện hành. Xử lý hành vi dùng lại theo chính sách phiên. |
| ConcurrentPreferencesIT | Hai thiết bị cùng đọc một phiên bản. | Gửi hai thay đổi khác nhau. | Một thay đổi được chấp nhận, lần ghi cũ không âm thầm ghi đè. |
| ConcurrentGarmentPhotoAttachmentIT | Một món chưa có ảnh, hai ảnh READY. | Gắn hai ảnh vào cùng phiên bản món. | Một liên kết hợp lệ, không gắn chéo chủ hoặc ghi đè ảnh thắng. |
| ConcurrentBulkImportIT | Một mục REVIEWABLE có ảnh hợp lệ. | Cạnh tranh xác nhận hoặc dừng lô. | Mỗi mục sinh tối đa một món, không có ảnh gắn mà thiếu món hoặc mục báo nhận sai. |
| ConcurrentGarmentRemovalIT | Món đang hoạt động và có phiên bản xác định. | Gửi thao tác gỡ cạnh tranh. | Mốc gỡ đầu không bị kéo dài, tác vụ dọn không nhân đôi. |

<a id="sec-4-3-3-3"></a>

#### 4.3.3.3 Phụ thuộc bên ngoài

Với ảnh, cần ba điểm quan sát riêng gồm trạng thái trước tải, sự tồn tại của đối tượng được phép đọc và trạng thái sau dọn. Nếu ảnh đã được ghi nhưng chưa thể gắn, tủ không được xuất hiện món mới. Sau khi hủy, chỉ đóng tác vụ khi xác nhận việc xóa. Với thư, SmtpPasswordResetInstructionSenderIT kiểm tra biên gửi. Việc chấp nhận chuyển thư không đủ chứng minh người nhận đã đọc. Với thời tiết, đối chiếu OpenMeteoResponseTranslatorTest và OpenMeteoWeatherProviderTest với tình huống lưu vị trí để loại phản hồi cũ hoặc dữ kiện sai đơn vị. Không đưa địa chỉ thật, ảnh cá nhân hoặc mã truy cập vào hồ sơ kiểm thử.

<a id="sec-4-3-4"></a>

### 4.3.4 End-to-End Testing

Kiểm thử xuyên suốt (E2E) quan sát thay đổi sau khi ứng dụng đóng rồi mở lại. Mỗi hành trình dùng tài khoản và dữ liệu độc lập. Minh họa giao diện ở mục 3.4 xác định nơi thao tác. Bằng chứng cho một lần chạy phải đi kèm bản dựng, điều kiện thiết bị, chuỗi hành động và trạng thái đọc lại.

<a id="tbl-4-07"></a>

**Bảng 4.7. Hành trình kiểm thử xuyên màn hình**

| Mã | Dữ liệu và màn hình | Thao tác | Kết quả quan sát mong đợi |
| --- | --- | --- | --- |
| E2E-01 | Địa chỉ mới, M02 → M01 → M28 → M30 | Đăng ký, đăng nhập, từ chối định vị và chọn điểm thủ công. | Mở lại thấy đúng vị trí. Khi thời tiết lỗi vẫn truy cập được tủ. |
| E2E-02 | Ảnh áo hợp lệ, M12 → M13 → M06 → M09 | Đổi màu đề xuất, lưu rồi tìm theo màu đã chọn. | Một món mang màu đã duyệt. Chủ khác không đọc được ảnh khi dùng cùng mã. |
| E2E-03 | Ba ảnh, M12 → M14 → M15 → M06 | Xác nhận hai mục, để một ảnh lỗi, gián đoạn phản hồi rồi mở lại lô. | Hai món được giữ đúng một lần. Thử lại mục lỗi không tạo lại hai món kia. |
| E2E-04 | Tủ có nhiều lựa chọn, M04 → M18 → M19 → M27 | Đổi giày, thích bộ rồi mở lịch. Quay lại và xác nhận mặc. | Lần đầu chưa có sự kiện. Sau xác nhận có đúng bộ cuối cùng vào ngày gốc. |
| E2E-05 | Hai lần mặc cùng ngày, M27 → M31 → M36 | Sửa một lần, gỡ lần còn lại, mở lại lịch và phân tích. | Còn một sự kiện đã sửa. Số liệu loại lần đã gỡ. |
| E2E-06 | Nhu cầu có mức đáp ứng thấp, M35 → M44 → M45 → M46 | Kiểm tra tập bộ mới, mở liên kết rồi trở lại. | Số tăng thêm bằng số bộ mới phân biệt. Tủ và lịch không đổi. |
| E2E-07 | Hai tài khoản, M23 → M24 → M20 → M22 | Chia sẻ một bộ, tài khoản khác sao chép và thay một món. | Bản gốc không đổi, tủ người nhận không nhận món của người đăng. |
| E2E-08 | Một câu hỏi có bộ gợi ý, M25 → M26 → M25 | Xem thử rồi trở về hội thoại, mở lại thẻ ban đầu. | Giữ mạch trao đổi, không tự tạo phản hồi hoặc lần mặc. |
| E2E-09 | Danh mục có áo, M16 → M17 → M06 → M10 | Xem, quay lại, mở lại và xác nhận thêm. Sửa hồ sơ riêng. | Chỉ lần xác nhận tạo món. Sửa không thay đổi dữ liệu danh mục. |
| E2E-10 | Hai chủ dùng chung thiết bị, M09 → M32 → M01 → M06 | Đăng xuất, đăng nhập bằng tài khoản khác và quay lại. | Không có dữ liệu tủ, hình ảnh hay phần soạn dở của chủ cũ. |

<a id="sec-4-3-5"></a>

### 4.3.5 Non-functional Testing

Mỗi phép đo hiệu năng dùng điều kiện ở mục 4.1. Thực hiện 5 lượt làm nóng, sau đó đo ít nhất 100 lượt cho từng thao tác. Giữ cả lượt chậm hợp lệ, ghi riêng lỗi và thời gian chờ hết hạn. Sắp xếp thời lượng và lấy phân vị thứ 95 (p95) theo một phương pháp nhất quán. Đơn vị đo, điểm bắt đầu và điểm kết thúc phải giống nhau giữa các lần so sánh [\[7\]](#ref-7), [\[10\]](#ref-10).

<a id="tbl-4-08"></a>

**Bảng 4.8. Phương pháp đánh giá các thuộc tính chất lượng**

| Thuộc tính | Kích thích và phương pháp | Tiêu chí chấp nhận |
| --- | --- | --- |
| Hiệu năng ảnh | Đo từ lúc yêu cầu phân tích được nhận sau khi truyền ảnh xong đến khi có bản xem và dữ liệu cho phép duyệt. | p95 ≤ 5 giây. Thời gian truyền ảnh được theo dõi riêng. |
| Hiệu năng tư vấn | Tủ chuẩn 100 món xác nhận. Đo từ lúc nhận yêu cầu có đủ bối cảnh đến khi có tập kết quả đầy đủ đầu tiên. | p95 < 3 giây. Không dừng đồng hồ ở phản hồi rỗng trung gian. |
| Tính toàn vẹn khi tăng tải | 20 người dùng đã xác thực đồng thời truy cập, cập nhật và gửi lại thao tác. Đọc lại theo chủ và khóa ý định. | Không rò rỉ chéo, sai quyền, hỏng dữ liệu hoặc lặp hành động do cạnh tranh. Các thao tác cốt lõi vẫn sử dụng được. |
| Độ tin cậy | Ngắt sau khi cam kết, gửi lại cùng khóa. Đếm món và sự kiện sau khi kết nối lại. | Một hiệu lực cho một ý định, không mất lần ghi được chấp nhận. |
| Phục hồi | Gây sự cố có thể phục hồi bằng khởi động lại. Bấm giờ đến khi đăng nhập, đọc tủ và đường nghiệp vụ chính dùng được. | Trong 5 phút, dữ liệu đã cam kết còn nguyên. |
| Tính sẵn sàng | Lần lượt ngắt thời tiết, mua sắm và đo lường. Quan sát đường đọc tủ và tư vấn có đủ dữ kiện. | Đường cốt lõi độc lập vẫn hoạt động. Thời tiết có tổng hạn chờ 2 giây. Hỗ trợ ảnh lỗi vẫn cho phép nhập tay. |
| An toàn | Đổi tài khoản, dùng mã phiên bị thu hồi, thử mở ảnh và bài ngoài phạm vi. | Không có lần truy cập trái phép thành công trong tập thử. |
| Đời sống dữ liệu | Kiểm tra ngay sau gỡ, sát hạn và tại hạn. Đối soát đối tượng, dòng dữ liệu và việc tái sử dụng. | Mất hiệu lực ngay. Ảnh và dữ liệu phải xóa trong 30 ngày. Dữ liệu đo lường gắn người dùng tối đa 90 ngày. |
| Khả năng quan sát | Kết nối yêu cầu, thời lượng, kết quả và nguyên nhân lỗi theo mã tương quan. Rà soát nhật ký. | Phân biệt hành động được nhận với thử thất bại. Không lộ mật khẩu, mã, ảnh, câu hỏi riêng và thông tin cơ thể. |
| Khả năng tiếp cận | Thao tác với TalkBack và VoiceOver, phóng chữ đến 200%, kiểm tra không dựa riêng vào màu. | Điều khiển có tên, vai trò, trạng thái. Vùng chạm chính khoảng 48 dp trên Android và 44 pt trên iOS. Thao tác cốt lõi vẫn thực hiện được. |

**Đánh giá tính dễ sử dụng.** Mời tổng cộng ít nhất 5 người đại diện thực hiện sáu nhóm tác vụ gồm đăng ký và đăng nhập, thêm món, nhận gợi ý và đổi vị trí, ghi và sửa hoặc gỡ lần mặc, xem bao phủ và khoảng trống, đánh giá ứng viên và số bộ tăng thêm. Với mỗi tác vụ, chia số người hoàn tất không cần trợ giúp cho số người được giao tác vụ đó. Mục tiêu từng nhóm đạt ít nhất 80%, không còn trở ngại nghiêm trọng chưa xử lý. Điểm trung bình System Usability Scale (SUS) từ 68 là căn cứ bổ trợ. Không dùng điểm trung bình để che khuất một tác vụ có tỷ lệ hoàn tất thấp.

<a id="sec-4-3-6"></a>

### 4.3.6 Kết quả kiểm thử chức năng

**Kịch bản và kết quả mong đợi**

Các bảng dùng hậu tố A cho tình huống chuẩn, E cho ngoại lệ và B cho trường hợp biên hoặc cạnh tranh. Mỗi dòng được đánh giá độc lập trên dữ liệu được khởi tạo lại. Tiền điều kiện mặc định của chức năng riêng là phiên hợp lệ của đúng chủ, trừ khi tình huống chủ động thay đổi quyền. Kết quả mô tả tiêu chí đối chiếu sau hành động [\[6\]](#ref-6), [\[7\]](#ref-7), [\[9\]](#ref-9).

<a id="sec-4-3-6-1"></a>

#### 4.3.6.1 Account & Onboarding

<a id="tbl-4-09"></a>

**Bảng 4.9. Kịch bản và kết quả mong đợi – Account & Onboarding**

| Mã kiểm thử | UC | Điều kiện trước | Đầu vào hoặc thao tác | Kết quả mong đợi |
| --- | --- | --- | --- | --- |
| TC-001-A | [UC-001](#uc-001) | Có địa chỉ email, không cần tên hiển thị. | Nhập email, mật khẩu và xác nhận. Email khả dụng và dữ liệu hợp lệ. | Ghi tài khoản với mật khẩu đã băm. Có thể đăng nhập và thiết lập hồ sơ. |
| TC-001-E | [UC-001](#uc-001) | Địa chỉ email chưa được sử dụng. | Gửi xác nhận mật khẩu khác mật khẩu. | Báo lỗi, không cấp tài khoản hoặc phiên. |
| TC-001-B | [UC-001](#uc-001) | Có địa chỉ email, không cần tên hiển thị. | Đăng ký đồng thời hai email chỉ khác chữ hoa. | Chỉ một tài khoản được tạo. |
| TC-002-A | [UC-002](#uc-002) | Có tài khoản. | Gửi email và mật khẩu. Thông tin xác thực đúng. | Tạo phiên và cấp cặp mã. Thiết bị truy cập đúng tủ cá nhân. |
| TC-002-E | [UC-002](#uc-002) | Có tài khoản. | Gửi email đúng với mật khẩu sai. | Không cấp mã và không tiết lộ tình trạng tài khoản. |
| TC-002-B | [UC-002](#uc-002) | Có tài khoản. | Dùng lại mã làm mới đã luân chuyển. | Thu hồi phiên liên quan và yêu cầu đăng nhập lại. |
| TC-003-A | [UC-003](#uc-003) | Có phiên trên thiết bị. | Chọn đăng xuất tài khoản đang dùng. Xác định được trạng thái phiên. | Thu hồi phiên, che nội dung riêng. Trở về màn hình truy cập tài khoản. |
| TC-003-E | [UC-003](#uc-003) | Đã xác thực trên thiết bị, có thể ngắt kết nối sau khi gửi. | Mất phản hồi khi thu hồi phiên. | Che tủ riêng, chỉ báo thành công sau khi đối soát. |
| TC-003-B | [UC-003](#uc-003) | Có phiên trên thiết bị. | Đăng xuất trên A trong khi B có phiên riêng. | A mất quyền, B tiếp tục dùng phiên hợp lệ. |
| TC-004-A | [UC-004](#uc-004) | Có quyền mở luồng khôi phục. | Yêu cầu hướng dẫn qua email. Liên kết dùng được và dữ liệu đúng. | Đổi mật khẩu, tiêu thụ mã và thu hồi các phiên đang hoạt động. Đăng nhập lại bằng mật khẩu mới. |
| TC-004-E | [UC-004](#uc-004) | Mã khôi phục đã được dùng để đặt lại mật khẩu. | Gửi mã đã tiêu thụ. | Không đổi mật khẩu lần thứ hai. |
| TC-004-B | [UC-004](#uc-004) | Có quyền mở luồng khôi phục. | Dùng liên kết cũ sau khi cấp liên kết mới. | Từ chối liên kết cũ, giữ nguyên thông tin xác thực. |
| TC-005-A | [UC-005](#uc-005) | Có phiên, hồ sơ có thể trống. | Khai báo phong cách, nhu cầu hoặc thông tin cá nhân. Phiên bản và khai báo phù hợp. | Ghi phần thay đổi và giữ phần bỏ qua. Hồ sơ phản ánh khai báo đã duyệt. |
| TC-005-E | [UC-005](#uc-005) | Có phiên, hồ sơ có thể trống. | Gửi mức ưu tiên 4. | Từ chối, giữ nguyên phiên bản và tập nhu cầu. |
| TC-005-B | [UC-005](#uc-005) | Có phiên, hồ sơ có thể trống. | Gửi null cho dáng người và bỏ qua giới tính. | Dáng người vắng mặt, các trường còn lại được giữ. |
| TC-006-A | [UC-006](#uc-006) | Có quyền với hồ sơ, không bắt buộc cho phép định vị. | Chọn vị trí thiết bị hoặc thành phố. Có thời tiết trong hạn chờ. | Gắn dữ kiện với phiên bản vị trí. Hiển thị địa điểm, điều kiện và thời điểm. |
| TC-006-E | [UC-006](#uc-006) | Có quyền với hồ sơ, không bắt buộc cho phép định vị. | Nhà cung cấp không trả kết quả trong 2 giây. | Vị trí vẫn lưu, không khẳng định thời tiết hiện tại. |
| TC-006-B | [UC-006](#uc-006) | Có quyền với hồ sơ, không bắt buộc cho phép định vị. | Đổi vị trí khi phản hồi cũ đang về. | Không gắn dữ kiện cũ với địa điểm mới. |

<a id="sec-4-3-6-2"></a>

#### 4.3.6.2 Digital Wardrobe

<a id="tbl-4-10"></a>

**Bảng 4.10. Kịch bản và kết quả mong đợi – Digital Wardrobe**

| Mã kiểm thử | UC | Điều kiện trước | Đầu vào hoặc thao tác | Kết quả mong đợi |
| --- | --- | --- | --- | --- |
| TC-007-A | [UC-007](#uc-007) | Có quyền thêm vào tủ riêng. | Chụp, chọn ảnh hoặc nhập tay. Đã xác nhận nhóm và đúng một màu. | Ghi món cùng thuộc tính và ảnh nếu có. Món xuất hiện một lần trong tủ. |
| TC-007-E | [UC-007](#uc-007) | Có quyền thêm vào tủ riêng. | Chọn Shoes nhưng gửi đặc điểm cổ áo. | Không tạo món, yêu cầu sửa trường không phù hợp. |
| TC-007-B | [UC-007](#uc-007) | Có quyền thêm vào tủ riêng. | Ảnh cạnh ngắn 511 px rồi nhập tay nhóm và màu. | Từ chối ảnh nhưng lưu được món không ảnh sau xác nhận. |
| TC-008-A | [UC-008](#uc-008) | Có phiên, tủ có thể rỗng. | Mở Closet và chọn điều kiện. Đọc được trang đúng điều kiện. | Trả danh sách và con trỏ kế tiếp. Có thể xem chi tiết rồi trở lại kết quả. |
| TC-008-E | [UC-008](#uc-008) | Hai chủ có tủ riêng. Người gọi biết mã món của chủ khác. | Dùng mã món của tài khoản khác trong yêu cầu chi tiết. | Không trả thông tin hoặc ảnh của chủ khác. |
| TC-008-B | [UC-008](#uc-008) | Có phiên, tủ có thể rỗng. | Tìm ÁO THUN rồi đổi màu với con trỏ cũ. | Khớp bí danh có dấu, từ chối con trỏ khác điều kiện. |
| TC-009-A | [UC-009](#uc-009) | Chủ tài khoản đã đọc phiên bản món. | Mở chi tiết và sửa thuộc tính. Món còn hiện hành và dữ liệu hợp lệ. | Ghi thay đổi theo phiên bản. Chi tiết phản ánh phần đã duyệt. |
| TC-009-E | [UC-009](#uc-009) | Hai thiết bị tải cùng món, thiết bị thứ nhất đã ghi thay đổi. | Gửi thay đổi bằng phiên bản cũ. | Từ chối ghi đè, yêu cầu đọc lại. |
| TC-009-B | [UC-009](#uc-009) | Chủ tài khoản đã đọc phiên bản món. | Hai thiết bị gắn hai ảnh khác nhau vào cùng món trống. | Chỉ nhận một liên kết, không thay ảnh đã gắn. |
| TC-010-A | [UC-010](#uc-010) | Đã đọc món hiện hành và phiên bản. | Chọn gỡ và xác nhận đúng món. Mục tiêu đúng với bản đã duyệt. | Ghi mốc gỡ và công việc dọn dẹp. Loại món khỏi tủ và đánh giá hiện tại. |
| TC-010-E | [UC-010](#uc-010) | Món đã được chỉnh sửa sau lần xem dùng để xác nhận gỡ. | Gỡ bằng phiên bản trước lần sửa gần nhất. | Không gỡ nhầm bản mới và không tạo tác vụ dọn. |
| TC-010-B | [UC-010](#uc-010) | Đã đọc món hiện hành và phiên bản. | Gửi lại sau cam kết bị mất phản hồi. | Không tạo lại món, không đổi mốc xóa và không xóa lần mặc. |

<a id="sec-4-3-6-3"></a>

#### 4.3.6.3 Outfit Recommendation & Personalization

<a id="tbl-4-11"></a>

**Bảng 4.11. Kịch bản và kết quả mong đợi – Outfit Recommendation & Personalization**

| Mã kiểm thử | UC | Điều kiện trước | Đầu vào hoặc thao tác | Kết quả mong đợi |
| --- | --- | --- | --- | --- |
| TC-011-A | [UC-011](#uc-011) | Có quyền đọc tủ và bối cảnh. | Chọn dịp, yêu cầu gợi ý. Có tổ hợp thỏa điều kiện bắt buộc. | Xếp hạng bộ hợp lệ, giải thích lý do. Người dùng xem từng món trong bộ. |
| TC-011-E | [UC-011](#uc-011) | Có quyền đọc tủ và bối cảnh. | Không đủ căn cứ xét tổ hợp. | Thông báo giới hạn, không trình bày bộ sai điều kiện. |
| TC-011-B | [UC-011](#uc-011) | Có quyền đọc tủ và bối cảnh. | Hai bộ hợp lệ và một hoán vị của bộ đầu. | Trả hai bộ, không bù bằng phương án trùng. |
| TC-012-A | [UC-012](#uc-012) | Có bộ hiện tại và bối cảnh còn hiệu lực. | Chọn vị trí và yêu cầu Shuffle. Có món khác tương thích. | Thay đúng vị trí được chọn. Hiển thị bộ mới cùng bối cảnh. |
| TC-012-E | [UC-012](#uc-012) | Có bộ cần đổi giày và một món ở vị trí khác vừa bị gỡ. | Gỡ món cố định ngay trước khi đổi giày. | Không trả bộ chứa món đã gỡ, yêu cầu đánh giá lại. |
| TC-012-B | [UC-012](#uc-012) | Có bộ hiện tại và bối cảnh còn hiệu lực. | Chỉ có chính món đang chọn đáp ứng điều kiện. | Bộ gốc được giữ, không nhận là đã thay. |
| TC-013-A | [UC-013](#uc-013) | Có quyền với đúng đối tượng nguồn. | Chọn Like trên gợi ý hoặc bài chia sẻ. Hành động được phép cho đích. | Đặt trạng thái phản hồi duy nhất. Hiển thị phản hồi đang có hiệu lực. |
| TC-013-E | [UC-013](#uc-013) | Bài đã bị thu hồi sau khi người dùng mở. | Gửi phản hồi cho bài đã mất quyền. | Không phát sinh lựa chọn mới trên bài. |
| TC-013-B | [UC-013](#uc-013) | Có quyền với đúng đối tượng nguồn. | Gửi Dislike cho bài cộng đồng đã Like. | Từ chối yêu cầu và giữ Like trước đó. |
| TC-014-A | [UC-014](#uc-014) | Có bộ hợp lệ gồm các món hiện thuộc tủ. | Chọn Wear this today →. Bộ hợp lệ và thao tác mới. | Ghi thời điểm, múi giờ và bộ. Một lần mặc tự khai được ghi nhận. |
| TC-014-E | [UC-014](#uc-014) | Bản xem trước chứa một món giả định ngoài tủ. | Xác nhận bộ có ứng viên giả định. | Không ghi mặc hoặc tăng số món. |
| TC-014-B | [UC-014](#uc-014) | Có bộ hợp lệ gồm các món hiện thuộc tủ. | Gửi hai lần cùng khóa rồi chủ động báo mặc lại với khóa mới. | Nhật ký có đúng hai sự kiện. |

<a id="sec-4-3-6-4"></a>

#### 4.3.6.4 Wear History

<a id="tbl-4-12"></a>

**Bảng 4.12. Kịch bản và kết quả mong đợi – Wear History**

| Mã kiểm thử | UC | Điều kiện trước | Đầu vào hoặc thao tác | Kết quả mong đợi |
| --- | --- | --- | --- | --- |
| TC-015-A | [UC-015](#uc-015) | Có quyền đối với nhật ký riêng. | Mở lịch và chọn ngày. Có bản ghi còn hiệu lực. | Trình bày từng lần và chi tiết bộ. Đọc được diễn biến đúng ngày. |
| TC-015-E | [UC-015](#uc-015) | Có quyền đối với nhật ký riêng. | Lỗi đọc trang nhật ký. | Thông báo tải lỗi, không báo chưa từng mặc. |
| TC-015-B | [UC-015](#uc-015) | Có quyền đối với nhật ký riêng. | Chuyển thiết bị sang múi giờ khác rồi mở lại lịch. | Ngày gốc và từng lần mặc vẫn giữ nguyên. |
| TC-016-A | [UC-016](#uc-016) | Đã chọn sự kiện của mình còn hiệu lực. | Sửa bộ, dịp hoặc giờ địa phương. Cùng ngày gốc và không ở tương lai. | Cập nhật đúng sự kiện được chọn. Nhật ký và thống kê phản ánh hiệu chỉnh. |
| TC-016-E | [UC-016](#uc-016) | Đã chọn sự kiện của mình còn hiệu lực. | Đặt giờ mới sau thời điểm hiện tại. | Giữ mốc gốc, không cập nhật thống kê. |
| TC-016-B | [UC-016](#uc-016) | Đã chọn sự kiện của mình còn hiệu lực. | Sửa 23 giờ 55 thành 0 giờ 05 ngày kế. | Từ chối thay đổi và không sinh sự kiện mới. |
| TC-017-A | [UC-017](#uc-017) | Đã xác định đúng sự kiện của chủ tài khoản. | Chọn xóa và xác nhận lần mặc. Đúng sự kiện chưa bị thay đổi. | Loại khỏi lịch sử và thống kê. Chỉ sự kiện đã chọn mất hiệu lực. |
| TC-017-E | [UC-017](#uc-017) | Người gọi biết mã lần mặc của tài khoản khác. | Gửi yêu cầu gỡ sự kiện của người khác. | Từ chối và bảo toàn sự kiện. |
| TC-017-B | [UC-017](#uc-017) | Đã xác định đúng sự kiện của chủ tài khoản. | Gỡ một trong hai lần cùng bộ và ngày. | Còn một lần hợp lệ trong lịch và thống kê. |

<a id="sec-4-3-6-5"></a>

#### 4.3.6.5 Wardrobe Intelligence

<a id="tbl-4-13"></a>

**Bảng 4.13. Kịch bản và kết quả mong đợi – Wardrobe Intelligence**

| Mã kiểm thử | UC | Điều kiện trước | Đầu vào hoặc thao tác | Kết quả mong đợi |
| --- | --- | --- | --- | --- |
| TC-018-A | [UC-018](#uc-018) | Có quyền với tủ và lịch sử. | Chọn khoảng xem thống kê. Có bằng chứng sử dụng. | Tính tần suất, lần gần nhất và độ đa dạng. Hiển thị chỉ báo cùng giới hạn ghi chép. |
| TC-018-E | [UC-018](#uc-018) | Có quyền với tủ và lịch sử. | Ngắt nguồn lịch sử khi tổng hợp. | Không hiển thị tần suất bằng 0 thay cho lỗi. |
| TC-018-B | [UC-018](#uc-018) | Có quyền với tủ và lịch sử. | Một món có hai báo cáo, món khác không có báo cáo. | Phân biệt hai lần được báo với việc không có dữ liệu. |
| TC-019-A | [UC-019](#uc-019) | Có quyền đọc tủ và các ưu tiên. | Mở mục Capsule coverage. Có nhu cầu dương và đủ cơ sở tính. | Tổng hợp tỷ lệ theo trọng số. Hiển thị điểm cùng nhu cầu đủ và thiếu. |
| TC-019-E | [UC-019](#uc-019) | Có nhu cầu thường gặp nhưng mọi ưu tiên đều bị loại khỏi tính điểm. | Đặt tất cả ưu tiên bằng 0. | Giải thích chưa đủ cơ sở, không trả điểm số. |
| TC-019-B | [UC-019](#uc-019) | Có quyền đọc tủ và các ưu tiên. | Một nhu cầu mức 3 có hai bộ, một nhu cầu mức 1 có ba bộ. | Điểm bằng 75%, nhu cầu mức 0 không vào mẫu số. |
| TC-020-A | [UC-020](#uc-020) | Có quyền xem căn cứ bao phủ. | Chọn nhu cầu cần phân tích. Có thiếu hụt được chứng minh. | Mô tả công dụng còn thiếu và ví dụ. Biết nhu cầu nào được cải thiện. |
| TC-020-E | [UC-020](#uc-020) | Có quyền xem căn cứ bao phủ. | Đổi nhu cầu khi đang xem phân tích cũ. | Làm mới hoặc báo kết quả cũ trước khi đưa ra tư vấn. |
| TC-020-B | [UC-020](#uc-020) | Có quyền xem căn cứ bao phủ. | Nhu cầu đã có ba bộ phân biệt phù hợp. | Không kết luận thiếu chỉ vì chưa có một sản phẩm cụ thể. |

<a id="sec-4-3-6-6"></a>

#### 4.3.6.6 Strategic Shopping

<a id="tbl-4-14"></a>

**Bảng 4.14. Kịch bản và kết quả mong đợi – Strategic Shopping**

| Mã kiểm thử | UC | Điều kiện trước | Đầu vào hoặc thao tác | Kết quả mong đợi |
| --- | --- | --- | --- | --- |
| TC-021-A | [UC-021](#uc-021) | Có quyền với phân tích tủ hiện tại. | Mở nhóm ứng viên theo nhu cầu. Có ứng viên có ích. | Trình bày lý do và điều kiện sử dụng. Có thể so sánh hoặc bỏ qua. |
| TC-021-E | [UC-021](#uc-021) | Có quyền với phân tích tủ hiện tại. | Mất căn cứ xác định khoảng trống. | Dừng khuyến nghị phụ thuộc kết quả đó. |
| TC-021-B | [UC-021](#uc-021) | Có quyền với phân tích tủ hiện tại. | Ứng viên có lý do nhưng không có giá hoặc URL. | Vẫn xem được lý do và không hiện liên kết giả. |
| TC-022-A | [UC-022](#uc-022) | Ứng viên được xác định từ tư vấn hoặc khoảng trống. | Chọn xem giá trị tăng thêm. Đánh giá hoàn tất trên cùng cơ sở. | Đếm hiệu tập và liệt kê bộ mới. Trình bày Wardrobe Multiplier cùng căn cứ. |
| TC-022-E | [UC-022](#uc-022) | Ứng viên được xác định từ tư vấn hoặc khoảng trống. | Đánh giá bị ngắt sau khi tạo tập gốc. | Không báo +0 hoặc dùng kết quả dở dang. |
| TC-022-B | [UC-022](#uc-022) | Ứng viên được xác định từ tư vấn hoặc khoảng trống. | Tập mở rộng có hai bộ mới và một hoán vị. | Trả +2 cùng hai bản xem phân biệt, tủ không đổi. |
| TC-023-A | [UC-023](#uc-023) | Có gợi ý và đích bên ngoài được phép. | Chủ động chọn mở liên kết. Đích có thể mở. | Chuyển quyền hiển thị sang trang ngoài. Có thể quay lại tư vấn ban đầu. |
| TC-023-E | [UC-023](#uc-023) | Tư vấn có liên kết nhưng đích vừa hết hiệu lực. | Mở đích đã hết hiệu lực. | Thông báo lỗi và giữ bản tư vấn. |
| TC-023-B | [UC-023](#uc-023) | Có gợi ý và đích bên ngoài được phép. | Hủy điều hướng hoặc quay lại từ nhà bán lẻ. | Tư vấn vẫn xem được, không tạo bất kỳ món nào. |

<a id="sec-4-3-6-7"></a>

#### 4.3.6.7 Outfit Inspiration and Assisted Decisions

<a id="tbl-4-15"></a>

**Bảng 4.15. Kịch bản và kết quả mong đợi – Outfit Inspiration and Assisted Decisions**

| Mã kiểm thử | UC | Điều kiện trước | Đầu vào hoặc thao tác | Kết quả mong đợi |
| --- | --- | --- | --- | --- |
| TC-024-A | [UC-024](#uc-024) | Có quyền với nội dung được chia sẻ. | Mở danh sách bài phối đồ. Có nội dung được phép xem. | Hiển thị bộ và tác giả. Người dùng chọn được hành động theo bài. |
| TC-024-E | [UC-024](#uc-024) | Bài còn được phép xem tại lúc khởi tạo yêu cầu. | Thu hồi quyền trong lúc người đọc mở bài. | Không hiển thị nội dung được bảo vệ qua lần đọc mới. |
| TC-024-B | [UC-024](#uc-024) | Có quyền với nội dung được chia sẻ. | Mở bài được phép rồi yêu cầu ảnh gốc riêng của tác giả. | Đọc được phần công bố, không đọc được ảnh gốc. |
| TC-025-A | [UC-025](#uc-025) | Có quyền công bố bộ đã chọn. | Chọn bộ, xem trước nội dung và đối tượng nhận. Người dùng xác nhận đúng bản công bố. | Lưu biểu diễn chia sẻ và người tạo. Đối tượng được phép xem đúng bài. |
| TC-025-E | [UC-025](#uc-025) | Tài khoản chỉ có quyền xem bộ được chọn. | Chọn công bố bộ không có quyền chia sẻ. | Không tạo bản công bố. |
| TC-025-B | [UC-025](#uc-025) | Có quyền công bố bộ đã chọn. | Xác nhận bộ có món liên kết ảnh riêng. | Bài chia sẻ không chứa khóa hoặc đường đọc ảnh riêng. |
| TC-026-A | [UC-026](#uc-026) | Được xem bài nguồn. | Chọn Edit trên ý tưởng đã chia sẻ. Nguồn còn truy cập được. | Tạo bản nháp độc lập cho người xem. Có thể sửa mà không tác động bản gốc. |
| TC-026-E | [UC-026](#uc-026) | Bài có thể xem lúc đầu nhưng quyền sao chép vừa mất. | Thu hồi bài ngay trước khi sao chép. | Không tạo bản nháp từ nội dung mất quyền. |
| TC-026-B | [UC-026](#uc-026) | Được xem bài nguồn. | Thay một món trong bản sao rồi xem bài nguồn. | Bản gốc không đổi và tủ cá nhân không tăng số món. |
| TC-027-A | [UC-027](#uc-027) | Có phiên và quyền với hội thoại của mình. | Nhập câu hỏi hoặc chọn gợi ý tiếp nối. Có phản hồi phù hợp yêu cầu. | Gắn câu trả lời và thẻ với lượt hỏi. Tiếp tục trong cùng một luồng. |
| TC-027-E | [UC-027](#uc-027) | Có phiên và quyền với hội thoại của mình. | Dịch vụ không trả lời lượt hiện tại. | Cho thử lại, không ghép câu trả lời lượt trước. |
| TC-027-B | [UC-027](#uc-027) | Có phiên và quyền với hội thoại của mình. | Đính kèm ảnh rồi hủy khi duyệt món. | Không tạo quyền sở hữu từ ảnh hoặc lời đáp. |
| TC-028-A | [UC-028](#uc-028) | Được phép xem bộ đã chọn. | Chọn Try-On cho bộ cụ thể. Kết quả khớp lựa chọn hiện tại. | Trình bày hình minh họa kèm giới hạn. Xem được bộ trên người mẫu chung. |
| TC-028-E | [UC-028](#uc-028) | Được phép xem bộ đã chọn. | Chọn bộ B khi bản thử A còn đang tải. | Không dùng kết quả trễ của A cho B. |
| TC-028-B | [UC-028](#uc-028) | Được phép xem bộ đã chọn. | Yêu cầu ghi mặc một bộ có món chưa sở hữu. | Không tạo sự kiện. Vẫn cho lưu ý tưởng nếu có quyền. |
| TC-029-A | [UC-029](#uc-029) | Có quyền sử dụng danh mục. | Nhập từ khóa hoặc đổi bộ lọc danh mục. Có kết quả phù hợp. | Trình bày mô tả và hình được phép. Người dùng có thể mở bản xem trước. |
| TC-029-E | [UC-029](#uc-029) | Có quyền sử dụng danh mục. | Ngắt truy vấn khi đang tìm. | Báo lỗi riêng, không hiển thị kết luận không có kết quả. |
| TC-029-B | [UC-029](#uc-029) | Có quyền sử dụng danh mục. | Tìm thấy mặt hàng khi tủ cá nhân rỗng. | Có thể xem nguồn, tủ vẫn rỗng. |
| TC-030-A | [UC-030](#uc-030) | Có mặt hàng tham khảo truy cập được. | Chọn thêm từ bản xem danh mục. Người dùng xác nhận nhóm và một màu. | Ghi hồ sơ riêng cùng dấu nguồn. Có một món thuộc quyền người dùng. |
| TC-030-E | [UC-030](#uc-030) | Mặt hàng bị rút sau khi đã mở bản xem trước. | Xác nhận bản tham khảo bị thu hồi. | Từ chối tạo từ nguồn không hợp lệ, cho chọn lại. |
| TC-030-B | [UC-030](#uc-030) | Có mặt hàng tham khảo truy cập được. | Đổi giá và màu ở danh mục sau khi xác nhận. | Món đã lưu giữ màu được duyệt và giá do người dùng khai. |
| TC-031-A | [UC-031](#uc-031) | Có quyền truy cập ảnh và tủ riêng. | Chọn nhiều ảnh và tạo lô nhận diện được. Mục sẵn sàng và đã được xác nhận. | Ghi món, gắn ảnh và chốt mục cùng giao dịch. Biết kết quả riêng của từng mục. |
| TC-031-E | [UC-031](#uc-031) | Lô đã dừng sau khi nhận thành công một số mục. | Xác nhận mục của lô đã dừng. | Không nhận thêm mục, giữ nguyên các món đã nhận. |
| TC-031-B | [UC-031](#uc-031) | Có quyền truy cập ảnh và tủ riêng. | Ba mục gồm một ảnh lỗi và một phản hồi bị mất sau cam kết. | Hai món hợp lệ được giữ đúng một lần khi đối soát, mục lỗi cho sửa. |

<a id="sec-4-3-7"></a>

### 4.3.7 Đánh giá kiểm thử

Khó khăn lớn nhất khi đánh giá CapsuleAI là một thay đổi có thể đúng trên màn hình hiện tại nhưng sai trong lần sử dụng tiếp theo. Chẳng hạn, khi mạng mất sau lúc ghi mặc, giao diện hiển thị lỗi chưa chứng minh sự kiện bị mất. Kiểm thử đơn vị xác định lại ý định gửi, kiểm thử tích hợp kiểm tra số dòng đã cam kết, còn hành trình E2E kiểm tra lịch sử sau khi mở lại. Cả ba quan sát phải thống nhất.

Đối với dữ liệu riêng, kiểm tra thành công bằng tài khoản đúng mới chứng minh một nửa yêu cầu. Cần kiểm tra chiều từ chối sau khi đổi người dùng, thu hồi phiên, thu hồi bài và gỡ món. Với thời tiết và nguồn thương mại, phép thử quan trọng là khả năng tiếp tục làm việc khi thiếu phụ thuộc. Với bao phủ và tư vấn, cần phân biệt không có bộ sau khi kiểm tra đầy đủ với việc không thể đánh giá.

Bộ 93 kịch bản trong mục 4.3.6 bao quát ba nhóm tình huống cho mỗi ca sử dụng. Con số này mô tả phạm vi đặc tả kiểm thử. Một kết luận nghiệm thu còn cần liên kết giữa phiên bản được chạy, bộ dữ liệu, nhật ký đã lọc thông tin cá nhân và kết quả quan sát thực tế của từng phép thử.

<a id="sec-5"></a>

# Chương 5. KẾT LUẬN VÀ HƯỚNG PHÁT TRIỂN

<a id="sec-5-1"></a>

## 5.1 Kết luận

Đề tài CapsuleAI tổ chức quá trình quản lý tủ đồ quanh những quyết định có thể kiểm chứng của người sử dụng. Một người có thể chụp áo sơ mi, sửa màu và xác nhận thêm vào tủ. Khi cần chọn bộ đi làm, người đó xem các tổ hợp hợp lệ, thay đôi giày cho phù hợp và xác nhận bộ đã mặc. Nếu ghi nhầm giờ, người dùng sửa đúng sự kiện. Lịch sử sau hiệu chỉnh là căn cứ đánh giá mức sử dụng.

Giả sử tủ có nhiều áo nhưng chỉ một số ít bộ thích hợp cho dịp đi làm. Hệ thống phân tích công dụng còn thiếu và cho xem những bộ có thể hình thành nếu bổ sung một đôi giày trung tính. Người dùng có thể nhận ra đôi giày mới chỉ tạo thêm một cách phối hoặc thấy đã đủ lựa chọn. Quyết định không mua vẫn là một kết quả có ích. Lần xem thử và lần mở trang bên ngoài đều không làm tăng số món đang sở hữu.

<a id="tbl-5-01"></a>

**Bảng 5.1. Đối chiếu đóng góp của đề tài với mục tiêu nghiệp vụ**

| Mục tiêu | Cơ chế tạo giá trị | Căn cứ đánh giá |
| --- | --- | --- |
| BG-01 | Ba đường thêm món và khả năng nhập tay cùng quy về dữ liệu đã duyệt. | Đo thời gian đến khi có thể duyệt, thời gian đến khi xác nhận và số trường cần sửa. |
| BG-02 | Loại bộ không hợp lệ trước khi xếp hạng, cho đổi một vị trí mà giữ bối cảnh. | Đối chiếu p95, số bộ phân biệt, khả năng hoàn tất tác vụ và mức công sức tự khai. |
| BG-03 | Sự kiện mặc có thời điểm gốc, cho sửa và gỡ độc lập với phản hồi. | So sánh tỷ lệ món được ghi mặc, số bộ phân biệt và mức lặp lại trên cùng kỳ quan sát. |
| BG-04 | Liên kết nhu cầu ít được đáp ứng với công dụng ứng viên và các bộ tăng thêm. | Đối chiếu số tăng thêm với tập bộ mới và mức người dùng hiểu lý do tư vấn. |

Về kỹ thuật, ranh giới sở hữu giúp tách tài khoản, bối cảnh, hồ sơ món, hành vi mặc và kết quả dẫn xuất trong một ứng dụng máy chủ. Phiên bản, khóa ý định và sự tách biệt giữa giao dịch CSDL với dọn ảnh giải quyết ba nguy cơ khác nhau gồm ghi đè, xử lý lặp và mất dấu trách nhiệm xóa. Giới hạn quan trọng của phân tích là sự phụ thuộc vào độ đầy đủ của tủ và các lần mặc tự khai. Vì vậy, mọi chỉ báo cần gắn với phạm vi dữ liệu quan sát được.

<a id="sec-5-2"></a>

## 5.2 Hướng phát triển

**Lập kế hoạch cho nhiều ngày.** Có thể mở rộng từ lựa chọn theo từng dịp sang chuẩn bị hành lý cho một chuyến đi nhiều ngày. Bài toán mới là giới hạn số món mang theo trong khi vẫn đáp ứng các dịp, thời tiết và thời gian giặt. Có thể đánh giá bằng số món cần mang và số ngày có ít nhất một bộ khả dụng.

**Bảo dưỡng và vòng đời trang phục.** Một hướng khác là quản lý thời điểm giặt, sửa chữa và khoảng thời gian món tạm thời không dùng được. Cần phân biệt trạng thái tạm vắng với gỡ khỏi quyền sở hữu, đồng thời đánh giá xem số gợi ý không thể sử dụng trong thực tế có giảm hay không.

**Theo dõi tác động dài hạn.** Có thể tổ chức nghiên cứu tự nguyện theo nhiều mùa để kiểm tra mối liên hệ giữa quyết định bổ sung và mức khai thác tủ sau đó. Thiết kế nghiên cứu cần có sự đồng thuận riêng, nguyên tắc thu gọn dữ liệu và chỉ báo tổng hợp. Không kéo dài thời gian lưu dữ kiện nhận diện cá nhân chỉ để phục vụ so sánh dài hạn.

<a id="sec-6"></a>

# Chương 6. TÀI LIỆU THAM KHẢO

<a id="ref-1"></a>

\[1\] Nhóm CapsuleAI, “Business Requirements Document,” tài liệu nội bộ dự án CapsuleAI, `docs/01-business/BRD.md`.

<a id="ref-2"></a>

\[2\] Nhóm CapsuleAI, “Product Requirements Document,” tài liệu nội bộ dự án CapsuleAI, `docs/02-product/PRD.md`.

<a id="ref-3"></a>

\[3\] Acloset, “[Your AI-Powered Smart Closet](https://www.acloset.app/),” [Trực tuyến]. Truy cập ngày 27 tháng 12 năm 2026.

<a id="ref-4"></a>

\[4\] Whering, “[Whering](https://whering.co.uk/),” [Trực tuyến]. Truy cập ngày 27 tháng 12 năm 2026.

<a id="ref-5"></a>

\[5\] Stylebook, “[Stylebook Features](https://www.stylebookapp.com/features.html),” [Trực tuyến]. Truy cập ngày 27 tháng 12 năm 2026.

<a id="ref-6"></a>

\[6\] Nhóm CapsuleAI, “Use Case Diagram, đặc tả UC-001 đến UC-031 và sơ đồ hoạt động,” tài liệu nội bộ dự án CapsuleAI, `docs/03-requirements/use-cases/`, `docs/03-requirements/activity-diagrams/`.

<a id="ref-7"></a>

\[7\] Nhóm CapsuleAI, “Software Requirements Specification,” tài liệu nội bộ dự án CapsuleAI, `docs/03-requirements/SRS.md`.

<a id="ref-8"></a>

\[8\] Nhóm CapsuleAI, “Image to Properties Extraction,” tài liệu nội bộ dự án CapsuleAI, `Initial files/Image to Properties Extraction.md`.

<a id="ref-9"></a>

\[9\] Nhóm CapsuleAI, “Business Rules và từ vựng kiểm soát,” tài liệu nội bộ dự án CapsuleAI, `docs/03-requirements/business-rules.md`, `docs/03-requirements/vocabularies/`.

<a id="ref-10"></a>

\[10\] Nhóm CapsuleAI, “Architecturally Significant Requirements và Quality Attribute Analysis,” tài liệu nội bộ dự án CapsuleAI, `docs/04-architecture/ASR.md`, `docs/04-architecture/quality-attribute-analysis.md`.

<a id="ref-11"></a>

\[11\] Nhóm CapsuleAI, “Cấu hình phụ thuộc và mã nguồn ứng dụng,” tài liệu nội bộ dự án CapsuleAI, `backend/pom.xml`, `backend/src/main/`, `DA2-FE/package.json`, `DA2-FE/src/`.

<a id="ref-12"></a>

\[12\] Spring, “[Spring Boot Reference Documentation](https://docs.spring.io/spring-boot/reference/),” [Trực tuyến]. Truy cập ngày 27 tháng 12 năm 2026.

<a id="ref-13"></a>

\[13\] Spring, “[OAuth 2.0 Resource Server JWT, Spring Security Reference](https://docs.spring.io/spring-security/reference/servlet/oauth2/resource-server/jwt.html),” [Trực tuyến]. Truy cập ngày 27 tháng 12 năm 2026.

<a id="ref-14"></a>

\[14\] Spring, “[Using the JDBC Core Classes to Control Basic JDBC Processing and Error Handling](https://docs.spring.io/spring-framework/reference/data-access/jdbc/core.html),” [Trực tuyến]. Truy cập ngày 27 tháng 12 năm 2026.

<a id="ref-15"></a>

\[15\] PostgreSQL Global Development Group, “[Transaction Isolation, PostgreSQL 17 Documentation](https://www.postgresql.org/docs/17/transaction-iso.html),” [Trực tuyến]. Truy cập ngày 27 tháng 12 năm 2026.

<a id="ref-16"></a>

\[16\] Redgate, “[Versioned migrations, Flyway](https://documentation.red-gate.com/flyway/flyway-concepts/migrations/versioned-migrations),” [Trực tuyến]. Truy cập ngày 27 tháng 12 năm 2026.

<a id="ref-17"></a>

\[17\] Amazon Web Services, “[Blocking public access to your Amazon S3 storage](https://docs.aws.amazon.com/AmazonS3/latest/userguide/access-control-block-public-access.html),” [Trực tuyến]. Truy cập ngày 27 tháng 12 năm 2026.

<a id="ref-18"></a>

\[18\] J. Klensin, “[Simple Mail Transfer Protocol, RFC 5321, 2008](https://www.rfc-editor.org/rfc/rfc5321),” [Trực tuyến]. Truy cập ngày 27 tháng 12 năm 2026.

<a id="ref-19"></a>

\[19\] Open-Meteo, “[Weather Forecast API](https://open-meteo.com/en/docs),” [Trực tuyến]. Truy cập ngày 27 tháng 12 năm 2026.

<a id="ref-20"></a>

\[20\] OpenAPI Initiative, “[OpenAPI Specification v3.1.0, 2021](https://spec.openapis.org/oas/v3.1.0.html),” [Trực tuyến]. Truy cập ngày 27 tháng 12 năm 2026.

<a id="ref-21"></a>

\[21\] React Native, “[Core Components and Native Components](https://reactnative.dev/docs/intro-react-native-components),” [Trực tuyến]. Truy cập ngày 27 tháng 12 năm 2026.

<a id="ref-22"></a>

\[22\] Expo, “[Introduction to Expo Router](https://docs.expo.dev/router/introduction/),” [Trực tuyến]. Truy cập ngày 27 tháng 12 năm 2026.

<a id="ref-23"></a>

\[23\] TanStack, “[Query Invalidation, TanStack Query](https://tanstack.com/query/latest/docs/framework/react/guides/query-invalidation),” [Trực tuyến]. Truy cập ngày 27 tháng 12 năm 2026.

<a id="ref-24"></a>

\[24\] GitHub, “[Publishing Docker images](https://docs.github.com/en/actions/tutorials/publish-packages/publish-docker-images),” [Trực tuyến]. Truy cập ngày 27 tháng 12 năm 2026.

<a id="ref-25"></a>

\[25\] Nhóm CapsuleAI, “Architecture Design Document và các khung nhìn kiến trúc,” tài liệu nội bộ dự án CapsuleAI, `docs/04-architecture/ADD.md`, `docs/04-architecture/views/`.

<a id="ref-26"></a>

\[26\] Nhóm CapsuleAI, “Architecture Decision Analysis,” tài liệu nội bộ dự án CapsuleAI, `docs/04-architecture/architecture-decision-analysis.md`.

<a id="ref-27"></a>

\[27\] Nhóm CapsuleAI, “Selected Architecture Decisions,” tài liệu nội bộ dự án CapsuleAI, `docs/04-architecture/selected-architecture-decisions.md`.

<a id="ref-28"></a>

\[28\] Nhóm CapsuleAI, “Hợp đồng OpenAPI của CapsuleAI, phiên bản 0.17.0,” tài liệu nội bộ dự án CapsuleAI, `docs/05-api/openapi.yaml`.

<a id="ref-29"></a>

\[29\] Nhóm CapsuleAI, “Tập lệnh Flyway V1–V15,” tài liệu nội bộ dự án CapsuleAI, `backend/src/main/resources/db/migration/`.

<a id="ref-30"></a>

\[30\] Nhóm CapsuleAI, “Thiết kế, thành phần giao diện và điều hướng ứng dụng di động,” tài liệu nội bộ dự án CapsuleAI, `DA2-FE/DESIGN.md`, `DA2-FE/design/final-v2.pen`, `DA2-FE/design/garments/`, `DA2-FE/src/app/`, `DA2-FE/src/features/`.

<a id="ref-31"></a>

\[31\] Nhóm CapsuleAI, “Cấu hình đóng gói, kiểm chứng và phân phối máy chủ,” tài liệu nội bộ dự án CapsuleAI, `.github/workflows/backend-ci.yml`, `backend/Dockerfile`, `ops/ci/container-smoke-test.sh`.

<a id="ref-32"></a>

\[32\] Nhóm CapsuleAI, “Test Strategy và mã kiểm thử,” tài liệu nội bộ dự án CapsuleAI, `docs/07-testing/test-strategy.md`, `backend/src/test/`, `DA2-FE/src/`.
