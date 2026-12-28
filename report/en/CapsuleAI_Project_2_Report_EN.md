**VIETNAM NATIONAL UNIVERSITY, HO CHI MINH CITY**

**UNIVERSITY OF INFORMATION TECHNOLOGY**

**FACULTY OF SOFTWARE ENGINEERING**

---

**PROJECT 2**

**CapsuleAI — An AI-Powered System for Wardrobe Management and Outfit Recommendations**

| Role | Details |
| --- | --- |
| **Supervisor** | Nguyễn Thị Xuân Hương |
| **Student 1** | Lưu Bình |
| **Student ID 1** | 23520156 |
| **Student 2** | Nguyễn Đại Trường Danh |
| **Student ID 2** | 23520242 |

**Ho Chi Minh City, 2026**

---

# Acknowledgments

We sincerely thank Nguyễn Thị Xuân Hương, our Project 2 supervisor. Her guidance helped us define the problem clearly, relate user requirements to design decisions, and present a systematic basis for evaluating the product.

We thank the faculty members of the Faculty of Software Engineering at the University of Information Technology, Vietnam National University, Ho Chi Minh City, for teaching us requirements analysis, architectural design, data management, and software testing. We are also grateful to our families and friends for their encouragement and support throughout the project.

We extend our sincere thanks to everyone who contributed.

# Table of Contents

- [Chapter 1. Project Overview](#sec-1)
    - [1.1 Research Motivation and Rationale](#sec-1-1)
    - [1.2 Review of Existing Solutions](#sec-1-2)
    - [1.3 Research Subjects and Scope](#sec-1-3)
        - [1.3.1 Target Users and Research Subjects](#sec-1-3-1)
        - [1.3.2 Scope](#sec-1-3-2)
    - [1.4 Project Objectives](#sec-1-4)
        - [1.4.1 Business Objectives](#sec-1-4-1)
        - [1.4.2 Success Metrics](#sec-1-4-2)
    - [1.5 Functional Requirements](#sec-1-5)
        - [1.5.1 Users and Access Control](#sec-1-5-1)
        - [1.5.2 Wardrobe Owners and Personal Decisions](#sec-1-5-2)
        - [1.5.3 Viewers, Contributors, and Supporting Sources](#sec-1-5-3)
    - [1.6 Data Requirements](#sec-1-6)
        - [1.6.1 Garment Profiles and Controlled Vocabulary](#sec-1-6-1)
        - [1.6.2 Provenance, Read Access, and Lifecycle](#sec-1-6-2)
    - [1.7 Interface, Hardware, and Software Requirements](#sec-1-7)
    - [1.8 Nonfunctional Requirements](#sec-1-8)
- [Chapter 2. Theoretical Foundations](#sec-2)
    - [2.1 Programming Languages and Tools](#sec-2-1)
        - [2.1.1 Java 21 and Spring Boot 4.1.1](#sec-2-1-1)
        - [2.1.2 Spring Security, JWT, and Session Management](#sec-2-1-2)
        - [2.1.3 Spring JDBC and JdbcClient](#sec-2-1-3)
        - [2.1.4 PostgreSQL and Flyway](#sec-2-1-4)
        - [2.1.5 Amazon Simple Storage Service](#sec-2-1-5)
        - [2.1.6 Transactional Email over SMTP](#sec-2-1-6)
        - [2.1.7 Open-Meteo and Environmental Data](#sec-2-1-7)
        - [2.1.8 REST and OpenAPI](#sec-2-1-8)
        - [2.1.9 TypeScript, React Native, and Expo](#sec-2-1-9)
        - [2.1.10 Expo Router](#sec-2-1-10)
        - [2.1.11 TanStack Query and Zustand](#sec-2-1-11)
        - [2.1.12 Zod and Uniwind](#sec-2-1-12)
        - [2.1.13 Maven and Testing Tools](#sec-2-1-13)
        - [2.1.14 Docker, GitHub Actions, and GHCR](#sec-2-1-14)
    - [2.2 AI Models Used](#sec-2-2)
- [Chapter 3. System Analysis and Design](#sec-3)
    - [3.1 System Architecture](#sec-3-1)
        - [3.1.1 Logical View](#sec-3-1-1)
        - [3.1.2 Runtime View](#sec-3-1-2)
            - [3.1.2.1 Login and Refresh Token Rotation](#sec-3-1-2-1)
            - [3.1.2.2 Adding a Garment with a Photo or by Manual Entry](#sec-3-1-2-2)
            - [3.1.2.3 Confirming Individual Batch Items](#sec-3-1-2-3)
            - [3.1.2.4 Selecting an Outfit and Recording Wear](#sec-3-1-2-4)
            - [3.1.2.5 Assessing the Utility of a Potential Purchase](#sec-3-1-2-5)
        - [3.1.3 Implementation View](#sec-3-1-3)
        - [3.1.4 Deployment View](#sec-3-1-4)
        - [3.1.5 Architectural Decisions](#sec-3-1-5)
            - [3.1.5.1 ADA-001 — Business Core Organization](#sec-3-1-5-1)
            - [3.1.5.2 ADA-002 — Business Application Runtime](#sec-3-1-5-2)
            - [3.1.5.3 ADA-003 — Primary State Storage](#sec-3-1-5-3)
            - [3.1.5.4 ADA-004 — Image Processing Boundary](#sec-3-1-5-4)
            - [3.1.5.5 ADA-005 — Delivery of Assisted Results](#sec-3-1-5-5)
            - [3.1.5.6 ADA-006 — External Service Integration](#sec-3-1-5-6)
            - [3.1.5.7 ADA-007 — Image Storage and Delivery](#sec-3-1-5-7)
            - [3.1.5.8 ADA-008 — Session and Recovery Authority](#sec-3-1-5-8)
            - [3.1.5.9 ADA-009 — Logical Action Idempotency](#sec-3-1-5-9)
            - [3.1.5.10 ADA-010 — Timing of Advice Computation](#sec-3-1-5-10)
            - [3.1.5.11 ADA-011 — Caching Strategy](#sec-3-1-5-11)
            - [3.1.5.12 ADA-012 — Background Task Coordination](#sec-3-1-5-12)
            - [3.1.5.13 ADA-013 — Runtime Resource Allocation](#sec-3-1-5-13)
            - [3.1.5.14 ADA-014 — Observability](#sec-3-1-5-14)
            - [3.1.5.15 ADA-015 — Internal Module Architecture](#sec-3-1-5-15)
            - [3.1.5.16 ADA-016 — Data Ownership](#sec-3-1-5-16)
            - [3.1.5.17 ADA-017 — Inter-Context Communication](#sec-3-1-5-17)
            - [3.1.5.18 ADA-018 — Model Isolation and Semantic Translation](#sec-3-1-5-18)
            - [3.1.5.19 Data Ownership Rules and Detailed Decisions](#sec-3-1-5-19)
        - [3.1.6 Observability & Operational Monitoring](#sec-3-1-6)
        - [3.1.7 Maintainability & Extensibility](#sec-3-1-7)
        - [3.1.8 Evolutionary Readiness](#sec-3-1-8)
        - [3.1.9 Design Patterns Applied in the System](#sec-3-1-9)
        - [3.1.10 Architectural Traceability Matrix](#sec-3-1-10)
    - [3.2 Use Case Design](#sec-3-2)
        - [3.2.1 Use Case Diagrams](#sec-3-2-1)
        - [3.2.2 Use Cases by Domain](#sec-3-2-2)
        - [3.2.3 Detailed Use Case Specifications by Domain](#sec-3-2-3)
            - [3.2.3.1 Account & Onboarding](#sec-3-2-3-1)
                - [3.2.3.1.1 UC-001 – Register Account](#uc-001)
                - [3.2.3.1.2 UC-002 – Log In](#uc-002)
                - [3.2.3.1.3 UC-003 – Log Out](#uc-003)
                - [3.2.3.1.4 UC-004 – Reset Password](#uc-004)
                - [3.2.3.1.5 UC-005 – Update Personalization Profile](#uc-005)
                - [3.2.3.1.6 UC-006 – Set Location Context](#uc-006)
            - [3.2.3.2 Digital Wardrobe](#sec-3-2-3-2)
                - [3.2.3.2.1 UC-007 – Add Garment](#uc-007)
                - [3.2.3.2.2 UC-008 – View Wardrobe](#uc-008)
                - [3.2.3.2.3 UC-009 – Edit Garment](#uc-009)
                - [3.2.3.2.4 UC-010 – Remove Garment](#uc-010)
            - [3.2.3.3 Outfit Recommendation & Personalization](#sec-3-2-3-3)
                - [3.2.3.3.1 UC-011 – Get Outfit Recommendations](#uc-011)
                - [3.2.3.3.2 UC-012 – Shuffle Garment Slot](#uc-012)
                - [3.2.3.3.3 UC-013 – Provide Outfit Feedback](#uc-013)
                - [3.2.3.3.4 UC-014 – Record Wear Event](#uc-014)
            - [3.2.3.4 Wear History](#sec-3-2-3-4)
                - [3.2.3.4.1 UC-015 – View Wear History](#uc-015)
                - [3.2.3.4.2 UC-016 – Correct Wear Event](#uc-016)
                - [3.2.3.4.3 UC-017 – Remove Wear Event](#uc-017)
            - [3.2.3.5 Wardrobe Intelligence](#sec-3-2-3-5)
                - [3.2.3.5.1 UC-018 – View Wardrobe Utilization](#uc-018)
                - [3.2.3.5.2 UC-019 – View Wardrobe Coverage](#uc-019)
                - [3.2.3.5.3 UC-020 – View Wardrobe Gaps](#uc-020)
            - [3.2.3.6 Strategic Shopping](#sec-3-2-3-6)
                - [3.2.3.6.1 UC-021 – View Shopping Recommendations](#uc-021)
                - [3.2.3.6.2 UC-022 – Evaluate Candidate Garment](#uc-022)
                - [3.2.3.6.3 UC-023 – Open External Shopping Link](#uc-023)
            - [3.2.3.7 Outfit Inspiration and Assisted Decisions](#sec-3-2-3-7)
                - [3.2.3.7.1 UC-024 – Browse and interact with outfit inspiration](#uc-024)
                - [3.2.3.7.2 UC-025 – Explicitly share a selected outfit](#uc-025)
                - [3.2.3.7.3 UC-026 – Duplicate shared inspiration as an independent outfit draft](#uc-026)
                - [3.2.3.7.4 UC-027 – Consult the single-thread AI Chat Stylist](#uc-027)
                - [3.2.3.7.5 UC-028 – Preview a selected look on a generic model](#uc-028)
                - [3.2.3.7.6 UC-029 – Search the internal garment catalog](#uc-029)
                - [3.2.3.7.7 UC-030 – Confirm a catalog item into the owned closet](#uc-030)
                - [3.2.3.7.8 UC-031 – Review and confirm bulk garment import](#uc-031)
    - [3.3 Database Design](#sec-3-3)
        - [3.3.1 Data View](#sec-3-3-1)
        - [3.3.2 Identity Data Model](#sec-3-3-2)
            - [3.3.2.1 Bounded Context Description](#sec-3-3-2-1)
            - [3.3.2.2 List of Tables](#sec-3-3-2-2)
            - [3.3.2.3 Data Dictionary](#sec-3-3-2-3)
            - [3.3.2.4 Relationships](#sec-3-3-2-4)
            - [3.3.2.5 Business Significance](#sec-3-3-2-5)
        - [3.3.3 Personal Context Data Model](#sec-3-3-3)
            - [3.3.3.1 Bounded Context Description](#sec-3-3-3-1)
            - [3.3.3.2 List of Tables](#sec-3-3-3-2)
            - [3.3.3.3 Data Dictionary](#sec-3-3-3-3)
            - [3.3.3.4 Relationships](#sec-3-3-3-4)
            - [3.3.3.5 Business Significance](#sec-3-3-3-5)
        - [3.3.4 Wardrobe Data Model](#sec-3-3-4)
            - [3.3.4.1 Bounded Context Description](#sec-3-3-4-1)
            - [3.3.4.2 List of Tables](#sec-3-3-4-2)
            - [3.3.4.3 Data Dictionary](#sec-3-3-4-3)
            - [3.3.4.4 Relationships](#sec-3-3-4-4)
            - [3.3.4.5 Business Significance](#sec-3-3-4-5)
        - [3.3.5 Outfit Advice and Use Data Model](#sec-3-3-5)
            - [3.3.5.1 Bounded Context Description](#sec-3-3-5-1)
            - [3.3.5.2 List of Tables](#sec-3-3-5-2)
            - [3.3.5.3 Data Dictionary](#sec-3-3-5-3)
            - [3.3.5.4 Relationships](#sec-3-3-5-4)
            - [3.3.5.5 Business Significance](#sec-3-3-5-5)
        - [3.3.6 Wardrobe Intelligence Data Model](#sec-3-3-6)
            - [3.3.6.1 Bounded Context Description](#sec-3-3-6-1)
            - [3.3.6.2 List of Tables](#sec-3-3-6-2)
            - [3.3.6.3 Data Dictionary](#sec-3-3-6-3)
            - [3.3.6.4 Relationships](#sec-3-3-6-4)
            - [3.3.6.5 Business Significance](#sec-3-3-6-5)
        - [3.3.7 Product Measurement Data Model](#sec-3-3-7)
            - [3.3.7.1 Bounded Context Description](#sec-3-3-7-1)
            - [3.3.7.2 List of Tables](#sec-3-3-7-2)
            - [3.3.7.3 Data Dictionary](#sec-3-3-7-3)
            - [3.3.7.4 Relationships](#sec-3-3-7-4)
            - [3.3.7.5 Business Significance](#sec-3-3-7-5)
    - [3.4 User Interface Design](#sec-3-4)
        - [3.4.1 List of Screens](#sec-3-4-1)
        - [3.4.2 Screen Details](#sec-3-4-2)
            - [3.4.2.1 M01 – Sign In](#screen-m01)
            - [3.4.2.2 M02 – Registration](#screen-m02)
            - [3.4.2.3 M03 – Password Recovery](#screen-m03)
            - [3.4.2.4 M04 – Home](#screen-m04)
            - [3.4.2.5 M05 – Quick Actions](#screen-m05)
            - [3.4.2.6 M06 – Closet](#screen-m06)
            - [3.4.2.7 M07 – Filters](#screen-m07)
            - [3.4.2.8 M08 – Color Selection](#screen-m08)
            - [3.4.2.9 M09 – Garment Details](#screen-m09)
            - [3.4.2.10 M10 – Garment Profile Editing](#screen-m10)
            - [3.4.2.11 M11 – Garment Removal](#screen-m11)
            - [3.4.2.12 M12 – Add Method Selection](#screen-m12)
            - [3.4.2.13 M13 – Individual Garment Confirmation](#screen-m13)
            - [3.4.2.14 M14 – Photo Queue](#screen-m14)
            - [3.4.2.15 M15 – Import Item Review](#screen-m15)
            - [3.4.2.16 M16 – Catalog Search](#screen-m16)
            - [3.4.2.17 M17 – Catalog Item Preview](#screen-m17)
            - [3.4.2.18 M18 – Outfit Browsing](#screen-m18)
            - [3.4.2.19 M19 – Single-Item Replacement by Occasion](#screen-m19)
            - [3.4.2.20 M20 – Outfit Creation on a Mannequin](#screen-m20)
            - [3.4.2.21 M21 – Garment Selection and Layering](#screen-m21)
            - [3.4.2.22 M22 – Outfit Saving and Wear Confirmation](#screen-m22)
            - [3.4.2.23 M23 – Sharing Confirmation](#screen-m23)
            - [3.4.2.24 M24 – Saving and Copying Inspiration](#screen-m24)
            - [3.4.2.25 M25 – Styling Assistant](#screen-m25)
            - [3.4.2.26 M26 – Outfit Preview](#screen-m26)
            - [3.4.2.27 M27 – Profile and History](#screen-m27)
            - [3.4.2.28 M28 – Settings](#screen-m28)
            - [3.4.2.29 M29 – Styles and Needs](#screen-m29)
            - [3.4.2.30 M30 – Location and Weather](#screen-m30)
            - [3.4.2.31 M31 – Wear Event Editing](#screen-m31)
            - [3.4.2.32 M32 – Sign Out](#screen-m32)
            - [3.4.2.33 M33 – Insights Overview](#screen-m33)
            - [3.4.2.34 M34 – Metric Explanations](#screen-m34)
            - [3.4.2.35 M35 – Wardrobe Coverage](#screen-m35)
            - [3.4.2.36 M36 – Active Closet](#screen-m36)
            - [3.4.2.37 M37 – Estimated Rewear Savings](#screen-m37)
            - [3.4.2.38 M38 – Outfit Versatility](#screen-m38)
            - [3.4.2.39 M39 – Style Distribution](#screen-m39)
            - [3.4.2.40 M40 – Rotation Balance](#screen-m40)
            - [3.4.2.41 M41 – Most Frequently Paired Garments](#screen-m41)
            - [3.4.2.42 M42 – Garments Ready for Rewear](#screen-m42)
            - [3.4.2.43 M43 – Wardrobe Characteristics](#screen-m43)
            - [3.4.2.44 M44 – Suggested Additions](#screen-m44)
            - [3.4.2.45 M45 – Wardrobe Gap Details](#screen-m45)
            - [3.4.2.46 M46 – Shopping Navigation](#screen-m46)
            - [3.4.2.47 M47 – Invalid Route](#screen-m47)
- [Chapter 4. Application Development and Testing](#sec-4)
    - [4.1 Hardware and Software Requirements](#sec-4-1)
    - [4.2 Project Directory Organization](#sec-4-2)
        - [4.2.1 Repository Structure](#sec-4-2-1)
        - [4.2.2 Server Application Structure](#sec-4-2-2)
        - [4.2.3 Mobile Application Structure](#sec-4-2-3)
        - [4.2.4 Tracing a Garment Search](#sec-4-2-4)
    - [4.3 Application Testing](#sec-4-3)
        - [4.3.1 Testing Strategy](#sec-4-3-1)
            - [4.3.1.1 Testing Pyramid](#sec-4-3-1-1)
            - [4.3.1.2 Testing Scope](#sec-4-3-1-2)
        - [4.3.2 Unit Testing](#sec-4-3-2)
            - [4.3.2.1 Framework](#sec-4-3-2-1)
            - [4.3.2.2 Structure](#sec-4-3-2-2)
            - [4.3.2.3 Example Tests](#sec-4-3-2-3)
            - [4.3.2.4 Coverage](#sec-4-3-2-4)
        - [4.3.3 Integration Testing](#sec-4-3-3)
            - [4.3.3.1 API Contracts, Authentication, and Authorization](#sec-4-3-3-1)
            - [4.3.3.2 Data and Transaction Integration](#sec-4-3-3-2)
            - [4.3.3.3 External Dependencies](#sec-4-3-3-3)
        - [4.3.4 End-to-End Testing](#sec-4-3-4)
        - [4.3.5 Non-functional Testing](#sec-4-3-5)
        - [4.3.6 Functional Test Results](#sec-4-3-6)
            - [4.3.6.1 Account & Onboarding](#sec-4-3-6-1)
            - [4.3.6.2 Digital Wardrobe](#sec-4-3-6-2)
            - [4.3.6.3 Outfit Recommendation & Personalization](#sec-4-3-6-3)
            - [4.3.6.4 Wear History](#sec-4-3-6-4)
            - [4.3.6.5 Wardrobe Intelligence](#sec-4-3-6-5)
            - [4.3.6.6 Strategic Shopping](#sec-4-3-6-6)
            - [4.3.6.7 Outfit Inspiration and Assisted Decisions](#sec-4-3-6-7)
        - [4.3.7 Test Assessment](#sec-4-3-7)
- [Chapter 5. Conclusion and Future Directions](#sec-5)
    - [5.1 Conclusion](#sec-5-1)
    - [5.2 Future Directions](#sec-5-2)
- [Chapter 6. References](#sec-6)

# List of Figures

- [Figure 3.1. System boundary and module responsibilities](#fig-3-01)
- [Figure 3.2. Interactions during login and refresh token rotation](#fig-3-02)
- [Figure 3.3. Interactions when adding a garment with a photo or by manual entry](#fig-3-03)
- [Figure 3.4. Interactions when confirming individual batch items](#fig-3-04)
- [Figure 3.5. Interactions when selecting an outfit and recording wear](#fig-3-05)
- [Figure 3.6. Interactions when assessing the utility of a potential purchase](#fig-3-06)
- [Figure 3.7. Implementation view and source dependencies at application ports](#fig-3-07)
- [Figure 3.8. Deployment zones and release distribution through GHCR](#fig-3-08)
- [Figure 3.9. Overview of CapsuleAI use case groups and actors](#fig-3-09)
- [Figure 3.10. Account & Onboarding use case diagram](#fig-3-10)
- [Figure 3.11. Digital Wardrobe use case diagram](#fig-3-11)
- [Figure 3.12. Outfit Recommendation & Personalization use case diagram](#fig-3-12)
- [Figure 3.13. Wear History use case diagram](#fig-3-13)
- [Figure 3.14. Wardrobe Intelligence use case diagram](#fig-3-14)
- [Figure 3.15. Strategic Shopping use case diagram](#fig-3-15)
- [Figure 3.16. Outfit Inspiration and Assisted Decisions use case diagram](#fig-3-16)
- [Figure 3.17. Activity diagram for UC-001 – Register Account](#fig-3-17)
- [Figure 3.18. Sequence diagram for UC-001 – Register Account](#fig-3-18)
- [Figure 3.19. Activity diagram for UC-002 – Log In](#fig-3-19)
- [Figure 3.20. Sequence diagram for UC-002 – Log In](#fig-3-20)
- [Figure 3.21. Activity diagram for UC-003 – Log Out](#fig-3-21)
- [Figure 3.22. Sequence diagram for UC-003 – Log Out](#fig-3-22)
- [Figure 3.23. Activity diagram for UC-004 – Reset Password](#fig-3-23)
- [Figure 3.24. Sequence diagram for UC-004 – Reset Password](#fig-3-24)
- [Figure 3.25. Activity diagram for UC-005 – Update Personalization Profile](#fig-3-25)
- [Figure 3.26. Sequence diagram for UC-005 – Update Personalization Profile](#fig-3-26)
- [Figure 3.27. Activity diagram for UC-006 – Set Location Context](#fig-3-27)
- [Figure 3.28. Sequence diagram for UC-006 – Set Location Context](#fig-3-28)
- [Figure 3.29. Activity diagram for UC-007 – Add Garment](#fig-3-29)
- [Figure 3.30. Sequence diagram for UC-007 – Add Garment](#fig-3-30)
- [Figure 3.31. Activity diagram for UC-008 – View Wardrobe](#fig-3-31)
- [Figure 3.32. Sequence diagram for UC-008 – View Wardrobe](#fig-3-32)
- [Figure 3.33. Activity diagram for UC-009 – Edit Garment](#fig-3-33)
- [Figure 3.34. Sequence diagram for UC-009 – Edit Garment](#fig-3-34)
- [Figure 3.35. Activity diagram for UC-010 – Remove Garment](#fig-3-35)
- [Figure 3.36. Sequence diagram for UC-010 – Remove Garment](#fig-3-36)
- [Figure 3.37. Activity diagram for UC-011 – Get Outfit Recommendations](#fig-3-37)
- [Figure 3.38. Sequence diagram for UC-011 – Get Outfit Recommendations](#fig-3-38)
- [Figure 3.39. Activity diagram for UC-012 – Shuffle Garment Slot](#fig-3-39)
- [Figure 3.40. Sequence diagram for UC-012 – Shuffle Garment Slot](#fig-3-40)
- [Figure 3.41. Activity diagram for UC-013 – Provide Outfit Feedback](#fig-3-41)
- [Figure 3.42. Sequence diagram for UC-013 – Provide Outfit Feedback](#fig-3-42)
- [Figure 3.43. Activity diagram for UC-014 – Record Wear Event](#fig-3-43)
- [Figure 3.44. Sequence diagram for UC-014 – Record Wear Event](#fig-3-44)
- [Figure 3.45. Activity diagram for UC-015 – View Wear History](#fig-3-45)
- [Figure 3.46. Sequence diagram for UC-015 – View Wear History](#fig-3-46)
- [Figure 3.47. Activity diagram for UC-016 – Correct Wear Event](#fig-3-47)
- [Figure 3.48. Sequence diagram for UC-016 – Correct Wear Event](#fig-3-48)
- [Figure 3.49. Activity diagram for UC-017 – Remove Wear Event](#fig-3-49)
- [Figure 3.50. Sequence diagram for UC-017 – Remove Wear Event](#fig-3-50)
- [Figure 3.51. Activity diagram for UC-018 – View Wardrobe Utilization](#fig-3-51)
- [Figure 3.52. Sequence diagram for UC-018 – View Wardrobe Utilization](#fig-3-52)
- [Figure 3.53. Activity diagram for UC-019 – View Wardrobe Coverage](#fig-3-53)
- [Figure 3.54. Sequence diagram for UC-019 – View Wardrobe Coverage](#fig-3-54)
- [Figure 3.55. Activity diagram for UC-020 – View Wardrobe Gaps](#fig-3-55)
- [Figure 3.56. Sequence diagram for UC-020 – View Wardrobe Gaps](#fig-3-56)
- [Figure 3.57. Activity diagram for UC-021 – View Shopping Recommendations](#fig-3-57)
- [Figure 3.58. Sequence diagram for UC-021 – View Shopping Recommendations](#fig-3-58)
- [Figure 3.59. Activity diagram for UC-022 – Evaluate Candidate Garment](#fig-3-59)
- [Figure 3.60. Sequence diagram for UC-022 – Evaluate Candidate Garment](#fig-3-60)
- [Figure 3.61. Activity diagram for UC-023 – Open External Shopping Link](#fig-3-61)
- [Figure 3.62. Sequence diagram for UC-023 – Open External Shopping Link](#fig-3-62)
- [Figure 3.63. Activity diagram for UC-024 – Browse and interact with outfit inspiration](#fig-3-63)
- [Figure 3.64. Sequence diagram for UC-024 – Browse and interact with outfit inspiration](#fig-3-64)
- [Figure 3.65. Activity diagram for UC-025 – Explicitly share a selected outfit](#fig-3-65)
- [Figure 3.66. Sequence diagram for UC-025 – Explicitly share a selected outfit](#fig-3-66)
- [Figure 3.67. Activity diagram for UC-026 – Duplicate shared inspiration as an independent outfit draft](#fig-3-67)
- [Figure 3.68. Sequence diagram for UC-026 – Duplicate shared inspiration as an independent outfit draft](#fig-3-68)
- [Figure 3.69. Activity diagram for UC-027 – Consult the single-thread AI Chat Stylist](#fig-3-69)
- [Figure 3.70. Sequence diagram for UC-027 – Consult the single-thread AI Chat Stylist](#fig-3-70)
- [Figure 3.71. Activity diagram for UC-028 – Preview a selected look on a generic model](#fig-3-71)
- [Figure 3.72. Sequence diagram for UC-028 – Preview a selected look on a generic model](#fig-3-72)
- [Figure 3.73. Activity diagram for UC-029 – Search the internal garment catalog](#fig-3-73)
- [Figure 3.74. Sequence diagram for UC-029 – Search the internal garment catalog](#fig-3-74)
- [Figure 3.75. Activity diagram for UC-030 – Confirm a catalog item into the owned closet](#fig-3-75)
- [Figure 3.76. Sequence diagram for UC-030 – Confirm a catalog item into the owned closet](#fig-3-76)
- [Figure 3.77. Activity diagram for UC-031 – Review and confirm bulk garment import](#fig-3-77)
- [Figure 3.78. Sequence diagram for UC-031 – Review and confirm bulk garment import](#fig-3-78)
- [Figure 3.79. Conceptual data ownership and a relational ERD of representative tables across ownership boundaries](#fig-3-79)
- [Figure 3.80. Identity ERD after the schema migration](#fig-3-80)
- [Figure 3.81. ERD of the profile, location, and weather evidence](#fig-3-81)
- [Figure 3.82. ERD of garment profiles, photos, and cleanup tasks](#fig-3-82)
- [Figure 3.83. ERD of bulk import and the proposed catalog source](#fig-3-83)
- [Figure 3.84. Proposed ERD of outfits, feedback, and wear events](#fig-3-84)
- [Figure 3.85. Proposed ERD of posts, social relationships, and conversations](#fig-3-85)
- [Figure 3.86. Proposed ERD of measurement evidence with a limited retention period](#fig-3-86)
- [Figure 3.87. Application navigation and action panels](#fig-3-87)
- [Figure 3.88. Exploration paths from wardrobe analysis to candidate details](#fig-3-88)
- [Figure 4.1. CapsuleAI’s risk-based testing pyramid](#fig-4-01)

# List of Screen Images

- [Screen Image 3.1. Interface design for Sign In (M01)](#img-3-01)
- [Screen Image 3.2. Interface design for Registration (M02)](#img-3-02)
- [Screen Image 3.3. Interface design for Password Recovery (M03)](#img-3-03)
- [Screen Image 3.4. Interface design for Home (M04)](#img-3-04)
- [Screen Image 3.5. Interface design for Quick Actions (M05)](#img-3-05)
- [Screen Image 3.6. Interface design for Closet (M06)](#img-3-06)
- [Screen Image 3.7. Interface design for Filters (M07)](#img-3-07)
- [Screen Image 3.8. Interface design for Color Selection (M08)](#img-3-08)
- [Screen Image 3.9. Interface design for Garment Details (M09)](#img-3-09)
- [Screen Image 3.10. Interface design for Garment Profile Editing (M10)](#img-3-10)
- [Screen Image 3.11. Interface design for Garment Removal (M11)](#img-3-11)
- [Screen Image 3.12. Interface design for Add Method Selection (M12)](#img-3-12)
- [Screen Image 3.13. Interface design for Individual Garment Confirmation (M13)](#img-3-13)
- [Screen Image 3.14. Interface design for Photo Queue (M14)](#img-3-14)
- [Screen Image 3.15. Interface design for Import Item Review (M15)](#img-3-15)
- [Screen Image 3.16. Interface design for Catalog Search (M16)](#img-3-16)
- [Screen Image 3.17. Interface design for Catalog Item Preview (M17)](#img-3-17)
- [Screen Image 3.18. Interface design for Outfit Browsing (M18)](#img-3-18)
- [Screen Image 3.19. Interface design for Single-Item Replacement by Occasion (M19)](#img-3-19)
- [Screen Image 3.20. Interface design for Outfit Creation on a Mannequin (M20)](#img-3-20)
- [Screen Image 3.21. Interface design for Garment Selection and Layering (M21)](#img-3-21)
- [Screen Image 3.22. Interface design for Outfit Saving and Wear Confirmation (M22)](#img-3-22)
- [Screen Image 3.23. Interface design for Sharing Confirmation (M23)](#img-3-23)
- [Screen Image 3.24. Interface design for Saving and Copying Inspiration (M24)](#img-3-24)
- [Screen Image 3.25. Interface design for Styling Assistant (M25)](#img-3-25)
- [Screen Image 3.26. Interface design for Outfit Preview (M26)](#img-3-26)
- [Screen Image 3.27. Interface design for Profile and History (M27)](#img-3-27)
- [Screen Image 3.28. Interface design for Settings (M28)](#img-3-28)
- [Screen Image 3.29. Interface design for Styles and Needs (M29)](#img-3-29)
- [Screen Image 3.30. Interface design for Location and Weather (M30)](#img-3-30)
- [Screen Image 3.31. Interface design for Wear Event Editing (M31)](#img-3-31)
- [Screen Image 3.32. Interface design for Sign Out (M32)](#img-3-32)
- [Screen Image 3.33. Interface design for Insights Overview (M33)](#img-3-33)
- [Screen Image 3.34. Interface design for Metric Explanations (M34)](#img-3-34)
- [Screen Image 3.35. Interface design for Wardrobe Coverage (M35)](#img-3-35)
- [Screen Image 3.36. Interface design for Active Closet (M36)](#img-3-36)
- [Screen Image 3.37. Interface design for Estimated Rewear Savings (M37)](#img-3-37)
- [Screen Image 3.38. Interface design for Outfit Versatility (M38)](#img-3-38)
- [Screen Image 3.39. Interface design for Style Distribution (M39)](#img-3-39)
- [Screen Image 3.40. Interface design for Rotation Balance (M40)](#img-3-40)
- [Screen Image 3.41. Interface design for Most Frequently Paired Garments (M41)](#img-3-41)
- [Screen Image 3.42. Interface design for Garments Ready for Rewear (M42)](#img-3-42)
- [Screen Image 3.43. Interface design for Wardrobe Characteristics (M43)](#img-3-43)
- [Screen Image 3.44. Interface design for Suggested Additions (M44)](#img-3-44)
- [Screen Image 3.45. Interface design for Wardrobe Gap Details (M45)](#img-3-45)
- [Screen Image 3.46. Interface design for Shopping Navigation (M46)](#img-3-46)
- [Screen Image 3.47. Interface design for Invalid Route (M47)](#img-3-47)

# List of Tables

- [Table 1.1. Comparison of wardrobe management solutions](#tbl-1-01)
- [Table 1.2. Business Objectives](#tbl-1-02)
- [Table 1.3. Success Metrics](#tbl-1-03)
- [Table 1.4. User functions and access control](#tbl-1-04)
- [Table 1.5. Wardrobe management and personal decision support](#tbl-1-05)
- [Table 1.6. Functions for viewers, contributors, and supporting sources](#tbl-1-06)
- [Table 1.7. Garment properties reviewed by the user](#tbl-1-07)
- [Table 1.8. Garment categories and subtypes](#tbl-1-08)
- [Table 1.9. Quality attributes and validation scenarios](#tbl-1-09)
- [Table 3.1. Responsibilities and contracts across domains](#tbl-3-01)
- [Table 3.2. ADA-001 — Business Core Organization](#tbl-3-02)
- [Table 3.3. ADA-002 — Business Application Runtime](#tbl-3-03)
- [Table 3.4. ADA-003 — Primary State Storage](#tbl-3-04)
- [Table 3.5. ADA-004 — Image Processing Boundary](#tbl-3-05)
- [Table 3.6. ADA-005 — Delivery of Assisted Results](#tbl-3-06)
- [Table 3.7. ADA-006 — External Service Integration](#tbl-3-07)
- [Table 3.8. ADA-007 — Image Storage and Delivery](#tbl-3-08)
- [Table 3.9. ADA-008 — Session and Recovery Authority](#tbl-3-09)
- [Table 3.10. ADA-009 — Logical Action Idempotency](#tbl-3-10)
- [Table 3.11. ADA-010 — Timing of Advice Computation](#tbl-3-11)
- [Table 3.12. ADA-011 — Caching Strategy](#tbl-3-12)
- [Table 3.13. ADA-012 — Background Task Coordination](#tbl-3-13)
- [Table 3.14. ADA-013 — Runtime Resource Allocation](#tbl-3-14)
- [Table 3.15. ADA-014 — Observability](#tbl-3-15)
- [Table 3.16. ADA-015 — Internal Module Architecture](#tbl-3-16)
- [Table 3.17. ADA-016 — Data Ownership](#tbl-3-17)
- [Table 3.18. ADA-017 — Inter-Context Communication](#tbl-3-18)
- [Table 3.19. ADA-018 — Model Isolation and Semantic Translation](#tbl-3-19)
- [Table 3.20. Ownership constraints within a single PostgreSQL database](#tbl-3-20)
- [Table 3.21. Four categories of maintenance](#tbl-3-21)
- [Table 3.22. Design patterns and participating components](#tbl-3-22)
- [Table 3.23. Mapping business problems to architectural solutions](#tbl-3-23)
- [Table 3.24. Use cases in Account & Onboarding](#tbl-3-24)
- [Table 3.25. Use cases in Digital Wardrobe](#tbl-3-25)
- [Table 3.26. Use cases in Outfit Recommendation & Personalization](#tbl-3-26)
- [Table 3.27. Use cases in Wear History](#tbl-3-27)
- [Table 3.28. Use cases in Wardrobe Intelligence](#tbl-3-28)
- [Table 3.29. Use cases in Strategic Shopping](#tbl-3-29)
- [Table 3.30. Use cases in Outfit Inspiration and Assisted Decisions](#tbl-3-30)
- [Table 3.31. Specification of UC-001 – Register Account](#tbl-3-31)
- [Table 3.32. Specification of UC-002 – Log In](#tbl-3-32)
- [Table 3.33. Specification of UC-003 – Log Out](#tbl-3-33)
- [Table 3.34. Specification of UC-004 – Reset Password](#tbl-3-34)
- [Table 3.35. Specification of UC-005 – Update Personalization Profile](#tbl-3-35)
- [Table 3.36. Specification of UC-006 – Set Location Context](#tbl-3-36)
- [Table 3.37. Specification of UC-007 – Add Garment](#tbl-3-37)
- [Table 3.38. Specification of UC-008 – View Wardrobe](#tbl-3-38)
- [Table 3.39. Specification of UC-009 – Edit Garment](#tbl-3-39)
- [Table 3.40. Specification of UC-010 – Remove Garment](#tbl-3-40)
- [Table 3.41. Specification of UC-011 – Get Outfit Recommendations](#tbl-3-41)
- [Table 3.42. Specification of UC-012 – Shuffle Garment Slot](#tbl-3-42)
- [Table 3.43. Specification of UC-013 – Provide Outfit Feedback](#tbl-3-43)
- [Table 3.44. Specification of UC-014 – Record Wear Event](#tbl-3-44)
- [Table 3.45. Specification of UC-015 – View Wear History](#tbl-3-45)
- [Table 3.46. Specification of UC-016 – Correct Wear Event](#tbl-3-46)
- [Table 3.47. Specification of UC-017 – Remove Wear Event](#tbl-3-47)
- [Table 3.48. Specification of UC-018 – View Wardrobe Utilization](#tbl-3-48)
- [Table 3.49. Specification of UC-019 – View Wardrobe Coverage](#tbl-3-49)
- [Table 3.50. Specification of UC-020 – View Wardrobe Gaps](#tbl-3-50)
- [Table 3.51. Specification of UC-021 – View Shopping Recommendations](#tbl-3-51)
- [Table 3.52. Specification of UC-022 – Evaluate Candidate Garment](#tbl-3-52)
- [Table 3.53. Specification of UC-023 – Open External Shopping Link](#tbl-3-53)
- [Table 3.54. Specification of UC-024 – Browse and interact with outfit inspiration](#tbl-3-54)
- [Table 3.55. Specification of UC-025 – Explicitly share a selected outfit](#tbl-3-55)
- [Table 3.56. Specification of UC-026 – Duplicate shared inspiration as an independent outfit draft](#tbl-3-56)
- [Table 3.57. Specification of UC-027 – Consult the single-thread AI Chat Stylist](#tbl-3-57)
- [Table 3.58. Specification of UC-028 – Preview a selected look on a generic model](#tbl-3-58)
- [Table 3.59. Specification of UC-029 – Search the internal garment catalog](#tbl-3-59)
- [Table 3.60. Specification of UC-030 – Confirm a catalog item into the owned closet](#tbl-3-60)
- [Table 3.61. Specification of UC-031 – Review and confirm bulk garment import](#tbl-3-61)
- [Table 3.62. Tables in Identity](#tbl-3-62)
- [Table 3.63. Key data in Identity](#tbl-3-63)
- [Table 3.64. Data dictionary for identity_account](#tbl-3-64)
- [Table 3.65. Data dictionary for identity_session](#tbl-3-65)
- [Table 3.66. Data dictionary for identity_refresh_token](#tbl-3-66)
- [Table 3.67. Data dictionary for identity_password_reset](#tbl-3-67)
- [Table 3.68. Data dictionary for identity_password_reset_attempt](#tbl-3-68)
- [Table 3.69. Tables in Personal Context](#tbl-3-69)
- [Table 3.70. Key data in Personal Context](#tbl-3-70)
- [Table 3.71. Data dictionary for personal_context_preferences](#tbl-3-71)
- [Table 3.72. Data dictionary for personal_context_preferred_style](#tbl-3-72)
- [Table 3.73. Data dictionary for personal_context_common_need](#tbl-3-73)
- [Table 3.74. Data dictionary for personal_context_optional_context](#tbl-3-74)
- [Table 3.75. Data dictionary for personal_context_location](#tbl-3-75)
- [Table 3.76. Data dictionary for personal_context_weather_evidence](#tbl-3-76)
- [Table 3.77. Tables in Wardrobe](#tbl-3-77)
- [Table 3.78. Key data in Wardrobe](#tbl-3-78)
- [Table 3.79. Data dictionary for wardrobe_garment](#tbl-3-79)
- [Table 3.80. Data dictionary for wardrobe_garment_material](#tbl-3-80)
- [Table 3.81. Data dictionary for wardrobe_garment_style](#tbl-3-81)
- [Table 3.82. Data dictionary for wardrobe_photo_upload](#tbl-3-82)
- [Table 3.83. Data dictionary for wardrobe_garment_removal_cleanup](#tbl-3-83)
- [Table 3.84. Data dictionary for wardrobe_bulk_import_batch](#tbl-3-84)
- [Table 3.85. Data dictionary for wardrobe_bulk_import_item](#tbl-3-85)
- [Table 3.86. Proposed data dictionary for wardrobe_catalog_item](#tbl-3-86)
- [Table 3.87. Tables in Outfit Advice and Use](#tbl-3-87)
- [Table 3.88. Key data in Outfit Advice and Use](#tbl-3-88)
- [Table 3.89. Proposed data dictionary for outfit_advice_and_use_look](#tbl-3-89)
- [Table 3.90. Proposed data dictionary for outfit_advice_and_use_look_item](#tbl-3-90)
- [Table 3.91. Proposed data dictionary for outfit_advice_and_use_feedback](#tbl-3-91)
- [Table 3.92. Proposed data dictionary for outfit_advice_and_use_wear](#tbl-3-92)
- [Table 3.93. Proposed data dictionary for outfit_advice_and_use_wear_item](#tbl-3-93)
- [Table 3.94. Proposed data dictionary for outfit_advice_and_use_post](#tbl-3-94)
- [Table 3.95. Proposed data dictionary for outfit_advice_and_use_saved_post](#tbl-3-95)
- [Table 3.96. Proposed data dictionary for outfit_advice_and_use_follow](#tbl-3-96)
- [Table 3.97. Proposed data dictionary for outfit_advice_and_use_chat_turn](#tbl-3-97)
- [Table 3.98. Wardrobe Intelligence data sources](#tbl-3-98)
- [Table 3.99. Data derived for each evaluation](#tbl-3-99)
- [Table 3.100. Mapping needs to evaluation occasions](#tbl-3-100)
- [Table 3.101. Tables in Product Measurement](#tbl-3-101)
- [Table 3.102. Key data in Product Measurement](#tbl-3-102)
- [Table 3.103. Proposed data dictionary for product_measurement_event](#tbl-3-103)
- [Table 3.104. Access and navigation screens](#tbl-3-104)
- [Table 3.105. Garment search and management screens](#tbl-3-105)
- [Table 3.106. Digitization and catalog import screens](#tbl-3-106)
- [Table 3.107. Outfit creation, inspiration, and advice screens](#tbl-3-107)
- [Table 3.108. Profile and journal screens](#tbl-3-108)
- [Table 3.109. Wardrobe analysis screens](#tbl-3-109)
- [Table 3.110. Exploration, shopping, and navigation recovery screens](#tbl-3-110)
- [Table 4.1. Conditions for operation, compilation, and verification](#tbl-4-01)
- [Table 4.2. Data flow in a personal wardrobe search](#tbl-4-02)
- [Table 4.3. Scope of each test group](#tbl-4-03)
- [Table 4.4. Representative unit test checks](#tbl-4-04)
- [Table 4.5. Verification at the HTTP and identity boundaries](#tbl-4-05)
- [Table 4.6. Constraint, concurrency, and recovery test scenarios](#tbl-4-06)
- [Table 4.7. Test journeys across screens](#tbl-4-07)
- [Table 4.8. Methods for assessing quality attributes](#tbl-4-08)
- [Table 4.9. Scenarios and expected results – Account & Onboarding](#tbl-4-09)
- [Table 4.10. Scenarios and expected results – Digital Wardrobe](#tbl-4-10)
- [Table 4.11. Scenarios and expected results – Outfit Recommendation & Personalization](#tbl-4-11)
- [Table 4.12. Scenarios and expected results – Wear History](#tbl-4-12)
- [Table 4.13. Scenarios and expected results – Wardrobe Intelligence](#tbl-4-13)
- [Table 4.14. Scenarios and expected results – Strategic Shopping](#tbl-4-14)
- [Table 4.15. Scenarios and expected results – Outfit Inspiration and Assisted Decisions](#tbl-4-15)
- [Table 5.1. Project contributions in relation to business goals](#tbl-5-01)

# List of Abbreviations

| Abbreviation | Term | Meaning |
| --- | --- | --- |
| AI | Artificial Intelligence | Machine intelligence |
| API | Application Programming Interface | An interface for application programming |
| ASR | Architecturally Significant Requirement | A requirement that materially affects the architecture |
| BC | Bounded Context | The scope within which a business model has a consistent meaning |
| CI/CD | Continuous Integration / Continuous Delivery | Continuously integrating and delivering software |
| DB | Database | An organized data store |
| DTO | Data Transfer Object | A structure for exchanging data across boundaries |
| ERD | Entity–Relationship Diagram | A representation of entities and their relationships |
| GHCR | GitHub Container Registry | A container image registry for packaged applications |
| HTTP / HTTPS | Hypertext Transfer Protocol / Secure | A protocol for exchanging resources and its transport-secured variant |
| JDBC | Java Database Connectivity | An interface for database access from Java |
| JWT | JSON Web Token | A signed token conveying access claims |
| PK / FK | Primary Key / Foreign Key | Keys that identify records and reference related records |
| REST | Representational State Transfer | An architectural style for exchanging representations of resources |
| S3 | Simple Storage Service | Amazon's object storage service |
| SMTP | Simple Mail Transfer Protocol | A protocol for transferring email |
| SRS | Software Requirements Specification | A specification of software requirements |
| UC | Use Case | A scenario for achieving a user goal |
| UI | User Interface | The interface through which a user interacts with a system |
| UML | Unified Modeling Language | A standard language for modeling systems |

# Introduction

When getting ready for work on a rainy day, a person might remember owning a suitable shirt but struggle to picture which trousers, shoes, and jacket to wear with it. A pair of shoes on offer raises a different question. How many more outfits could these shoes make available during the week? Both decisions depend on knowing what the person already owns and when the outfit will be worn.

CapsuleAI organizes this information into a digital wardrobe confirmed by the user. The system checks recommendations against the context, records wear events when the user explicitly reports them, and lets the user explore the value of a hypothetical garment before buying it. We pay particular attention to the distinctions among predictions, choices, and actual events reported by the user. These distinctions shape the data model, confirmation interfaces, and recovery procedures when connectivity is interrupted.

Chapter 1 examines the problem and evaluation criteria. Chapter 2 introduces the underlying technologies. Chapter 3 describes the architecture, use cases, data, and user interfaces. Chapter 4 presents the build environment and testing methods. Chapter 5 summarizes the contributions and directions for further research. Chapter 6 lists the references.

<a id="sec-1"></a>

# Chapter 1. Project Overview

<a id="sec-1-1"></a>

## 1.1 Research Motivation and Rationale

A larger wardrobe increases both the number of conceivable combinations and the effort required to check each option. A shirt may coordinate well in color yet be unsuitable for the weather or the formality of a meeting. When preparation time is short, repeating a familiar outfit is a low-risk strategy. Garments out of sight are consequently less likely to be considered.

A second difficulty lies in estimating utilization. The same shirt may appear repeatedly in recommendations but be worn only once. Counting views or likes as wear events would overstate usage. Conversely, a gap in the history may simply mean that the user forgot to log an outfit. Utilization reports must therefore explain both the source of the data and the limits of the measure [\[1\]](#ref-1).

A third difficulty arises before purchase. Two similarly priced jackets can offer different value if one duplicates a function already covered while the other complements many work outfits. We address three related decisions concerning how to digitize, use, and supplement a wardrobe. The same confirmed profile supports both an explanation of today's recommendation and a comparison with a hypothetical purchase [\[2\]](#ref-2).

<a id="sec-1-2"></a>

## 1.2 Review of Existing Solutions

We reviewed the features that vendors describe publicly, following the same sequence from entering a garment to reviewing its use. Acloset describes organizing clothing from photos and coordinating outfits with plans and weather [\[3\]](#ref-3). Whering emphasizes rediscovering and searching the wardrobe and sharing inspiration with friends [\[4\]](#ref-4). Stylebook provides a free-form layout for outfits, a wear calendar, and cost-per-wear calculations [\[5\]](#ref-5). The review covers public product descriptions and excludes independent device testing.

<a id="tbl-1-01"></a>

**Table 1.1. Comparison of wardrobe management solutions**

| Criterion | Acloset [\[3\]](#ref-3) | Whering [\[4\]](#ref-4) | Stylebook [\[5\]](#ref-5) | CapsuleAI [\[2\]](#ref-2) |
| --- | --- | --- | --- | --- |
| Garment entry | Photos and shopping history | Photos, a template library, and retail sites | Photos or store images | Manual entry, single or multiple photos, or a catalog, with confirmation for each item |
| Organization and search | Digital wardrobe and style information | Search, filter, and browse the wardrobe | Categories, notes, and search while styling | Vietnamese descriptors, codes, and labels, with category and color filters |
| Outfit selection | Weather, plans, and selected items | Daily suggestions by style | Free-form layout and Outfit Shuffle | Validity checks, explanations, and replacement of a single slot |
| Usage tracking | Calendar and Style Stats | Cost per wear and statistics | Calendar, purchase price, and recorded wear count | Distinguishes wear events, feedback, and corrected events |
| Purchase assessment | Preview with an item of interest | Wishlist and inspiration | Place a store item in an outfit | Compare valid outfit counts before and after hypothetically adding an item |

These tools illustrate why reducing entry effort matters before users can be expected to maintain a log. Wear counts answer a retrospective question, whereas a purchase decision requires a comparison against the current wardrobe. The pages reviewed provide insufficient detail to compare how the products count additional outfits under identical conditions. We therefore make the basis of comparison, newly available outfits, and cases of insufficient data explicit in CapsuleAI. The limits of public information preclude any conclusion that other products lack equivalent functionality.

<a id="sec-1-3"></a>

## 1.3 Research Subjects and Scope

<a id="sec-1-3-1"></a>

### 1.3.1 Target Users and Research Subjects

The primary users are working adults who often have little time to choose an outfit. People seeking to make better use of their wardrobe and those weighing a purchase can use the same system, with particular interest in wear history and incremental utility, respectively. The research examines garment profiles, the relationship between garments and outfits, occasion-specific context, evidence of use, and the effect of a candidate garment on the set of valid outfits.

The use case model has one primary actor, the user. A visitor registering and a signed-in wardrobe owner represent different access states of this actor. The email delivery service, device location service, weather provider, and shopping destination support specific interactions [\[6\]](#ref-6).

<a id="sec-1-3-2"></a>

### 1.3.2 Scope

The system serves mobile users in Vietnam. Its scope includes accounts, private wardrobes, outfit coordination, wear logs, needs analysis, shopping advice, selective sharing, stylist conversations, previews on a generic model, the internal catalog, and multiple-photo import. Viewers of a shared post may access only the published material. A copy belongs to the person making it and confers no right to read the source wardrobe.

CapsuleAI's role in shopping ends with navigation to the external destination. The retailer manages its own transaction. Opening a link does not establish a purchase. Once the user actually owns the garment, adding it and reviewing its details is a separate action.

<a id="sec-1-4"></a>

## 1.4 Project Objectives

<a id="sec-1-4-1"></a>

### 1.4.1 Business Objectives

All four business objectives [\[1\]](#ref-1) use the confirmed wardrobe as their basis. Each deadline refers to the evaluation phase for the corresponding metric. The values in both tables are validation targets.

<a id="tbl-1-02"></a>

**Table 1.2. Business Objectives**

| ID | Objective | Measures | Deadline |
| --- | --- | --- | --- |
| BG-01 | Reduce digitization effort | Processing and confirmation time, number of corrections, and availability of manual entry | Integration validation and first use |
| BG-02 | Reduce the effort of choosing an outfit | Response latency, number of valid options, and self-reported effort | Performance evaluation and repeated use |
| BG-03 | Make better use of existing garments | Proportion of garments worn and number of distinct outfits in the same period | Successive usage periods |
| BG-04 | Improve purchasing decisions | Accuracy of the incremental outfit count and engagement with explanations and hypothetical outfits | Business validation and initial survey |

<a id="sec-1-4-2"></a>

### 1.4.2 Success Metrics

<a id="tbl-1-03"></a>

**Table 1.3. Success Metrics**

| ID | Success metric | Target | Measurement window |
| --- | --- | --- | --- |
| MET-Q02 | Garment processing after photo upload | 95th percentile of at most 5 seconds to a reviewable preview | Integration validation |
| MET-Q03 | First set of recommendations | 95th percentile below 3 seconds with exactly 100 garments | Performance validation |
| MET-Q04 | Distinct valid outfits | At least three when enough options exist | Each styling scenario |
| MET-Q05 | Ability to continue with manual entry | Manual entry available in every representative assistance failure scenario | Recovery validation |
| MET-Q06 | Cross-account access | No successful unauthorized access in the test suite | Authorization validation |
| MET-Q07 | Analytical correctness | Each additional outfit and the basis of coverage can be verified | Domain validation |
| MET-E01 | Confirmed garment count and setup time | Establish a baseline and reduce steps without imposing a garment quota | First use |
| MET-E02 | Effort to choose an outfit | Compare request frequency with self-reported time | First and subsequent uses |
| MET-E03 | Engagement and wear | Separate the proportion of sessions with reported wear, total events, and feedback | First and subsequent uses |
| MET-E04 | Utilization and outfit diversity | Increase utilization and observed combinations relative to baseline | Successive periods |
| MET-E05 | Corrections to suggestions | Compare by property and reduce necessary corrections | Entry workflow study period |
| MET-E06 | Interest in wardrobe gaps and incremental utility | Establish a baseline for reading explanations and viewing new outfits | Initial evaluation |
| MET-E07 | Return rate | Track cohorts that started in the same period | Subsequent follow-up periods |

A recommendation session with two intentional wear reports contributes one session to the numerator of the engagement rate and two events to activity statistics. Retrying an action after a network outage increases neither measure. Utilization calculations must use the same period and garment population and count each garment with at least one valid wear event once. An empty denominator supports no inference about trends. Behavioral metrics require an empirical baseline before growth targets can be set [\[2\]](#ref-2), [\[7\]](#ref-7).

<a id="sec-1-5"></a>

## 1.5 Functional Requirements

The user initiates the following activities. The system checks permissions for each object, distinguishes viewing from confirmed changes, and allows users to verify outcomes after a connection interruption [\[6\]](#ref-6), [\[7\]](#ref-7).

<a id="sec-1-5-1"></a>

### 1.5.1 Users and Access Control

<a id="tbl-1-04"></a>

**Table 1.4. User functions and access control**

| Use cases | Functional area | Conditions and outcomes |
| --- | --- | --- |
| [UC-001](#uc-001), [UC-002](#uc-002), [UC-003](#uc-003), [UC-004](#uc-004) | Registration, login, logout, and access recovery | Normalize email addresses, protect passwords, rotate refresh tokens, and revoke sessions within the appropriate scope. |
| [UC-005](#uc-005), [UC-006](#uc-006) | Providing context | Users may omit sensitive attributes, select a location manually, and continue without weather data. |

<a id="sec-1-5-2"></a>

### 1.5.2 Wardrobe Owners and Personal Decisions

<a id="tbl-1-05"></a>

**Table 1.5. Wardrobe management and personal decision support**

| Use cases | Functional area | Conditions and outcomes |
| --- | --- | --- |
| [UC-007](#uc-007), [UC-008](#uc-008), [UC-009](#uc-009), [UC-010](#uc-010) | Wardrobe maintenance | Review garments before saving, filter current items, edit against a revision, attach a photo, or remove a garment while preserving history. |
| [UC-011](#uc-011), [UC-012](#uc-012), [UC-013](#uc-013) | Outfit selection | Check mandatory constraints before ranking, replace a single slot, and record feedback against the correct target. |
| [UC-014](#uc-014), [UC-015](#uc-015), [UC-016](#uc-016), [UC-017](#uc-017) | Wear history | Record independent wear events, view them by their original local date, and correct or remove the intended event. |
| [UC-018](#uc-018), [UC-019](#uc-019), [UC-020](#uc-020) | Analysis | Measure utilization and coverage of each need and explain any shortfalls. |
| [UC-021](#uc-021), [UC-022](#uc-022), [UC-023](#uc-023) | Purchase assessment | Review candidates, compare incremental outfit counts, and follow a link at the user's discretion. |

<a id="sec-1-5-3"></a>

### 1.5.3 Viewers, Contributors, and Supporting Sources

<a id="tbl-1-06"></a>

**Table 1.6. Functions for viewers, contributors, and supporting sources**

| Use cases | Functional area | Conditions and outcomes |
| --- | --- | --- |
| [UC-024](#uc-024), [UC-025](#uc-025), [UC-026](#uc-026) | Community inspiration | View, like, follow, save, publish deliberately, and duplicate an outfit as a private draft. |
| [UC-027](#uc-027), [UC-028](#uc-028) | Conversation and preview | Maintain a single thread, identify the source of each card, and show a preview on a generic model. |
| [UC-029](#uc-029), [UC-030](#uc-030), [UC-031](#uc-031) | Wardrobe additions | Search the internal catalog, confirm a personal copy, or review each photo in a batch. |

The email service delivers recovery instructions in [UC-004](#uc-004). Location and weather services support [UC-006](#uc-006). The shopping destination handles navigation in [UC-023](#uc-023). CapsuleAI alone controls writes to the wardrobe and wear history.

<a id="sec-1-6"></a>

## 1.6 Data Requirements

<a id="sec-1-6-1"></a>

### 1.6.1 Garment Profiles and Controlled Vocabulary

Each garment has a separate identity, even when two garments share identical properties. The following thirteen properties are subject to entry rules [\[7\]](#ref-7), [\[8\]](#ref-8). Photos, provenance, timestamps, and revisions belong to profile management.

<a id="tbl-1-07"></a>

**Table 1.7. Garment properties reviewed by the user**

| No. | Property | Rule |
| --- | --- | --- |
| 1 | Category | Required. One of eight categories. |
| 2 | Subtype | One subtype within the selected category. |
| 3 | Color | Exactly one dominant color, including the Colorful option. |
| 4 | Material | A possibly empty set of distinct materials. |
| 5 | Pattern | At most one pattern. |
| 6 | Style | A set of distinct styles, independent of user preferences. |
| 7 | Fit | How closely the garment fits, for Tops only. |
| 8 | Neckline | Neckline type, for Tops only. |
| 9 | Sleeve Length | Length of the sleeves on Tops. |
| 10 | Length | A length from the list specific to Tops or Pants. |
| 11 | Silhouette | Trouser shape, for Pants only. |
| 12 | Brand | Up to 100 Unicode code points. Preserve meaningful text as entered and leave blank when unknown. |
| 13 | Price | Original purchase price reported by the user, expressed as a nonnegative decimal amount and an uppercase ISO 4217 currency code. |

<a id="tbl-1-08"></a>

**Table 1.8. Garment categories and subtypes**

| Category | Code | Subtypes |
| --- | --- | --- |
| Tops | `TOPS` | T-shirts, Long Sleeve T-shirts, Sleeveless T-shirts, Polo Shirts, Tanks & Camis, Crop Tops, Blouses, Shirts, Sweatshirts, Hoodies, Sweaters, Sweater Vests, Sports Tops, Bodysuits |
| Dresses/Jumpsuits | `DRESSES_JUMPSUITS` | Day Dress, T-Shirt Dress, Shirt Dress, Sweatshirt Dress, Sweater Dress, Jacket Dress, Suspender Dress, Jumpsuit, Party Dress, Mini Dress |
| Pants | `PANTS` | Jeans, Trousers, Dress Pants, Track Pants, Leggings, Shorts |
| Skirts | `SKIRTS` | Mini Skirts, Midi Skirts, Maxi Skirts |
| Outerwear | `OUTERWEAR` | Coats, Trench Coats, Fur Coats, Shearling Coats, Blazers, Jackets, Blousons, Varsity Jackets, Trucker Jackets, Biker Jackets, Cardigans, Zip Up Hoodies, Field Jackets, Sport Jackets, Fleece Jackets, Parkas, Down Jackets, Puffer Jackets, Vests |
| Shoes | `SHOES` | Sneakers, Slip Ons, Sports Shoes, Hiking Shoes, Boots, Combat Boots, Ugg Boots, Loafers & Loafer Mules, Boat Shoes & Moccasins, Flat Shoes, Heels, Sandals, Sandal Heels, Slides, Mule Heels |
| Bags | `BAGS` | Tote, Shoulder, Crossbody, Waist, Canvas, Backpacks, Duffel, Clutch, Briefcases, Drawstring, Suitcases |
| Headwear | `HEADWEAR` | Cap, Hats, Beanies, Berets, Fedoras, Sun Hats |

The integer part of a price may contain up to 12 digits. The system rejects precision beyond the currency's smallest unit without rounding. A price of 0 is a known value, distinct from an empty field. When changing categories, users must correct or clear values that no longer apply. Only Category and Color are required to save a garment. The NOT_EVALUATED status at save time gives no indication of suitability for an occasion.

<a id="sec-1-6-2"></a>

### 1.6.2 Provenance, Read Access, and Lifecycle

A staged photo belongs to the uploader and expires after 24 hours. Access to an attached photo requires an authorization check. Once removal is accepted, the garment immediately leaves the current wardrobe. Minimal identifying information preserves the meaning of historical outfits. The image object and unnecessary private data must be physically deleted within 30 days. The same deletion deadline applies to the relevant data of a removed wear event, leaving other events intact.

Feedback is stored by user, target type, and source. Context comprises long-term preferences, common needs, and request-specific choices. Location serves only the selected context. Within 90 days, the system deletes, aggregates, or de-identifies user-linked measurement data. Personal data must not be used for training or shared beyond authorized purposes. Analytical results depend on their input basis and must be recalculated or marked outdated when that basis changes [\[7\]](#ref-7), [\[9\]](#ref-9).

<a id="sec-1-7"></a>

## 1.7 Interface, Hardware, and Software Requirements

The product covers network-connected devices running Android 10 or later and iOS 15 or later. Readable messages must distinguish loading, absence of data, access denial, and service failure. Section 3.4 illustrates an iPhone layout. On iPad, the column count increases with available width. English labels match the interface. Vietnamese usability evaluation applies specifically to localized journeys.

The application requests camera, photo library, and location permissions only during the relevant action. Denying camera access still permits authorized photo selection or manual entry. Enlarging the text must leave the confirmation action visible on the review screen. The server requires a Java runtime, durable relational storage, private image storage, and protected connections to external services. Section 4.1 specifies reproducible measurement conditions.

<a id="sec-1-8"></a>

## 1.8 Nonfunctional Requirements

The scenarios below express quality requirements as observable stimuli and responses. Every change must preserve user privacy and accepted records [\[7\]](#ref-7), [\[10\]](#ref-10).

<a id="tbl-1-09"></a>

**Table 1.9. Quality attributes and validation scenarios**

| Quality attribute | Quality target | System implications |
| --- | --- | --- |
| Security · ASR-SEC-001 | When another account requests private images or wardrobe data, the scenario set allows 0 successful unauthorized accesses. | Check both session and object ownership even when the garment ID is known. |
| Privacy · ASR-SEC-002 | Cease use immediately upon removal. The deletion deadline is 30 days for data subject to removal and 90 days for user-linked measurements. | Maintain cleanup work that can resume after failure. |
| Reliability · ASR-REL-001 | After a response is lost following a write, retrying the same intent has only one effect. | Persist the key and outcome together across restarts. |
| Conceptual integrity · ASR-CON-001 | When garment order or context changes, count only distinct sets evaluated on the same basis. | Do not present insufficient evidence as a result of 0. |
| Performance · ASR-PERF-001 | After image receipt, processing p95 ≤ 5 seconds. With 100 garments, recommendation p95 < 3 seconds. | Measure time to a usable result, including work beyond the query. |
| Interoperability · ASR-INT-001 | Weather must not delay evaluation by more than 2 seconds. All representative entry assistance failures allow manual input. | Isolate dependency failures and retain applicable validity constraints. |
| Availability and recovery · ASR-REL-002 | After an incident recoverable by restart, restore core functions within 5 minutes. | Compare profiles before and after recovery and retain recorded actions. |
| Usability · ASR-USE-001 | At least 5 representative users, with a target of ≥ 80% unaided completion for each task. No unresolved critical blockers. | Check messages, navigation, and error recovery. |
| Accessibility | Primary actions remain usable at text scaling up to 200%. Touch targets are approximately 48 dp on Android and 44 pt on iOS. | Test with TalkBack and VoiceOver and avoid reliance on color alone. |
| Scalability | 20 concurrently active authenticated users cause no ownership confusion, state corruption, or duplicate effects. | Test contention alongside processing time. |
| Testability and support · ASR-TEST-001 | An investigation can correlate request outcomes, durations, and reasons for limitations without exposing secrets. | Separate verification evidence from personal content. |
| Maintainability | Business contracts remain stable when providers change, and dependency boundary checks continue to pass. | Isolate translation in adapters. |

<a id="sec-2"></a>

# Chapter 2. Theoretical Foundations

<a id="sec-2-1"></a>

## 2.1 Programming Languages and Tools

Adding a shirt can involve a screen, a data transfer protocol, authentication, image validation, and a transaction to save the profile. We selected technologies for the responsibility at each boundary and verified versions against the build configurations and dependency declarations of both applications [\[11\]](#ref-11).

<a id="sec-2-1-1"></a>

### 2.1.1 Java 21 and Spring Boot 4.1.1

#### Introduction

Java represents business types such as monetary amounts with currencies and sets of materials. Spring Boot brings configuration, HTTP handlers, and infrastructure access components together in a standalone application [\[12\]](#ref-12).

#### Advantages

Explicit types help detect incorrectly supplied property codes. Centralized dependency configuration makes it easier to substitute storage components in tests.

#### Disadvantages

Starting an application context consumes more resources than testing a rule in plain Java. Dependencies on framework classes in the model also increase the cost of change.

#### Rationale for Selection

Manual entry, catalog import, and bulk import must share the rules for saving a shirt. Java encapsulates these rules in domain classes, and Spring wires the collaborating components at startup.

<a id="sec-2-1-2"></a>

### 2.1.2 Spring Security, JWT, and Session Management

#### Introduction

Spring Security processes requests carrying a Bearer access token. After verifying the JWT, the system checks the persistent session to identify the current user [\[13\]](#ref-13).

#### Advantages

The same checks protect JSON responses and image streams. Logout takes effect for the corresponding session even if the JWT has yet to expire.

#### Disadvantages

Session validation adds a query and makes access dependent on the ability to read session state. Concurrent refresh requests may reuse an already consumed token.

#### Rationale for Selection

Access to wardrobes and personal photos must be revocable on demand. The application coordinates a single refresh for a given session, while the server manages token rotation and detects reuse.

<a id="sec-2-1-3"></a>

### 2.1.3 Spring JDBC and JdbcClient

#### Introduction

JDBC sends statements and parameters to PostgreSQL. JdbcClient supports query definition, parameter binding, and mapping results to application types [\[14\]](#ref-14).

#### Advantages

Ownership, current state, and revision conditions appear directly in update statements. Lock order and affected row counts can be inspected.

#### Disadvantages

We must keep column mappings and Java types consistent, including when a query combines multiple value sets. Syntax errors require detection against a real database.

#### Rationale for Selection

Garment edits must distinguish a no-op from a revision mismatch or loss of access. Explicit queries provide precise control over when to replace material and style rows.

<a id="sec-2-1-4"></a>

### 2.1.4 PostgreSQL and Flyway

#### Introduction

PostgreSQL manages a single relational database with domain-specific schemas. Flyway maintains the version order of structural changes [\[15\]](#ref-15), [\[16\]](#ref-16).

#### Advantages

Transactions protect the garment, photo association, and confirmation outcome together. Uniqueness constraints hold even when requests originate on separate threads.

#### Disadvantages

Long-running queries may extend lock duration. Column changes must account for existing data and application compatibility during upgrades.

#### Rationale for Selection

Confirming each photo in a batch requires local atomicity. Ordered migration scripts also allow the team to retest the relocation of tables into a dedicated schema.

<a id="sec-2-1-5"></a>

### 2.1.5 Amazon Simple Storage Service

#### Introduction

Amazon S3 provides private object storage for images identified by key. PostgreSQL holds metadata and association permissions. Policies blocking public access help keep images private [\[17\]](#ref-17).

#### Advantages

Image retrieval is separate from list queries. Abandoned objects can be cleaned up without loading all binary data into the profile transaction.

#### Disadvantages

An object write and a database commit can succeed independently. Deletion by key must also account for versioning and replication policies.

#### Rationale for Selection

The system records intent before upload and attaches only ready photos. The server delivers content after authorization and keeps object keys out of the user interface.

<a id="sec-2-1-6"></a>

### 2.1.6 Transactional Email over SMTP

#### Introduction

SMTP transfers email between sending and receiving components [\[18\]](#ref-18). A transactional email service delivers recovery instructions to the associated address.

#### Advantages

Email delivery is separate from password authentication. Users can resume the process from valid instructions.

#### Disadvantages

Acceptance by a mail server does not guarantee immediate delivery. A delayed message may contain a superseded link.

#### Rationale for Selection

The system validates links at the time of use and permits requests for fresh instructions. The outward response remains consistent even for addresses with no account.

<a id="sec-2-1-7"></a>

### 2.1.7 Open-Meteo and Environmental Data

#### Introduction

Open-Meteo provides current conditions for given coordinates and an effective time [\[19\]](#ref-19). OpenMeteoWeatherProvider maps modeled meteorological data to the application's weather concepts.

#### Advantages

Manually chosen and device-provided locations use the same request. Data timestamps allow freshness checks.

#### Disadvantages

Network latency, stale readings, or incorrect units can render a technically successful response unusable.

#### Rationale for Selection

The system sends rounded coordinates with fixed parameters. A shared deadline and an explicit weather-unavailable state preserve the styling constraints that can still be determined.

<a id="sec-2-1-8"></a>

### 2.1.8 REST and OpenAPI

#### Introduction

The HTTP interface represents resources as JSON and transfers images through an appropriate content channel. OpenAPI 3.1.0 describes paths, requests, responses, and authentication requirements [\[20\]](#ref-20).

#### Advantages

The contract specifies optional values, revision preconditions, and error codes. Published operations can be checked against actual handlers.

#### Disadvantages

Message structures alone cannot fully express competition between devices or the consequences of losing a response.

#### Rationale for Selection

A single garment addition can require several HTTP operations. The specification and sequence diagram together explain when the record represents an owned garment.

<a id="sec-2-1-9"></a>

### 2.1.9 TypeScript, React Native, and Expo

#### Introduction

TypeScript describes property types and navigation parameters. React Native 0.88.1 builds interfaces from native device components [\[21\]](#ref-21). The project uses Expo SDK 58 with utilities for selecting photos and opening external pages.

#### Advantages

Screen code and validation functions can share type contracts. Users invoke camera and library capabilities through explicit actions.

#### Disadvantages

Static types cannot validate network content. Operating system permissions, safe areas, and font sizes vary across devices.

#### Rationale for Selection

Separating garment review from photo selection lets a single form serve multiple sources. We examine permission denial and return to the application as separate paths.

<a id="sec-2-1-10"></a>

### 2.1.10 Expo Router

#### Introduction

Expo Router maps files in the app directory to routes and uses nested layouts to organize navigation stacks and tabs [\[22\]](#ref-22).

#### Advantages

A dynamic route can be traced to its detail screen. Full-screen filters preserve the path back to the wardrobe.

#### Disadvantages

Route parameters may be invalid or refer to a recently removed garment. File organization provides no automatic read authorization.

#### Rationale for Selection

The item/[id] route carries the garment ID. The screen validates the parameter and retrieves current state, keeping the full private profile out of the address.

<a id="sec-2-1-11"></a>

### 2.1.11 TanStack Query and Zustand

#### Introduction

TanStack Query v5 coordinates reads by query key and invalidates data that needs reloading [\[23\]](#ref-23). Zustand v5 manages interaction state such as the quick actions panel and photo selection progress.

#### Advantages

Lists can refresh independently of opening a picker. Import progress can collapse into an accessory bar when the user switches screens.

#### Disadvantages

Copies of a profile stored in two places can diverge. Query keys that lack account scope can expose data when users switch accounts.

#### Rationale for Selection

The server retains accepted outcomes. The application separates temporary selections from retrieved data and clears private state in accordance with the session lifecycle.

<a id="sec-2-1-12"></a>

### 2.1.12 Zod and Uniwind

#### Introduction

Zod v4 validates incoming values at runtime at the data boundary. Uniwind applies color, spacing, and typography conventions to React Native components [\[11\]](#ref-11).

#### Advantages

The client detects malformed responses before display. Buttons, labels, and selected states look consistent across screens.

#### Disadvantages

Validation schemas must keep pace with the contract. A shared presentation layer may not suit every text size and interaction pattern.

#### Rationale for Selection

The client distinguishes data errors from HTTP errors. The design system uses teal for selections and text to communicate errors or missing information.

<a id="sec-2-1-13"></a>

### 2.1.13 Maven and Testing Tools

#### Introduction

Maven Wrapper pins the build tool. JUnit Jupiter, AssertJ, and Mockito support behavioral testing. Testcontainers provides an isolated database, and ArchUnit checks dependencies [\[11\]](#ref-11).

#### Advantages

Fast domain rule checks can precede testing actual contention in PostgreSQL. Dependency constraints can be checked repeatedly as code changes.

#### Disadvantages

Integration tests require a container runtime and startup time. Isolated unit tests cannot establish lock order.

#### Rationale for Selection

We use Surefire for fast tests and Failsafe for integration tests. Required reports help detect when the tools skip an important test group.

<a id="sec-2-1-14"></a>

### 2.1.14 Docker, GitHub Actions, and GHCR

#### Introduction

Docker packages the application with its runtime. GitHub Actions coordinates verification, container image builds, and image testing. GitHub Container Registry (GHCR) serves as the container image registry for distributed releases [\[24\]](#ref-24).

#### Advantages

The same verified JAR goes into the container image. Content identifiers allow a specific release to be retrieved again.

#### Disadvantages

The registry requires publication permissions and version management. Even an image that passes a smoke test needs appropriate data configuration and monitoring in the operating environment.

#### Rationale for Selection

The workflow publishes only tested images. Distribution remains separate from the decision to introduce a release into the environment serving users.

<a id="sec-2-2"></a>

## 2.2 AI Models Used

<a id="sec-3"></a>

# Chapter 3. System Analysis and Design

<a id="sec-3-1"></a>

## 3.1 System Architecture

Deciding where a fact belongs matters most when several operations occur concurrently. A newly uploaded photo may be canceled, a garment in an outfit may be removed, and a request to record wear may arrive twice. The architecture assigns responsibility to the party authorized to confirm each fact. Other components can use that fact only through a defined contract [\[25\]](#ref-25).

<a id="sec-3-1-1"></a>

### 3.1.1 Logical View

Within what scope is a fact authoritative? Wardrobe determines which garments the user still owns. Outfit Advice and Use determines which outfits are valid for a particular request. A candidate can enable many hypothetical outfits while remaining outside the user's holdings. The figure shows five business contexts and a supporting measurement capability within the same application. The four architecture views show the scope of the repository draft at the dates indicated. Section 3.3 distinguishes the tables created by the migrations from the additional designs proposed here.

<a id="fig-3-01"></a>

![System boundary and module responsibilities](assets/diagrams/logical.svg)

[Open full-size SVG](assets/diagrams/logical.svg)

**Figure 3.1. System boundary and module responsibilities**

<a id="tbl-3-01"></a>

**Table 3.1. Responsibilities and contracts across domains**

| Component | Authoritative information | Contracts and limits |
| --- | --- | --- |
| Identity | Accounts, sessions, and recovery | AuthenticatedAccount conveys a verified identity. Other domains receive neither passwords nor refresh tokens. |
| Personal Context | Styles, needs, optional declarations, location, and weather | CurrentPersonalContext.find returns DeclaredPersonalContext or indicates absence for styles and needs. Location data has its own revision and time basis. |
| Wardrobe | Garments, private photos, catalog index, and individual import confirmations | Provides current garment data and minimal identifying information after removal. The catalog supplies reference information only. |
| Outfit Advice and Use | Outfits, validity, feedback, wear events, and outfit interactions | Provides distinct outfits for a given context. A published post is a limited representation of an outfit, independent of the wardrobe profile. |
| Wardrobe Intelligence | Evidence of utilization, coverage, gaps, and incremental utility | Consumes data published by its owners. Returns the calculation basis and indicates whether the evidence is sufficient. |
| Product Measurement | Minimized measurement events | Receives information needed for aggregation. An intake failure does not reverse the primary business operation. |

For the extended capabilities, the design proposed in this report places the catalog in the domain that manages garment descriptions and places inspiration, conversation, and preview in the domain responsible for outfit use. This allocation limits what crosses boundaries. For example, a preview requires only the authorized representation of the selected outfit. Sending a photo to the stylist does not grant it wardrobe write access. The weather contract returns results for the selected location independently of the style retrieval contract.

<a id="sec-3-1-2"></a>

### 3.1.2 Runtime View

<a id="sec-3-1-2-1"></a>

#### 3.1.2.1 Login and Refresh Token Rotation

Login creates a separate session for the device. Each refresh consumes a single token within a transaction. When the system detects reuse, it revokes the associated session. If a refresh response is lost, resubmitting the old token may require the user to log in again.

<a id="fig-3-02"></a>

![Interactions during login and refresh token rotation](assets/diagrams/runtime-1.svg)

**Figure 3.2. Interactions during login and refresh token rotation**

<a id="sec-3-1-2-2"></a>

#### 3.1.2.2 Adding a Garment with a Photo or by Manual Entry

Image data undergoes validation before attachment. The write to S3 occurs outside the garment transaction. Users can omit the photo. If the confirmation response is lost, the original operation key allows the result to be retrieved without creating another garment.

<a id="fig-3-03"></a>

![Interactions when adding a garment with a photo or by manual entry](assets/diagrams/runtime-2.svg)

**Figure 3.3. Interactions when adding a garment with a photo or by manual entry**

<a id="sec-3-1-2-3"></a>

#### 3.1.2.3 Confirming Individual Batch Items

A batch contains at most 20 items, and an owner may have up to three active batches. The per-photo limit yields a maximum of 300,000,000 bytes for 20 photos. Batches expire after seven days, while staged photos have independent expiration times. The application uploads photos sequentially and keeps draft edits on the client.

<a id="fig-3-04"></a>

![Interactions when confirming individual batch items](assets/diagrams/runtime-3.svg)

**Figure 3.4. Interactions when confirming individual batch items**

<a id="sec-3-1-2-4"></a>

#### 3.1.2.4 Selecting an Outfit and Recording Wear

Viewing options is a read-only operation. When the user selects Wear This Today, the system rechecks access and validity because the wardrobe may have changed since the recommendation. History uses the event's local date. Like and Dislike have their own target and transaction.

<a id="fig-3-05"></a>

![Interactions when selecting an outfit and recording wear](assets/diagrams/runtime-4.svg)

**Figure 3.5. Interactions when selecting an outfit and recording wear**

<a id="sec-3-1-2-5"></a>

#### 3.1.2.5 Assessing the Utility of a Potential Purchase

Both evaluations use the same weather, priorities, garment identities, and rule version. Any change that undermines comparability must be disclosed. Viewing a candidate does not initiate a garment write transaction.

<a id="fig-3-06"></a>

![Interactions when assessing the utility of a potential purchase](assets/diagrams/runtime-5.svg)

**Figure 3.6. Interactions when assessing the utility of a potential purchase**

Stopping a batch requires an exclusive lock on the batch. Committed items remain intact. Import can proceed only after the batch state check succeeds. Replacing an expired photo does not reopen a stopped batch.

<a id="sec-3-1-3"></a>

### 3.1.3 Implementation View

At runtime, requests flow from the controller to the application service and then to PostgreSQL. At compile time, the JDBC adapter depends on a port interface declared by the application layer. These directions differ because the business service need not know which library executes the query.

<a id="fig-3-07"></a>

**(a) Repository Implementation View** · [Open full-size SVG][view-3-7-a]

![Module boundaries, application ports, adapters, and the local application event](assets/diagrams/implementation.svg)

[view-3-7-a]: assets/diagrams/implementation.svg

**(b) Application dependencies** · [Open full-size SVG][view-3-7-b]

![Mobile application and Java module dependencies on the HTTP contract](assets/diagrams/implementation-contract.svg)

[view-3-7-b]: assets/diagrams/implementation-contract.svg

**Figure 3.7. Implementation view and source dependencies at application ports**

For example, WardrobeGarmentController receives web input and passes the command's meaning to ReviseGarmentService. The service merges supplied fields with the existing profile, validates the entire GarmentProfile, and requests a conditional write through the port. JdbcGarmentRepository executes the statement against the owner, revision, and active state. An unchanged result leaves the revision unchanged. Configuration binds outer classes to inner interfaces. In panel (b), the dashed line between the two applications represents their dependency on the exchange contract. The pink dotted arrow in panel (a) denotes a local application event.

<a id="sec-3-1-4"></a>

### 3.1.4 Deployment View

The deployment separates the untrusted device zone, HTTPS entry point, business process, data zone, and external services. The dashed arrow in panel (b) represents software distribution. User traffic bypasses the container image registry.

<a id="fig-3-08"></a>

**(a) Repository Deployment View** · [Open full-size SVG][view-3-8-a]

![Trust boundaries and runtime communication paths](assets/diagrams/deployment.svg)

[view-3-8-a]: assets/diagrams/deployment.svg

**(b) Release distribution** · [Open full-size SVG][view-3-8-b]

![Delivery of the selected server image from GHCR and the separate paths for application traffic](assets/diagrams/deployment-delivery.svg)

[view-3-8-b]: assets/diagrams/deployment-delivery.svg

**Figure 3.8. Deployment zones and release distribution through GHCR**

The server receives secrets through operational configuration, and each service receives only the permissions it needs. Private image storage blocks public access. The deletion policy requires verification that storage versioning is disabled and that no object lock or uncontrolled recovery copy interferes with deletion. Using S3 does not dictate where Java or PostgreSQL runs. The runtime environment must monitor image processing resources to prevent decoding load from blocking login or wardrobe browsing.

<a id="sec-3-1-5"></a>

### 3.1.5 Architectural Decisions

We compare the alternatives by their effects on user journeys and the cost of controlling deviations. ADA identifiers follow the decision analysis and selection records [\[26\]](#ref-26), [\[27\]](#ref-27). Each alternative column represents an option actually considered.

<a id="sec-3-1-5-1"></a>

#### 3.1.5.1 ADA-001 — Business Core Organization

**Context**

Confirming a batch item changes the photo, garment, and import item together. Dividing write authority could leave an accepted item without a corresponding garment.

**Alternatives Considered**

A. Modular monolith · B. Shared layered monolith · C. Microservices

**Comparison and Trade-offs**

<a id="tbl-3-02"></a>

**Table 3.2. ADA-001 — Business Core Organization**

| Criterion | Modular monolith | Shared layered monolith | Microservices |
| --- | --- | --- | --- |
| Advantages | Local transactions and clear boundaries | Fewer components to initialize | Independent scaling |
| Trade-offs | Dependency checks required | Easy to cross business boundaries | Distributed failure handling |

**Decision**

We selected option A (Modular monolith).

**Rationale**

Closely related changes can commit together while each domain retains authority over its rules.

**Impact**

Release the core as one version, automate architecture checks, and maintain a separate image processing runtime.

<a id="sec-3-1-5-2"></a>

#### 3.1.5.2 ADA-002 — Business Application Runtime

**Context**

A session refresh must coordinate authentication, checks for used tokens, and multiple row updates with a consistent outcome.

**Alternatives Considered**

A. Java with Spring Boot · B. Python for the core

**Comparison and Trade-offs**

<a id="tbl-3-03"></a>

**Table 3.3. ADA-002 — Business Application Runtime**

| Criterion | Java with Spring Boot | Python for the core |
| --- | --- | --- |
| Advantages | Explicit types, transactions, and security support | Convenient access to the image processing ecosystem |
| Trade-offs | Component lifecycle configuration required | Equivalent session and transaction management must be organized separately |

**Decision**

We selected option A (Java with Spring Boot).

**Rationale**

Java unifies HTTP handling, session checks, and JDBC access in the core while allowing image analysis to use a separate runtime.

**Impact**

Keep boundary DTOs separate from the domain and test compatibility when the contract with the separate process changes.

<a id="sec-3-1-5-3"></a>

#### 3.1.5.3 ADA-003 — Primary State Storage

**Context**

Normalized email addresses must be unique. Adding a garment must create its profile and related value sets together.

**Alternatives Considered**

A. PostgreSQL · B. MongoDB · C. Two primary stores

**Comparison and Trade-offs**

<a id="tbl-3-04"></a>

**Table 3.4. ADA-003 — Primary State Storage**

| Criterion | PostgreSQL | MongoDB | Two primary stores |
| --- | --- | --- | --- |
| Advantages | Relational keys, constraints, and transactions | Document flexibility | Optimization by data structure |
| Trade-offs | Schema versioning required | Relationships across documents are difficult to track | Discrepancies must be resolved when one store fails |

**Decision**

We selected option A (PostgreSQL).

**Rationale**

Relational records contain enough information to resolve competing confirmations. No second store with equal authority over the profile is necessary.

**Impact**

Each domain has its own schema and versioned changes. Image binaries remain outside the database.

<a id="sec-3-1-5-4"></a>

#### 3.1.5.4 ADA-004 — Image Processing Boundary

**Context**

Image processing has its own resource requirements and lifecycle. Results must return to the review screen before they can affect the wardrobe.

**Alternatives Considered**

A. Private Python process · B. Same process as the core · C. Managed external service

**Comparison and Trade-offs**

<a id="tbl-3-05"></a>

**Table 3.5. ADA-004 — Image Processing Boundary**

| Criterion | Private Python process | Same process as the core | Managed external service |
| --- | --- | --- | --- |
| Advantages | Isolated dependencies and resources | Less network communication | Lower operational effort |
| Trade-offs | Data transfer costs | Failures can affect other requests | External image transfers require controls |

**Decision**

We selected option A (Private Python process).

**Rationale**

A separate boundary limits the data supplied and distinguishes a suggested result from a confirmed write command.

**Impact**

Only the core may invoke analysis. Manual entry remains available when the result is unusable.

<a id="sec-3-1-5-5"></a>

#### 3.1.5.5 ADA-005 — Delivery of Assisted Results

**Context**

Users reviewing a garment need to know when information becomes editable and when to continue manually.

**Alternatives Considered**

A. Bounded synchronous interaction · B. Durable asynchronous job · C. Hybrid approach

**Comparison and Trade-offs**

<a id="tbl-3-06"></a>

**Table 3.6. ADA-005 — Delivery of Assisted Results**

| Criterion | Bounded synchronous interaction | Durable asynchronous job | Hybrid approach |
| --- | --- | --- | --- |
| Advantages | One clear outcome per request | Resumption after interruption | Flexibility for different processing times |
| Trade-offs | Requests holding resources must be limited | More pending states and late responses to handle | Two completion paths require reconciliation |

**Decision**

We selected option A (Bounded synchronous interaction).

**Rationale**

A complete response within a time limit allows immediate fallback to manual entry when a reliable result is unavailable.

**Impact**

Late results must never overwrite reviewed profiles. Each image in a batch has an independent confirmation.

<a id="sec-3-1-5-6"></a>

#### 3.1.5.6 ADA-006 — External Service Integration

**Context**

A weather provider failure must be expressed in contextual terms that users can understand.

**Alternatives Considered**

A. Narrow ports and adapters · B. Direct SDK use in business logic

**Comparison and Trade-offs**

<a id="tbl-3-07"></a>

**Table 3.7. ADA-006 — External Service Integration**

| Criterion | Narrow ports and adapters | Direct SDK use in business logic |
| --- | --- | --- |
| Advantages | Isolates units, failures, and formats | Less initial integration code |
| Trade-offs | Mappings require maintenance | Provider changes affect many workflows |

**Decision**

We selected option A (Narrow ports and adapters).

**Rationale**

The adapter can reject implausible timestamps or responses in incorrect units before they enter business rules.

**Impact**

Test both the internal contract and the actual service boundary. Exclude superfluous provider data from profiles.

<a id="sec-3-1-5-7"></a>

#### 3.1.5.7 ADA-007 — Image Storage and Delivery

**Context**

Images are large and can be displayed only after the requester's rights to the garment have been verified.

**Alternatives Considered**

A. Private object storage · B. Binary database column · C. Dedicated persistent file system

**Comparison and Trade-offs**

<a id="tbl-3-08"></a>

**Table 3.8. ADA-007 — Image Storage and Delivery**

| Criterion | Private object storage | Binary database column | Dedicated persistent file system |
| --- | --- | --- | --- |
| Advantages | Separate image storage and read authorization | Shared transaction with the profile | Simple access on one host |
| Trade-offs | Two resources to reconcile | Higher backup and read load | Difficult to share and relocate |

**Decision**

We selected option A (Private object storage).

**Rationale**

Amazon S3 stores the object, while the server controls access and delivers the content. Garment details remain available even if image retrieval fails.

**Impact**

Track staging, handle abandoned objects, and verify physical deletion obligations.

<a id="sec-3-1-5-8"></a>

#### 3.1.5.8 ADA-008 — Session and Recovery Authority

**Context**

After a password reset on one device, other sessions for that account must become invalid.

**Alternatives Considered**

A. Primary database · B. Separate persistent Redis store · C. Database with Redis acceleration

**Comparison and Trade-offs**

<a id="tbl-3-09"></a>

**Table 3.9. ADA-008 — Session and Recovery Authority**

| Criterion | Primary database | Separate persistent Redis store | Database with Redis acceleration |
| --- | --- | --- | --- |
| Advantages | Same transaction as the password change | Specialized session operations | Potential reduction in read load |
| Trade-offs | Additional session validation read | Revocation must be synchronized with account state | Risk of stale authorization results |

**Decision**

We selected option A (Primary database).

**Rationale**

A single authority allows account-wide revocation within the password reset commit.

**Impact**

Check session validity even for unexpired JWTs and distinguish single-session logout from account recovery.

<a id="sec-3-1-5-9"></a>

#### 3.1.5.9 ADA-009 — Logical Action Idempotency

**Context**

Losing a response after commit leaves the device unable to conclude that an addition failed.

**Alternatives Considered**

A. Database coordination · B. Temporary in-memory tracking only · C. Events and independent projections

**Comparison and Trade-offs**

<a id="tbl-3-10"></a>

**Table 3.10. ADA-009 — Logical Action Idempotency**

| Criterion | Database coordination | Temporary in-memory tracking only | Events and independent projections |
| --- | --- | --- | --- |
| Advantages | Durable keys and effects together | Fast lookup | Decoupled processing |
| Trade-offs | Minimal identifiers must be managed | Information lost when the process stops | Delay before results are readable |

**Decision**

We selected option A (Database coordination).

**Rationale**

Binding the key, owner, content, and result in one transaction distinguishes a retry from an intent to add another identical garment.

**Impact**

Compare the original content fingerprint even after edits. Replaying a request after removal never restores the garment.

<a id="sec-3-1-5-10"></a>

#### 3.1.5.10 ADA-010 — Timing of Advice Computation

**Context**

Removing a single pair of trousers can invalidate multiple recommendations and shopping calculations.

**Alternatives Considered**

A. Request-time evaluation · B. Extensive precomputation · C. Hybrid approach with basis checks

**Comparison and Trade-offs**

<a id="tbl-3-11"></a>

**Table 3.11. ADA-010 — Timing of Advice Computation**

| Criterion | Request-time evaluation | Extensive precomputation | Hybrid approach with basis checks |
| --- | --- | --- | --- |
| Advantages | Reads current data | Fast results on a hit | Conditional reuse |
| Trade-offs | Higher cost per request | Many results to invalidate after changes | Difficult to prove completeness of the key identifying the evaluation basis |

**Decision**

We selected option A (Request-time evaluation).

**Rationale**

Computing from current sources with shared outfit identity rules makes the incremental count comparable with the preview list.

**Impact**

Measure end-to-end latency, flag outdated results when the basis changes, and require reassessment.

<a id="sec-3-1-5-11"></a>

#### 3.1.5.11 ADA-011 — Caching Strategy

**Context**

A cached result that omits the wardrobe revision or occasion can return invalid advice.

**Alternatives Considered**

A. No dedicated cache · B. Application cache · C. Distributed Redis

**Comparison and Trade-offs**

<a id="tbl-3-12"></a>

**Table 3.12. ADA-011 — Caching Strategy**

| Criterion | No dedicated cache | Application cache | Distributed Redis |
| --- | --- | --- | --- |
| Advantages | Less risk of stale data | Low retrieval cost | Shared cached data |
| Trade-offs | Reread the source when needed | Processes can diverge | Additional infrastructure and eviction logic |

**Decision**

We selected option A (No dedicated cache).

**Rationale**

There is insufficient quantitative evidence to justify the consistency costs of another cache layer. Timestamped weather evidence is domain data.

**Impact**

Monitor queries and computation time. Consider result caching only after identifying a bottleneck and invalidation rules.

<a id="sec-3-1-5-12"></a>

#### 3.1.5.12 ADA-012 — Background Task Coordination

**Context**

Image deletion may fail after wardrobe removal has committed.

**Alternatives Considered**

A. Explicit coordination in the core · B. In-process events · C. Message broker

**Comparison and Trade-offs**

<a id="tbl-3-13"></a>

**Table 3.13. ADA-012 — Background Task Coordination**

| Criterion | Explicit coordination in the core | In-process events | Message broker |
| --- | --- | --- | --- |
| Advantages | Records work alongside the primary change | Reduces direct coupling | Distributes to multiple recipients |
| Trade-offs | Must manage retry timing | Must prevent lost work on shutdown | Additional operations and duplicate handling |

**Decision**

We selected option A (Explicit coordination in the core).

**Rationale**

A work table with time-limited claims suffices for photo cleanup, even if the process stops between steps.

**Impact**

Avoid holding transactions during network waits. An expired claim can be acquired again safely.

<a id="sec-3-1-5-13"></a>

#### 3.1.5.13 ADA-013 — Runtime Resource Allocation

**Context**

Image decoding may consume resources needed for wardrobe reads and authentication.

**Alternatives Considered**

A. Compact supervised deployment · B. Dedicated host per process · C. Orchestrated replicas

**Comparison and Trade-offs**

<a id="tbl-3-14"></a>

**Table 3.14. ADA-013 — Runtime Resource Allocation**

| Criterion | Compact supervised deployment | Dedicated host per process | Orchestrated replicas |
| --- | --- | --- | --- |
| Advantages | Process separation and durable data | Stronger isolation | Flexible scaling |
| Trade-offs | Resource contention must be controlled | More network configuration | Several infrastructure layers to manage |

**Decision**

We selected option A (Compact supervised deployment).

**Rationale**

Per-process limits and recovery monitoring meet validation objectives with fewer operational failure points.

**Impact**

Keep data independent of the container lifecycle. Consider separate hosts if sustained contention is observed.

<a id="sec-3-1-5-14"></a>

#### 3.1.5.14 ADA-014 — Observability

**Context**

When a confirmation response is lost, operators need to trace the request without copying private data.

**Alternatives Considered**

A. Minimal structured logging · B. Ad hoc text logging · C. Comprehensive tracing platform

**Comparison and Trade-offs**

<a id="tbl-3-15"></a>

**Table 3.15. ADA-014 — Observability**

| Criterion | Minimal structured logging | Ad hoc text logging | Comprehensive tracing platform |
| --- | --- | --- | --- |
| Advantages | Correlates failures, duration, and outcomes | Minimal setup | In-depth analysis across services |
| Trade-offs | Rules needed to exclude sensitive fields | Hard to aggregate and audit access | High cost and greater exposure of data |

**Decision**

We selected option A (Minimal structured logging).

**Rationale**

A few stable fields suffice to distinguish dependency bottlenecks, revision conflicts, and slow photo cleanup.

**Impact**

Specify permitted log fields, restrict read access, and test error paths for leakage.

<a id="sec-3-1-5-15"></a>

#### 3.1.5.15 ADA-015 — Internal Module Architecture

**Context**

Minimum save requirements must be testable independently of HTTP, image storage, and query mechanisms.

**Alternatives Considered**

A. Traditional layering · B. Pragmatic Clean Architecture · C. Framework-oriented organization

**Comparison and Trade-offs**

<a id="tbl-3-16"></a>

**Table 3.16. ADA-015 — Internal Module Architecture**

| Criterion | Traditional layering | Pragmatic Clean Architecture | Framework-oriented organization |
| --- | --- | --- | --- |
| Advantages | Recognizable roles | Dependencies point toward policy | Fewer intermediate layers |
| Trade-offs | Services can acquire infrastructure dependencies | Ports needed at genuine boundaries | Rules difficult to isolate from the framework |

**Decision**

We selected option B (Pragmatic Clean Architecture).

**Rationale**

Domain rules are shared across entry sources. Adapters handle format validation and persistence.

**Impact**

Use architecture checks to preserve domain independence. Introduce a port only for interactions that need substitution or verification.

<a id="sec-3-1-5-16"></a>

#### 3.1.5.16 ADA-016 — Data Ownership

**Context**

Reading preferences directly from a neighboring table propagates storage changes into the outfit domain.

**Alternatives Considered**

A. Unrestricted table sharing · B. One PostgreSQL database with owner-specific schemas · C. Separate database per domain

**Comparison and Trade-offs**

<a id="tbl-3-17"></a>

**Table 3.17. ADA-016 — Data Ownership**

| Criterion | Unrestricted table sharing | One PostgreSQL database with owner-specific schemas | Separate database per domain |
| --- | --- | --- | --- |
| Advantages | Convenient aggregate queries | Low-cost separation of responsibilities | Strong physical isolation |
| Trade-offs | Loss of ownership control | Boundary checks needed in code | Coordinating atomic changes becomes difficult |

**Decision**

We selected option B (One PostgreSQL database with owner-specific schemas).

**Rationale**

Separate schemas within one database allow local evolution and support transactions when coordination is explicitly designed.

**Impact**

Prohibit cross-owner foreign keys and joins. Enforce access in code and architecture tests.

<a id="sec-3-1-5-17"></a>

#### 3.1.5.17 ADA-017 — Inter-Context Communication

**Context**

Coverage analysis needs correctly interpreted context without depending on another domain's implementation classes.

**Alternatives Considered**

A. Direct internal calls · B. Published contracts · C. Network calls to emulate distribution

**Comparison and Trade-offs**

<a id="tbl-3-18"></a>

**Table 3.18. ADA-017 — Inter-Context Communication**

| Criterion | Direct internal calls | Published contracts | Network calls to emulate distribution |
| --- | --- | --- | --- |
| Advantages | Short call path | Explicit synchronous or event semantics | Early protocol separation |
| Trade-offs | Depends on private details | Compatibility must be maintained | Unnecessary network failures |

**Decision**

We selected option B (Published contracts).

**Rationale**

Local Java calls suit cases where the evaluation basis must be known immediately. Events are appropriate only when their effects can be decoupled.

**Impact**

Owners expose minimal return types. Avoid internal HTTP and verify transactions that coordinate several owners.

<a id="sec-3-1-5-18"></a>

#### 3.1.5.18 ADA-018 — Model Isolation and Semantic Translation

**Context**

Using one model across sources can cause a listing price to be mistaken for the user's purchase price.

**Alternatives Considered**

A. Shared private entities · B. Contracts and an anti-corruption layer · C. Universal model library

**Comparison and Trade-offs**

<a id="tbl-3-19"></a>

**Table 3.19. ADA-018 — Model Isolation and Semantic Translation**

| Criterion | Shared private entities | Contracts and an anti-corruption layer | Universal model library |
| --- | --- | --- | --- |
| Advantages | Less mapping | Preserves units and provenance | Uniform data types |
| Trade-offs | Rights and meanings can be transferred incorrectly | Mapping tests required | Domain differences difficult to express |

**Decision**

We selected option B (Contracts and an anti-corruption layer).

**Rationale**

The translation layer preserves source meaning, such as a timestamped temperature or a reference item outside the wardrobe.

**Impact**

Define missing data explicitly. Test an unknown price, a zero price, and an external retail price separately.

<a id="sec-3-1-5-19"></a>

#### 3.1.5.19 Data Ownership Rules and Detailed Decisions

<a id="tbl-3-20"></a>

**Table 3.20. Ownership constraints within a single PostgreSQL database**

| ID | Decision | Verification |
| --- | --- | --- |
| AR-01 | Each persistence owner has a dedicated schema. | Check schemas, table prefixes, and migration scripts. |
| AR-02 | Join only tables under the same owner. | Inspect complete SQL statements in adapters. |
| AR-03 | No direct access to another domain's private store. | Exclude indirect reads through repositories, private models, or intermediate views. |
| AR-04 | Foreign keys stay within the owning schema. | Inspect the PostgreSQL relation catalog after migration. |
| AR-05 | Use published contracts in the api package. | Check dependencies on public types and prevent private entities from escaping. |
| AR-06 | Use local Java communication within the core. | Check that modules make no loopback HTTP requests to each other. |
| AR-07 | Coordinated transactions require explicit intent. | Each domain writes through its own contract. Verify rollback if one part fails. |
| AR-08 | Automate boundary checks. | Inspect compiled classes, SQL statements, and post-migration structures. A shared database role does not itself isolate permissions. |

These rules explain more specific contract choices [\[28\]](#ref-28). Search uses policy m2 with Vietnamese descriptors and a v2 cursor bound to the search criteria. Photo attachment uses the same revision as garment editing. Batch confirmation has a separate key for each item. Location and optional personal attributes have revisions independent of preferences. Each choice limits the extent to which one operation could inadvertently change other data.

<a id="sec-3-1-6"></a>

### 3.1.6 Observability & Operational Monitoring

When a newly added garment does not appear, the cause may lie in the write, response delivery, or list reload. Operational logs connect these steps using the request correlation ID, operation name, outcome type, duration, and domain where the error originated. Operators check authoritative state before concluding that a transaction failed. The correlation ID supports diagnosis, while the operation key prevents duplicate effects across requests.

Weather monitoring must distinguish timeouts, exhausted capacity, and stale data. For photos, operators track the age of unfinished work, attempt counts, and the ability to resume after restart. A photo deletion for a removed garment that remains outstanding for more than 21 days must trigger an alert to allow action before the 30-day deadline. Successful storage call counts alone cannot establish that all copies were deleted.

Read access to operational signals is restricted. Logs exclude request bodies, image content, coordinates, email addresses, passwords, session tokens, recovery tokens, and query URLs containing private data. Product measurement focuses on accepted actions, such as viewing an outfit versus reporting wear. Failure of the measurement channel leaves the primary business outcome intact.

<a id="sec-3-1-7"></a>

### 3.1.7 Maintainability & Extensibility

<a id="tbl-3-21"></a>

**Table 3.21. Four categories of maintenance**

| Type | CapsuleAI scenario | Scope of change and regression evidence |
| --- | --- | --- |
| Corrective Maintenance | A filter returns the same garment twice because two materials match. | Use an existence condition in the query. Check all pages for duplicate garment IDs. |
| Adaptive Maintenance | The weather source changes units or field names. | Translate in the adapter and verify timestamps and limitation states against the same contract. |
| Perfective Maintenance | In a large wardrobe, keyword queries account for most of the response time. | Measure representative query plans, consider indexes, and reassess write cost without silently truncating results. |
| Preventive Maintenance | A component could inadvertently depend on another domain's private store. | Maintain dependency checks, schema constraints, and upgrade tests on existing data. |

For example, extending garment properties requires coordinated attention to vocabulary, category conditions, conversion of stored profiles, review forms, search criteria, and regression evidence. A field added only to the interface may lose its value when a user reopens the profile. Checking the round trip from the interface to the database helps detect such discrepancies early.

<a id="sec-3-1-8"></a>

### 3.1.8 Evolutionary Readiness

Three boundaries must remain stable. They concern ownership of confirmed profiles, the unique identity of each action, and the meaning of derived data. A new weather provider may change message formats but must still indicate time, units, and usability. A new entry method must lead to the same garment confirmation conditions.

The application has a single release cycle and a shared database role. If image processing creates sustained contention, runtime resources can be separated before considering a split in business domains. If recomputation dominates latency, the system must demonstrate that it can fully identify the wardrobe revision, context, and rules before caching results. When multiple recipients must resume independently after failures, there is a basis for comparing durable coordination costs with queue operating costs. These changes must preserve security rules and allow reconciliation with earlier outcomes.

<a id="sec-3-1-9"></a>

### 3.1.9 Design Patterns Applied in the System

**Ports and Adapters.** A weather request must express the selected location. The WeatherProvider port returns a result meaningful to the domain. OpenMeteoWeatherProvider translates the provider response into timestamped evidence or a reason why it cannot be used.

**Repository.** Reading a profile requires a consistent view of the garment and its material and style sets. GarmentRepository hides the query that combines child rows. JdbcGarmentRepository enforces ownership and revision conditions during updates.

**Application Service and Transaction Script.** AcceptBulkImportItemService coordinates the order of batch, item, and photo checks. GarmentAcceptance shares the profile write step with single-item entry. WardrobeTransactions centralizes commit boundaries so that the item acceptance result stays inseparable from the newly created garment.

**Idempotent Receiver.** Retrying creation after an incident carries the same key and content fingerprint. The receiver checks the effect already recorded for the requesting owner before issuing a new result. It rejects the same key with different content. Refresh token rotation follows its own reuse prevention rules.

**Anti-Corruption Layer.** When reading a catalog description, the translator carries over only properties meaningful to the wardrobe. The offer price and purchase price remain separate. The same principle applies when checking a forecast timestamp against the current context.

<a id="tbl-3-22"></a>

**Table 3.22. Design patterns and participating components**

| Pattern | Applied Component | Architecture Benefit |
| --- | --- | --- |
| Ports and Adapters | WeatherProvider, OpenMeteoWeatherProvider | Isolates external protocols. |
| Repository | GarmentRepository, JdbcGarmentRepository | Centralizes queries under the relevant owner. |
| Application Service | AcceptBulkImportItemService, GarmentAcceptance | Preserves a single commit per item. |
| Idempotent Receiver | AddGarmentService and the creation key | Tolerates lost responses. |
| Anti-Corruption Layer | Catalog and weather source translation | Preserves data semantics. |

<a id="sec-3-1-10"></a>

### 3.1.10 Architectural Traceability Matrix

<a id="tbl-3-23"></a>

**Table 3.23. Mapping business problems to architectural solutions**

| Business Problem | Architecture Solution | Value delivered |
| --- | --- | --- |
| Users fear disclosing photos when sharing | ADA-007, ADA-018, separate publication and authorized retrieval paths | Viewers can read only authorized content. |
| Connection loss after saving | ADA-003, ADA-009, intent-specific keys | Retrieve the outcome without duplicating the garment. |
| Another device retains an old token | ADA-008, revocable sessions | End the intended session or all sessions on password reset. |
| Missing weather interrupts outfit selection | ADA-005, ADA-006, bounded ports | Explain missing data and preserve independent operations. |
| Reordering garments causes duplicate outfit counts | ADA-010, identity based on the garment set | Coverage and incremental utility can be verified. |
| History is confused with the current wardrobe | ADA-016–018, minimal snapshots and current state | Removing a garment preserves the meaning of the log. |
| Image deletion fails after removal | ADA-012, ADA-014, reclaimable work | Detect outstanding work and track deletion deadlines. |
| Concurrent edits lose reviewed information | ADA-001, ADA-002, ADA-015, atomic revision checks | Users can review conflicts. |
| Image processing load affects wardrobe access | ADA-004, ADA-011, ADA-013, process separation | Limit contention and prioritize core reads. |

<a id="sec-3-2"></a>

## 3.2 Use Case Design

<a id="sec-3-2-1"></a>

### 3.2.1 Use Case Diagrams

The seven goal groups in the overview decompose into 31 use cases [\[6\]](#ref-6). The User actor includes a person beginning registration. Intermediate operations such as session validation, photo upload, and confirmation appear in the flow of each case. Only UC-023 extends UC-021, at the point where the user chooses to open a link. The relationship points from the extending case to the base case.

<a id="fig-3-09"></a>

![Overview of CapsuleAI use case groups and actors](assets/diagrams/goals-0.svg)

[Open full-size SVG](assets/diagrams/goals-0.svg)

**Figure 3.9. Overview of CapsuleAI use case groups and actors**

**Account & Onboarding.** Registration and recovery protect access to the private wardrobe. Location setup lets users decide whether to provide context.

<a id="fig-3-10"></a>

![Account & Onboarding use case diagram](assets/diagrams/goals-1.svg)

**Figure 3.10. Account & Onboarding use case diagram**

**Digital Wardrobe.** Ownership governs all additions, reads, edits, and removals.

<a id="fig-3-11"></a>

![Digital Wardrobe use case diagram](assets/diagrams/goals-2.svg)

**Figure 3.11. Digital Wardrobe use case diagram**

**Outfit Recommendation & Personalization.** Replacing a garment, giving feedback, and confirming wear are three distinct intentions concerning the selected outfit.

<a id="fig-3-12"></a>

![Outfit Recommendation & Personalization use case diagram](assets/diagrams/goals-3.svg)

**Figure 3.12. Outfit Recommendation & Personalization use case diagram**

**Wear History.** Each wear event has an independent identity so that corrections leave other events unaffected.

<a id="fig-3-13"></a>

![Wear History use case diagram](assets/diagrams/goals-4.svg)

**Figure 3.13. Wear History use case diagram**

**Wardrobe Intelligence.** Usage counts describe past activity. Coverage indicates the ability to meet needs.

<a id="fig-3-14"></a>

![Wardrobe Intelligence use case diagram](assets/diagrams/goals-5.svg)

**Figure 3.14. Wardrobe Intelligence use case diagram**

**Strategic Shopping.** Users leave the application only when they choose to open a link.

<a id="fig-3-15"></a>

![Strategic Shopping use case diagram](assets/diagrams/goals-6.svg)

**Figure 3.15. Strategic Shopping use case diagram**

**Outfit Inspiration and Assisted Decisions.** An outfit's source determines which actions are appropriate. Both catalog additions and multiple-photo imports require confirmation.

<a id="fig-3-16"></a>

![Outfit Inspiration and Assisted Decisions use case diagram](assets/diagrams/goals-7.svg)

**Figure 3.16. Outfit Inspiration and Assisted Decisions use case diagram**

<a id="sec-3-2-2"></a>

### 3.2.2 Use Cases by Domain

The following cases fall within product scope [\[2\]](#ref-2), [\[6\]](#ref-6), [\[7\]](#ref-7). Priority expresses each case's role in the business flow relative to the objectives in Section 1.4. “Core” applies to access, wardrobe management, and the principal decision cycle. “Supporting” covers recovery, corrections, and complementary interactions. This classification supports dependency analysis. Frequency in the specifications describes when a need arises, without implying observed usage.

<a id="tbl-3-24"></a>

**Table 3.24. Use cases in Account & Onboarding**

| UC ID | Use case name | Primary actor | Priority |
| --- | --- | --- | --- |
| [UC-001](#uc-001) | Register Account | User | Core |
| [UC-002](#uc-002) | Log In | User | Core |
| [UC-003](#uc-003) | Log Out | User | Core |
| [UC-004](#uc-004) | Reset Password | User | Supporting |
| [UC-005](#uc-005) | Update Personalization Profile | User | Core |
| [UC-006](#uc-006) | Set Location Context | User | Supporting |

<a id="tbl-3-25"></a>

**Table 3.25. Use cases in Digital Wardrobe**

| UC ID | Use case name | Primary actor | Priority |
| --- | --- | --- | --- |
| [UC-007](#uc-007) | Add Garment | User | Core |
| [UC-008](#uc-008) | View Wardrobe | User | Core |
| [UC-009](#uc-009) | Edit Garment | User | Core |
| [UC-010](#uc-010) | Remove Garment | User | Core |

<a id="tbl-3-26"></a>

**Table 3.26. Use cases in Outfit Recommendation & Personalization**

| UC ID | Use case name | Primary actor | Priority |
| --- | --- | --- | --- |
| [UC-011](#uc-011) | Get Outfit Recommendations | User | Core |
| [UC-012](#uc-012) | Shuffle Garment Slot | User | Core |
| [UC-013](#uc-013) | Provide Outfit Feedback | User | Core |
| [UC-014](#uc-014) | Record Wear Event | User | Core |

<a id="tbl-3-27"></a>

**Table 3.27. Use cases in Wear History**

| UC ID | Use case name | Primary actor | Priority |
| --- | --- | --- | --- |
| [UC-015](#uc-015) | View Wear History | User | Core |
| [UC-016](#uc-016) | Correct Wear Event | User | Supporting |
| [UC-017](#uc-017) | Remove Wear Event | User | Supporting |

<a id="tbl-3-28"></a>

**Table 3.28. Use cases in Wardrobe Intelligence**

| UC ID | Use case name | Primary actor | Priority |
| --- | --- | --- | --- |
| [UC-018](#uc-018) | View Wardrobe Utilization | User | Core |
| [UC-019](#uc-019) | View Wardrobe Coverage | User | Core |
| [UC-020](#uc-020) | View Wardrobe Gaps | User | Core |

<a id="tbl-3-29"></a>

**Table 3.29. Use cases in Strategic Shopping**

| UC ID | Use case name | Primary actor | Priority |
| --- | --- | --- | --- |
| [UC-021](#uc-021) | View Shopping Recommendations | User | Core |
| [UC-022](#uc-022) | Evaluate Candidate Garment | User | Core |
| [UC-023](#uc-023) | Open External Shopping Link | User | Supporting |

<a id="tbl-3-30"></a>

**Table 3.30. Use cases in Outfit Inspiration and Assisted Decisions**

| UC ID | Use case name | Primary actor | Priority |
| --- | --- | --- | --- |
| [UC-024](#uc-024) | Browse and interact with outfit inspiration | User | Supporting |
| [UC-025](#uc-025) | Explicitly share a selected outfit | User | Supporting |
| [UC-026](#uc-026) | Duplicate shared inspiration as an independent outfit draft | User | Supporting |
| [UC-027](#uc-027) | Consult the single-thread AI Chat Stylist | User | Supporting |
| [UC-028](#uc-028) | Preview a selected look on a generic model | User | Supporting |
| [UC-029](#uc-029) | Search the internal garment catalog | User | Supporting |
| [UC-030](#uc-030) | Confirm a catalog item into the owned closet | User | Supporting |
| [UC-031](#uc-031) | Review and confirm bulk garment import | User | Supporting |

<a id="sec-3-2-3"></a>

### 3.2.3 Detailed Use Case Specifications by Domain

In each table, A1 identifies an alternative choice or business outcome. E1 identifies a situation requiring intervention to prevent an incorrect result. Activity diagrams explain decision points. Sequence diagrams identify the responsible parties as requests cross boundaries. Store names indicate persistence roles within a domain. Interactions with other domains use published contracts [\[25\]](#ref-25), [\[27\]](#ref-27).

<a id="sec-3-2-3-1"></a>

#### 3.2.3.1 Account & Onboarding

<a id="uc-001"></a>

##### 3.2.3.1.1 UC-001 – Register Account

<a id="tbl-3-31"></a>

**Table 3.31. Specification of UC-001 – Register Account**

| Attribute | Detail |
| --- | --- |
| Use Case ID | UC-001 |
| Use Case Name | Register Account |
| Actors | User |
| Description | The user registers an account. Saving the account profile does not automatically start a session. |
| Preconditions | The user has an email address. A display name is optional. |
| Trigger | Enter an email address, password, and confirmation. |
| Postconditions | Success — The user can log in and set up a profile.<br>Exception — Rejection or cancellation creates no account. Any existing account with that address remains unchanged. |
| Priority | Core |
| Frequency of Use | Once per account. |
| Normal Course of Events | 1. Open the registration form.<br>2. Enter the email address, password, confirmation, and optional display name.<br>3. Normalize the email address and check the confirmation. The email is available and the input is valid.<br>4. Store the account with a hashed password.<br>5. The user can log in and set up a profile. |
| Alternative Courses | A1 (Step 2). Omit the display name and continue validating required inputs. Proceed to Step 3. |
| Exceptions | E1 (Step 3). Duplicate email or mismatched confirmation. Do not create an account. End this attempt. |
| Includes | None. |
| Extends | None. |
| Special Requirements | Passwords contain 12–128 Unicode characters, preserving whitespace. Trim outer whitespace from email addresses and compare them case-insensitively. |
| Assumptions | The user can access the specified email address. |
| Notes & Issues | Register two addresses differing only in case concurrently. Only one account is created. |

**Activity diagram.** Saving the profile does not automatically start a session.

<a id="fig-3-17"></a>

![Activity diagram for UC-001 – Register Account](assets/diagrams/uc-001-activity.svg)

**Figure 3.17. Activity diagram for UC-001 – Register Account**

**Sequence diagram.** Email uniqueness must hold even if both registrations pass the initial check.

<a id="fig-3-18"></a>

![Sequence diagram for UC-001 – Register Account](assets/diagrams/uc-001-sequence.svg)

[Open full-size SVG](assets/diagrams/uc-001-sequence.svg)

**Figure 3.18. Sequence diagram for UC-001 – Register Account**

<a id="uc-002"></a>

##### 3.2.3.1.2 UC-002 – Log In

<a id="tbl-3-32"></a>

**Table 3.32. Specification of UC-002 – Log In**

| Attribute | Detail |
| --- | --- |
| Use Case ID | UC-002 |
| Use Case Name | Log In |
| Actors | User |
| Description | The user logs in. Each refresh token rotation consumes the previous token. A replaced token cannot yield another token pair. |
| Preconditions | An account exists. |
| Trigger | Submit the email address and password. |
| Postconditions | Success — The device accesses the correct private wardrobe.<br>Exception — Failed login or renewal grants no access to private data and leaves the profile unchanged. |
| Priority | Core |
| Frequency of Use | When starting or restoring access. |
| Normal Course of Events | 1. Submit the email address and password.<br>2. Check required input and look up the account.<br>3. Verify the password against the account. The credentials are valid.<br>4. Create a session and issue a token pair.<br>5. The device accesses the correct private wardrobe. |
| Alternative Courses | A1 (Step 2). If a session exists, check the access token and refresh as needed. If usable, go to Step 5. If login is necessary, return to Step 1. |
| Exceptions | E1 (Step 3). Invalid credentials or a session that cannot be renewed. Stop private access. End this attempt. |
| Includes | None. |
| Extends | None. |
| Special Requirements | The JWT expires after 15 minutes. Sessions last at most 30 days. Rotation does not extend the original expiration. |
| Assumptions | The user can access the specified email address. |
| Notes & Issues | Reuse a rotated refresh token. Revoke the affected session and require login again. |

**Activity diagram.** Each rotation consumes the old refresh token. A replaced token cannot yield another token pair.

<a id="fig-3-19"></a>

![Activity diagram for UC-002 – Log In](assets/diagrams/uc-002-activity.svg)

**Figure 3.19. Activity diagram for UC-002 – Log In**

**Sequence diagram.** The device receives new session information only after successful account verification.

<a id="fig-3-20"></a>

![Sequence diagram for UC-002 – Log In](assets/diagrams/uc-002-sequence.svg)

[Open full-size SVG](assets/diagrams/uc-002-sequence.svg)

**Figure 3.20. Sequence diagram for UC-002 – Log In**

<a id="uc-003"></a>

##### 3.2.3.1.3 UC-003 – Log Out

<a id="tbl-3-33"></a>

**Table 3.33. Specification of UC-003 – Log Out**

| Attribute | Detail |
| --- | --- |
| Use Case ID | UC-003 |
| Use Case Name | Log Out |
| Actors | User |
| Description | The user logs out. Hiding private content and confirming revocation on the server are separate actions. |
| Preconditions | The device has a session. |
| Trigger | Choose to log out of the current account. |
| Postconditions | Success — Return to the account access screen.<br>Exception — The wardrobe, outfits, and history remain intact. Keep private screens hidden if revocation cannot be verified. |
| Priority | Core |
| Frequency of Use | At the end of use. |
| Normal Course of Events | 1. Choose to log out of the current account.<br>2. Disable actions in private areas.<br>3. Identify the current session. The session state is known.<br>4. Revoke the session and hide private content.<br>5. Return to the account access screen. |
| Alternative Courses | A1 (Step 3). If the session has expired, end access without a duplicate write. Finish at Step 5. |
| Exceptions | E1 (Step 4). Revocation outcome unknown. Hide data and request another check. End this attempt. |
| Includes | None. |
| Extends | None. |
| Special Requirements | Logout affects only the current session. Switching users must clear the previous account's private content. |
| Assumptions | The user acts within the scope of their own account. |
| Notes & Issues | Log out on A while B has a separate session. A loses access and B retains its valid session. |

**Activity diagram.** Hiding the screen and confirming server-side revocation are separate actions.

<a id="fig-3-21"></a>

![Activity diagram for UC-003 – Log Out](assets/diagrams/uc-003-activity.svg)

**Figure 3.21. Activity diagram for UC-003 – Log Out**

**Sequence diagram.** The device closes private areas before it needs confirmation of revocation from Identity.

<a id="fig-3-22"></a>

![Sequence diagram for UC-003 – Log Out](assets/diagrams/uc-003-sequence.svg)

[Open full-size SVG](assets/diagrams/uc-003-sequence.svg)

**Figure 3.22. Sequence diagram for UC-003 – Log Out**

<a id="uc-004"></a>

##### 3.2.3.1.4 UC-004 – Reset Password

<a id="tbl-3-34"></a>

**Table 3.34. Specification of UC-004 – Reset Password**

| Attribute | Detail |
| --- | --- |
| Use Case ID | UC-004 |
| Use Case Name | Reset Password |
| Actors | User, Email Delivery Service |
| Description | The user resets the password. A successful reset does not automatically start a new session. |
| Preconditions | The user can open recovery. |
| Trigger | Request instructions by email. |
| Postconditions | Success — Log in again with the new password.<br>Exception — The old password remains valid on rejection. Sending email leaves credentials unchanged. |
| Priority | Supporting |
| Frequency of Use | When the password is forgotten. |
| Normal Course of Events | 1. Request instructions by email.<br>2. Send instructions to a matching account and receive the link opened by the user.<br>3. Check the link and new password. The link is usable and the input valid.<br>4. Change the password, consume the token, and revoke active sessions.<br>5. Log in again with the new password. |
| Alternative Courses | A1 (Step 2). Use an existing link or request another if the email does not arrive. Resume at Step 3 with a fresh link. |
| Exceptions | E1 (Step 3). The link has expired, been used, or been replaced. Retain the old password. End this attempt. |
| Includes | None. |
| Extends | None. |
| Special Requirements | Use identical messages for registered and unregistered addresses. Apply limits per email and network address. Links are single-use and valid for 30 minutes. |
| Assumptions | The user can access the specified email address. |
| Notes & Issues | Use an old link after a new one is issued. Reject the old link and preserve credentials. |

**Activity diagram.** A successful change does not automatically issue a new session.

<a id="fig-3-23"></a>

![Activity diagram for UC-004 – Reset Password](assets/diagrams/uc-004-activity.svg)

[Open full-size SVG](assets/diagrams/uc-004-activity.svg)

**Figure 3.23. Activity diagram for UC-004 – Reset Password**

**Sequence diagram.** Email conveys recovery authority. The request screen receives the same response for every address.

<a id="fig-3-24"></a>

![Sequence diagram for UC-004 – Reset Password](assets/diagrams/uc-004-sequence.svg)

[Open full-size SVG](assets/diagrams/uc-004-sequence.svg)

**Figure 3.24. Sequence diagram for UC-004 – Reset Password**

<a id="uc-005"></a>

##### 3.2.3.1.5 UC-005 – Update Personalization Profile

<a id="tbl-3-35"></a>

**Table 3.35. Specification of UC-005 – Update Personalization Profile**

| Attribute | Detail |
| --- | --- |
| Use Case ID | UC-005 |
| Use Case Name | Update Personalization Profile |
| Actors | User |
| Description | The user updates the personalization profile. Contracts that require only style information must exclude body information. |
| Preconditions | A session exists. The profile may be empty. |
| Trigger | Specify styles, needs, or personal information. |
| Postconditions | Success — The profile reflects the reviewed declarations.<br>Exception — Cancellation or rejection preserves the last reviewed profile. After a lost response, check the revision before confirming a save. |
| Priority | Core |
| Frequency of Use | During setup or when needs change. |
| Normal Course of Events | 1. Specify styles, needs, or personal information.<br>2. Load existing declarations and identify changed fields.<br>3. Read the revision and validate each field. The revision and declarations are acceptable.<br>4. Save changes and retain omitted fields.<br>5. The profile reflects the reviewed declarations. |
| Alternative Courses | A1 (Step 2). Omit sensitive information or explicitly clear a field. Return to Step 3. |
| Exceptions | E1 (Step 3). Invalid value or revision conflict. Reload the profile. End this attempt. |
| Includes | None. |
| Extends | None. |
| Special Requirements | A score of 0 differs from an unspecified value. Gender and body shape are soft influences and never restrict garment categories. |
| Assumptions | The user acts within the scope of their own account. |
| Notes & Issues | Send null for body shape and omit gender. Body shape is absent and other fields are retained. |

**Activity diagram.** Exclude body information from contracts that require only style.

<a id="fig-3-25"></a>

![Activity diagram for UC-005 – Update Personalization Profile](assets/diagrams/uc-005-activity.svg)

**Figure 3.25. Activity diagram for UC-005 – Update Personalization Profile**

**Sequence diagram.** Revisions apply to the edited part of the profile so independent changes do not overwrite each other.

<a id="fig-3-26"></a>

![Sequence diagram for UC-005 – Update Personalization Profile](assets/diagrams/uc-005-sequence.svg)

**Figure 3.26. Sequence diagram for UC-005 – Update Personalization Profile**

<a id="uc-006"></a>

##### 3.2.3.1.6 UC-006 – Set Location Context

<a id="tbl-3-36"></a>

**Table 3.36. Specification of UC-006 – Set Location Context**

| Attribute | Detail |
| --- | --- |
| Use Case ID | UC-006 |
| Use Case Name | Set Location Context |
| Actors | User, Device Location Service, Weather Information Provider |
| Description | The user selects a location and weather context. Once the new location is retrieved, the system discards responses for earlier selections even if they arrive later. |
| Preconditions | The user has profile access. Device location permission is optional. |
| Trigger | Select the device location or a city. |
| Postconditions | Success — Display the place, conditions, and time.<br>Exception — Do not infer a location. If a point is saved but weather is unavailable, keep the point and discard unsuitable evidence. |
| Priority | Supporting |
| Frequency of Use | When selecting or reassessing a location. |
| Normal Course of Events | 1. Select the device location or a city.<br>2. Request permission if necessary and let the user confirm the reference point.<br>3. Record rounded coordinates and check freshness. Weather arrives within the deadline.<br>4. Associate evidence with the location revision.<br>5. Display the place, conditions, and time. |
| Alternative Courses | A1 (Step 2). If permission is denied, choose manually or skip location. Continue at Step 3 for manual entry or end if skipped. |
| Exceptions | E1 (Step 3). No timely data. Keep the saved location and indicate that weather is unavailable. End this attempt. |
| Includes | None. |
| Extends | None. |
| Special Requirements | Round to two decimal places. Evidence exactly 30 minutes old remains usable. Older evidence requires refresh. The total wait is at most 2 seconds. |
| Assumptions | The user acts within the scope of their own account. |
| Notes & Issues | Change location while an earlier response is in transit. Never associate old evidence with the new location. |

**Activity diagram.** When reading a new location, discard older responses even if they arrive later.

<a id="fig-3-27"></a>

![Activity diagram for UC-006 – Set Location Context](assets/diagrams/uc-006-activity.svg)

[Open full-size SVG](assets/diagrams/uc-006-activity.svg)

**Figure 3.27. Activity diagram for UC-006 – Set Location Context**

**Sequence diagram.** Saving the location completes before waiting for the provider. A delayed response cannot reinstate a superseded point.

<a id="fig-3-28"></a>

![Sequence diagram for UC-006 – Set Location Context](assets/diagrams/uc-006-sequence.svg)

**Figure 3.28. Sequence diagram for UC-006 – Set Location Context**

<a id="sec-3-2-3-2"></a>

#### 3.2.3.2 Digital Wardrobe

<a id="uc-007"></a>

##### 3.2.3.2.1 UC-007 – Add Garment

<a id="tbl-3-37"></a>

**Table 3.37. Specification of UC-007 – Add Garment**

| Attribute | Detail |
| --- | --- |
| Use Case ID | UC-007 |
| Use Case Name | Add Garment |
| Actors | User |
| Description | The user adds a garment. Suggestions only assist with data entry. Uploading a photo creates no garment. |
| Preconditions | The user can add to the private wardrobe. |
| Trigger | Capture or select a photo, or enter details manually. |
| Postconditions | Success — The garment appears once in the wardrobe.<br>Exception — Cancellation or rejection creates no garment. Photo staging is separate from ownership. |
| Priority | Core |
| Frequency of Use | Whenever adding an item. |
| Normal Course of Events | 1. Capture or select a photo, or enter details manually.<br>2. Receive the optional photo and display the property form.<br>3. Allow review and correction of suggestions. The user confirms the category and exactly one color.<br>4. Save the garment with its properties and optional photo.<br>5. The garment appears once in the wardrobe. |
| Alternative Courses | A1 (Step 2). If no photo is available or assistance is unusable, enter details manually. Proceed to Step 3 with these values. |
| Exceptions | E1 (Step 3). Invalid photo or property incompatible with the category. Allow reselection or correction. End this attempt. |
| Includes | None. |
| Extends | None. |
| Special Requirements | JPEG, PNG, HEIC, or HEIF up to 15,000,000 bytes, with a shorter side of at least 512 px. Users can replace the staged photo or cancel before saving. |
| Assumptions | The user acts within the scope of their own account. |
| Notes & Issues | Submit a photo with a 511 px shorter side, then enter the category and color manually. Reject the photo but save the garment without it after confirmation. |

**Activity diagram.** Suggestions assist entry only. Uploading a photo creates no garment.

<a id="fig-3-29"></a>

![Activity diagram for UC-007 – Add Garment](assets/diagrams/uc-007-activity.svg)

[Open full-size SVG](assets/diagrams/uc-007-activity.svg)

**Figure 3.29. Activity diagram for UC-007 – Add Garment**

**Sequence diagram.** A valid photo provides a staged reference. Only final confirmation authorizes attachment to the garment.

<a id="fig-3-30"></a>

![Sequence diagram for UC-007 – Add Garment](assets/diagrams/uc-007-sequence.svg)

**Figure 3.30. Sequence diagram for UC-007 – Add Garment**

<a id="uc-008"></a>

##### 3.2.3.2.2 UC-008 – View Wardrobe

<a id="tbl-3-38"></a>

**Table 3.38. Specification of UC-008 – View Wardrobe**

| Attribute | Detail |
| --- | --- |
| Use Case ID | UC-008 |
| Use Case Name | View Wardrobe |
| Actors | User |
| Description | The user browses and searches the wardrobe. A cursor is valid only for the same search criteria. |
| Preconditions | A session exists. The wardrobe may be empty. |
| Trigger | Open Closet and select criteria. |
| Postconditions | Success — The user can inspect details and return to the results.<br>Exception — Wardrobe data remains unchanged. A loading error is distinct from a search with no matches. |
| Priority | Core |
| Frequency of Use | When looking up garments. |
| Normal Course of Events | 1. Open Closet and select criteria.<br>2. Normalize keywords and read filter groups.<br>3. Filter by owner, criteria, and cursor. A matching page can be retrieved.<br>4. Return the list and the next cursor.<br>5. The user can inspect details and return to the results. |
| Alternative Courses | A1 (Step 4). Clear the criteria if nothing matches. If the wardrobe is genuinely empty, open the add function. Retry from Step 1 or finish in the empty state. |
| Exceptions | E1 (Step 3). Invalid cursor or lost access. Do not report an empty wardrobe. End this attempt. |
| Includes | None. |
| Extends | None. |
| Special Requirements | The NFC-normalized search phrase is limited to 100 code points. Matching is accent-sensitive and case-insensitive. Apply OR within groups and AND across groups. Sort by descending time and ID. |
| Assumptions | The user acts within the scope of their own account. |
| Notes & Issues | Search for ÁO THUN (T-shirt), then change color using the old cursor. Match the accented alias and reject the cursor bound to other criteria. |

**Activity diagram.** A cursor is valid only for the same search criteria.

<a id="fig-3-31"></a>

![Activity diagram for UC-008 – View Wardrobe](assets/diagrams/uc-008-activity.svg)

**Figure 3.31. Activity diagram for UC-008 – View Wardrobe**

**Sequence diagram.** Filters and cursor must describe the same owner-scoped query.

<a id="fig-3-32"></a>

![Sequence diagram for UC-008 – View Wardrobe](assets/diagrams/uc-008-sequence.svg)

**Figure 3.32. Sequence diagram for UC-008 – View Wardrobe**

<a id="uc-009"></a>

##### 3.2.3.2.3 UC-009 – Edit Garment

<a id="tbl-3-39"></a>

**Table 3.39. Specification of UC-009 – Edit Garment**

| Attribute | Detail |
| --- | --- |
| Use Case ID | UC-009 |
| Use Case Name | Edit Garment |
| Actors | User |
| Description | The user edits garment details and attaches a photo. Attaching the first photo differs from replacing an existing one. |
| Preconditions | The owner has read the garment revision. |
| Trigger | Open details and edit properties. |
| Postconditions | Success — Details reflect the reviewed changes.<br>Exception — Rejection preserves the previously accepted profile. Reread the revision if the outcome is uncertain. |
| Priority | Core |
| Frequency of Use | When completing a profile. |
| Normal Course of Events | 1. Open details and edit properties.<br>2. Load the current garment and identify fields to edit.<br>3. Check the revision and merged profile. The garment is current and the data is valid.<br>4. Write changes against the revision.<br>5. Details reflect the reviewed changes. |
| Alternative Courses | A1 (Step 2). For a garment without a photo, confirm a READY photo belonging to the same owner. Lock the garment before the photo. Proceed to Step 3. |
| Exceptions | E1 (Step 3). Removed garment, expired photo, or stale revision. Do not overwrite. End this attempt. |
| Includes | None. |
| Extends | None. |
| Special Requirements | Omission preserves a value, while null clears an optional one. No-op edits and replaying the same accepted attachment pair leave the revision unchanged. |
| Assumptions | The user acts within the scope of their own account. |
| Notes & Issues | Two devices attach different photos to the same garment without a photo. Accept only one association without replacing the attached photo. |

**Activity diagram.** Attaching the first photo differs from replacing an existing one.

<a id="fig-3-33"></a>

![Activity diagram for UC-009 – Edit Garment](assets/diagrams/uc-009-activity.svg)

**Figure 3.33. Activity diagram for UC-009 – Edit Garment**

**Sequence diagram.** The write rechecks the revision precondition to protect work on another device.

<a id="fig-3-34"></a>

![Sequence diagram for UC-009 – Edit Garment](assets/diagrams/uc-009-sequence.svg)

**Figure 3.34. Sequence diagram for UC-009 – Edit Garment**

<a id="uc-010"></a>

##### 3.2.3.2.4 UC-010 – Remove Garment

<a id="tbl-3-40"></a>

**Table 3.40. Specification of UC-010 – Remove Garment**

| Attribute | Detail |
| --- | --- |
| Use Case ID | UC-010 |
| Use Case Name | Remove Garment |
| Actors | User |
| Description | The user removes a garment from the wardrobe. Resubmission does not reset the cleanup deadline. |
| Preconditions | The current garment and revision have been read. |
| Trigger | Choose removal and confirm the correct garment. |
| Postconditions | Success — Exclude the garment from the wardrobe and current assessments.<br>Exception — Retries preserve the original removal time. Reread garment state when the write outcome is uncertain. |
| Priority | Core |
| Frequency of Use | When ownership ends. |
| Normal Course of Events | 1. Choose a garment to remove.<br>2. Review the consequences and confirm or cancel.<br>3. Verify ownership and state. The target matches the reviewed version.<br>4. Record the removal time and cleanup work.<br>5. Exclude the garment from the wardrobe and current assessments. |
| Alternative Courses | A1 (Step 2). Canceling before confirmation leaves the wardrobe intact. If already removed, return ALREADY_REMOVED. End and reload the list. |
| Exceptions | E1 (Step 3). Reread on conflict. If the response is lost, look up the exact target. End this attempt. |
| Includes | None. |
| Extends | None. |
| Special Requirements | Preserve minimal history labeled Removed from wardrobe. Mark affected results outdated or recompute them. The physical deletion deadline runs from the first removal. |
| Assumptions | The user acts within the scope of their own account. |
| Notes & Issues | Retry after losing the response following commit. Do not recreate the garment, change the deletion time, or delete wear events. |

**Activity diagram.** Resubmission does not reset the cleanup deadline.

<a id="fig-3-35"></a>

![Activity diagram for UC-010 – Remove Garment](assets/diagrams/uc-010-activity.svg)

**Figure 3.35. Activity diagram for UC-010 – Remove Garment**

**Sequence diagram.** The garment leaves the wardrobe as soon as removal is recorded. Deletion of the image object is reconciled separately.

<a id="fig-3-36"></a>

![Sequence diagram for UC-010 – Remove Garment](assets/diagrams/uc-010-sequence.svg)

[Open full-size SVG](assets/diagrams/uc-010-sequence.svg)

**Figure 3.36. Sequence diagram for UC-010 – Remove Garment**

<a id="sec-3-2-3-3"></a>

#### 3.2.3.3 Outfit Recommendation & Personalization

<a id="uc-011"></a>

##### 3.2.3.3.1 UC-011 – Get Outfit Recommendations

<a id="tbl-3-41"></a>

**Table 3.41. Specification of UC-011 – Get Outfit Recommendations**

| Attribute | Detail |
| --- | --- |
| Use Case ID | UC-011 |
| Use Case Name | Get Outfit Recommendations |
| Actors | User |
| Description | The user receives outfit recommendations. The system checks validity before ranking outfits by preference. |
| Preconditions | The user can read the wardrobe and context. |
| Trigger | Select an occasion and request recommendations. |
| Postconditions | Success — The user can inspect each garment in the outfit.<br>Exception — The wardrobe, feedback, and log remain intact. Insufficient evidence does not establish that no valid outfit exists. |
| Priority | Core |
| Frequency of Use | When preparing to choose an outfit. |
| Normal Course of Events | 1. Select an occasion and request recommendations.<br>2. Collect preferences, needs, and available weather.<br>3. Check currently owned garments against the context. A combination meets the mandatory constraints.<br>4. Rank valid outfits and explain the reasoning.<br>5. The user can inspect each garment in the outfit. |
| Alternative Courses | A1 (Step 4). If only one or two outfits exist, return exactly that number. Proceed to Step 5. |
| Exceptions | E1 (Step 3). Explain any evidence limitations. Report separately when a complete evaluation yields no outfits. End this attempt. |
| Includes | None. |
| Extends | None. |
| Special Requirements | Return at least three distinct outfits when available. Permutations of one set of IDs count as one outfit. Missing weather removes only indeterminate environmental constraints. |
| Assumptions | The user acts within the scope of their own account. |
| Notes & Issues | Supply two valid outfits and a permutation of the first. Return two outfits without adding a duplicate. |

**Activity diagram.** Check validity before ranking by preference.

<a id="fig-3-37"></a>

![Activity diagram for UC-011 – Get Outfit Recommendations](assets/diagrams/uc-011-activity.svg)

[Open full-size SVG](assets/diagrams/uc-011-activity.svg)

**Figure 3.37. Activity diagram for UC-011 – Get Outfit Recommendations**

**Sequence diagram.** Two read contracts supply needs and the garment list. The response must indicate when fewer than three choices are available.

<a id="fig-3-38"></a>

![Sequence diagram for UC-011 – Get Outfit Recommendations](assets/diagrams/uc-011-sequence.svg)

**Figure 3.38. Sequence diagram for UC-011 – Get Outfit Recommendations**

<a id="uc-012"></a>

##### 3.2.3.3.2 UC-012 – Shuffle Garment Slot

<a id="tbl-3-42"></a>

**Table 3.42. Specification of UC-012 – Shuffle Garment Slot**

| Attribute | Detail |
| --- | --- |
| Use Case ID | UC-012 |
| Use Case Name | Shuffle Garment Slot |
| Actors | User |
| Description | The user replaces the garment in one slot. The system rechecks the entire outfit after the replacement. |
| Preconditions | A current outfit and valid context exist. |
| Trigger | Select a slot and request Shuffle. |
| Postconditions | Success — Display the new outfit in the same context.<br>Exception — Create no feedback and change no profile. Reuse the original outfit only while it remains valid. |
| Priority | Core |
| Frequency of Use | May recur within a selection session. |
| Normal Course of Events | 1. Select a slot and request Shuffle.<br>2. Identify the garment ID and the slots to retain.<br>3. Hold the remaining garments and occasion fixed. A compatible alternative exists.<br>4. Replace exactly the selected slot.<br>5. Display the new outfit in the same context. |
| Alternative Courses | A1 (Step 3). If no alternative exists, retain the outfit and explain why. End with the original selection. |
| Exceptions | E1 (Step 3). Source garment removed or context changed. Require reassessment. End this attempt. |
| Includes | None. |
| Extends | None. |
| Special Requirements | Shuffle creates neither feedback nor a wear event. Each new replacement starts from the displayed outfit. |
| Assumptions | The user acts within the scope of their own account. |
| Notes & Issues | Only the current garment qualifies. Keep the original outfit without claiming a replacement. |

**Activity diagram.** Check the whole outfit after replacing one slot.

<a id="fig-3-39"></a>

![Activity diagram for UC-012 – Shuffle Garment Slot](assets/diagrams/uc-012-activity.svg)

[Open full-size SVG](assets/diagrams/uc-012-activity.svg)

**Figure 3.39. Activity diagram for UC-012 – Shuffle Garment Slot**

**Sequence diagram.** The outfit domain preserves unselected slots and reevaluates the combination after replacement.

<a id="fig-3-40"></a>

![Sequence diagram for UC-012 – Shuffle Garment Slot](assets/diagrams/uc-012-sequence.svg)

**Figure 3.40. Sequence diagram for UC-012 – Shuffle Garment Slot**

<a id="uc-013"></a>

##### 3.2.3.3.3 UC-013 – Provide Outfit Feedback

<a id="tbl-3-43"></a>

**Table 3.43. Specification of UC-013 – Provide Outfit Feedback**

| Attribute | Detail |
| --- | --- |
| Use Case ID | UC-013 |
| Use Case Name | Provide Outfit Feedback |
| Actors | User |
| Description | The user provides feedback on an outfit or shared post. Liking an item does not imply that the user wore it. |
| Preconditions | The user has access to the specific source object. |
| Trigger | Select Like on a suggestion or shared post. |
| Postconditions | Success — Display the effective feedback.<br>Exception — Rejection preserves the last effective choice for that target. |
| Priority | Core |
| Frequency of Use | For each suggestion or post. |
| Normal Course of Events | 1. Select Like on a suggestion or shared post.<br>2. Determine whether to set, change, or clear the choice.<br>3. Identify the user, source, and target ID. The action is permitted for this target.<br>4. Set a single feedback state.<br>5. Display the effective feedback. |
| Alternative Courses | A1 (Step 2). Change or clear feedback. Only Today and Chat suggestions allow Dislike. Proceed to Step 3 with the new action. |
| Exceptions | E1 (Step 3). Inaccessible target or prohibited action. Leave state unchanged. End this attempt. |
| Includes | None. |
| Extends | None. |
| Special Requirements | Feedback carries no fixed weight or decay period. The same outfit from two sources has two separate targets. |
| Assumptions | The user acts within the scope of their own account. |
| Notes & Issues | Submit Dislike on a community post previously marked Like. Reject the request and retain the previous Like. |

**Activity diagram.** A Like does not imply wear.

<a id="fig-3-41"></a>

![Activity diagram for UC-013 – Provide Outfit Feedback](assets/diagrams/uc-013-activity.svg)

[Open full-size SVG](assets/diagrams/uc-013-activity.svg)

**Figure 3.41. Activity diagram for UC-013 – Provide Outfit Feedback**

**Sequence diagram.** The feedback store receives both source type and target ID. Availability of Dislike also depends on the source.

<a id="fig-3-42"></a>

![Sequence diagram for UC-013 – Provide Outfit Feedback](assets/diagrams/uc-013-sequence.svg)

**Figure 3.42. Sequence diagram for UC-013 – Provide Outfit Feedback**

<a id="uc-014"></a>

##### 3.2.3.3.4 UC-014 – Record Wear Event

<a id="tbl-3-44"></a>

**Table 3.44. Specification of UC-014 – Record Wear Event**

| Attribute | Detail |
| --- | --- |
| Use Case ID | UC-014 |
| Use Case Name | Record Wear Event |
| Actors | User |
| Description | The user records a wear event. Explicit user confirmation is the sole basis for recording wear. |
| Preconditions | A valid outfit consists of items currently in the wardrobe. |
| Trigger | Select Wear this today →. |
| Postconditions | Success — One self-reported wear event is recorded.<br>Exception — Rejection adds no wear event. If the response is lost, reconcile the intent key before drawing a conclusion. |
| Priority | Core |
| Frequency of Use | Each time the user explicitly reports wear. |
| Normal Course of Events | 1. Select Wear this today →.<br>2. Capture the chosen outfit and confirmation time.<br>3. Recheck the outfit and intent key. The outfit is valid and the action is new.<br>4. Record the time, time zone, and outfit.<br>5. One self-reported wear event is recorded. |
| Alternative Courses | A1 (Step 3). Replaying an intent returns the existing event. A new intent on the same day creates another event. Return the prior result at Step 5 or start a new intent. |
| Exceptions | E1 (Step 3). Hypothetical outfit or removed garment. Record no wear. End this attempt. |
| Includes | None. |
| Extends | None. |
| Special Requirements | Store the absolute timestamp, local date and time, and time zone or offset. Record the occasion if available. Do not use outfit and date as a unique key. |
| Assumptions | The user acts within the scope of their own account. |
| Notes & Issues | Submit the same key twice, then deliberately report another wear with a new key. The log contains exactly two events. |

**Activity diagram.** Explicit user confirmation is the only basis for recording wear.

<a id="fig-3-43"></a>

![Activity diagram for UC-014 – Record Wear Event](assets/diagrams/uc-014-activity.svg)

[Open full-size SVG](assets/diagrams/uc-014-activity.svg)

**Figure 3.43. Activity diagram for UC-014 – Record Wear Event**

**Sequence diagram.** Checking the intent key before writing distinguishes a retry from wearing an outfit again.

<a id="fig-3-44"></a>

![Sequence diagram for UC-014 – Record Wear Event](assets/diagrams/uc-014-sequence.svg)

**Figure 3.44. Sequence diagram for UC-014 – Record Wear Event**

<a id="sec-3-2-3-4"></a>

#### 3.2.3.4 Wear History

<a id="uc-015"></a>

##### 3.2.3.4.1 UC-015 – View Wear History

<a id="tbl-3-45"></a>

**Table 3.45. Specification of UC-015 – View Wear History**

| Attribute | Detail |
| --- | --- |
| Use Case ID | UC-015 |
| Use Case Name | View Wear History |
| Actors | User |
| Description | The user reviews wear history. Changing the time zone while viewing history does not move events. |
| Preconditions | The user has access to the private log. |
| Trigger | Open the calendar and select a date. |
| Postconditions | Success — The user can review events on the correct date.<br>Exception — Recorded events remain intact. Loss of access does not indicate an empty history. |
| Priority | Core |
| Frequency of Use | When reviewing the log. |
| Normal Course of Events | 1. Open the calendar and select a date.<br>2. Identify the history owner and date range.<br>3. Query by original local date. Active records exist.<br>4. Present each event and its outfit details.<br>5. The user can review events on the correct date. |
| Alternative Courses | A1 (Step 3). If no wear is recorded, show an empty state for the date. End on the selected date. |
| Exceptions | E1 (Step 3). Load failure or loss of access. Do not infer an empty history. End this attempt. |
| Includes | None. |
| Extends | None. |
| Special Requirements | Keep minimal information on removed garments and distinguish multiple wears of the same outfit on one day. |
| Assumptions | The user acts within the scope of their own account. |
| Notes & Issues | Change the device time zone and reopen the calendar. The original date and individual events remain unchanged. |

**Activity diagram.** Viewing from another time zone does not move events.

<a id="fig-3-45"></a>

![Activity diagram for UC-015 – View Wear History](assets/diagrams/uc-015-activity.svg)

**Figure 3.45. Activity diagram for UC-015 – View Wear History**

**Sequence diagram.** The log uses the original date even after the device time zone changes.

<a id="fig-3-46"></a>

![Sequence diagram for UC-015 – View Wear History](assets/diagrams/uc-015-sequence.svg)

**Figure 3.46. Sequence diagram for UC-015 – View Wear History**

<a id="uc-016"></a>

##### 3.2.3.4.2 UC-016 – Correct Wear Event

<a id="tbl-3-46"></a>

**Table 3.46. Specification of UC-016 – Correct Wear Event**

| Attribute | Detail |
| --- | --- |
| Use Case ID | UC-016 |
| Use Case Name | Correct Wear Event |
| Actors | User |
| Description | The user corrects a wear event. A correction does not create a second event. |
| Preconditions | The user has selected an active event of their own. |
| Trigger | Edit the outfit, occasion, or local time. |
| Postconditions | Success — History and statistics reflect the correction.<br>Exception — An invalid correction leaves the accepted time, occasion, and components unchanged. |
| Priority | Supporting |
| Frequency of Use | When a recording error is discovered. |
| Normal Course of Events | 1. Edit the outfit, occasion, or local time.<br>2. Load the revision and original time information.<br>3. Check the original date and current time. The time falls on the original date and is not in the future.<br>4. Update the specific event selected.<br>5. History and statistics reflect the correction. |
| Alternative Courses | A1 (Step 2). For an occasion-only edit, preserve outfit and time. Cancellation is possible before saving. Proceed to Step 3 if saving or end if canceled. |
| Exceptions | E1 (Step 3). Time in the future or outside the original date. Retain the previously accepted record. End this attempt. |
| Includes | None. |
| Extends | None. |
| Special Requirements | Validate in the event's time zone. Editing history never restores garment ownership. |
| Assumptions | The user acts within the scope of their own account. |
| Notes & Issues | Change 23:55 to 00:05 the next day. Reject the change and create no event. |

**Activity diagram.** A correction does not create a second wear event.

<a id="fig-3-47"></a>

![Activity diagram for UC-016 – Correct Wear Event](assets/diagrams/uc-016-activity.svg)

[Open full-size SVG](assets/diagrams/uc-016-activity.svg)

**Figure 3.47. Activity diagram for UC-016 – Correct Wear Event**

**Sequence diagram.** Check the new time against the original data before changing the event.

<a id="fig-3-48"></a>

![Sequence diagram for UC-016 – Correct Wear Event](assets/diagrams/uc-016-sequence.svg)

**Figure 3.48. Sequence diagram for UC-016 – Correct Wear Event**

<a id="uc-017"></a>

##### 3.2.3.4.3 UC-017 – Remove Wear Event

<a id="tbl-3-47"></a>

**Table 3.47. Specification of UC-017 – Remove Wear Event**

| Attribute | Detail |
| --- | --- |
| Use Case ID | UC-017 |
| Use Case Name | Remove Wear Event |
| Actors | User |
| Description | The user removes a wear event. The outcome must be reconciled before resubmission. |
| Preconditions | The account owner's intended event has been identified. |
| Trigger | Choose deletion and confirm the wear event. |
| Postconditions | Success — Only the selected event becomes inactive.<br>Exception — Cancellation or rejection leaves the event active. If uncertain, reread it before updating statistics. |
| Priority | Supporting |
| Frequency of Use | When withdrawing a report. |
| Normal Course of Events | 1. Select the wear event to remove.<br>2. Review the outfit and time, then confirm or cancel.<br>3. Verify that the event is active. The intended event is unchanged.<br>4. Exclude it from history and statistics.<br>5. Only the selected event becomes inactive. |
| Alternative Courses | A1 (Step 2). Cancel before writing to preserve every event. End with history intact. |
| Exceptions | E1 (Step 4). The event changed or the write outcome is uncertain. Reread by ID. End this attempt. |
| Includes | None. |
| Extends | None. |
| Special Requirements | Remove applicable personal data within 30 days. Preserve the outfit, garments, and other events on the same date. |
| Assumptions | The user acts within the scope of their own account. |
| Notes & Issues | Remove one of two events for the same outfit and date. One valid event remains in the calendar and statistics. |

**Activity diagram.** Reconcile the outcome before resubmitting the action.

<a id="fig-3-49"></a>

![Activity diagram for UC-017 – Remove Wear Event](assets/diagrams/uc-017-activity.svg)

[Open full-size SVG](assets/diagrams/uc-017-activity.svg)

**Figure 3.49. Activity diagram for UC-017 – Remove Wear Event**

**Sequence diagram.** The removal request targets only the record reviewed by the user.

<a id="fig-3-50"></a>

![Sequence diagram for UC-017 – Remove Wear Event](assets/diagrams/uc-017-sequence.svg)

**Figure 3.50. Sequence diagram for UC-017 – Remove Wear Event**

<a id="sec-3-2-3-5"></a>

#### 3.2.3.5 Wardrobe Intelligence

<a id="uc-018"></a>

##### 3.2.3.5.1 UC-018 – View Wardrobe Utilization

<a id="tbl-3-48"></a>

**Table 3.48. Specification of UC-018 – View Wardrobe Utilization**

| Attribute | Detail |
| --- | --- |
| Use Case ID | UC-018 |
| Use Case Name | View Wardrobe Utilization |
| Actors | User |
| Description | The user reviews wardrobe utilization. Frequency reflects reported behavior. |
| Preconditions | The user can access the wardrobe and history. |
| Trigger | Select a reporting period. |
| Postconditions | Success — Display indicators with the limits of the records.<br>Exception — Leave the log intact and draw no inference about actual wear counts from missing reports. |
| Priority | Core |
| Frequency of Use | At each wardrobe review. |
| Normal Course of Events | 1. Select a reporting period.<br>2. Check the date range against the garments under consideration.<br>3. Aggregate active events. Evidence of use exists.<br>4. Calculate frequency, last wear, and diversity.<br>5. Display indicators with the limits of the records. |
| Alternative Courses | A1 (Step 3). If no events exist, explain how to begin recording. End on the statistics page. |
| Exceptions | E1 (Step 3). History unavailable or corrections not yet reflected. Do not present statistics as current. End this attempt. |
| Includes | None. |
| Extends | None. |
| Special Requirements | Describe an item without reports as having no recorded wear. Multiple deliberate reports remain separate events. |
| Assumptions | The user acts within the scope of their own account. |
| Notes & Issues | One garment has two reports and another has none. Distinguish two reported wears from absence of data. |

**Activity diagram.** Frequency reflects reported behavior.

<a id="fig-3-51"></a>

![Activity diagram for UC-018 – View Wardrobe Utilization](assets/diagrams/uc-018-activity.svg)

**Figure 3.51. Activity diagram for UC-018 – View Wardrobe Utilization**

**Sequence diagram.** A failed event query must never be replaced with an empty set.

<a id="fig-3-52"></a>

![Sequence diagram for UC-018 – View Wardrobe Utilization](assets/diagrams/uc-018-sequence.svg)

**Figure 3.52. Sequence diagram for UC-018 – View Wardrobe Utilization**

<a id="uc-019"></a>

##### 3.2.3.5.2 UC-019 – View Wardrobe Coverage

<a id="tbl-3-49"></a>

**Table 3.49. Specification of UC-019 – View Wardrobe Coverage**

| Attribute | Detail |
| --- | --- |
| Use Case ID | UC-019 |
| Use Case Name | View Wardrobe Coverage |
| Actors | User |
| Description | The user reviews how well the wardrobe meets specific needs. A score requires a defined denominator. |
| Preconditions | The user can read the wardrobe and priorities. |
| Trigger | Open Capsule coverage. |
| Postconditions | Success — Show the score and the needs that are met or underserved.<br>Exception — Do not report 0 when evidence is lacking or changed priorities invalidate earlier results. |
| Priority | Core |
| Frequency of Use | When needs or the wardrobe change. |
| Normal Course of Events | 1. Open Capsule coverage.<br>2. Read current needs, priorities, and wardrobe.<br>3. Build a distinct outfit set for each need. A positive-priority need and sufficient evidence exist.<br>4. Aggregate the ratios by weight.<br>5. Show the score and the needs that are met or underserved. |
| Alternative Courses | A1 (Step 4). A complete assessment with no outfits gives a meaningful 0. Display the result at Step 5. |
| Exceptions | E1 (Step 3). No positive priorities or insufficient evidence. Issue no percentage score. End this attempt. |
| Includes | None. |
| Extends | None. |
| Special Requirements | Three outfits fully meet one need. An outfit may suit multiple needs but counts only once per need. |
| Assumptions | The user acts within the scope of their own account. |
| Notes & Issues | A priority 3 need has two outfits and a priority 1 need has three. The score is 75%, excluding priority 0 needs from the denominator. |

**Activity diagram.** Score coverage only when the denominator is defined.

<a id="fig-3-53"></a>

![Activity diagram for UC-019 – View Wardrobe Coverage](assets/diagrams/uc-019-activity.svg)

[Open full-size SVG](assets/diagrams/uc-019-activity.svg)

**Figure 3.53. Activity diagram for UC-019 – View Wardrobe Coverage**

**Sequence diagram.** The analysis domain requests valid outfits before applying user-declared weights.

<a id="fig-3-54"></a>

![Sequence diagram for UC-019 – View Wardrobe Coverage](assets/diagrams/uc-019-sequence.svg)

**Figure 3.54. Sequence diagram for UC-019 – View Wardrobe Coverage**

<a id="uc-020"></a>

##### 3.2.3.5.3 UC-020 – View Wardrobe Gaps

<a id="tbl-3-50"></a>

**Table 3.50. Specification of UC-020 – View Wardrobe Gaps**

| Attribute | Detail |
| --- | --- |
| Use Case ID | UC-020 |
| Use Case Name | View Wardrobe Gaps |
| Actors | User |
| Description | The user identifies wardrobe gaps. A shortage of suitable garments must be distinguished from insufficient data for analysis. |
| Preconditions | The user can inspect the basis of coverage. |
| Trigger | Select a need for analysis. |
| Postconditions | Success — The user understands which need could be better served.<br>Exception — Incomplete data creates no gap and leaves declared needs unchanged. |
| Priority | Core |
| Frequency of Use | After reviewing coverage. |
| Normal Course of Events | 1. Select a need for analysis.<br>2. Identify needs with positive weights.<br>3. Check the level of coverage and its causes. A shortfall is substantiated.<br>4. Describe the missing capability and give an example.<br>5. The user understands which need could be better served. |
| Alternative Courses | A1 (Step 3). If needs are met or no suitable candidate exists, stop at the explanation. End without pressuring the user to act. |
| Exceptions | E1 (Step 3). Outdated or missing evidence. Require reassessment before drawing conclusions. End this attempt. |
| Includes | None. |
| Extends | None. |
| Special Requirements | A gap is an underserved capability. Versatile neutral footwear is one example. Buying white shoes is optional. |
| Assumptions | The user acts within the scope of their own account. |
| Notes & Issues | The need already has three distinct suitable outfits. Do not infer a gap merely because a specific product is absent. |

**Activity diagram.** Distinguish a shortage of garments from a lack of evidence for analysis.

<a id="fig-3-55"></a>

![Activity diagram for UC-020 – View Wardrobe Gaps](assets/diagrams/uc-020-activity.svg)

[Open full-size SVG](assets/diagrams/uc-020-activity.svg)

**Figure 3.55. Activity diagram for UC-020 – View Wardrobe Gaps**

**Sequence diagram.** A need can be labeled underserved only while the coverage result remains valid for the current wardrobe.

<a id="fig-3-56"></a>

![Sequence diagram for UC-020 – View Wardrobe Gaps](assets/diagrams/uc-020-sequence.svg)

**Figure 3.56. Sequence diagram for UC-020 – View Wardrobe Gaps**

<a id="sec-3-2-3-6"></a>

#### 3.2.3.6 Strategic Shopping

<a id="uc-021"></a>

##### 3.2.3.6.1 UC-021 – View Shopping Recommendations

<a id="tbl-3-51"></a>

**Table 3.51. Specification of UC-021 – View Shopping Recommendations**

| Attribute | Detail |
| --- | --- |
| Use Case ID | UC-021 |
| Use Case Name | View Shopping Recommendations |
| Actors | User |
| Description | The user reviews shopping recommendations and decides whether to purchase. |
| Preconditions | The user has access to the current wardrobe analysis. |
| Trigger | Open candidates grouped by need. |
| Postconditions | Success — The user can compare or dismiss options.<br>Exception — Omit prices, links, and incremental counts without corresponding evidence. |
| Priority | Core |
| Frequency of Use | When considering an addition. |
| Normal Course of Events | 1. Open candidates grouped by need.<br>2. Select a substantiated missing capability.<br>3. Match properties to that capability. A useful candidate exists.<br>4. Present the rationale and conditions of use.<br>5. The user can compare or dismiss options. |
| Alternative Courses | A1 (Step 4). When commercial information is incomplete, display only supported advice. Continue to Step 5. |
| Exceptions | E1 (Step 3). Outdated or inaccessible analysis. Explain the limitation without claiming a benefit. End this attempt. |
| Includes | None. |
| Extends | Extended by [UC-023](#uc-023). |
| Special Requirements | Show an offer price, brand, and destination only when supported by a reliable source. Links are optional. |
| Assumptions | The user acts within the scope of their own account. |
| Notes & Issues | A candidate has a rationale but no price or URL. Keep the rationale visible without inventing a link. |

**Activity diagram.** The user decides whether to purchase.

<a id="fig-3-57"></a>

![Activity diagram for UC-021 – View Shopping Recommendations](assets/diagrams/uc-021-activity.svg)

[Open full-size SVG](assets/diagrams/uc-021-activity.svg)

**Figure 3.57. Activity diagram for UC-021 – View Shopping Recommendations**

**Sequence diagram.** The advisory component must retain the reasons for selection even when commercial information is unavailable.

<a id="fig-3-58"></a>

![Sequence diagram for UC-021 – View Shopping Recommendations](assets/diagrams/uc-021-sequence.svg)

**Figure 3.58. Sequence diagram for UC-021 – View Shopping Recommendations**

<a id="uc-022"></a>

##### 3.2.3.6.2 UC-022 – Evaluate Candidate Garment

<a id="tbl-3-52"></a>

**Table 3.52. Specification of UC-022 – Evaluate Candidate Garment**

| Attribute | Detail |
| --- | --- |
| Use Case ID | UC-022 |
| Use Case Name | Evaluate Candidate Garment |
| Actors | User |
| Description | The user evaluates a candidate garment. The system compares sets of identifiers and removes duplicates before counting. |
| Preconditions | Advice or a gap identifies a candidate. |
| Trigger | Choose to view incremental utility. |
| Postconditions | Success — Show the Wardrobe Multiplier and its basis.<br>Exception — Distinguish incomplete, unavailable, and outdated assessments. Keep the candidate outside the wardrobe. |
| Priority | Core |
| Frequency of Use | For each candidate considered. |
| Normal Course of Events | 1. Choose to view incremental utility.<br>2. Fix the context and hypothetically add one candidate.<br>3. Compare the baseline and expanded sets. Evaluation is complete on the same basis.<br>4. Count the set difference and list new outfits.<br>5. Show the Wardrobe Multiplier and its basis. |
| Alternative Courses | A1 (Step 4). If evaluation is complete and the difference is empty, return +0. Continue to Step 5 with an empty list. |
| Exceptions | E1 (Step 3). Missing input, unavailable service, or stale result. Do not substitute 0. End this attempt. |
| Includes | None. |
| Extends | None. |
| Special Requirements | The candidate exists only in the comparison. Distinguish exact gains, 0, incomplete, unavailable, and outdated results. |
| Assumptions | The user acts within the scope of their own account. |
| Notes & Issues | The expanded set contains two new outfits and one permutation. Return +2 with two distinct previews and leave the wardrobe unchanged. |

**Activity diagram.** Compare sets of identifiers and remove duplicates before counting.

<a id="fig-3-59"></a>

![Activity diagram for UC-022 – Evaluate Candidate Garment](assets/diagrams/uc-022-activity.svg)

[Open full-size SVG](assets/diagrams/uc-022-activity.svg)

**Figure 3.59. Activity diagram for UC-022 – Evaluate Candidate Garment**

**Sequence diagram.** Both sets use the same evaluation basis. The system returns the incremental count only after verifying completeness.

<a id="fig-3-60"></a>

![Sequence diagram for UC-022 – Evaluate Candidate Garment](assets/diagrams/uc-022-sequence.svg)

**Figure 3.60. Sequence diagram for UC-022 – Evaluate Candidate Garment**

<a id="uc-023"></a>

##### 3.2.3.6.3 UC-023 – Open External Shopping Link

<a id="tbl-3-53"></a>

**Table 3.53. Specification of UC-023 – Open External Shopping Link**

| Attribute | Detail |
| --- | --- |
| Use Case ID | UC-023 |
| Use Case Name | Open External Shopping Link |
| Actors | User, External Shopping Destination |
| Description | The user opens an external shopping link. The extension point is a recommendation with a usable link. |
| Preconditions | A recommendation and an authorized external destination exist. |
| Trigger | Explicitly choose to open the link. |
| Postconditions | Success — The user can return to the original advice.<br>Exception — Retain advice if still valid. Do not confirm an opening or purchase when the outcome is uncertain. |
| Priority | Supporting |
| Frequency of Use | When the user wants to inspect the retail source. |
| Normal Course of Events | 1. Explicitly choose to open the link.<br>2. Notify the user that navigation will leave CapsuleAI.<br>3. Check the link and navigation choice. The destination can be opened.<br>4. Hand off display to the external page.<br>5. The user can return to the original advice. |
| Alternative Courses | A1 (Step 2). Remain on the advice screen or return after browsing. End at the recommendation. |
| Exceptions | E1 (Step 3). Destination expired or opening failed. Preserve the advice. End this attempt. |
| Includes | None. |
| Extends | Extends [UC-021](#uc-021) when the user chooses to open the link. |
| Special Requirements | Only the opening request or navigation outcome is observable. Record no purchase, ownership, or wear. |
| Assumptions | The user acts within the scope of their own account. |
| Notes & Issues | Cancel navigation or return from the retailer. Advice remains visible and no garment is created. |

**Activity diagram.** The extension point is a recommendation with a usable link.

<a id="fig-3-61"></a>

![Activity diagram for UC-023 – Open External Shopping Link](assets/diagrams/uc-023-activity.svg)

**Figure 3.61. Activity diagram for UC-023 – Open External Shopping Link**

**Sequence diagram.** After external navigation, the application has no basis for concluding that the transaction succeeded.

<a id="fig-3-62"></a>

![Sequence diagram for UC-023 – Open External Shopping Link](assets/diagrams/uc-023-sequence.svg)

**Figure 3.62. Sequence diagram for UC-023 – Open External Shopping Link**

<a id="sec-3-2-3-7"></a>

#### 3.2.3.7 Outfit Inspiration and Assisted Decisions

<a id="uc-024"></a>

##### 3.2.3.7.1 UC-024 – Browse and interact with outfit inspiration

<a id="tbl-3-54"></a>

**Table 3.54. Specification of UC-024 – Browse and interact with outfit inspiration**

| Attribute | Detail |
| --- | --- |
| Use Case ID | UC-024 |
| Use Case Name | Browse and interact with outfit inspiration |
| Actors | User |
| Description | The user browses and interacts with community outfit inspiration. Saving a post, following a creator, and copying an outfit have different effects. |
| Preconditions | The user has access to shared content. |
| Trigger | Open the outfit feed. |
| Postconditions | Success — The user can select an action for each post.<br>Exception — Hide content when access is lost. A failed view implies no like, save, or follow action. |
| Priority | Supporting |
| Frequency of Use | Each inspiration browsing session. |
| Normal Course of Events | 1. Open the outfit feed.<br>2. Read the post list under the viewer's permissions.<br>3. Check visibility for each post. Authorized content exists.<br>4. Display the outfit and creator.<br>5. The user can select an action for each post. |
| Alternative Courses | A1 (Step 4). Offer Like, Follow, Save look, duplication, or preview according to the permission for each action. Afterward return to the list at Step 5. |
| Exceptions | E1 (Step 3). Post withdrawn or loading failed. Block access to the private version and allow the list to reload. End this attempt. |
| Includes | None. |
| Extends | None. |
| Special Requirements | Distinguish an empty list, loading, error, and loss of access. Posts do not support Dislike, comments, or private messages. |
| Assumptions | The user acts within the scope of their own account. |
| Notes & Issues | Open an authorized post and request the creator's private original photo. The published portion is readable and the original photo is inaccessible. |

**Activity diagram.** Saving a post, following a creator, and duplicating an outfit have different effects.

<a id="fig-3-63"></a>

![Activity diagram for UC-024 – Browse and interact with outfit inspiration](assets/diagrams/uc-024-activity.svg)

[Open full-size SVG](assets/diagrams/uc-024-activity.svg)

**Figure 3.63. Activity diagram for UC-024 – Browse and interact with outfit inspiration**

**Sequence diagram.** Read access is checked for each post before returning its representation to the viewer.

<a id="fig-3-64"></a>

![Sequence diagram for UC-024 – Browse and interact with outfit inspiration](assets/diagrams/uc-024-sequence.svg)

**Figure 3.64. Sequence diagram for UC-024 – Browse and interact with outfit inspiration**

<a id="uc-025"></a>

##### 3.2.3.7.2 UC-025 – Explicitly share a selected outfit

<a id="tbl-3-55"></a>

**Table 3.55. Specification of UC-025 – Explicitly share a selected outfit**

| Attribute | Detail |
| --- | --- |
| Use Case ID | UC-025 |
| Use Case Name | Explicitly share a selected outfit |
| Actors | User |
| Description | The user selectively shares an outfit. Publication is denied if authority cannot be established. |
| Preconditions | The user may publish the selected outfit. |
| Trigger | Choose an outfit and preview the content and audience. |
| Postconditions | Success — The authorized audience can view the intended post.<br>Exception — Cancellation or denied publication rights disclose no further information. |
| Priority | Supporting |
| Frequency of Use | When intentionally sharing. |
| Normal Course of Events | 1. Choose an outfit and preview the content and audience.<br>2. Limit the data to the portion being shared.<br>3. Verify the author and permitted scope. The user confirms the exact representation for publication.<br>4. Store the shared representation and creator.<br>5. The authorized audience can view the intended post. |
| Alternative Courses | A1 (Step 2). Cancellation before publication preserves privacy. End with the outfit private. |
| Exceptions | E1 (Step 3). Loss of rights to the outfit or unauthorized audience. Refuse publication. End this attempt. |
| Includes | None. |
| Extends | None. |
| Special Requirements | Publish only reviewed information. Grant no access to the entire wardrobe, original images, or personal profile. |
| Assumptions | The user acts within the scope of their own account. |
| Notes & Issues | Confirm an outfit with an item linked to a private photo. The post contains neither private photo keys nor retrieval paths. |

**Activity diagram.** Deny publication if authority cannot be established.

<a id="fig-3-65"></a>

![Activity diagram for UC-025 – Explicitly share a selected outfit](assets/diagrams/uc-025-activity.svg)

[Open full-size SVG](assets/diagrams/uc-025-activity.svg)

**Figure 3.65. Activity diagram for UC-025 – Explicitly share a selected outfit**

**Sequence diagram.** Audience selection governs the published representation. Remove private references before returning the post ID.

<a id="fig-3-66"></a>

![Sequence diagram for UC-025 – Explicitly share a selected outfit](assets/diagrams/uc-025-sequence.svg)

**Figure 3.66. Sequence diagram for UC-025 – Explicitly share a selected outfit**

<a id="uc-026"></a>

##### 3.2.3.7.3 UC-026 – Duplicate shared inspiration as an independent outfit draft

<a id="tbl-3-56"></a>

**Table 3.56. Specification of UC-026 – Duplicate shared inspiration as an independent outfit draft**

| Attribute | Detail |
| --- | --- |
| Use Case ID | UC-026 |
| Use Case Name | Duplicate shared inspiration as an independent outfit draft |
| Actors | User |
| Description | The user copies an outfit into a private draft. The copy excludes feedback, authorship, and permissions from the source post. |
| Preconditions | The user can view the source post. |
| Trigger | Select Edit on shared inspiration. |
| Postconditions | Success — Edits can be made without affecting the original.<br>Exception — Withdrawal before duplication prevents draft creation. The original remains intact. |
| Priority | Supporting |
| Frequency of Use | For each idea selected for editing. |
| Normal Course of Events | 1. Select Edit on shared inspiration.<br>2. Isolate the visible portion authorized for reuse.<br>3. Check the post and the portion to copy. The source is still accessible.<br>4. Create an independent draft for the viewer.<br>5. Edits can be made without affecting the original. |
| Alternative Courses | A1 (Step 2). Cancel editing to return to the source post. End at that post. |
| Exceptions | E1 (Step 3). Access lost before copying. Create no private copy from withdrawn content. End this attempt. |
| Includes | None. |
| Extends | None. |
| Special Requirements | Garments in a copy do not automatically belong to the viewer. Saving an idea and recording wear are independent actions. |
| Assumptions | The user acts within the scope of their own account. |
| Notes & Issues | Replace a garment in the copy and review the source post. The original remains unchanged and the personal garment count does not increase. |

**Activity diagram.** A copy excludes the source post's feedback, authorship, and permissions.

<a id="fig-3-67"></a>

![Activity diagram for UC-026 – Duplicate shared inspiration as an independent outfit draft](assets/diagrams/uc-026-activity.svg)

[Open full-size SVG](assets/diagrams/uc-026-activity.svg)

**Figure 3.67. Activity diagram for UC-026 – Duplicate shared inspiration as an independent outfit draft**

**Sequence diagram.** The copy ID must belong to the viewer and be distinct from the source post identity.

<a id="fig-3-68"></a>

![Sequence diagram for UC-026 – Duplicate shared inspiration as an independent outfit draft](assets/diagrams/uc-026-sequence.svg)

**Figure 3.68. Sequence diagram for UC-026 – Duplicate shared inspiration as an independent outfit draft**

<a id="uc-027"></a>

##### 3.2.3.7.4 UC-027 – Consult the single-thread AI Chat Stylist

<a id="tbl-3-57"></a>

**Table 3.57. Specification of UC-027 – Consult the single-thread AI Chat Stylist**

| Attribute | Detail |
| --- | --- |
| Use Case ID | UC-027 |
| Use Case Name | Consult the single-thread AI Chat Stylist |
| Actors | User |
| Description | The user consults the styling assistant. Switching accounts must keep each account’s conversation context separate. |
| Preconditions | A session exists and the user has access to their own conversation. |
| Trigger | Enter a question or choose a follow-up suggestion. |
| Postconditions | Success — Continue in the same thread.<br>Exception — Never attach another turn's reply or automatically add garments from submitted content. |
| Priority | Supporting |
| Frequency of Use | Per turn within one conversation. |
| Normal Course of Events | 1. Enter a question or choose a follow-up suggestion.<br>2. Read the private thread and the source of each card.<br>3. Identify the permitted context and question. An appropriate reply is available.<br>4. Associate the reply and cards with the question turn.<br>5. Continue in the same thread. |
| Alternative Courses | A1 (Step 2). Attach a garment photo to enter the garment review process. Return to the conversation after entry ends. |
| Exceptions | E1 (Step 3). Reply unavailable. Retain the question for retry. End this attempt. |
| Includes | None. |
| Extends | None. |
| Special Requirements | Cards distinguish wardrobe items, catalog items, and inspiration. Selecting a card implies neither Like nor wear. Stylist suggestions support Like and Dislike. |
| Assumptions | The user acts within the scope of their own account. |
| Notes & Issues | Attach an image and cancel during garment review. Neither image nor reply establishes ownership. |

**Activity diagram.** Account switching must isolate conversation context.

<a id="fig-3-69"></a>

![Activity diagram for UC-027 – Consult the single-thread AI Chat Stylist](assets/diagrams/uc-027-activity.svg)

[Open full-size SVG](assets/diagrams/uc-027-activity.svg)

**Figure 3.69. Activity diagram for UC-027 – Consult the single-thread AI Chat Stylist**

**Sequence diagram.** The reply must match the question and preserve the source type of each suggestion card.

<a id="fig-3-70"></a>

![Sequence diagram for UC-027 – Consult the single-thread AI Chat Stylist](assets/diagrams/uc-027-sequence.svg)

**Figure 3.70. Sequence diagram for UC-027 – Consult the single-thread AI Chat Stylist**

<a id="uc-028"></a>

##### 3.2.3.7.5 UC-028 – Preview a selected look on a generic model

<a id="tbl-3-58"></a>

**Table 3.58. Specification of UC-028 – Preview a selected look on a generic model**

| Attribute | Detail |
| --- | --- |
| Use Case ID | UC-028 |
| Use Case Name | Preview a selected look on a generic model |
| Actors | User |
| Description | The user previews an outfit on a generic model. The original outfit must remain accessible if the image is unusable. |
| Preconditions | The user may view the selected outfit. |
| Trigger | Select Try-On for a specific outfit. |
| Postconditions | Success — The outfit can be viewed on a generic model.<br>Exception — Discard an image for the wrong outfit and create no wear event. |
| Priority | Supporting |
| Frequency of Use | When an overall impression is desired. |
| Normal Course of Events | 1. Select Try-On for a specific outfit.<br>2. Identify the selected outfit and source.<br>3. Send a minimal outfit representation. The result matches the current selection.<br>4. Display the illustration and its limitations.<br>5. The outfit can be viewed on a generic model. |
| Alternative Courses | A1 (Step 4). Save the outfit or go back. Record wear only if current wardrobe conditions permit it. End at the selected outfit. |
| Exceptions | E1 (Step 3). A response arrives after the user switches outfits. Discard the image for the previous selection. End this attempt. |
| Includes | None. |
| Extends | None. |
| Special Requirements | The illustration offers no fit guarantee and requires no portrait. An inspiration outfit remains unowned. |
| Assumptions | The user acts within the scope of their own account. |
| Notes & Issues | Request a wear event for an outfit containing an unowned item. Create no event. Allow the idea to be saved if authorized. |

**Activity diagram.** Keep a path back to the original outfit if the image is unusable.

<a id="fig-3-71"></a>

![Activity diagram for UC-028 – Preview a selected look on a generic model](assets/diagrams/uc-028-activity.svg)

[Open full-size SVG](assets/diagrams/uc-028-activity.svg)

**Figure 3.71. Activity diagram for UC-028 – Preview a selected look on a generic model**

**Sequence diagram.** On image receipt, the system rechecks the outfit currently on screen.

<a id="fig-3-72"></a>

![Sequence diagram for UC-028 – Preview a selected look on a generic model](assets/diagrams/uc-028-sequence.svg)

**Figure 3.72. Sequence diagram for UC-028 – Preview a selected look on a generic model**

<a id="uc-029"></a>

##### 3.2.3.7.6 UC-029 – Search the internal garment catalog

<a id="tbl-3-59"></a>

**Table 3.59. Specification of UC-029 – Search the internal garment catalog**

| Attribute | Detail |
| --- | --- |
| Use Case ID | UC-029 |
| Use Case Name | Search the internal garment catalog |
| Actors | User |
| Description | The user searches the internal catalog. Results remain separate from private wardrobe searches. |
| Preconditions | The user may access the catalog. |
| Trigger | Enter keywords or change catalog filters. |
| Postconditions | Success — The user can open a preview.<br>Exception — Keep the wardrobe unchanged. A query failure does not establish that an item is absent. |
| Priority | Supporting |
| Frequency of Use | When looking for an existing template. |
| Normal Course of Events | 1. Enter keywords or change catalog filters.<br>2. Identify the shared catalog as the search scope.<br>3. Check the source and search criteria. Matching results exist.<br>4. Display authorized descriptions and images.<br>5. The user can open a preview. |
| Alternative Courses | A1 (Step 3). Change criteria or clear filters if nothing matches. Return to Step 1. |
| Exceptions | E1 (Step 3). Source error or access denied. Preserve the private wardrobe and permit retry where appropriate. End this attempt. |
| Includes | None. |
| Extends | None. |
| Special Requirements | Results are reference data. Selecting an item only initiates an intent to add it. |
| Assumptions | The user acts within the scope of their own account. |
| Notes & Issues | Find a catalog item while the private wardrobe is empty. The source can be viewed and the wardrobe stays empty. |

**Activity diagram.** Keep the results separate from private wardrobe searches.

<a id="fig-3-73"></a>

![Activity diagram for UC-029 – Search the internal garment catalog](assets/diagrams/uc-029-activity.svg)

[Open full-size SVG](assets/diagrams/uc-029-activity.svg)

**Figure 3.73. Activity diagram for UC-029 – Search the internal garment catalog**

**Sequence diagram.** Reading the catalog does not request creation of an owned profile.

<a id="fig-3-74"></a>

![Sequence diagram for UC-029 – Search the internal garment catalog](assets/diagrams/uc-029-sequence.svg)

**Figure 3.74. Sequence diagram for UC-029 – Search the internal garment catalog**

<a id="uc-030"></a>

##### 3.2.3.7.7 UC-030 – Confirm a catalog item into the owned closet

<a id="tbl-3-60"></a>

**Table 3.60. Specification of UC-030 – Confirm a catalog item into the owned closet**

| Attribute | Detail |
| --- | --- |
| Use Case ID | UC-030 |
| Use Case Name | Confirm a catalog item into the owned closet |
| Actors | User |
| Description | The user confirms the addition of a catalog item to the wardrobe. Repeating the same confirmation does not duplicate the garment. |
| Preconditions | A reference item is accessible. |
| Trigger | Choose to add from the catalog preview. |
| Postconditions | Success — The user owns one garment.<br>Exception — No garment is created without confirmation. After a lost response, check the earlier request before proceeding. |
| Priority | Supporting |
| Frequency of Use | Each time an item is added from a template. |
| Normal Course of Events | 1. Choose to add from the catalog preview.<br>2. Retrieve the reference for user review.<br>3. Allow editing of reference properties. The user confirms a category and one color.<br>4. Save a private profile with provenance.<br>5. The user owns one garment. |
| Alternative Courses | A1 (Step 2). Fill missing data manually or cancel. Proceed to Step 3 after filling it in or end on cancellation. |
| Exceptions | E1 (Step 3). Source no longer valid or outcome uncertain. Check intent before retrying. End this attempt. |
| Includes | None. |
| Extends | None. |
| Special Requirements | Retain reviewed valid properties, including material and style sets. Keep listing and purchase prices distinct. Source changes never overwrite the profile. |
| Assumptions | The user acts within the scope of their own account. |
| Notes & Issues | Change the catalog price and color after confirmation. The saved garment retains the reviewed color and user-reported price. |

**Activity diagram.** Repeating the same confirmation does not duplicate a garment.

<a id="fig-3-75"></a>

![Activity diagram for UC-030 – Confirm a catalog item into the owned closet](assets/diagrams/uc-030-activity.svg)

[Open full-size SVG](assets/diagrams/uc-030-activity.svg)

**Figure 3.75. Activity diagram for UC-030 – Confirm a catalog item into the owned closet**

**Sequence diagram.** Confirmed values form a private profile. The result carries the wardrobe garment ID.

<a id="fig-3-76"></a>

![Sequence diagram for UC-030 – Confirm a catalog item into the owned closet](assets/diagrams/uc-030-sequence.svg)

**Figure 3.76. Sequence diagram for UC-030 – Confirm a catalog item into the owned closet**

<a id="uc-031"></a>

##### 3.2.3.7.8 UC-031 – Review and confirm bulk garment import

<a id="tbl-3-61"></a>

**Table 3.61. Specification of UC-031 – Review and confirm bulk garment import**

| Attribute | Detail |
| --- | --- |
| Use Case ID | UC-031 |
| Use Case Name | Review and confirm bulk garment import |
| Actors | User |
| Description | The user reviews and confirms multiple garments. Each item is confirmed independently. The batch can be reopened to reconcile outcomes. |
| Preconditions | The user can access photos and the private wardrobe. |
| Trigger | Select multiple photos and create an identifiable batch. |
| Postconditions | Success — The user knows each item's outcome.<br>Exception — Keep accepted items. A failed item has its own outcome and does not invalidate other garments. |
| Priority | Supporting |
| Frequency of Use | When digitizing multiple garments. |
| Normal Course of Events | 1. Select multiple photos and create an identifiable batch.<br>2. Upload photos per item and display the queue.<br>3. Check photo, item ID, and revision. The item is ready and confirmed.<br>4. Save the garment, attach the photo, and finalize the item in one transaction.<br>5. The user knows each item's outcome. |
| Alternative Courses | A1 (Step 2). Edit each profile, reselect expired photos, or stop the remaining work. Continue at Step 3 for each outstanding item or end. |
| Exceptions | E1 (Step 4). An item fails or a response is lost. Reconcile by item ID without canceling accepted garments. End this attempt. |
| Includes | None. |
| Extends | None. |
| Special Requirements | Upload completion alone never authorizes bulk acceptance. Item IDs are independent of order. The batch stores state, and the client retains draft edits. |
| Assumptions | The user acts within the scope of their own account. |
| Notes & Issues | Use three items with one faulty photo and one response lost after commit. Reconciliation retains each of the two valid garments exactly once and allows correction of the failed item. |

**Activity diagram.** Items are confirmed independently. Reopen the batch to reconcile outcomes.

<a id="fig-3-77"></a>

![Activity diagram for UC-031 – Review and confirm bulk garment import](assets/diagrams/uc-031-activity.svg)

[Open full-size SVG](assets/diagrams/uc-031-activity.svg)

**Figure 3.77. Activity diagram for UC-031 – Review and confirm bulk garment import**

**Sequence diagram.** Each confirmation returns the result for the specific item. After an interruption, the device queries that same ID.

<a id="fig-3-78"></a>

![Sequence diagram for UC-031 – Review and confirm bulk garment import](assets/diagrams/uc-031-sequence.svg)

**Figure 3.78. Sequence diagram for UC-031 – Review and confirm bulk garment import**

<a id="sec-3-3"></a>

## 3.3 Database Design

<a id="sec-3-3-1"></a>

### 3.3.1 Data View

If removing a garment also erased it from the journal, the wear history would be difficult to interpret. If the journal continued to supply that garment for new outfits, recommendations would be inaccurate. The design therefore distinguishes authoritative data, evidence of past events, and results computed at query time. Panel (a) shows how the architectural Data View [\[25\]](#ref-25) assigns responsibility for these three roles. Panel (b) shows a simplified relational model using representative entities.

The domains share one PostgreSQL database. Scripts V1–V15 [\[29\]](#ref-29) define 18 business tables, including 5 in Identity, 6 in Personal Context, and 7 in Wardrobe. V1 checks the baseline. V2–V5 establish accounts, sessions, and the token lifecycle. V6 moves all three tables to the identity schema, preserving their names and dependencies. V7 adds password recovery. V8–V15 define garment profiles, photos, personal data, removal tasks, and bulk import. The Flyway administration table lies outside the business model.

To cover the remaining data needs of the full set of use cases, the team presents a separate relational design and explicitly identifies its proposed scope. The proposed names reflect the storage responsibilities in Section 3.1. V1–V15 do not create these objects.

<a id="fig-3-79"></a>

**(a) Repository Data View** · [Open full-size SVG][view-3-79-a]

![Conceptual data ownership, authoritative records, and derived information](assets/diagrams/data-conceptual.svg)

[view-3-79-a]: assets/diagrams/data-conceptual.svg

**(b) Representative relational ERD** · [Open full-size SVG][view-3-79-b]

![Representative tables, physical foreign keys, and logical references across ownership boundaries](assets/diagrams/data-overview.svg)

[view-3-79-b]: assets/diagrams/data-overview.svg

**Figure 3.79. Conceptual data ownership and a relational ERD of representative tables across ownership boundaries**

**Notation for panel (b) and the detailed ERDs.** Solid lines indicate physical foreign keys within a domain. Dashed lines indicate identifier matching or a logical source without an FK constraint. Two bars mean exactly one, a circle and a bar mean zero or one, and a crow’s foot means many. A circle at an endpoint indicates optional participation. Account queries do not use the measurement table. The detailed diagrams list only columns relevant to identity and lifecycle.

In the data dictionary, PK denotes a primary key, FK a foreign key, UQ a uniqueness constraint, and CK a CHECK constraint. A dash in the default column means that no DEFAULT is declared. TIMESTAMPTZ values identify absolute instants. The owner identifier comes from the authenticated session. Every query for personal data must check both the owner and the object. For a cross-domain reference, the caller passes an identifier through a published contract and handles the possibility of no result. The design excludes cross-schema foreign keys, joins, and views.

<a id="sec-3-3-2"></a>

### 3.3.2 Identity Data Model

<a id="sec-3-3-2-1"></a>

#### 3.3.2.1 Bounded Context Description

Identity controls credentials and session validity. Retaining a record of consumed tokens distinguishes legitimate rotation from token reuse. The rate limit table can record requests that match no account.

<a id="fig-3-80"></a>

![Identity ERD after the schema migration](assets/diagrams/erd-identity.svg)

**Figure 3.80. Identity ERD after the schema migration**

<a id="sec-3-3-2-2"></a>

#### 3.3.2.2 List of Tables

<a id="tbl-3-62"></a>

**Table 3.62. Tables in Identity**

| Table | Purpose |
| --- | --- |
| identity_account | Manage accounts. |
| identity_session | Manage the session lifecycle. |
| identity_refresh_token | Track token rotation. |
| identity_password_reset | Grant time-limited password reset authorization. |
| identity_password_reset_attempt | Limit requests per time window. |

<a id="sec-3-3-2-3"></a>

#### 3.3.2.3 Data Dictionary

<a id="tbl-3-63"></a>

**Table 3.63. Key data in Identity**

| Table | Key columns | Business notes |
| --- | --- | --- |
| identity_account | id, email, password_hash | The normalized email address is the lookup key. |
| identity_session | account_id, established_at, expires_at | A session may end early. |
| identity_refresh_token | session_id, token_hash, consumed_at | Only one token can be current per session. |
| identity_password_reset | account_id, token_hash, expires_at | A new request invalidates the previous open token. |
| identity_password_reset_attempt | scope, subject_hash, window_start | Requests count regardless of whether the email address exists. |

<a id="tbl-3-64"></a>

**Table 3.64. Data dictionary for identity_account**

| Column | Type | Nullable | Default | Constraints | Meaning |
| --- | --- | --- | --- | --- | --- |
| id | UUID | No | — | PK | Unique record identifier |
| email | TEXT | No | — | UQ, CK | Normalized login email |
| password_hash | TEXT | No | — | CK | Password hash |
| display_name | TEXT | Yes | — | — | Display name chosen by the account holder |
| created_at | TIMESTAMPTZ | No | — | — | Creation time |

**Keys and uniqueness.** `UQ (email)`.

**Integrity constraints.** The email address and hash must both have positive length. Normalization precedes storage.

<a id="tbl-3-65"></a>

**Table 3.65. Data dictionary for identity_session**

| Column | Type | Nullable | Default | Constraints | Meaning |
| --- | --- | --- | --- | --- | --- |
| id | UUID | No | — | PK | Unique record identifier |
| account_id | UUID | No | — | FK → identity_account (id) | Account receiving the session or recovery token |
| established_at | TIMESTAMPTZ | No | — | CK | Session start |
| expires_at | TIMESTAMPTZ | No | — | CK | Expiration calculated from issue or creation |
| revoked_at | TIMESTAMPTZ | Yes | — | CK | Revocation time |
| revocation_reason | TEXT | Yes | — | CK | Reason for revoking the session |

**Integrity constraints.** Expiration must occur after the session opens and no more than 720 hours later. The revocation time and reason must both be present or both absent. Revocation can occur at or after session establishment for LOGOUT, REFRESH_TOKEN_REUSE, or PASSWORD_RESET.

**Indexes supporting queries.**

- `ix_identity_session_account (account_id)`.

<a id="tbl-3-66"></a>

**Table 3.66. Data dictionary for identity_refresh_token**

| Column | Type | Nullable | Default | Constraints | Meaning |
| --- | --- | --- | --- | --- | --- |
| id | UUID | No | — | PK | Unique record identifier |
| session_id | UUID | No | — | FK → identity_session (id) | Session owning the refresh token |
| token_hash | TEXT | No | — | UQ, CK | Hash used for token lookup |
| issued_at | TIMESTAMPTZ | No | — | CK | Token issue time |
| consumed_at | TIMESTAMPTZ | Yes | — | CK | Time of single use |

**Keys and uniqueness.** `UQ (token_hash)`.

**Integrity constraints.** The hash consists of 64 lowercase hexadecimal characters. Consumption cannot precede issuance.

**Indexes supporting queries.**

- `ix_identity_refresh_token_session (session_id)`.
- `UNIQUE ux_identity_refresh_token_current (session_id) WHERE consumed_at IS NULL`.

<a id="tbl-3-67"></a>

**Table 3.67. Data dictionary for identity_password_reset**

| Column | Type | Nullable | Default | Constraints | Meaning |
| --- | --- | --- | --- | --- | --- |
| id | UUID | No | — | PK | Unique record identifier |
| account_id | UUID | No | — | FK → identity.identity_account (id) | Account receiving the session or recovery token |
| token_hash | TEXT | No | — | UQ, CK | Hash used for token lookup |
| issued_at | TIMESTAMPTZ | No | — | CK | Token issue time |
| expires_at | TIMESTAMPTZ | No | — | CK | Expiration calculated from issue or creation |
| consumed_at | TIMESTAMPTZ | Yes | — | CK | Time of single use |
| replaced_at | TIMESTAMPTZ | Yes | — | CK | Time of replacement by another request |

**Keys and uniqueness.** `UQ (token_hash)`.

**Integrity constraints.** The same 64-character hash format applies. The validity period must be positive and cannot exceed 30 minutes. Consumption and replacement timestamps are mutually exclusive. Neither may precede issuance.

**Indexes supporting queries.**

- `UNIQUE ux_identity_password_reset_open_per_account (account_id) WHERE consumed_at IS NULL AND replaced_at IS NULL`.
- `ix_identity_password_reset_account (account_id)`.
- `ix_identity_password_reset_ended ((COALESCE(consumed_at, replaced_at, expires_at)))`.

<a id="tbl-3-68"></a>

**Table 3.68. Data dictionary for identity_password_reset_attempt**

| Column | Type | Nullable | Default | Constraints | Meaning |
| --- | --- | --- | --- | --- | --- |
| scope | TEXT | No | — | PK, CK | Rate limit scope |
| subject_hash | TEXT | No | — | PK, CK | Hash of the rate-limited subject |
| window_start | TIMESTAMPTZ | No | — | PK | Start of the counting window |
| attempts | INTEGER | No | — | CK | Attempts in the window |

**Keys and uniqueness.** `PK (scope, subject_hash, window_start)`.

**Integrity constraints.** The scope is REQUEST_PER_EMAIL, REQUEST_PER_CLIENT, or VERIFICATION_PER_CLIENT. The hash consists of 64 lowercase hexadecimal characters and the counter must be positive.

**Indexes supporting queries.**

- `ix_identity_password_reset_attempt_window (window_start)`.

<a id="sec-3-3-2-4"></a>

#### 3.3.2.4 Relationships

Each account may open multiple sessions, each with a succession of tokens. Partial unique indexes prevent two current tokens for one session or two open recovery requests for one account. An account index supports bulk revocation. The COALESCE expression supplies an end time for token cleanup, while window_start bounds the cleanup of counters.

<a id="sec-3-3-2-5"></a>

#### 3.3.2.5 Business Significance

When two refresh requests compete, token rotation must use the locked state to determine the outcome. Detecting reuse may revoke the entire session. Changing the password must consume the reset authorization and invalidate active sessions atomically. Revoked or expired sessions retain their history and original termination reasons. The recovery request message uses the same wording for every email address.

<a id="sec-3-3-3"></a>

### 3.3.3 Personal Context Data Model

<a id="sec-3-3-3-1"></a>

#### 3.3.3.1 Bounded Context Description

The three data roots have independent versions. Changing the location does not make the style form stale. Users can clear voluntary information while retaining their stated needs.

<a id="fig-3-81"></a>

![ERD of the profile, location, and weather evidence](assets/diagrams/erd-personal.svg)

**Figure 3.81. ERD of the profile, location, and weather evidence**

<a id="sec-3-3-3-2"></a>

#### 3.3.3.2 List of Tables

<a id="tbl-3-69"></a>

**Table 3.69. Tables in Personal Context**

| Table | Purpose |
| --- | --- |
| personal_context_preferences | Preference root. |
| personal_context_preferred_style | Preferred styles. |
| personal_context_common_need | Recurring needs. |
| personal_context_optional_context | Voluntary context. |
| personal_context_location | Current reference point. |
| personal_context_weather_evidence | Latest weather data. |

<a id="sec-3-3-3-3"></a>

#### 3.3.3.3 Data Dictionary

<a id="tbl-3-70"></a>

**Table 3.70. Key data in Personal Context**

| Table | Key columns | Business notes |
| --- | --- | --- |
| personal_context_preferences | owner_account_id, revision | One version covers both child collections. |
| personal_context_preferred_style | owner_account_id, style | Distinct from each garment’s style. |
| personal_context_common_need | need, priority | An absent record differs from an explicit choice of 0. |
| personal_context_optional_context | gender_context, body_shape | Each value can be cleared independently. |
| personal_context_location | latitude, longitude, source | Changing the point invalidates earlier weather evidence. |
| personal_context_weather_evidence | location_revision, observed_at, retrieved_at | The time the data describes is distinct from the time of receipt. |

<a id="tbl-3-71"></a>

**Table 3.71. Data dictionary for personal_context_preferences**

| Column | Type | Nullable | Default | Constraints | Meaning |
| --- | --- | --- | --- | --- | --- |
| owner_account_id | UUID | No | — | PK | Owning account ID |
| revision | BIGINT | No | — | CK | Revision for concurrency control |
| created_at | TIMESTAMPTZ | No | — | CK | Creation time |
| updated_at | TIMESTAMPTZ | No | — | CK | Most recent update |

**Integrity constraints.** Versions start at 1. The update time cannot precede creation.

<a id="tbl-3-72"></a>

**Table 3.72. Data dictionary for personal_context_preferred_style**

| Column | Type | Nullable | Default | Constraints | Meaning |
| --- | --- | --- | --- | --- | --- |
| owner_account_id | UUID | No | — | PK, FK → personal_context.personal_context_preferences (owner_account_id) (ON DELETE CASCADE) | Owning account ID |
| style | TEXT | No | — | PK, CK | One style |

**Keys and uniqueness.** `PK (owner_account_id, style)`.

**Integrity constraints.** Allowed values are MINIMAL, CASUAL, SMART_CASUAL, CLASSIC, STREETWEAR, SPORTY, and FORMAL.

<a id="tbl-3-73"></a>

**Table 3.73. Data dictionary for personal_context_common_need**

| Column | Type | Nullable | Default | Constraints | Meaning |
| --- | --- | --- | --- | --- | --- |
| owner_account_id | UUID | No | — | PK, FK → personal_context.personal_context_preferences (owner_account_id) (ON DELETE CASCADE) | Owning account ID |
| need | TEXT | No | — | PK, CK | Common need |
| priority | SMALLINT | No | — | CK | User-declared weight |

**Keys and uniqueness.** `PK (owner_account_id, need)`.

**Integrity constraints.** The level is an integer from 0 to 3. The need code belongs to one of the six groups in Section 3.3.6.

<a id="tbl-3-74"></a>

**Table 3.74. Data dictionary for personal_context_optional_context**

| Column | Type | Nullable | Default | Constraints | Meaning |
| --- | --- | --- | --- | --- | --- |
| owner_account_id | UUID | No | — | PK | Owning account ID |
| gender_context | TEXT | Yes | — | CK | Optional gender context |
| body_shape | TEXT | Yes | — | CK | Self-reported body shape |
| revision | BIGINT | No | — | CK | Revision for concurrency control |
| created_at | TIMESTAMPTZ | No | — | CK | Creation time |
| updated_at | TIMESTAMPTZ | No | — | CK | Most recent update |

**Integrity constraints.** Versions start at 1. The update time cannot precede creation. Gender values are WOMAN, MAN, NON_BINARY, and ANOTHER_GENDER. Body shapes are RECTANGLE, TRIANGLE, INVERTED_TRIANGLE, HOURGLASS, and ROUND.

<a id="tbl-3-75"></a>

**Table 3.75. Data dictionary for personal_context_location**

| Column | Type | Nullable | Default | Constraints | Meaning |
| --- | --- | --- | --- | --- | --- |
| owner_account_id | UUID | No | — | PK | Owning account ID |
| latitude | NUMERIC(4, 2) | Yes | — | CK | Latitude in degrees |
| longitude | NUMERIC(5, 2) | Yes | — | CK | Longitude in degrees |
| label | TEXT | Yes | — | CK | Display label for the location |
| source | TEXT | Yes | — | CK | Location selection source |
| revision | BIGINT | No | — | CK | Revision for concurrency control |
| created_at | TIMESTAMPTZ | No | — | CK | Creation time |
| updated_at | TIMESTAMPTZ | No | — | CK | Most recent update |

**Integrity constraints.** Versions start at 1. The update time cannot precede creation. Latitude ranges from −90 to 90 and longitude from −180 to 180. Both coordinates and the source (DEVICE or MANUAL) must all be present or all absent. A label, if present, must contain 1–80 characters. It is required for manual selection and must be empty when the point is cleared.

<a id="tbl-3-76"></a>

**Table 3.76. Data dictionary for personal_context_weather_evidence**

| Column | Type | Nullable | Default | Constraints | Meaning |
| --- | --- | --- | --- | --- | --- |
| owner_account_id | UUID | No | — | PK, FK → personal_context.personal_context_location (owner_account_id) (ON DELETE CASCADE) | Owning account ID |
| location_revision | BIGINT | No | — | CK | Reference location revision |
| observed_at | TIMESTAMPTZ | No | — | — | Effective time of the evidence |
| retrieved_at | TIMESTAMPTZ | No | — | — | Time the system received the evidence |
| temperature_celsius | NUMERIC(6, 2) | No | — | — | Temperature, °C |
| apparent_temperature_celsius | NUMERIC(6, 2) | Yes | — | — | Apparent temperature, °C |
| relative_humidity_percent | SMALLINT | Yes | — | CK | Relative humidity, % |
| precipitation_millimetres | NUMERIC(7, 2) | Yes | — | CK | Precipitation, mm |
| wind_speed_kilometres_per_hour | NUMERIC(6, 2) | Yes | — | CK | Wind speed, km/h |
| weather_code | SMALLINT | No | — | CK | Weather condition code |
| provider | TEXT | No | — | CK | Evidence source |
| basis | TEXT | No | — | CK | Modeled or observed basis |

**Integrity constraints.** The version must be positive. Humidity ranges from 0 to 100, precipitation and wind speed are nonnegative, and the code ranges from 0 to 99. The source is OPEN_METEO and the basis is MODELLED or OBSERVED.

<a id="sec-3-3-3-4"></a>

#### 3.3.3.4 Relationships

A preference root may have zero or more style rows and zero or more need rows. Composite primary keys begin with the owner identifier, supporting reads of the entire collection without additional indexes. Each location has at most one weather row. The FK ensures that the root exists. Business logic also checks location_revision to prevent pairing old data with a new location.

<a id="sec-3-3-3-5"></a>

#### 3.3.3.5 Business Significance

Once the location rounded to two decimal places has been committed, the system applies a shared 2-second timeout. Current Open-Meteo data is MODELLED. The system checks current.time. Receipt time cannot make the data appear fresher. Data exactly 30 minutes old remains valid. Older data and timestamps more than 5 minutes in the future are ineligible. The CurrentPersonalContext.find contract supplies only styles and recurring needs. The use of location, body, and weather data is limited to their respective purposes.

<a id="sec-3-3-4"></a>

### 3.3.4 Wardrobe Data Model

<a id="sec-3-3-4-1"></a>

#### 3.3.4.1 Bounded Context Description

Wardrobe manages the lifecycles of garments and private photos. The catalog preview supplies reference data only. The two diagrams separate ownership from the queue and share wardrobe_garment as their point of connection. Tables in the wardrobe schema use the wardrobe_ prefix.

<a id="fig-3-82"></a>

![ERD of garment profiles, photos, and cleanup tasks](assets/diagrams/erd-garment.svg)

**Figure 3.82. ERD of garment profiles, photos, and cleanup tasks**

<a id="fig-3-83"></a>

![ERD of bulk import and the proposed catalog source](assets/diagrams/erd-import.svg)

**Figure 3.83. ERD of bulk import and the proposed catalog source**

The dashed line from the catalog to a garment identifies the source of values copied at confirmation. Each import of a catalog item may create a separate profile. The garment table has no foreign key to the catalog.

<a id="sec-3-3-4-2"></a>

#### 3.3.4.2 List of Tables

<a id="tbl-3-77"></a>

**Table 3.77. Tables in Wardrobe**

| Table | Purpose |
| --- | --- |
| wardrobe_garment | Store confirmed profiles. |
| wardrobe_garment_material | Store the set of materials. |
| wardrobe_garment_style | Store the set of styles. |
| wardrobe_photo_upload | Manage photos before and after attachment. |
| wardrobe_garment_removal_cleanup | Track outstanding deletion obligations. |
| wardrobe_bulk_import_batch | Manage a batch. |
| wardrobe_bulk_import_item | Track individual decisions. |
| wardrobe_catalog_item | Provide shared reference records (proposed). |

<a id="sec-3-3-4-3"></a>

#### 3.3.4.3 Data Dictionary

<a id="tbl-3-78"></a>

**Table 3.78. Key data in Wardrobe**

| Table | Key columns | Business notes |
| --- | --- | --- |
| wardrobe_garment | owner_account_id, creation_key, revision | Garment identity is distinct from the creation request. |
| wardrobe_garment_material | garment_id, material | One row per value. |
| wardrobe_garment_style | garment_id, style | A style cannot occur twice on one garment. |
| wardrobe_photo_upload | upload_key, object_key, status, garment_id | PostgreSQL stores only metadata. |
| wardrobe_garment_removal_cleanup | garment_id, purge_deadline, next_attempt_at | Data cleanup and object deletion are tracked separately. |
| wardrobe_bulk_import_batch | owner_account_id, creation_key, expires_at | The same batch can be reopened after an interruption. |
| wardrobe_bulk_import_item | batch_id, queue_position, acceptance_key, revision | Position cannot substitute for identity. |
| wardrobe_catalog_item | id, revision, attributes | Confirmation copies approved values without transferring rights. |

<a id="tbl-3-79"></a>

**Table 3.79. Data dictionary for wardrobe_garment**

| Column | Type | Nullable | Default | Constraints | Meaning |
| --- | --- | --- | --- | --- | --- |
| id | UUID | No | — | PK | Unique record identifier |
| owner_account_id | UUID | No | — | — | Owning account ID |
| creation_key | UUID | No | — | — | Owner-scoped creation idempotency key |
| creation_fingerprint | TEXT | No | — | CK | Creation request fingerprint |
| category | TEXT | No | — | CK | Garment category |
| subtype | TEXT | Yes | — | CK | Subtype within the main category |
| color | TEXT | No | — | CK | One representative color |
| pattern | TEXT | Yes | — | CK | Pattern |
| fit | TEXT | Yes | — | CK | Fit of the top |
| neckline | TEXT | Yes | — | CK | Neckline of the top |
| sleeve_length | TEXT | Yes | — | CK | Sleeve length |
| length | TEXT | Yes | — | CK | Length specific to tops or pants |
| silhouette | TEXT | Yes | — | CK | Trouser silhouette |
| brand | TEXT | Yes | — | CK | Brand |
| price_amount | NUMERIC | Yes | — | CK | User-reported purchase amount |
| price_currency | TEXT | Yes | — | CK | Purchase currency |
| value_provenance | TEXT | No | — | CK | Origin of confirmed values |
| created_at | TIMESTAMPTZ | No | — | CK | Creation time |
| removed_at | TIMESTAMPTZ | Yes | — | CK | Wardrobe removal time |
| revision | BIGINT | No | 1 | CK | Revision for concurrency control |
| minimized_at | TIMESTAMPTZ | Yes | — | CK | Profile minimization time |

**Keys and uniqueness.** `UQ (owner_account_id, creation_key)`.

**Integrity constraints.** The creation fingerprint consists of 64 lowercase hexadecimal characters. The version must be positive. Category, subcategory, color, pattern, and attributes describing garment shape follow the vocabulary in Section 1.6. Fit, Neckline, and Sleeve Length apply only to Tops. Length depends on the category (Tops or Pants). Silhouette applies only to Pants. The brand must contain 1–100 characters, including at least one non-whitespace character. The two price components must both be present or both absent. The amount must be at least 0 and less than 10¹², with at most 4 decimal places. The currency code consists of three uppercase letters. The source is USER_ENTERED. Removal cannot precede creation. Compaction requires a removal timestamp, a compaction time at or after removal, and the clearing of all optional descriptive fields.

**Indexes supporting queries.**

- `ix_wardrobe_garment_owner_current (owner_account_id, created_at DESC, id DESC) WHERE removed_at IS NULL`.

<a id="tbl-3-80"></a>

**Table 3.80. Data dictionary for wardrobe_garment_material**

| Column | Type | Nullable | Default | Constraints | Meaning |
| --- | --- | --- | --- | --- | --- |
| garment_id | UUID | No | — | PK, FK → wardrobe.wardrobe_garment (id) (ON DELETE CASCADE) | Wardrobe garment ID |
| material | TEXT | No | — | PK, CK | One selected material |

**Keys and uniqueness.** `PK (garment_id, material)`.

**Integrity constraints.** Each code must be one of the 28 allowed materials, including OTHER_MATERIALS.

<a id="tbl-3-81"></a>

**Table 3.81. Data dictionary for wardrobe_garment_style**

| Column | Type | Nullable | Default | Constraints | Meaning |
| --- | --- | --- | --- | --- | --- |
| garment_id | UUID | No | — | PK, FK → wardrobe.wardrobe_garment (id) (ON DELETE CASCADE) | Wardrobe garment ID |
| style | TEXT | No | — | PK, CK | One style |

**Keys and uniqueness.** `PK (garment_id, style)`.

**Integrity constraints.** The code belongs to the set of 17 garment styles defined in V8.

<a id="tbl-3-82"></a>

**Table 3.82. Data dictionary for wardrobe_photo_upload**

| Column | Type | Nullable | Default | Constraints | Meaning |
| --- | --- | --- | --- | --- | --- |
| id | UUID | No | — | PK | Unique record identifier |
| owner_account_id | UUID | No | — | — | Owning account ID |
| upload_key | UUID | No | — | — | Photo upload idempotency key |
| content_sha256 | TEXT | No | — | CK | Uploaded image content digest |
| object_key | TEXT | No | — | UQ, CK | Private photo object key |
| status | TEXT | No | — | CK | Lifecycle state |
| content_type | TEXT | Yes | — | CK | Normalized content type |
| width | INTEGER | Yes | — | CK | Stored image width in pixels |
| height | INTEGER | Yes | — | CK | Stored image height in pixels |
| garment_id | UUID | Yes | — | FK → wardrobe.wardrobe_garment (id), UQ, CK | Wardrobe garment ID |
| created_at | TIMESTAMPTZ | No | — | CK | Creation time |
| expires_at | TIMESTAMPTZ | No | — | CK | Expiration calculated from issue or creation |
| ready_at | TIMESTAMPTZ | Yes | — | CK | Time the photo became ready for attachment |
| attached_at | TIMESTAMPTZ | Yes | — | CK | Time of attachment to a garment |
| discarded_at | TIMESTAMPTZ | Yes | — | CK | Photo discard time |
| next_cleanup_at | TIMESTAMPTZ | Yes | — | CK | Next photo cleanup time |
| cleanup_attempts | INTEGER | No | 0 | CK | Photo cleanup attempt count |
| object_deleted_at | TIMESTAMPTZ | Yes | — | CK | Confirmed object deletion time |

**Keys and uniqueness.** `UQ (owner_account_id, upload_key)`. `UQ (object_key)`. `UQ (garment_id)`.

**Integrity constraints.** The status is RECEIVING, READY, ATTACHED, or DISCARDED. The hash consists of 64 lowercase hexadecimal characters. The key consists of photos/ followed by 36 lowercase hexadecimal digits or hyphens and the .jpg extension. READY and ATTACHED require image/jpeg, a positive size, and a readiness timestamp. A complete garment identifier and attachment time pair corresponds to ATTACHED. A complete discard time and cleanup schedule pair corresponds to DISCARDED. Only discarded photos may have a deletion timestamp. Expiration must follow creation and the attempt count must be nonnegative.

**Indexes supporting queries.**

- `ix_wardrobe_photo_upload_pending_expiry (expires_at) WHERE status IN ('RECEIVING', 'READY')`.
- `ix_wardrobe_photo_upload_cleanup_due (next_cleanup_at) WHERE status = 'DISCARDED' AND object_deleted_at IS NULL`.

<a id="tbl-3-83"></a>

**Table 3.83. Data dictionary for wardrobe_garment_removal_cleanup**

| Column | Type | Nullable | Default | Constraints | Meaning |
| --- | --- | --- | --- | --- | --- |
| garment_id | UUID | No | — | PK, FK → wardrobe.wardrobe_garment (id) | Wardrobe garment ID |
| owner_account_id | UUID | No | — | — | Owning account ID |
| removed_at | TIMESTAMPTZ | No | — | CK | Wardrobe removal time |
| purge_deadline | TIMESTAMPTZ | No | — | CK | Deadline for completing data cleanup |
| photo_upload_id | UUID | Yes | — | CK | Photo upload ID |
| photo_object_key | TEXT | Yes | — | CK | Key of the object to delete |
| next_attempt_at | TIMESTAMPTZ | No | — | — | Next processing attempt |
| attempts | INTEGER | No | 0 | CK | Cleanup attempt count |
| data_minimized_at | TIMESTAMPTZ | Yes | — | CK | Data minimization time |
| object_deleted_at | TIMESTAMPTZ | Yes | — | CK | Confirmed object deletion time |
| completed_at | TIMESTAMPTZ | Yes | — | CK | Work completion time |

**Integrity constraints.** The deadline must follow removal. The photo identifier and key must both be present or both absent. The key follows the private photo format. A photo deletion timestamp requires a key. Completion requires data compaction and deletion of all associated photos. The attempt count must be nonnegative.

**Indexes supporting queries.**

- `ix_wardrobe_garment_removal_cleanup_due (next_attempt_at) WHERE completed_at IS NULL`.

<a id="tbl-3-84"></a>

**Table 3.84. Data dictionary for wardrobe_bulk_import_batch**

| Column | Type | Nullable | Default | Constraints | Meaning |
| --- | --- | --- | --- | --- | --- |
| id | UUID | No | — | PK | Unique record identifier |
| owner_account_id | UUID | No | — | — | Owning account ID |
| creation_key | UUID | No | — | — | Owner-scoped creation idempotency key |
| item_count | SMALLINT | No | — | CK | Item count at batch creation |
| status | TEXT | No | — | CK | Lifecycle state |
| created_at | TIMESTAMPTZ | No | — | CK | Creation time |
| expires_at | TIMESTAMPTZ | No | — | CK | Expiration calculated from issue or creation |
| stopped_at | TIMESTAMPTZ | Yes | — | CK | Explicit batch stop time |

**Keys and uniqueness.** `UQ (owner_account_id, creation_key)`.

**Integrity constraints.** A batch contains 1 to 100 items. The status is OPEN or STOPPED. A stop time exists if and only if the batch has stopped. Expiration must follow creation. The batch cannot stop before creation.

**Indexes supporting queries.**

- `ix_wardrobe_bulk_import_batch_owner_open (owner_account_id, expires_at) WHERE status = 'OPEN'`.

<a id="tbl-3-85"></a>

**Table 3.85. Data dictionary for wardrobe_bulk_import_item**

| Column | Type | Nullable | Default | Constraints | Meaning |
| --- | --- | --- | --- | --- | --- |
| id | UUID | No | — | PK | Unique record identifier |
| batch_id | UUID | No | — | FK → wardrobe.wardrobe_bulk_import_batch (id) (ON DELETE CASCADE) | Batch containing the item |
| queue_position | SMALLINT | No | — | CK | Display order within the batch |
| acceptance_key | UUID | No | — | UQ | Unique item acceptance key |
| status | TEXT | No | — | CK | Lifecycle state |
| photo_upload_id | UUID | Yes | — | CK | Photo upload ID |
| garment_id | UUID | Yes | — | FK → wardrobe.wardrobe_garment (id), CK | Wardrobe garment ID |
| revision | BIGINT | No | — | CK | Revision for concurrency control |
| updated_at | TIMESTAMPTZ | No | — | — | Most recent update |

**Keys and uniqueness.** `UQ (batch_id, queue_position)`. `UQ (acceptance_key)`.

**Integrity constraints.** Positions range from 1 to 100 and the version must be positive. A photo identifier exists if and only if the status is REVIEWABLE. A garment identifier exists if and only if the status is ACCEPTED. The remaining states are AWAITING_PHOTO and CANCELED.

**Indexes supporting queries.**

- `UNIQUE uq_wardrobe_bulk_import_item_linked_photo (photo_upload_id) WHERE photo_upload_id IS NOT NULL`.
- `UNIQUE uq_wardrobe_bulk_import_item_garment (garment_id) WHERE garment_id IS NOT NULL`.

<a id="tbl-3-86"></a>

**Table 3.86. Proposed data dictionary for wardrobe_catalog_item**

| Column | Type | Nullable | Default | Constraints | Meaning |
| --- | --- | --- | --- | --- | --- |
| id | UUID | No | — | PK | Reference identifier |
| title | TEXT | No | — | CK nonempty | Searchable name |
| attributes | JSONB | No | — | CK object type | Suggested properties from the controlled vocabulary |
| image_ref | TEXT | Yes | — | — | Catalog image authorized for display |
| revision | BIGINT | No | — | CK ≥ 1 | Revision at review |
| withdrawn_at | TIMESTAMPTZ | Yes | — | — | Time of withdrawal |

The proposed index supports searches by normalized name among entries that have not been withdrawn. When the user selects a result, the interface retains the source identifier and version until confirmation. The system rechecks the attributes when saving the profile and does not automatically use the displayed price as the purchase price.

<a id="sec-3-3-4-4"></a>

#### 3.3.4.4 Relationships

Each garment has at most one attached photo and one removal task. The style and material sets may be empty. Physically deleting a parent row deletes child rows subject to ON DELETE CASCADE. Business removal only sets a timestamp, so compaction must explicitly process the child collections. Closet queries use an owner index over garments that have not been removed, ordered by created_at and then id, both descending. Other partial indexes separate scans for expired photos, cleanup of discarded photos, and pending removal tasks.

A batch contains multiple items. The combination of batch and position is unique. Partial indexes ensure that each linked photo upload or accepted garment belongs to at most one item. Business logic validates the item’s photo_upload_id and the pair of photo references in the cleanup task. The system checks ownership, state, expiration, and version. Knowledge of an identifier alone confers no rights.

<a id="sec-3-3-4-5"></a>

#### 3.3.4.5 Business Significance

**Photo lifecycle.** The system reserves a slot by owner and upload key, validates the file, normalizes the image, and writes the object to Amazon S3 private object storage. On completion, the metadata enters READY. Pending photos expire after 24 hours. Selecting another photo before confirmation invalidates the previous pending link. Attaching a photo to a garment without one requires confirmation, either separately or together with attribute changes. This operation cannot silently overwrite an attached photo. Before returning photo content, the system authenticates the session and verifies ownership, current garment status, and the link. A storage key grants no download rights.

**Bulk import.** By default, BulkImportPolicy limits each batch to 20 items and each owner to 3 active batches, with a 7-day lifetime. This item limit is stricter than the database ceiling of 100. Photos enter the queue one at a time. Draft edits remain on the client. To confirm an item, the system checks the batch, locks the item, verifies its version and photo, then saves the garment, attaches the photo, and marks the item ACCEPTED in one transaction. If no response arrives, the client retrieves the item by identifier before deciding whether to retry. Stopping the batch does not revoke accepted garments.

**Removal and reconciliation.** Removal immediately excludes the garment from current queries. The system records the cleanup obligation in the same transaction. Object deletion can be retried independently, with a warning at 21 days and a physical deletion deadline of 30 days from the first removal. The compacted record retains the identifier, owner, creation request key and fingerprint, category, color, source, version, and required timestamps. Replaying the exact creation request for a removed garment returns 410. Reusing the key with different content returns 422 [\[28\]](#ref-28).

<a id="sec-3-3-5"></a>

### 3.3.5 Outfit Advice and Use Data Model

<a id="sec-3-3-5-1"></a>

#### 3.3.5.1 Bounded Context Description

In the outfit_advice_and_use schema, the team proposes storing what must remain identifiable after an operation. A feedback key identifies the target presented to the user. A wear key identifies an event. An outfit identifier cannot replace either key. A draft or saved outfit may reference items the user does not own. Recording a wear event requires rechecking every garment.

<a id="fig-3-84"></a>

![Proposed ERD of outfits, feedback, and wear events](assets/diagrams/erd-wear.svg)

**Figure 3.84. Proposed ERD of outfits, feedback, and wear events**

<a id="fig-3-85"></a>

![Proposed ERD of posts, social relationships, and conversations](assets/diagrams/erd-social.svg)

**Figure 3.85. Proposed ERD of posts, social relationships, and conversations**

The target type determines how to interpret a feedback reference. In a conversation, the target identifier selects a recommendation within a response. In the community, it identifies a post. Dashed relationships in the two diagrams apply only to the corresponding source type.

<a id="sec-3-3-5-2"></a>

#### 3.3.5.2 List of Tables

<a id="tbl-3-87"></a>

**Table 3.87. Tables in Outfit Advice and Use**

| Table | Purpose |
| --- | --- |
| outfit_advice_and_use_look | Retain an identifiable outfit. |
| outfit_advice_and_use_look_item | Store outfit components. |
| outfit_advice_and_use_feedback | Retain current feedback. |
| outfit_advice_and_use_wear | Record a wear event. |
| outfit_advice_and_use_wear_item | Preserve historical components. |
| outfit_advice_and_use_post | Publish selected content. |
| outfit_advice_and_use_saved_post | Bookmark a post. |
| outfit_advice_and_use_follow | Follow an author. |
| outfit_advice_and_use_chat_turn | Maintain a conversation thread. |

<a id="sec-3-3-5-3"></a>

#### 3.3.5.3 Data Dictionary

<a id="tbl-3-88"></a>

**Table 3.88. Key data in Outfit Advice and Use**

| Table | Key columns | Business notes |
| --- | --- | --- |
| outfit_advice_and_use_look | id, kind, revision | Distinguish recommendations, drafts, and saved outfits. |
| outfit_advice_and_use_look_item | look_id, position, source_ref | Allow replacement in a single slot. |
| outfit_advice_and_use_feedback | owner_account_id, target_kind, target_ref | One choice per target. |
| outfit_advice_and_use_wear | intent_key, worn_at, local_date | Allow intentional repetition. |
| outfit_advice_and_use_wear_item | wear_id, garment_id | Independent of photo records. |
| outfit_advice_and_use_post | creator_id, audience, projection | Separate from the private outfit. |
| outfit_advice_and_use_saved_post | owner_account_id, post_id | No automatic copying of the outfit. |
| outfit_advice_and_use_follow | owner_account_id, creator_id | Independent of liking a post. |
| outfit_advice_and_use_chat_turn | owner_account_id, turn_no | Order turns separately for each user. |

The following dictionaries abbreviate FK targets by omitting the outfit_advice_and_use_ table prefix. The writer supplies identifiers and timestamps for fields without defaults.

<a id="tbl-3-89"></a>

**Table 3.89. Proposed data dictionary for outfit_advice_and_use_look**

| Column | Type | Nullable | Default | Constraints | Meaning |
| --- | --- | --- | --- | --- | --- |
| id | UUID | No | — | PK | Unique ID |
| owner_account_id | UUID | No | — | Reference | Data owner |
| kind | TEXT | No | — | CK | TODAY, CHAT, DRAFT, or SAVED |
| occasion | TEXT | Yes | — | CK occasion | Context at selection |
| revision | BIGINT | No | — | CK ≥ 1 | Revision preventing replayed edits |
| created_at | TIMESTAMPTZ | No | — | — | Creation time |

An index on owner, type, and time supports reopening outfits. Trial combinations evaluated during computation need not be stored as outfits. Editing a copy preserves the source identifier associated with earlier feedback.

<a id="tbl-3-90"></a>

**Table 3.90. Proposed data dictionary for outfit_advice_and_use_look_item**

| Column | Type | Nullable | Default | Constraints | Meaning |
| --- | --- | --- | --- | --- | --- |
| look_id | UUID | No | — | PK, FK → look.id | Containing outfit |
| position | SMALLINT | No | — | PK, CK > 0 | Slot order |
| source_kind | TEXT | No | — | CK | OWNED, CATALOG, or SHARED |
| source_ref | UUID | No | — | Reference | ID within the relevant source type |
| display_data | JSONB | No | — | CK object type | Minimum permitted description |

A UQ constraint on look_id, source_kind, and source_ref prevents duplicate garments. Deleting a draft also deletes its child rows. A SHARED slot grants no access to the author’s photo storage.

<a id="tbl-3-91"></a>

**Table 3.91. Proposed data dictionary for outfit_advice_and_use_feedback**

| Column | Type | Nullable | Default | Constraints | Meaning |
| --- | --- | --- | --- | --- | --- |
| owner_account_id | UUID | No | — | PK | User giving feedback |
| target_kind | TEXT | No | — | PK, CK | TODAY, CHAT, or POST |
| target_ref | UUID | No | — | PK | Suggestion or post ID |
| reaction | TEXT | No | — | CK | LIKE or DISLIKE |
| updated_at | TIMESTAMPTZ | No | — | — | Time of change |

A cross-column CK permits only LIKE for POST. Clearing the selection deletes the current row. The CHAT recommendation identifier refers to a specific card. The entire conversation cannot serve as the target.

<a id="tbl-3-92"></a>

**Table 3.92. Proposed data dictionary for outfit_advice_and_use_wear**

| Column | Type | Nullable | Default | Constraints | Meaning |
| --- | --- | --- | --- | --- | --- |
| id | UUID | No | — | PK | Unique ID |
| owner_account_id | UUID | No | — | Reference | Data owner |
| intent_key | UUID | No | — | UQ with owner | Duplicate submission prevention |
| worn_at | TIMESTAMPTZ | No | — | — | Absolute timestamp |
| local_date | DATE | No | — | — | Original date at the recording location |
| local_time | TIME | No | — | — | Local time |
| zone_ref | TEXT | No | — | CK nonempty | Original time zone or offset |
| occasion | TEXT | Yes | — | CK occasion | Occasion if known |
| revision | BIGINT | No | — | CK ≥ 1 | Revision preventing replayed edits |
| removed_at | TIMESTAMPTZ | Yes | — | — | Time of exclusion from counts |

An index on owner, local date, and timestamp for active rows supports the calendar. The system validates the time within the original day and compares the absolute instant with the clock at write time. It preserves repeated wear events when the user expresses a new intent.

<a id="tbl-3-93"></a>

**Table 3.93. Proposed data dictionary for outfit_advice_and_use_wear_item**

| Column | Type | Nullable | Default | Constraints | Meaning |
| --- | --- | --- | --- | --- | --- |
| wear_id | UUID | No | — | PK, FK → wear.id | Event |
| garment_id | UUID | No | — | PK, reference | Garment at wear recording |
| category | TEXT | No | — | CK category | Original category |
| color | TEXT | No | — | CK color | Original color |

A reverse index on garment_id, wear_id supports counting wear events per garment after restricting the query to the owner. Physical deletion of an event also removes its child rows. No photo copies are stored.

<a id="tbl-3-94"></a>

**Table 3.94. Proposed data dictionary for outfit_advice_and_use_post**

| Column | Type | Nullable | Default | Constraints | Meaning |
| --- | --- | --- | --- | --- | --- |
| id | UUID | No | — | PK | Unique ID |
| creator_id | UUID | No | — | Reference | Post owner |
| audience | TEXT | No | — | CK permissions | Confirmed audience scope |
| projection | JSONB | No | — | CK object type | Reviewed content |
| created_at | TIMESTAMPTZ | No | — | — | Creation time |
| withdrawn_at | TIMESTAMPTZ | Yes | — | CK ≥ created_at | Withdrawal time |

A time index on active posts supports pagination. Reopening a post requires a check of current access rights. The projection includes only published author details and outfit components.

<a id="tbl-3-95"></a>

**Table 3.95. Proposed data dictionary for outfit_advice_and_use_saved_post**

| Column | Type | Nullable | Default | Constraints | Meaning |
| --- | --- | --- | --- | --- | --- |
| owner_account_id | UUID | No | — | PK | User saving the post |
| post_id | UUID | No | — | PK, FK → post.id | Referenced post |
| created_at | TIMESTAMPTZ | No | — | — | Creation time |

The composite PK prevents duplicate bookmarks. If a post is withdrawn, an old reference in the saved list cannot restore access to its content.

<a id="tbl-3-96"></a>

**Table 3.96. Proposed data dictionary for outfit_advice_and_use_follow**

| Column | Type | Nullable | Default | Constraints | Meaning |
| --- | --- | --- | --- | --- | --- |
| owner_account_id | UUID | No | — | PK | Follower |
| creator_id | UUID | No | — | PK, CK distinct from owner | Selected creator |
| created_at | TIMESTAMPTZ | No | — | — | Creation time |

A PK on the account pair supports status lookup. Following someone grants no access to their wardrobe.

<a id="tbl-3-97"></a>

**Table 3.97. Proposed data dictionary for outfit_advice_and_use_chat_turn**

| Column | Type | Nullable | Default | Constraints | Meaning |
| --- | --- | --- | --- | --- | --- |
| id | UUID | No | — | PK | Unique ID |
| owner_account_id | UUID | No | — | Reference | Data owner |
| turn_no | BIGINT | No | — | CK > 0 | Turn sequence number |
| question | TEXT | No | — | CK nonempty | Submitted request |
| response | JSONB | Yes | — | CK object type | Response and card IDs |
| state | TEXT | No | — | CK | PENDING, ANSWERED, or FAILED |
| created_at | TIMESTAMPTZ | No | — | — | Creation time |

A UQ constraint applies to the owner and turn number. Only ANSWERED turns contain a complete response. Reopening a conversation retrieves turns for the same owner in order, without creating a separate thread for each question.

<a id="sec-3-3-5-4"></a>

#### 3.3.5.4 Relationships

A draft may be empty during creation. A wear event requires at least one component row, and the entire outfit must be valid at the time of recording. Many users may save a post. Copying creates an independent draft from the parts the user is permitted to copy. Author and garment identifiers are resolved only through the respective owners’ contracts.

<a id="sec-3-3-5-5"></a>

#### 3.3.5.5 Business Significance

When a garment is removed, the history shows a minimal description labeled Removed from wardrobe. When the wear event itself is removed, statistics immediately exclude the event and the system carries out the corresponding data compaction. A preview on a generic model belongs to the current selection. A late response for a previous outfit must never replace the image for the new selection.

<a id="sec-3-3-6"></a>

### 3.3.6 Wardrobe Intelligence Data Model

<a id="sec-3-3-6-1"></a>

#### 3.3.6.1 Bounded Context Description

This domain addresses two questions. Which needs does the wardrobe meet? How many additional valid options would a hypothetical garment enable? Both calculations must use the same wardrobe, needs, and evaluation conditions [\[9\]](#ref-9).

<a id="sec-3-3-6-2"></a>

#### 3.3.6.2 List of Tables

<a id="tbl-3-98"></a>

**Table 3.98. Wardrobe Intelligence data sources**

| Table | Purpose |
| --- | --- |
| No dedicated business table | Compute on demand using the contracts for reading the wardrobe and context and evaluating outfits. Do not store permutations as rows. |

<a id="sec-3-3-6-3"></a>

#### 3.3.6.3 Data Dictionary

<a id="tbl-3-99"></a>

**Table 3.99. Data derived for each evaluation**

| Table | Key columns | Business notes |
| --- | --- | --- |
| Logical input set | Garments, versions, needs, weights | Fix the scope of comparison. |
| Coverage result | Outfit count per need, ratio, and score | Omit the score when the evidence is insufficient. |
| Candidate result | Hypothetical garment, set of new outfits, incremental count | Distinguish an exact result of 0 from insufficient data. |

<a id="tbl-3-100"></a>

**Table 3.100. Mapping needs to evaluation occasions**

| Need code | Need group | Occasions |
| --- | --- | --- |
| EVERYDAY_CASUAL | Everyday / Casual | EVERYDAY, DATE, SOCIAL_EVENT |
| WORK_PROFESSIONAL | Work / Professional | WORK |
| SCHOOL_UNIVERSITY | School / University | SCHOOL_UNIVERSITY |
| FORMAL_SPECIAL_EVENT | Formal / Special Event | FORMAL_EVENT |
| TRAVEL | Travel | TRAVEL |
| SPORT_ACTIVE | Sport / Active | SPORT_ACTIVITY |

<a id="sec-3-3-6-4"></a>

#### 3.3.6.4 Relationships

For need i, let nᵢ denote the number of distinct valid outfits. An outfit suitable for multiple occasions within the same need counts only once. The same outfit may contribute to different needs. The weight wᵢ takes a value of 0, 1, 2, or 3. Only needs with positive weights enter the sum. Selecting today’s occasion does not alter recurring priorities.

<a id="sec-3-3-6-5"></a>

#### 3.3.6.5 Business Significance

**Wardrobe Coverage Score.** Given sufficient evidence and a positive sum of weights, the level of coverage is Cᵢ = min(nᵢ / 3, 1). The coverage score is 100 × Σ(wᵢ × Cᵢ) / Σwᵢ. For example, suppose everyday wear has weight 3 and two outfits, work has weight 1 and three outfits, and all other needs have weight 0. The score is 100 × (3 × 2/3 + 1 × 1) / 4 = 75%. The system uses the original ratios in the calculation and rounds only for display. The score is undefined if valid evidence is missing or the weights sum to 0.

**Wardrobe gaps and the Wardrobe Multiplier.** Suppose the wardrobe lacks neutral footwear options for everyday use. White sneakers are one candidate. Let A be the current set of valid outfits and B the set after hypothetically adding the candidate under the same conditions. The incremental count is N = |B ∖ A|. If two new outfits differ only in the order of their items, the result is +1. The system displays +0 only when the comparison is complete and yields no new outfits. If the wardrobe changes, the system must reevaluate the result or mark it as out of date. Opening an external link does not change A.

<a id="sec-3-3-7"></a>

### 3.3.7 Product Measurement Data Model

<a id="sec-3-3-7-1"></a>

#### 3.3.7.1 Bounded Context Description

This supporting capability receives minimal events for measurement purposes [\[7\]](#ref-7). Operational queries do not use the measurement table to determine ownership, feedback, or history.

<a id="fig-3-86"></a>

![Proposed ERD of measurement evidence with a limited retention period](assets/diagrams/erd-measure.svg)

**Figure 3.86. Proposed ERD of measurement evidence with a limited retention period**

<a id="sec-3-3-7-2"></a>

#### 3.3.7.2 List of Tables

<a id="tbl-3-101"></a>

**Table 3.101. Tables in Product Measurement**

| Table | Purpose |
| --- | --- |
| product_measurement_event | Record a qualifying interaction. |

<a id="sec-3-3-7-3"></a>

#### 3.3.7.3 Data Dictionary

<a id="tbl-3-102"></a>

**Table 3.102. Key data in Product Measurement**

| Table | Key columns | Business notes |
| --- | --- | --- |
| product_measurement_event | id, subject_ref, event_kind, occurred_at | A pseudonymous identifier can still be linked to an individual. |

<a id="tbl-3-103"></a>

**Table 3.103. Proposed data dictionary for product_measurement_event**

| Column | Type | Nullable | Default | Constraints | Meaning |
| --- | --- | --- | --- | --- | --- |
| id | UUID | No | — | PK | Event ID for deduplication |
| subject_ref | UUID | No | — | Reference | Purpose-specific pseudonymous ID |
| event_kind | TEXT | No | — | CK allowlist | Type of interaction measured |
| occurred_at | TIMESTAMPTZ | No | — | — | Time of occurrence |
| erase_by | TIMESTAMPTZ | No | — | CK deadline | Deadline for removing the user link |

The deadline must follow the event and fall within 90 days. An index on erase_by supports expiration scans. An index on event_kind, occurred_at supports aggregation by time window.

<a id="sec-3-3-7-4"></a>

#### 3.3.7.4 Relationships

A subject can generate many interactions. The system receives evidence from the originating domain, deduplicates events by identifier, and does not join the data back to the identity table.

<a id="sec-3-3-7-5"></a>

#### 3.3.7.5 Business Significance

By the 90-day deadline, the system must delete data that remains linkable or aggregate and de-identify it. Opening a link signals interest in the advice. This indicator cannot be interpreted as a sale. Events must exclude photos, conversation content, email addresses, and body information.

<a id="sec-3-4"></a>

## 3.4 User Interface Design

<a id="sec-3-4-1"></a>

### 3.4.1 List of Screens

Four tabs organize the interface around the questions users want to answer. These are Home, Closet, Insight, and Profile. Actions opens the quick actions panel. The fallback actions route has no independent content. The root navigator in DA2-FE/src/app/_layout.tsx opens the add group as a modal, while closet-filters and chat occupy the full screen. Within each group, going back restores the point of origin [\[30\]](#ref-30).

The first map shows the main navigation paths in Expo Router. Solid arrows indicate screen transitions. Dashed lines indicate components opened in the current context. Each M code identifies an entry in the screen list. System dialogs, such as requests for permission to select photos, appear only when needed.

<a id="fig-3-87"></a>

![Application navigation and action panels](assets/diagrams/navigation.svg)

**Figure 3.87. Application navigation and action panels**

From Insight, users can explore a metric in greater depth by opening a group of garments, a trial outfit, or the catalog. When moving from analysis to Closet, the initial filters must match the selected group.

<a id="fig-3-88"></a>

![Exploration paths from wardrobe analysis to candidate details](assets/diagrams/nav-insight.svg)

**Figure 3.88. Exploration paths from wardrobe analysis to candidate details**

The tables use three conventions. A route gives the logical path and destination component. An overlay names a reusable component. A use case interaction expresses a use case requirement using the same interface conventions. In a path, [id] stands for the selected identifier.

<a id="tbl-3-104"></a>

**Table 3.104. Access and navigation screens**

| No. | Screen name | Screen description |
| --- | --- | --- |
| [M01](#screen-m01) | Sign In | Restore access to the private wardrobe. Use case interaction. |
| [M02](#screen-m02) | Registration | Create an account that can be used to sign in. Use case interaction. |
| [M03](#screen-m03) | Password Recovery | Regain access through a single-use link. Use case interaction. |
| [M04](#screen-m04) | Home | Choose outfits for the current context and explore styling content. Route `/` → `HomeScreen`. |
| [M05](#screen-m05) | Quick Actions | Choose an action from the navigation bar. Overlay `QuickActionsOverlay`. |

<a id="tbl-3-105"></a>

**Table 3.105. Garment search and management screens**

| No. | Screen name | Screen description |
| --- | --- | --- |
| [M06](#screen-m06) | Closet | Search the garments belonging to the current account. Route `/closet` → `ClosetScreen`. |
| [M07](#screen-m07) | Filters | Narrow the list using several groups of criteria. Route `/closet-filters` → `ClosetFiltersScreen`. |
| [M08](#screen-m08) | Color Selection | Find a color quickly when filtering or editing. Route `/closet-filters/colors` → `ClosetFilterColorsScreen`. |
| [M09](#screen-m09) | Garment Details | View a garment and related outfits. Route `/item/[id]` → `ItemDetailScreen`. |
| [M10](#screen-m10) | Garment Profile Editing | Edit all attributes or a single attribute under controlled conditions. Overlay `EditAttributesSheet`. |
| [M11](#screen-m11) | Garment Removal | Prevent accidental removal of the garment on display. Overlay `DeleteConfirmDialog`. |

<a id="tbl-3-106"></a>

**Table 3.106. Digitization and catalog import screens**

| No. | Screen name | Screen description |
| --- | --- | --- |
| [M12](#screen-m12) | Add Method Selection | Distinguish adding a photo, selecting multiple photos, and consulting the catalog. Overlay `AddMethodSheet`. |
| [M13](#screen-m13) | Individual Garment Confirmation | Let the user decide what the profile contains before saving. Use case interaction. |
| [M14](#screen-m14) | Photo Queue | Track the status of each selected photo. Route `/add/processing` → `ProcessingScreen`. |
| [M15](#screen-m15) | Import Item Review | Inspect the selected batch item’s details. Overlay `ProcessingGarmentInspector`. |
| [M16](#screen-m16) | Catalog Search | Select a reference source independent of the private wardrobe. Route `/add/catalog` → `CatalogSearchScreen`. |
| [M17](#screen-m17) | Catalog Item Preview | Identify the item and check its attributes before adding it to the wardrobe. Route `/add/catalog-preview/[id]` → `CatalogPreviewScreen`. |

<a id="tbl-3-107"></a>

**Table 3.107. Outfit creation, inspiration, and advice screens**

| No. | Screen name | Screen description |
| --- | --- | --- |
| [M18](#screen-m18) | Outfit Browsing | View the entire outfit, its source, and individual components. Route `/outfit/[id]` → `OutfitFeedScreen`. |
| [M19](#screen-m19) | Single-Item Replacement by Occasion | Find a replacement while preserving the context and the rest of the outfit. Use case interaction. |
| [M20](#screen-m20) | Outfit Creation on a Mannequin | Arrange personal garments or refine a copied idea. Route `/outfit/create` → `CreateOutfitScreen`. |
| [M21](#screen-m21) | Garment Selection and Layering | Add garments to a selected zone in the outfit builder. Overlay `ZonePickerSheet`. |
| [M22](#screen-m22) | Outfit Saving and Wear Confirmation | Separate saving an idea from reporting that it was worn. Route `/outfit/save` → `SaveOutfitScreen`. |
| [M23](#screen-m23) | Sharing Confirmation | Limit the scope of a single publication. Use case interaction. |
| [M24](#screen-m24) | Saving and Copying Inspiration | Choose between bookmarking a post and creating a personal outfit. Use case interaction. |
| [M25](#screen-m25) | Styling Assistant | Consult the assistant in a single conversation thread. Route `/chat` → `ChatScreen`. |
| [M26](#screen-m26) | Outfit Preview | Visualize the complete outfit on a generic model. Route `/try-on/[id]` → `TryOnScreen`. |

<a id="tbl-3-108"></a>

**Table 3.108. Profile and journal screens**

| No. | Screen name | Screen description |
| --- | --- | --- |
| [M27](#screen-m27) | Profile and History | Review personal activity and access settings. Route `/profile` → `ProfileScreen`. |
| [M28](#screen-m28) | Settings | Select personalization details and weather options. Route `/settings` → `SettingsScreen`. |
| [M29](#screen-m29) | Styles and Needs | Specify styles and the importance of each need. Use case interaction. |
| [M30](#screen-m30) | Location and Weather | Choose the location source for weather-aware recommendations. Use case interaction. |
| [M31](#screen-m31) | Wear Event Editing | Review and correct a specific event on its original date. Use case interaction. |
| [M32](#screen-m32) | Sign Out | Protect private content when another person uses the device. Use case interaction. |

<a id="tbl-3-109"></a>

**Table 3.109. Wardrobe analysis screens**

| No. | Screen name | Screen description |
| --- | --- | --- |
| [M33](#screen-m33) | Insights Overview | Explore the factors behind wardrobe metrics. Route `/insights` → `InsightsScreen`. |
| [M34](#screen-m34) | Metric Explanations | Understand the metrics before comparing them. Overlay `AboutInsightSheet`. |
| [M35](#screen-m35) | Wardrobe Coverage | Distinguish coverage of needs from suggestions for exploring garment groups. Route `/insights/capsule` → `CapsuleCoverageScreen`. |
| [M36](#screen-m36) | Active Closet | View the proportion of the wardrobe with recorded wear in 30 days. Route `/insights/active-closet` → `ActiveClosetScreen`. |
| [M37](#screen-m37) | Estimated Rewear Savings | Interpret the indicative value of repeated wear. Route `/insights/rewear-savings` → `RewearSavingsScreen`. |
| [M38](#screen-m38) | Outfit Versatility | Explore how flexibly garments combine across outfits. Route `/insights/mix-and-match` → `MixAndMatchScreen`. |
| [M39](#screen-m39) | Style Distribution | Compare the proportions of styles in the wardrobe. Route `/insights/style-mix` → `StyleMixScreen`. |

<a id="tbl-3-110"></a>

**Table 3.110. Exploration, shopping, and navigation recovery screens**

| No. | Screen name | Screen description |
| --- | --- | --- |
| [M40](#screen-m40) | Rotation Balance | Identify when wear is concentrated among a few garments. Route `/insights/rotation-balance` → `RotationBalanceScreen`. |
| [M41](#screen-m41) | Most Frequently Paired Garments | Find garments that frequently appear in combinations. Route `/insights/most-paired` → `MostPairedScreen`. |
| [M42](#screen-m42) | Garments Ready for Rewear | Find garments that rarely appear in recent records. Route `/insights/ready-to-wear` → `ReadyToWearScreen`. |
| [M43](#screen-m43) | Wardrobe Characteristics | Explore the colors and composition of the wardrobe. Route `/insights/wardrobe-dna` → `WardrobeDnaScreen`. |
| [M44](#screen-m44) | Suggested Additions | Compare the utility of candidates before selecting one. Route `/insights/add-next` → `AddNextScreen`. |
| [M45](#screen-m45) | Wardrobe Gap Details | Compare a suggestion against existing and newly enabled outfits. Route `/insights/gap/[id]` → `GapDetailScreen`. |
| [M46](#screen-m46) | Shopping Navigation | Choose to leave the application when a suitable destination is available. Use case interaction. |
| [M47](#screen-m47) | Invalid Route | Recover navigation when a page cannot be found. Route `/+not-found` → `NotFoundScreen`. |

<a id="sec-3-4-2"></a>

### 3.4.2 Screen Details

The illustrations follow the phone layout, teal accents, light background, rounded cards, and garment photography of the CapsuleAI design set [\[30\]](#ref-30). Sample content distinguishes interface states. The illustrative numbers are not experimental results. Control names retain their displayed wording. Supporting labels such as Body slot and Season belong to the presentation layer and do not extend the 13 standard attributes.

For garment grids, useResponsiveLayout obtains the window width and calls computeResponsiveLayout. The grid has three columns below 768 layout units, four from 768 up to but excluding 1024, and five at 1024 or above. On tablets, content blocks that require centering have a maximum width of 720 units. Changing device orientation preserves the search criteria.

During loading, the screen maintains an indicator until a result arrives, distinguishes empty lists from errors, and allows users to go back. When the outcome of a write is uncertain, the authoritative state must be checked before retrying. The following entries describe behavior specific to each screen.

<a id="screen-m01"></a>

#### 3.4.2.1 M01 – Sign In

<a id="img-3-01"></a>

![Interface design for Sign In (M01)](assets/screens/m01.png)

**Screen Image 3.1. Interface design for Sign In (M01)**

**Primary Purpose**

Restore access to the private wardrobe.

**Related Use Cases**

[UC-002](#uc-002), [UC-004](#uc-004).

**Main Controls**

Email, Password, Sign in, Forgot password?, Create account. Submission requires both fields.

**Subsidiary Screens and Components**

Secure input field, submission indicator, and generic error message.

**Usage and Event Handling**

The application checks session validity at launch. If authentication is required, the user enters an email address and the password is passed through unchanged. Invalid credentials do not reveal which field was correct. After authentication, Home opens and loads the correct owner’s data.

<a id="screen-m02"></a>

#### 3.4.2.2 M02 – Registration

<a id="img-3-02"></a>

![Interface design for Registration (M02)](assets/screens/m02.png)

**Screen Image 3.2. Interface design for Registration (M02)**

**Primary Purpose**

Create an account that can be used to sign in.

**Related Use Cases**

[UC-001](#uc-001).

**Main Controls**

Email, Display name, Password, Confirm password, Create account. The display name is optional.

**Subsidiary Screens and Components**

Length indicator and password mismatch message.

**Usage and Event Handling**

The form compares the two password entries before submission. A duplicate address must be resolved before another registration attempt. Successful registration leads to sign-in. Going back before submission creates no account.

<a id="screen-m03"></a>

#### 3.4.2.3 M03 – Password Recovery

<a id="img-3-03"></a>

![Interface design for Password Recovery (M03)](assets/screens/m03.png)

**Screen Image 3.3. Interface design for Password Recovery (M03)**

**Primary Purpose**

Regain access through a single-use link.

**Related Use Cases**

[UC-004](#uc-004).

**Main Controls**

Email, Send link, New password, Confirm password, Reset password. Following the link reveals the password fields.

**Subsidiary Screens and Components**

Two states of the same process and a notification area.

**Usage and Event Handling**

Valid requests receive a generic message. If the link has expired, been used, or been replaced, the user may request another. A successful reset invalidates prior sessions and returns the user to sign-in.

<a id="screen-m04"></a>

#### 3.4.2.4 M04 – Home

<a id="img-3-04"></a>

![Interface design for Home (M04)](assets/screens/m04.png)

**Screen Image 3.4. Interface design for Home (M04)**

**Primary Purpose**

Choose outfits for the current context and explore styling content.

**Related Use Cases**

[UC-011](#uc-011), [UC-012](#uc-012), [UC-013](#uc-013), [UC-014](#uc-014), [UC-024](#uc-024).

**Main Controls**

Open profile, Today’s outfits, and outfit cards. Add First Item appears when the wardrobe is empty.

**Subsidiary Screens and Components**

OutfitPinCard, WeatherStrip, HomeEmptyState, and the main tab bar.

**Usage and Event Handling**

The screen displays Loading today’s outfits… while loading. Selecting a card opens the outfit by identifier. No suggestions is distinct from Your closet is empty. When weather is unavailable, the recommendation retains only the evidence actually available. Selecting the avatar opens Profile.

<a id="screen-m05"></a>

#### 3.4.2.5 M05 – Quick Actions

<a id="img-3-05"></a>

![Interface design for Quick Actions (M05)](assets/screens/m05.png)

**Screen Image 3.5. Interface design for Quick Actions (M05)**

**Primary Purpose**

Choose an action from the navigation bar.

**Related Use Cases**

[UC-007](#uc-007), [UC-011](#uc-011), [UC-027](#uc-027), [UC-029](#uc-029), [UC-031](#uc-031).

**Main Controls**

Camera, Add, Chat, Create Outfit. Tap outside the panel to close it.

**Subsidiary Screens and Components**

QuickActionsPanel displays action tiles over a dimmed background.

**Usage and Event Handling**

Camera requests permission when necessary. Add opens the source selection panel. Chat and Create Outfit lead to separate screens. Closing the panel restores the original tab.

<a id="screen-m06"></a>

#### 3.4.2.6 M06 – Closet

<a id="img-3-06"></a>

![Interface design for Closet (M06)](assets/screens/m06.png)

**Screen Image 3.6. Interface design for Closet (M06)**

**Primary Purpose**

Search the garments belonging to the current account.

**Related Use Cases**

[UC-007](#uc-007), [UC-008](#uc-008), [UC-009](#uc-009), [UC-010](#uc-010).

**Main Controls**

Search your closet, Open filters, Add item, Clear. Select an item card to view details.

**Subsidiary Screens and Components**

Search field, filter chips, image grid, and ClosetEmptyFiltered.

**Usage and Event Handling**

Enter a keyword and combine it with filters. When nothing matches, No items match those filters offers Clear filters. If loading fails, Try again repeats the search with the same criteria. After an edit or removal, the grid refreshes and discards obsolete pages.

<a id="screen-m07"></a>

#### 3.4.2.7 M07 – Filters

<a id="img-3-07"></a>

![Interface design for Filters (M07)](assets/screens/m07.png)

**Screen Image 3.7. Interface design for Filters (M07)**

**Primary Purpose**

Narrow the list using several groups of criteria.

**Related Use Cases**

[UC-008](#uc-008).

**Main Controls**

Filters, Reset all, BODY SLOT, COLOUR, MATERIAL, PATTERN, SEASON, STYLE, SORT BY, Clear all, and Show with an item count.

**Subsidiary Screens and Components**

Details for Tops and Pants and a link to the full color selection.

**Usage and Event Handling**

Selecting multiple values within a group broadens the match. Combining groups narrows it. Detail groups apply only to relevant garment categories. Show returns to the list. Clear all removes the criteria.

<a id="screen-m08"></a>

#### 3.4.2.8 M08 – Color Selection

<a id="img-3-08"></a>

![Interface design for Color Selection (M08)](assets/screens/m08.png)

**Screen Image 3.8. Interface design for Color Selection (M08)**

**Primary Purpose**

Find a color quickly when filtering or editing.

**Related Use Cases**

[UC-008](#uc-008), [UC-009](#uc-009).

**Main Controls**

Colours, Search colours, Clear, Done. The search field has a button to erase the query.

**Subsidiary Screens and Components**

ColorSwatchGrid and its embedded version in the attribute editor.

**Usage and Event Handling**

Typing narrows the palette. Clear removes the selection. While filtering, Done displays the result count and returns to the filter criteria. During editing, only one valid color is retained, pending confirmation in the parent form.

<a id="screen-m09"></a>

#### 3.4.2.9 M09 – Garment Details

<a id="img-3-09"></a>

![Interface design for Garment Details (M09)](assets/screens/m09.png)

**Screen Image 3.9. Interface design for Garment Details (M09)**

**Primary Purpose**

View a garment and related outfits.

**Related Use Cases**

[UC-008](#uc-008), [UC-009](#uc-009), [UC-010](#uc-010).

**Main Controls**

Back, Delete, Edit all, and individual rows in Attributes.

**Subsidiary Screens and Components**

ItemAttributesCard, Outfits with this item, and the deletion confirmation dialog.

**Usage and Event Handling**

The screen displays Loading item… during loading. Tapping an attribute opens the editing panel. Selecting an outfit opens its details. If access is lost or the identifier is no longer usable, Item not found offers Go back and the previous private image disappears.

<a id="screen-m10"></a>

#### 3.4.2.10 M10 – Garment Profile Editing

<a id="img-3-10"></a>

![Interface design for Garment Profile Editing (M10)](assets/screens/m10.png)

**Screen Image 3.10. Interface design for Garment Profile Editing (M10)**

**Primary Purpose**

Edit all attributes or a single attribute under controlled conditions.

**Related Use Cases**

[UC-009](#uc-009).

**Main Controls**

Edit attributes, Cancel, Save, Reset all. BODY SLOT and COLOUR support category and color selection.

**Subsidiary Screens and Components**

PropertyEditSheet, ColorPickerSheet, and ItemDetailEditSections.

**Usage and Event Handling**

Open a row to find an option or edit the entire group. Changing category requires rechecking dependent attributes. Save writes only valid changes. Cancel discards edits. A stale version requires reloading before changes can be applied.

<a id="screen-m11"></a>

#### 3.4.2.11 M11 – Garment Removal

<a id="img-3-11"></a>

![Interface design for Garment Removal (M11)](assets/screens/m11.png)

**Screen Image 3.11. Interface design for Garment Removal (M11)**

**Primary Purpose**

Prevent accidental removal of the garment on display.

**Related Use Cases**

[UC-010](#uc-010).

**Main Controls**

Delete this item?, Cancel, and Delete. Only confirmation removes the garment.

**Subsidiary Screens and Components**

Platform-specific confirmation dialog and error message.

**Usage and Event Handling**

Cancel leaves the details unchanged. Successful confirmation returns the user to the wardrobe. If the response is lost, recheck the target. Removing one garment does not delete the wear events that include it.

<a id="screen-m12"></a>

#### 3.4.2.12 M12 – Add Method Selection

<a id="img-3-12"></a>

![Interface design for Add Method Selection (M12)](assets/screens/m12.png)

**Screen Image 3.12. Interface design for Add Method Selection (M12)**

**Primary Purpose**

Distinguish adding a photo, selecting multiple photos, and consulting the catalog.

**Related Use Cases**

[UC-007](#uc-007), [UC-029](#uc-029), [UC-031](#uc-031).

**Main Controls**

Add garments, Capture image, Select from photo library, Search the catalog, Cancel.

**Subsidiary Screens and Components**

MethodRow, system photo picker, and permission dialog.

**Usage and Event Handling**

Choose a source before opening the camera, library, or catalog. Denying permission leaves the wardrobe unchanged and allows another method. Cancel restores the context from which the panel opened.

<a id="screen-m13"></a>

#### 3.4.2.13 M13 – Individual Garment Confirmation

<a id="img-3-13"></a>

![Interface design for Individual Garment Confirmation (M13)](assets/screens/m13.png)

**Screen Image 3.13. Interface design for Individual Garment Confirmation (M13)**

**Primary Purpose**

Let the user decide what the profile contains before saving.

**Related Use Cases**

[UC-007](#uc-007), [UC-009](#uc-009).

**Main Controls**

Category, Colour, Material, Style, Price, Currency, Save, Cancel. A category and exactly one color are required.

**Subsidiary Screens and Components**

Optional photo area, category-specific selectors, and paired amount and currency fields.

**Usage and Event Handling**

The user may replace a pending photo or enter details manually if no suitable result is available. Correct predictions, check the price, and confirm. Submission errors preserve the data. Resubmitting the same intent creates no duplicate.

<a id="screen-m14"></a>

#### 3.4.2.14 M14 – Photo Queue

<a id="img-3-14"></a>

![Interface design for Photo Queue (M14)](assets/screens/m14.png)

**Screen Image 3.14. Interface design for Photo Queue (M14)**

**Primary Purpose**

Track the status of each selected photo.

**Related Use Cases**

[UC-007](#uc-007), [UC-031](#uc-031).

**Main Controls**

Processing, Collapse, Done, Retry, View in Closet, Add more garments. Available controls depend on each item’s state.

**Subsidiary Screens and Components**

ProcessingGarmentRow, ProcessingBottomAccessory, ProcessingGarmentInspector, and a notification with OK or View Closet.

**Usage and Event Handling**

A collapsed batch remains available to reopen. Retry applies only to failed items. During review, each garment requires confirmation before it counts as saved. Saved to Closet applies only to committed results. Tap the corresponding row to open the details.

<a id="screen-m15"></a>

#### 3.4.2.15 M15 – Import Item Review

<a id="img-3-15"></a>

![Interface design for Import Item Review (M15)](assets/screens/m15.png)

**Screen Image 3.15. Interface design for Import Item Review (M15)**

**Primary Purpose**

Inspect the selected batch item’s details.

**Related Use Cases**

[UC-007](#uc-007), [UC-009](#uc-009), [UC-031](#uc-031).

**Main Controls**

Detected details, Category, Body slot, Colour, Season, Material, Pattern, Fit, Style, Edit attributes, Done.

**Subsidiary Screens and Components**

Processed photo, Background removed indicator, and Saved to closet status for a committed item.

**Usage and Event Handling**

Check the displayed data before accepting each item. Open Edit attributes if corrections are needed. Closing the view with Done does not constitute consent to import the batch. Expired photos require reselection. Accepted items are available in the wardrobe.

<a id="screen-m16"></a>

#### 3.4.2.16 M16 – Catalog Search

<a id="img-3-16"></a>

![Interface design for Catalog Search (M16)](assets/screens/m16.png)

**Screen Image 3.16. Interface design for Catalog Search (M16)**

**Primary Purpose**

Select a reference source independent of the private wardrobe.

**Related Use Cases**

[UC-029](#uc-029).

**Main Controls**

Add item, Search the catalog, Clear search, and result cards.

**Subsidiary Screens and Components**

Text field with the example white shirt and a grid of catalog items.

**Usage and Event Handling**

Search by keyword, review the results, and select an item. No matches in the catalog allows the user to clear the query and try again. A source error prevents adding an item from incomplete data. Closing the screen leaves the wardrobe unchanged.

<a id="screen-m17"></a>

#### 3.4.2.17 M17 – Catalog Item Preview

<a id="img-3-17"></a>

![Interface design for Catalog Item Preview (M17)](assets/screens/m17.png)

**Screen Image 3.17. Interface design for Catalog Item Preview (M17)**

**Primary Purpose**

Identify the item and check its attributes before adding it to the wardrobe.

**Related Use Cases**

[UC-029](#uc-029), [UC-030](#uc-030).

**Main Controls**

Preview, Back to search results, Add to Closet. Only valid items can be confirmed.

**Subsidiary Screens and Components**

Catalog label, CATALOG IMAGE · CUT OUT image, and Category, Colour, Season, and Pattern rows.

**Usage and Event Handling**

Return to the list if the wrong item was selected. When the user chooses to add it, the system checks required fields and allows missing values to be supplied. Acceptance opens Closet. A lost response requires reconciliation before resubmission.

<a id="screen-m18"></a>

#### 3.4.2.18 M18 – Outfit Browsing

<a id="img-3-18"></a>

![Interface design for Outfit Browsing (M18)](assets/screens/m18.png)

**Screen Image 3.18. Interface design for Outfit Browsing (M18)**

**Primary Purpose**

View the entire outfit, its source, and individual components.

**Related Use Cases**

[UC-011](#uc-011), [UC-013](#uc-013), [UC-024](#uc-024), [UC-026](#uc-026), [UC-028](#uc-028).

**Main Controls**

Back, Remix, Follow, Following, Try on me, and source-specific feedback icons.

**Subsidiary Screens and Components**

OutfitFeedItem and OutfitLookVisual, with the next outfit available by swiping.

**Usage and Event Handling**

Select an accessible garment to open its details. Try on me opens a preview of the displayed outfit. Community posts allow only Like. If the target is unavailable, the screen displays No outfits available or the error Couldn’t load outfits with Go back.

<a id="screen-m19"></a>

#### 3.4.2.19 M19 – Single-Item Replacement by Occasion

<a id="img-3-19"></a>

![Interface design for Single-Item Replacement by Occasion (M19)](assets/screens/m19.png)

**Screen Image 3.19. Interface design for Single-Item Replacement by Occasion (M19)**

**Primary Purpose**

Find a replacement while preserving the context and the rest of the outfit.

**Related Use Cases**

[UC-011](#uc-011), [UC-012](#uc-012), [UC-013](#uc-013), [UC-014](#uc-014).

**Main Controls**

Occasion, Shuffle, Like, Dislike, Wear this today →. Replacement requires a selected slot.

**Subsidiary Screens and Components**

Selected garment card, context strip, and a message when no alternative is available.

**Usage and Event Handling**

Select the shoes and request a replacement. If no other suitable pair exists, the outfit stays unchanged. Changing the occasion requires reevaluation. Only wear confirmation creates an event. Feedback targets the recommendation on display.

<a id="screen-m20"></a>

#### 3.4.2.20 M20 – Outfit Creation on a Mannequin

<a id="img-3-20"></a>

![Interface design for Outfit Creation on a Mannequin (M20)](assets/screens/m20.png)

**Screen Image 3.20. Interface design for Outfit Creation on a Mannequin (M20)**

**Primary Purpose**

Arrange personal garments or refine a copied idea.

**Related Use Cases**

[UC-011](#uc-011), [UC-026](#uc-026).

**Main Controls**

Create Outfit, Allow layering, Clear outfit, Shuffle outfit suggestion, and Save with an item count when items are selected.

**Subsidiary Screens and Components**

MannequinCanvas, MannequinZoneHotspot, ActiveLayerPill, and ZonePickerSheet.

**Usage and Event Handling**

Select a body zone to open the picker, arrange layers, and inspect the mannequin. Save requires at least one item and opens the naming step. If wardrobe loading fails, Retry reloads it. Saving an outfit does not establish eligibility to record wear.

<a id="screen-m21"></a>

#### 3.4.2.21 M21 – Garment Selection and Layering

<a id="img-3-21"></a>

![Interface design for Garment Selection and Layering (M21)](assets/screens/m21.png)

**Screen Image 3.21. Interface design for Garment Selection and Layering (M21)**

**Primary Purpose**

Add garments to a selected zone in the outfit builder.

**Related Use Cases**

[UC-008](#uc-008), [UC-026](#uc-026).

**Main Controls**

All, Clear, Done, Browse, Layers, and category chips. The layer count depends on the current selection.

**Subsidiary Screens and Components**

ZoneGarmentCard and a reorderable layer list.

**Usage and Event Handling**

Tap a garment to select or deselect it. Switch to Layers to check the order. Clear removes the zone’s selection. For an empty category, “No garments in this category yet.” allows the user to switch categories. Done returns to the canvas.

<a id="screen-m22"></a>

#### 3.4.2.22 M22 – Outfit Saving and Wear Confirmation

<a id="img-3-22"></a>

![Interface design for Outfit Saving and Wear Confirmation (M22)](assets/screens/m22.png)

**Screen Image 3.22. Interface design for Outfit Saving and Wear Confirmation (M22)**

**Primary Purpose**

Separate saving an idea from reporting that it was worn.

**Related Use Cases**

[UC-014](#uc-014), [UC-026](#uc-026).

**Main Controls**

Outfit title, Occasion, Save Outfit, Save & Wear Today, Back to Studio. Submission is disabled during saving or if no items are selected.

**Subsidiary Screens and Components**

SaveOutfitPreviewCard, occasion buttons, and error message.

**Usage and Event Handling**

The user can accept the suggested title. Save Outfit only saves the outfit. Save & Wear Today also requires a valid outfit and confirmed intent to record wear. Success opens the outfit by identifier. No pieces selected yet directs the user back to the builder. Errors preserve the selection for another attempt.

<a id="screen-m23"></a>

#### 3.4.2.23 M23 – Sharing Confirmation

<a id="img-3-23"></a>

![Interface design for Sharing Confirmation (M23)](assets/screens/m23.png)

**Screen Image 3.23. Interface design for Sharing Confirmation (M23)**

**Primary Purpose**

Limit the scope of a single publication.

**Related Use Cases**

[UC-025](#uc-025).

**Main Controls**

Audience, Preview, Share, Cancel. Share requires a valid outfit and a selected audience.

**Subsidiary Screens and Components**

Preview of public content separate from personal information.

**Usage and Event Handling**

Review the image and permitted author details. Cancel keeps the outfit private. Confirmation triggers a final access check. If the source data has changed, the user must review it again before submission.

<a id="screen-m24"></a>

#### 3.4.2.24 M24 – Saving and Copying Inspiration

<a id="img-3-24"></a>

![Interface design for Saving and Copying Inspiration (M24)](assets/screens/m24.png)

**Screen Image 3.24. Interface design for Saving and Copying Inspiration (M24)**

**Primary Purpose**

Choose between bookmarking a post and creating a personal outfit.

**Related Use Cases**

[UC-013](#uc-013), [UC-024](#uc-024), [UC-026](#uc-026).

**Main Controls**

Like, Follow, Save look, Edit. Community posts have no Dislike option.

**Subsidiary Screens and Components**

Author card, published content, and copy preview.

**Usage and Event Handling**

Save look retains a reference subject to access rights. Edit creates a private draft from the content that may be copied and opens it in the builder. Access to the post ends when permission is lost. The author’s garments are never automatically added to the wardrobe.

<a id="screen-m25"></a>

#### 3.4.2.25 M25 – Styling Assistant

<a id="img-3-25"></a>

![Interface design for Styling Assistant (M25)](assets/screens/m25.png)

**Screen Image 3.25. Interface design for Styling Assistant (M25)**

**Primary Purpose**

Consult the assistant in a single conversation thread.

**Related Use Cases**

[UC-007](#uc-007), [UC-013](#uc-013), [UC-027](#uc-027), [UC-028](#uc-028).

**Main Controls**

AI Stylist, New chat, Ask your stylist…, Attach a photo, Send message, Try again. Submission requires appropriate content.

**Subsidiary Screens and Components**

Input area that stays clear of the keyboard, follow-up prompts, and source-specific outfit cards.

**Usage and Event Handling**

Choose a prompt or type a request. The attachment button opens photo options. New chat resets the composer and conversation without creating a list of threads. If initialization fails, Try again reloads the conversation. Feedback targets the specific recommendation card.

<a id="screen-m26"></a>

#### 3.4.2.26 M26 – Outfit Preview

<a id="img-3-26"></a>

![Interface design for Outfit Preview (M26)](assets/screens/m26.png)

**Screen Image 3.26. Interface design for Outfit Preview (M26)**

**Primary Purpose**

Visualize the complete outfit on a generic model.

**Related Use Cases**

[UC-028](#uc-028).

**Main Controls**

Try-On, Back, Go back, Notify Me. Requesting a notification is independent of saving or recording wear.

**Subsidiary Screens and Components**

AvatarPreview and the Preparing your try-on… status.

**Usage and Event Handling**

Request a preview only for the selected outfit. If the outfit cannot be found, Outfit not found leads back. Discard a previous result if the selection changes before the response arrives. The illustration establishes neither size nor ownership.

<a id="screen-m27"></a>

#### 3.4.2.27 M27 – Profile and History

<a id="img-3-27"></a>

![Interface design for Profile and History (M27)](assets/screens/m27.png)

**Screen Image 3.27. Interface design for Profile and History (M27)**

**Primary Purpose**

Review personal activity and access settings.

**Related Use Cases**

[UC-005](#uc-005), [UC-015](#uc-015), [UC-018](#uc-018).

**Main Controls**

Items, Outfits worn, Day streak, Preferences, History with an entry count, Open settings.

**Subsidiary Screens and Components**

ProfileHeader, HistoryGrid, HistoryEmptyState.

**Usage and Event Handling**

Pull to reload after an error. With no wear events, No outfits logged yet and See Today’s Suggestions lead back to recommendations. Select an event to view it on its original date. The settings icon opens Settings.

<a id="screen-m28"></a>

#### 3.4.2.28 M28 – Settings

<a id="img-3-28"></a>

![Interface design for Settings (M28)](assets/screens/m28.png)

**Screen Image 3.28. Interface design for Settings (M28)**

**Primary Purpose**

Select personalization details and weather options.

**Related Use Cases**

[UC-005](#uc-005), [UC-006](#uc-006).

**Main Controls**

Settings, Style preferences, Location, Temperature unit, Weather-aware suggestions, and Version.

**Subsidiary Screens and Components**

ListRow, toggle switches, and the Preferences, App, and About groups.

**Usage and Event Handling**

Select a row to change a value. Changing units affects display only. When weather-aware suggestions are off, missing weather data does not count against an outfit. Pull to reload after an error. Back returns to the profile.

<a id="screen-m29"></a>

#### 3.4.2.29 M29 – Styles and Needs

<a id="img-3-29"></a>

![Interface design for Styles and Needs (M29)](assets/screens/m29.png)

**Screen Image 3.29. Interface design for Styles and Needs (M29)**

**Primary Purpose**

Specify styles and the importance of each need.

**Related Use Cases**

[UC-005](#uc-005).

**Main Controls**

Style preferences, Common needs, levels 0–3, and Save. Voluntary fields may be skipped.

**Subsidiary Screens and Components**

Multiselect style picker, priority scale, and personal attribute group.

**Usage and Event Handling**

Assign different priorities to work and leisure. Skipping a field preserves its existing value. Clearing it requires a separate action. Confirmation checks the version. After a conflict, reload and compare before editing.

<a id="screen-m30"></a>

#### 3.4.2.30 M30 – Location and Weather

<a id="img-3-30"></a>

![Interface design for Location and Weather (M30)](assets/screens/m30.png)

**Screen Image 3.30. Interface design for Location and Weather (M30)**

**Primary Purpose**

Choose the location source for weather-aware recommendations.

**Related Use Cases**

[UC-006](#uc-006).

**Main Controls**

Location, Use device location, Search city, Save, Clear. Only valid selections can be saved.

**Subsidiary Screens and Components**

Device permission dialog, city label, and timestamped weather card.

**Usage and Event Handling**

Choosing the device prompts a permission request. If denied, search for a city or skip the step. A confirmed choice persists even if the weather provider does not respond. Clearing the location removes the previous weather evidence.

<a id="screen-m31"></a>

#### 3.4.2.31 M31 – Wear Event Editing

<a id="img-3-31"></a>

![Interface design for Wear Event Editing (M31)](assets/screens/m31.png)

**Screen Image 3.31. Interface design for Wear Event Editing (M31)**

**Primary Purpose**

Review and correct a specific event on its original date.

**Related Use Cases**

[UC-015](#uc-015), [UC-016](#uc-016), [UC-017](#uc-017).

**Main Controls**

Wear history, Time, Occasion, Save changes, Remove. Users cannot change the original date or record a future time.

**Subsidiary Screens and Components**

Time picker, garment list, and removal confirmation dialog.

**Usage and Event Handling**

When several events share a date, select the correct one. Edit the time, occasion, or valid outfit components. Reload the event after a conflict. Confirming Remove affects only the selected event. Cancel leaves the calendar and statistics unchanged.

<a id="screen-m32"></a>

#### 3.4.2.32 M32 – Sign Out

<a id="img-3-32"></a>

![Interface design for Sign Out (M32)](assets/screens/m32.png)

**Screen Image 3.32. Interface design for Sign Out (M32)**

**Primary Purpose**

Protect private content when another person uses the device.

**Related Use Cases**

[UC-003](#uc-003).

**Main Controls**

Sign out, Cancel, and confirmation of the current account.

**Subsidiary Screens and Components**

Confirmation dialog and pending revocation status.

**Usage and Event Handling**

Cancel preserves the active session. Signing out hides private data and clears account-specific temporary storage. If connectivity is lost, the interface must not claim revocation without a confirmed outcome. Sign-in appears when the session ends.

<a id="screen-m33"></a>

#### 3.4.2.33 M33 – Insights Overview

<a id="img-3-33"></a>

![Interface design for Insights Overview (M33)](assets/screens/m33.png)

**Screen Image 3.33. Interface design for Insights Overview (M33)**

**Primary Purpose**

Explore the factors behind wardrobe metrics.

**Related Use Cases**

[UC-018](#uc-018), [UC-019](#uc-019), [UC-020](#uc-020), [UC-021](#uc-021).

**Main Controls**

Insight, About Insight scoring, Capsule Coverage, Active Closet, Rewear Savings, Mix & Match, Style Mix, Details, See all.

**Subsidiary Screens and Components**

Coverage card, metrics grid, Rotation Balance, Most paired, Wardrobe DNA, and a group of suggestions.

**Usage and Event Handling**

After Analyzing your wardrobe… finishes, open individual cards to examine the evidence. With insufficient data, Build your capsule baseline offers Browse starter catalog. Usage and outfit versatility appear separately.

<a id="screen-m34"></a>

#### 3.4.2.34 M34 – Metric Explanations

<a id="img-3-34"></a>

![Interface design for Metric Explanations (M34)](assets/screens/m34.png)

**Screen Image 3.34. Interface design for Metric Explanations (M34)**

**Primary Purpose**

Understand the metrics before comparing them.

**Related Use Cases**

[UC-018](#uc-018), [UC-019](#uc-019).

**Main Controls**

About Insight and Done. Open the panel from the information icon.

**Subsidiary Screens and Components**

Summary from Insight and a slide-up panel.

**Usage and Event Handling**

Open the panel to review the concepts and current evidence. Done restores the same scroll position. Reading explanations leaves wardrobe data unchanged.

<a id="screen-m35"></a>

#### 3.4.2.35 M35 – Wardrobe Coverage

<a id="img-3-35"></a>

![Interface design for Wardrobe Coverage (M35)](assets/screens/m35.png)

**Screen Image 3.35. Interface design for Wardrobe Coverage (M35)**

**Primary Purpose**

Distinguish coverage of needs from suggestions for exploring garment groups.

**Related Use Cases**

[UC-019](#uc-019), [UC-020](#uc-020).

**Main Controls**

Capsule coverage, All slots, Missing with a count, Add, Add next, and Browse all combinations.

**Subsidiary Screens and Components**

Capsule summary, Body slots, MetricsCapsuleSlotRow, and CapsuleCompleteState.

**Usage and Event Handling**

Change the filter to inspect a group. Selecting an existing group opens the wardrobe. Add opens a filtered catalog. Filling every displayed slot does not establish a maximum coverage score. Insufficient evidence requires an explanation instead of a score of 0.

<a id="screen-m36"></a>

#### 3.4.2.36 M36 – Active Closet

<a id="img-3-36"></a>

![Interface design for Active Closet (M36)](assets/screens/m36.png)

**Screen Image 3.36. Interface design for Active Closet (M36)**

**Primary Purpose**

View the proportion of the wardrobe with recorded wear in 30 days.

**Related Use Cases**

[UC-018](#uc-018).

**Main Controls**

Active Closet, worn in 30d, Idle pieces, and Rotation balance.

**Subsidiary Screens and Components**

Proportion bar and a list of garments with no recorded wear during the period.

**Usage and Event Handling**

Tap a garment for details. Rotation balance shows the concentration of wear. When all items have recorded wear, 100% active closet replaces the idle list. Missing history differs from a loading error.

<a id="screen-m37"></a>

#### 3.4.2.37 M37 – Estimated Rewear Savings

<a id="img-3-37"></a>

![Interface design for Estimated Rewear Savings (M37)](assets/screens/m37.png)

**Screen Image 3.37. Interface design for Estimated Rewear Savings (M37)**

**Primary Purpose**

Interpret the indicative value of repeated wear.

**Related Use Cases**

[UC-018](#uc-018).

**Main Controls**

Rewear Savings, Browse Closet, Profile & history, and garment cards.

**Subsidiary Screens and Components**

The lines estimated saved vs buying new and Avg. new-item spend avoided per rewear.

**Usage and Event Handling**

Open a contributing garment to inspect its history. The user can return to the wardrobe or profile. If a reference value is missing, disclose the limitation. The estimate represents neither a transaction nor money actually received.

<a id="screen-m38"></a>

#### 3.4.2.38 M38 – Outfit Versatility

<a id="img-3-38"></a>

![Interface design for Outfit Versatility (M38)](assets/screens/m38.png)

**Screen Image 3.38. Interface design for Outfit Versatility (M38)**

**Primary Purpose**

Explore how flexibly garments combine across outfits.

**Related Use Cases**

[UC-011](#uc-011), [UC-018](#uc-018), [UC-019](#uc-019).

**Main Controls**

Mix & Match, See all, Today's looks, Build an outfit.

**Subsidiary Screens and Components**

Wardrobe Versatility, Versatility by category, and Top paired pieces.

**Usage and Event Handling**

Compare categories, open an item, or view the entire list. Today's looks returns to recommendations. The number of possible outfits differs from the number of wear events. On error, retain a way back and reload the data.

<a id="screen-m39"></a>

#### 3.4.2.39 M39 – Style Distribution

<a id="img-3-39"></a>

![Interface design for Style Distribution (M39)](assets/screens/m39.png)

**Screen Image 3.39. Interface design for Style Distribution (M39)**

**Primary Purpose**

Compare the proportions of styles in the wardrobe.

**Related Use Cases**

[UC-005](#uc-005), [UC-008](#uc-008), [UC-018](#uc-018).

**Main Controls**

Style Mix, Dominant Style, Style breakdown, and Browse for the selected entry.

**Subsidiary Screens and Components**

Dominant style card and individual MetricsStyleSliceRow entries.

**Usage and Event Handling**

Select a segment to update the context, then open Closet filtered by style. No style mix data yet offers a route to the catalog. Observed data does not automatically change preferred styles.

<a id="screen-m40"></a>

#### 3.4.2.40 M40 – Rotation Balance

<a id="img-3-40"></a>

![Interface design for Rotation Balance (M40)](assets/screens/m40.png)

**Screen Image 3.40. Interface design for Rotation Balance (M40)**

**Primary Purpose**

Identify when wear is concentrated among a few garments.

**Related Use Cases**

[UC-018](#uc-018).

**Main Controls**

Rotation balance, Rotation tiers, Show highlights, Ready to re-wear, and See all.

**Subsidiary Screens and Components**

Wear distribution, usage tiers, and highlighted items.

**Usage and Event Handling**

Select a tier to filter the items. Clearing the filter restores the highlights. See all opens the list for review. Empty data does not imply that all garments are worn equally often.

<a id="screen-m41"></a>

#### 3.4.2.41 M41 – Most Frequently Paired Garments

<a id="img-3-41"></a>

![Interface design for Most Frequently Paired Garments (M41)](assets/screens/m41.png)

**Screen Image 3.41. Interface design for Most Frequently Paired Garments (M41)**

**Primary Purpose**

Find garments that frequently appear in combinations.

**Related Use Cases**

[UC-008](#uc-008), [UC-018](#uc-018).

**Main Controls**

Most paired, All, and category filters.

**Subsidiary Screens and Components**

List with each garment’s image, name, and category.

**Usage and Event Handling**

Change the filter to narrow the list and select a row for details. If No pieces match this filter appears, return to All. A source failure must never be presented as an empty list.

<a id="screen-m42"></a>

#### 3.4.2.42 M42 – Garments Ready for Rewear

<a id="img-3-42"></a>

![Interface design for Garments Ready for Rewear (M42)](assets/screens/m42.png)

**Screen Image 3.42. Interface design for Garments Ready for Rewear (M42)**

**Primary Purpose**

Find garments that rarely appear in recent records.

**Related Use Cases**

[UC-008](#uc-008), [UC-018](#uc-018).

**Main Controls**

Ready to re-wear, All, and category chips.

**Subsidiary Screens and Components**

Garment list with timing summaries.

**Usage and Event Handling**

Select a garment to review it. When a filter yields no results, return to All. Everything is in rotation! means no entries in the full set meet the criteria. It does not establish that the user has never worn a particular garment in real life.

<a id="screen-m43"></a>

#### 3.4.2.43 M43 – Wardrobe Characteristics

<a id="img-3-43"></a>

![Interface design for Wardrobe Characteristics (M43)](assets/screens/m43.png)

**Screen Image 3.43. Interface design for Wardrobe Characteristics (M43)**

**Primary Purpose**

Explore the colors and composition of the wardrobe.

**Related Use Cases**

[UC-008](#uc-008), [UC-018](#uc-018), [UC-019](#uc-019).

**Main Controls**

Wardrobe DNA, Color palette, and Explore for the selected color.

**Subsidiary Screens and Components**

Your Style Signature, Fabrics & Seasons, and Closet composition.

**Usage and Event Handling**

Select a swatch to update the corresponding group. Explore opens Closet with the selected criteria. When data is incomplete, retain supported information without assigning extra attributes to the original garment.

<a id="screen-m44"></a>

#### 3.4.2.44 M44 – Suggested Additions

<a id="img-3-44"></a>

![Interface design for Suggested Additions (M44)](assets/screens/m44.png)

**Screen Image 3.44. Interface design for Suggested Additions (M44)**

**Primary Purpose**

Compare the utility of candidates before selecting one.

**Related Use Cases**

[UC-020](#uc-020), [UC-021](#uc-021), [UC-022](#uc-022).

**Main Controls**

Add next, Preview, and recommendation cards.

**Subsidiary Screens and Components**

Capsule unlock potential and FeaturedGapCard.

**Usage and Event Handling**

Select a card to open the corresponding gap. If No closet pieces yet appears, the user may browse the catalog. Without sufficient evidence of a gap, the interface must not suggest that a purchase is necessary.

<a id="screen-m45"></a>

#### 3.4.2.45 M45 – Wardrobe Gap Details

<a id="img-3-45"></a>

![Interface design for Wardrobe Gap Details (M45)](assets/screens/m45.png)

**Screen Image 3.45. Interface design for Wardrobe Gap Details (M45)**

**Primary Purpose**

Compare a suggestion against existing and newly enabled outfits.

**Related Use Cases**

[UC-020](#uc-020), [UC-021](#uc-021), [UC-022](#uc-022), [UC-028](#uc-028), [UC-029](#uc-029), [UC-030](#uc-030).

**Main Controls**

Wardrobe gap, Pairs with your closet, Retry, Try on, Search catalog, Already own.

**Subsidiary Screens and Components**

GapLookPreviewCard, a button to save an expression of interest, and Capsule updated status.

**Usage and Event Handling**

Read the rationale and inspect the distinct outfits. Retry reloads when the evidence changes. Search catalog carries the criteria forward. Already own requires ownership confirmation before updating the wardrobe. Recommendation not found offers a way back. Trying an outfit does not automatically add the garment.

<a id="screen-m46"></a>

#### 3.4.2.46 M46 – Shopping Navigation

<a id="img-3-46"></a>

![Interface design for Shopping Navigation (M46)](assets/screens/m46.png)

**Screen Image 3.46. Interface design for Shopping Navigation (M46)**

**Primary Purpose**

Choose to leave the application when a suitable destination is available.

**Related Use Cases**

[UC-021](#uc-021), [UC-022](#uc-022), [UC-023](#uc-023).

**Main Controls**

Open link, Cancel. Opening requires a usable link.

**Subsidiary Screens and Components**

Notice of navigation to an external page and a summary of incremental value.

**Usage and Event Handling**

Read the advice and choose whether to proceed or cancel. If navigation fails, candidate information remains available. Returning from an external page does not automatically record a transaction, add a garment, or log wear.

<a id="screen-m47"></a>

#### 3.4.2.47 M47 – Invalid Route

<a id="img-3-47"></a>

![Interface design for Invalid Route (M47)](assets/screens/m47.png)

**Screen Image 3.47. Interface design for Invalid Route (M47)**

**Primary Purpose**

Recover navigation when a page cannot be found.

**Related Use Cases**

General navigation recovery. No separate use case arises.

**Main Controls**

Not found and Go to home screen!

**Subsidiary Screens and Components**

The message This screen doesn't exist.

**Usage and Event Handling**

Opening an unmatched address provides a path back to Home. Navigation still requires a session check. This case is independent of losing permission to read a garment on a valid route.

<a id="sec-4"></a>

# Chapter 4. Application Development and Testing

<a id="sec-4-1"></a>

## 4.1 Hardware and Software Requirements

A photo upload puts pressure on memory, bandwidth, and decoding resources. Wardrobe browsing depends primarily on paginated reads. The team therefore distinguishes measurement conditions on user devices from criteria for selecting a server configuration [\[7\]](#ref-7), [\[10\]](#ref-10), [\[11\]](#ref-11).

<a id="tbl-4-01"></a>

**Table 4.1. Conditions for operation, compilation, and verification**

| Environment | Hardware and connectivity | Software and selection criteria |
| --- | --- | --- |
| User device | Network-connected phone. Camera, photo library, and location access depend on permissions. | Product scope starts at Android 10 or iOS 15. Use must remain possible without camera permission. |
| Reference device | Midrange Android device with at least 6 GB of RAM or an iPhone 11 or later. Stable Wi-Fi or 4G, download ≥ 20 Mbps, upload ≥ 5 Mbps, round-trip time ≤ 100 ms. | Record the operating system version, device configuration, application version, and network for each measurement. Use physical devices for permissions, the camera, and screen readers. |
| Application server | Select core count, memory, and concurrent image processing limits based on peak use during verification. Assess the load from uploads separately from query demand. | Java 21 runtime and a container image running without elevated privileges. Verify HEIC and HEIF decoding support and measure memory consumption during decoding. |
| Storage | Size storage for profiles, indexes, writes, photos, and backups. Monitor disk latency and recoverability. | PostgreSQL 17 and Flyway history. Amazon S3 provides private object storage for photos, which are excluded from database backups. |
| Application dependencies | Protected outbound connections with bounded timeouts. | Transactional email over SMTP, Open-Meteo, and image processing through a separate contract. The impact of dependency failures is contained. |
| Build machine | Sufficient memory for compilation, the test suite, and an isolated PostgreSQL container. | JDK 21, Maven Wrapper, Docker, and HEIF tools. The mobile application uses Node.js, pnpm, and Expo tools compatible with the locked versions. |
| Test environment | Reproducible data, isolated accounts, controlled time, and the ability to interrupt connections deliberately. | JUnit Jupiter, Testcontainers, PostgreSQL, and dedicated test devices. Keep inputs fixed across comparisons. |

**Packaging and distribution.** The Backend CI/CD workflow [\[31\]](#ref-31) runs on pushes to main and on pull requests targeting main or development branches that match the configured pattern. The verification job runs clean verify with Maven Wrapper and checks that the required reports exist. A single executable JAR passes to the packaging job. The Dockerfile uses eclipse-temurin:21-jre-noble and runs under the unprivileged identifier 10001. The image built from this JAR undergoes a startup check and a minimal set of operations in an isolated environment.

Only pushes to main in the original repository qualify for publication to the GHCR container image registry. The workflow verifies image identity, tags the image with the source revision, and advances the main tag only forward. Automation ends at image publication. Selecting the image for a running environment, supplying secrets, checking connectivity, running migrations, monitoring health, and deciding whether to roll back are separate operational responsibilities. Platform-specific mobile packages are distributed independently of the server image.

**Sizing.** With a policy of 20 photos per batch and 15,000,000 bytes per photo, the maximum input for a default batch is 300,000,000 bytes. This figure alone cannot establish memory requirements. Even a small compressed image can consume substantial memory when decoded. The same test must measure peak memory, in-flight requests, queue latency, database connections, and the rate of expired photo cleanup.

<a id="sec-4-2"></a>

## 4.2 Project Directory Organization

The following trees show the directories most relevant to this report. Directory names retain their original spelling so readers can trace a feature to its source code and verification suite.

<a id="sec-4-2-1"></a>

### 4.2.1 Repository Structure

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

Business documents establish the meaning of a result. The requirements specification defines conditions and exceptions. The architecture documents identify the domain responsible for the behavior. The OpenAPI contract describes messages at the HTTP boundary. The Compose configuration describes how processes run together in development and verification environments, and the script in ops/ci checks the packaged image.

<a id="sec-4-2-2"></a>

### 4.2.2 Server Application Structure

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

CapsuleAiApplication is the entry point. Within a domain such as wardrobe, the HTTP adapter converts parameters into an application request. The application layer coordinates precondition checks, domain rules, and storage ports. The JDBC adapter implements queries for that domain. Configuration and migration resources are packaged separately from Java code. The test tree reflects the boundaries to protect, including the direction of dependencies between packages.

<a id="sec-4-2-3"></a>

### 4.2.3 Mobile Application Structure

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

The app directory defines navigation. The features directory groups screens, queries, and components by user journey. The components directory contains reusable elements. The store directory holds interaction state, including filters and outfit selections. Type contracts and boundary validation help detect invalid items before display.

<a id="sec-4-2-4"></a>

### 4.2.4 Tracing a Garment Search

Consider a user looking for a white shirt in Closet. The following table compares the two ends of the same business request. The interface query path and the HTTP resource path are described according to their roles at their respective boundaries [\[11\]](#ref-11), [\[28\]](#ref-28), [\[30\]](#ref-30).

<a id="tbl-4-02"></a>

**Table 4.2. Data flow in a personal wardrobe search**

| Observation point | Component | Responsibility and verification criteria |
| --- | --- | --- |
| Input | src/app/(tabs)/closet.tsx → ClosetScreen | Read criteria from useAppStore and update the query string and filter groups as the user interacts. |
| Presentation data | use-closet.ts, useClosetItems, filterClosetItems | Distinguish the retrieved set from items matching the display criteria. Interface filtering cannot enforce authorization. |
| Mobile data boundary | closet-api.ts, fetchClosetItems, apiFetch | Request /api/closet. parseValidArrayItems and garmentItemSchema validate items before cards are rendered. |
| Server contract boundary | GET /api/v1/wardrobe/garments, WardrobeGarmentController | Map the query, category, color, limit, and cursor through WardrobeSearchRequest. The authenticated identity determines the owner. |
| Coordination | SearchWardrobeService and JdbcWardrobeSearchRepository | Restrict results by account, criteria, and page position. Read only current garments from wardrobe.wardrobe_garment and their associated descriptions. |
| Response | WardrobeResponse and the Closet grid | Check identifiers, order, optional fields, cursor, and empty state. Selecting a garment opens /item/[id]. |

Verifying interoperability requires tracking the same query at both boundaries and checking how criteria are transferred and pages combined. Filtering only the first page on the device can miss a matching garment on a later page. An integration test must place the target garment beyond a page boundary and include a garment with the same description belonging to another account.

<a id="sec-4-3"></a>

## 4.3 Application Testing

<a id="sec-4-3-1"></a>

### 4.3.1 Testing Strategy

<a id="sec-4-3-1-1"></a>

#### 4.3.1.1 Testing Pyramid

Testing accompanies each business change. For rules with clear outcomes, such as limits on price digits or the uniqueness of a wear entry, the team can first write a failing test, add the minimum behavior needed to pass it, and then improve the structure while preserving behavior. For device-dependent flows, integration tests and on-screen interactions complement rule tests.

The principle is to test at the lowest level that can still expose the risk [\[32\]](#ref-32). A price can be validated from the input value. Two concurrent requests competing for the same photo require real transactions. Detecting a lost selection on return from a permission dialog requires going through the interface. The width of each tier illustrates the relative scope of test selection.

<a id="fig-4-01"></a>

![CapsuleAI’s risk-based testing pyramid](assets/diagrams/pyramid.svg)

**Figure 4.1. CapsuleAI’s risk-based testing pyramid**

<a id="sec-4-3-1-2"></a>

#### 4.3.1.2 Testing Scope

<a id="tbl-4-03"></a>

**Table 4.3. Scope of each test group**

| Test group | Scope | Failures to detect |
| --- | --- | --- |
| Domain unit tests | Price, vocabulary, sessions, time, distinct outfit counts | Accepting an invalid boundary value or misinterpreting 0. |
| Application services | Permissions, state before a write, retry outcomes | Writing twice for the same intent or writing without confirmation. |
| Integration | HTTP, JDBC, Flyway, PostgreSQL, photos, email, and weather | Contract mismatches, insufficient locking, exposure of private data, or partial updates. |
| Architecture | Package dependencies, schemas, queries, FKs | Direct access to private storage or an invalid cross-domain connection. |
| UI and E2E | Device permissions, navigation, repeated actions, reloading | Loss of context, automatic wear logging, or owner confusion when switching accounts. |
| Nonfunctional | Latency, concurrent load, recovery, security, and accessibility | Correct results that arrive late, cannot be used, or cannot be reconciled. |

<a id="sec-4-3-2"></a>

### 4.3.2 Unit Testing

<a id="sec-4-3-2-1"></a>

#### 4.3.2.1 Framework

JUnit Jupiter organizes Java test cases. Maven Surefire runs unit tests. For rules independent of infrastructure, the team uses domain objects and deterministic timestamps. ArchUnit checks class dependencies. On the client, TypeScript functions for filtering, layering, and preparing data for saving are tested independently of touch interactions.

<a id="sec-4-3-2-2"></a>

#### 4.3.2.2 Structure

A test prepares the initial state, performs the specific action under observation, and checks both the return value and the absence of prohibited side effects. Time limits require three points, immediately before, exactly at, and immediately after the boundary. Edit tests must distinguish an omitted value, a cleared value, and a value resubmitted unchanged.

<a id="sec-4-3-2-3"></a>

#### 4.3.2.3 Example Tests

<a id="tbl-4-04"></a>

**Table 4.4. Representative unit test checks**

| Test file | Rule under test | Business risk |
| --- | --- | --- |
| EmailAddressTest.java and PasswordPolicyTest.java | Email normalization, length validation, and character handling. | Unintentionally changing a secret or creating a duplicate identity. |
| RefreshRotationPolicyTest.java | Decisions based on token and session state. | Granting access with an obsolete token. |
| WeatherFreshnessTest.java | Limits on data age and future clock skew. | Displaying weather that is no longer relevant. |
| ApprovedGarmentVocabularyTest.java and PurchasePriceTest.java | Allowed values and representation of monetary amounts. | Misclassifying a garment or misinterpreting its price. |
| GarmentAcceptanceTest.java and PhotoUploadTest.java | Profile acceptance conditions and the photo lifecycle. | Attaching an ineligible photo or recording a duplicate. |
| BulkImportBatchTest.java | Batch state and per-item behavior. | Accepting more items after the batch stops. |
| closet-filter-matchers.test.ts and layering.test.ts | Filter matching and garment layer operations. | Missing an item or changing the wrong layer order. |
| save-outfit.test.ts and route-params.test.ts | Outfit data prepared for saving and navigation parameters. | Opening the wrong destination or passing incorrect data. |

<a id="sec-4-3-2-4"></a>

#### 4.3.2.4 Coverage

Scenario coverage is assessed against the business decisions, branches, and boundary data in Section 4.3.6. A calculation can execute every line and still count two permutations twice. Tests must verify invariance under changes in input order. Line and branch coverage are separate measures requiring a coverage tool report tied to the exact build.

<a id="sec-4-3-3"></a>

### 4.3.3 Integration Testing

Integration tests connect components that unit tests cannot fully represent. Testcontainers supplies an isolated PostgreSQL database. Flyway establishes the schema before execution. Maven Failsafe runs the integration suite. Concurrency tests require independent transactions and a separate session to read the results after commit.

<a id="sec-4-3-3-1"></a>

#### 4.3.3.1 API Contracts, Authentication, and Authorization

<a id="tbl-4-05"></a>

**Table 4.5. Verification at the HTTP and identity boundaries**

| Test | Precondition | Action at the boundary | Result to verify |
| --- | --- | --- | --- |
| IdentityOpenApiContractIT | An OpenAPI contract and sample request data are available. | Check Identity operations, response structures, and error cases. | Status codes, required fields, data types, and error content conform to the contract. |
| AccessTokenSecurityIT | A resource requires authentication. | Send a request with a missing or invalid token. | The rejected request neither discloses data nor writes changes. |
| SessionAuthorityOutageIT | The access token has not expired, but session status cannot be determined. | Invoke a private operation while the authoritative source is unavailable. | Token contents alone cannot grant access. Distinguish dependency failure from invalid login credentials. |
| WardrobeAccessAfterPasswordResetIT | The account has a session and a garment. | Change the password and then reuse the previous access credentials. | The old session cannot read the wardrobe. The owner still sees the correct data after signing in again. |
| BrowseWardrobeApiIT and GarmentDetailApiIT | Two owners have garments of the same color. Only one has a photo. | Search by color, then try to open a garment identifier outside the permitted scope. | Neither list nor detail responses reveal another owner’s data. |
| LocationContextApiIT | The profile has a location and a current version. | Submit a valid change and then attempt an edit using the previous version. | The accepted location persists independently of the weather result. The stale request cannot overwrite it. |

<a id="sec-4-3-3-2"></a>

#### 4.3.3.2 Data and Transaction Integration

<a id="tbl-4-06"></a>

**Table 4.6. Constraint, concurrency, and recovery test scenarios**

| Check | Initial data | Action | Post-transaction invariant |
| --- | --- | --- | --- |
| IdentitySchemaRelocationIT | The pre-V6 state contains three Identity tables. | Move the schema and reread the data and constraints. | The tables reside in identity. Session and token links remain valid. |
| DatabaseSchemaOwnershipIT and PersistenceOwnershipSqlTest | The migrated structure and adapter SQL are available. | Check schemas, tables, FKs, and queries against their owners. | No cross-domain FKs or joins exist. Aliases cannot provide access to private tables. |
| ConcurrentRegistrationIT | The normalized email address does not exist. | Submit two competing registrations for the same address. | Exactly one account exists, with no redundant authorization record. |
| ConcurrentRefreshIT | One refresh token is valid. | Two transactions attempt to consume the same token. | Two current tokens cannot coexist. Session policy governs reuse. |
| ConcurrentPreferencesIT | Two devices read the same version. | Submit two different changes. | One change is accepted. The stale write cannot silently overwrite it. |
| ConcurrentGarmentPhotoAttachmentIT | One garment has no photo. Two photos are READY. | Attach both photos to the same garment version. | One valid link exists. No cross-owner attachment occurs and the winning photo is not overwritten. |
| ConcurrentBulkImportIT | A REVIEWABLE item has a valid photo. | Race confirmation requests or confirmation against stopping the batch. | Each item creates at most one garment. No attached photo lacks a garment and no item falsely reports acceptance. |
| ConcurrentGarmentRemovalIT | A garment is active at a known version. | Submit competing removal requests. | The first removal time cannot be pushed back. Cleanup tasks are not duplicated. |

<a id="sec-4-3-3-3"></a>

#### 4.3.3.3 External Dependencies

Photo tests require three separate observations, covering the state before upload, the existence of an object that the user is authorized to read, and the state after cleanup. If a photo has been stored but cannot yet be attached, no new garment may appear in the wardrobe. After cancellation, the task can close only once deletion is confirmed. For email, SmtpPasswordResetInstructionSenderIT checks the sending boundary. Acceptance for delivery does not prove that the recipient read the message. For weather, compare OpenMeteoResponseTranslatorTest and OpenMeteoWeatherProviderTest with the location-saving scenario to exclude stale responses or data in incorrect units. Test records must exclude real addresses, personal photos, and access tokens.

<a id="sec-4-3-4"></a>

### 4.3.4 End-to-End Testing

End-to-end (E2E) tests observe changes after the application closes and reopens. Each journey uses an independent account and dataset. The illustrations in Section 3.4 identify where to perform the actions. Evidence for a run must include the build, device conditions, action sequence, and state read back.

<a id="tbl-4-07"></a>

**Table 4.7. Test journeys across screens**

| ID | Data and screens | Actions | Expected observation |
| --- | --- | --- | --- |
| E2E-01 | New address, M02 → M01 → M28 → M30 | Register, sign in, deny location access, and choose a point manually. | Reopening shows the correct location. The wardrobe remains accessible if weather retrieval fails. |
| E2E-02 | Valid shirt photo, M12 → M13 → M06 → M09 | Change the suggested color, save, and search by the selected color. | One garment has the confirmed color. Another owner cannot read the photo using the same identifier. |
| E2E-03 | Three photos, M12 → M14 → M15 → M06 | Confirm two items, leave one photo in error, interrupt the response, and reopen the batch. | Each of the two garments is retained exactly once. Retrying the failed item does not recreate the other two. |
| E2E-04 | Wardrobe with several options, M04 → M18 → M19 → M27 | Replace the shoes, like the outfit, and open the calendar. Return and confirm wear. | No event appears on the first visit. After confirmation, exactly the final outfit appears on the original date. |
| E2E-05 | Two wear events on the same day, M27 → M31 → M36 | Edit one, remove the other, and reopen the calendar and analytics. | One edited event remains. Metrics exclude the removed event. |
| E2E-06 | An underserved need, M35 → M44 → M45 → M46 | Inspect the new outfit set, open the link, and return. | The incremental count equals the number of distinct new outfits. The wardrobe and calendar are unchanged. |
| E2E-07 | Two accounts, M23 → M24 → M20 → M22 | Share an outfit. Use the other account to copy it and replace one garment. | The original is unchanged. The recipient’s wardrobe does not acquire the author’s garments. |
| E2E-08 | A question with a recommended outfit, M25 → M26 → M25 | Preview the outfit, return to the conversation, and reopen the original card. | The conversation continues without automatic feedback or wear logging. |
| E2E-09 | Catalog containing a shirt, M16 → M17 → M06 → M10 | Preview, go back, reopen, and confirm the addition. Edit the private profile. | Only confirmation creates a garment. Editing leaves catalog data unchanged. |
| E2E-10 | Two owners sharing a device, M09 → M32 → M01 → M06 | Sign out, sign in with another account, and navigate back. | No wardrobe data, images, or draft content from the previous owner remain visible. |

<a id="sec-4-3-5"></a>

### 4.3.5 Non-functional Testing

Each performance measurement uses the conditions in Section 4.1. Perform 5 warm-up runs, then measure at least 100 runs per operation. Retain valid slow runs and record errors and timeouts separately. Sort durations and compute the 95th percentile (p95) using a consistent method. Use the same units and start and end points across comparisons [\[7\]](#ref-7), [\[10\]](#ref-10).

<a id="tbl-4-08"></a>

**Table 4.8. Methods for assessing quality attributes**

| Attribute | Stimulus and method | Acceptance criteria |
| --- | --- | --- |
| Image processing performance | Measure from receipt of the analysis request after upload completes until the preview and data are available for review. | p95 ≤ 5 seconds. Track upload duration separately. |
| Recommendation performance | Use a reference wardrobe of 100 confirmed garments. Measure from receipt of a request with complete context until the first complete result set is available. | p95 < 3 seconds. An intermediate empty response does not stop the clock. |
| Integrity under increasing load | Have 20 authenticated users concurrently access, update, and resubmit operations. Read back by owner and intent key. | No cross-account disclosure, authorization errors, corruption, or duplicate actions due to concurrency. Core operations remain usable. |
| Reliability | Disconnect after commit and resubmit with the same key. Count garments and events after reconnection. | One effect per intent. No accepted write is lost. |
| Recovery | Induce a failure recoverable by restart. Time the return of sign-in, wardrobe reads, and the main business flow. | Service resumes within 5 minutes with committed data intact. |
| Availability | Interrupt weather, shopping, and measurement dependencies in turn. Observe wardrobe reads and recommendations with sufficient evidence. | Independent core paths remain operational. The overall weather timeout is 2 seconds. Manual entry remains possible if image assistance fails. |
| Security | Switch accounts, use a revoked session token, and try to open photos and posts outside the authorized scope. | No unauthorized access attempt succeeds in the test set. |
| Data lifecycle | Check immediately after removal, just before the deadline, and at the deadline. Reconcile objects, rows, and reuse. | Eligibility ends immediately. Photos and data must be deleted within 30 days. User-linked measurement data may be retained for at most 90 days. |
| Observability | Use a correlation identifier to connect requests, durations, outcomes, and causes of failure. Review logs. | Accepted actions are distinguishable from failed attempts. Passwords, tokens, photos, private questions, and body information remain undisclosed. |
| Accessibility | Use TalkBack and VoiceOver, scale text to 200%, and check that meaning does not depend on color alone. | Controls expose names, roles, and states. Primary touch targets are approximately 48 dp on Android and 44 pt on iOS. Core actions remain possible. |

**Usability assessment.** Recruit at least 5 representative participants in total for six task groups covering registration and sign-in, adding garments, obtaining recommendations and replacing an item in a slot, recording and editing or removing a wear event, reviewing coverage and gaps, and assessing a candidate and its incremental outfit count. For each task, divide the number of participants who complete it without assistance by the number assigned to it. Each group should achieve at least 80% completion with no unresolved critical obstacles. A mean System Usability Scale (SUS) score of 68 or higher provides supporting evidence. An average must never mask a low completion rate for an individual task.

<a id="sec-4-3-6"></a>

### 4.3.6 Functional Test Results

**Scenarios and Expected Results**

The tables use suffix A for a standard scenario, E for an exception, and B for a boundary or concurrency case. Each row is evaluated independently on reinitialized data. Unless a scenario deliberately changes access rights, the default precondition for a private function is a valid session for the correct owner. The results specify the criteria to check after each action [\[6\]](#ref-6), [\[7\]](#ref-7), [\[9\]](#ref-9).

<a id="sec-4-3-6-1"></a>

#### 4.3.6.1 Account & Onboarding

<a id="tbl-4-09"></a>

**Table 4.9. Scenarios and expected results – Account & Onboarding**

| Test ID | UC | Precondition | Input or action | Expected result |
| --- | --- | --- | --- | --- |
| TC-001-A | [UC-001](#uc-001) | The user has an email address. A display name is optional. | Enter an email address, password, and confirmation. The email is available and the input is valid. | Store the account with a hashed password. The user can log in and set up a profile. |
| TC-001-E | [UC-001](#uc-001) | The address is unused. | Submit a confirmation different from the password. | Report the error and issue neither account nor session. |
| TC-001-B | [UC-001](#uc-001) | The user has an email address. A display name is optional. | Register two addresses differing only in case concurrently. | Only one account is created. |
| TC-002-A | [UC-002](#uc-002) | An account exists. | Submit the email address and password. The credentials are valid. | Create a session and issue a token pair. The device accesses the correct private wardrobe. |
| TC-002-E | [UC-002](#uc-002) | An account exists. | Submit the correct email with an incorrect password. | Issue no tokens and disclose no account status. |
| TC-002-B | [UC-002](#uc-002) | An account exists. | Reuse a rotated refresh token. | Revoke the affected session and require login again. |
| TC-003-A | [UC-003](#uc-003) | The device has a session. | Choose to log out of the current account. The session state is known. | Revoke the session and hide private content. Return to the account access screen. |
| TC-003-E | [UC-003](#uc-003) | The device is authenticated and can be disconnected after sending. | Lose the revocation response. | Hide the private wardrobe and report success only after reconciliation. |
| TC-003-B | [UC-003](#uc-003) | The device has a session. | Log out on A while B has a separate session. | A loses access and B retains its valid session. |
| TC-004-A | [UC-004](#uc-004) | The user can open recovery. | Request instructions by email. The link is usable and the input valid. | Change the password, consume the token, and revoke active sessions. Log in again with the new password. |
| TC-004-E | [UC-004](#uc-004) | The recovery token has already reset a password. | Submit the consumed token. | No second password change occurs. |
| TC-004-B | [UC-004](#uc-004) | The user can open recovery. | Use an old link after a new one is issued. | Reject the old link and preserve credentials. |
| TC-005-A | [UC-005](#uc-005) | A session exists. The profile may be empty. | Specify styles, needs, or personal information. The revision and declarations are acceptable. | Save changes and retain omitted fields. The profile reflects the reviewed declarations. |
| TC-005-E | [UC-005](#uc-005) | A session exists. The profile may be empty. | Submit priority 4. | Reject the change and preserve the revision and need set. |
| TC-005-B | [UC-005](#uc-005) | A session exists. The profile may be empty. | Send null for body shape and omit gender. | Body shape is absent and other fields are retained. |
| TC-006-A | [UC-006](#uc-006) | The user has profile access. Device location permission is optional. | Select the device location or a city. Weather arrives within the deadline. | Associate evidence with the location revision. Display the place, conditions, and time. |
| TC-006-E | [UC-006](#uc-006) | The user has profile access. Device location permission is optional. | The provider fails to respond within 2 seconds. | Keep the location without asserting current weather. |
| TC-006-B | [UC-006](#uc-006) | The user has profile access. Device location permission is optional. | Change location while an earlier response is in transit. | Never associate old evidence with the new location. |

<a id="sec-4-3-6-2"></a>

#### 4.3.6.2 Digital Wardrobe

<a id="tbl-4-10"></a>

**Table 4.10. Scenarios and expected results – Digital Wardrobe**

| Test ID | UC | Precondition | Input or action | Expected result |
| --- | --- | --- | --- | --- |
| TC-007-A | [UC-007](#uc-007) | The user can add to the private wardrobe. | Capture or select a photo, or enter details manually. The user confirms the category and exactly one color. | Save the garment with its properties and optional photo. The garment appears once in the wardrobe. |
| TC-007-E | [UC-007](#uc-007) | The user can add to the private wardrobe. | Select Shoes but submit a neckline. | Create no garment and request correction of the incompatible field. |
| TC-007-B | [UC-007](#uc-007) | The user can add to the private wardrobe. | Submit a photo with a 511 px shorter side, then enter the category and color manually. | Reject the photo but save the garment without it after confirmation. |
| TC-008-A | [UC-008](#uc-008) | A session exists. The wardrobe may be empty. | Open Closet and select criteria. A matching page can be retrieved. | Return the list and the next cursor. The user can inspect details and return to the results. |
| TC-008-E | [UC-008](#uc-008) | Two owners have separate wardrobes. The caller knows another owner's garment ID. | Request details using a garment ID from the other account. | Return neither information nor photos belonging to the other owner. |
| TC-008-B | [UC-008](#uc-008) | A session exists. The wardrobe may be empty. | Search for ÁO THUN (T-shirt), then change color using the old cursor. | Match the accented alias and reject the cursor bound to other criteria. |
| TC-009-A | [UC-009](#uc-009) | The owner has read the garment revision. | Open details and edit properties. The garment is current and the data is valid. | Write changes against the revision. Details reflect the reviewed changes. |
| TC-009-E | [UC-009](#uc-009) | Two devices loaded the same garment and the first has saved a change. | Submit a change using the old revision. | Reject the overwrite and require a fresh read. |
| TC-009-B | [UC-009](#uc-009) | The owner has read the garment revision. | Two devices attach different photos to the same garment without a photo. | Accept only one association without replacing the attached photo. |
| TC-010-A | [UC-010](#uc-010) | The current garment and revision have been read. | Choose removal and confirm the correct garment. The target matches the reviewed version. | Record the removal time and cleanup work. Exclude the garment from the wardrobe and current assessments. |
| TC-010-E | [UC-010](#uc-010) | The garment changed after the review used to confirm removal. | Remove using the revision preceding the latest edit. | Preserve the newer version and create no cleanup task. |
| TC-010-B | [UC-010](#uc-010) | The current garment and revision have been read. | Retry after losing the response following commit. | Do not recreate the garment, change the deletion time, or delete wear events. |

<a id="sec-4-3-6-3"></a>

#### 4.3.6.3 Outfit Recommendation & Personalization

<a id="tbl-4-11"></a>

**Table 4.11. Scenarios and expected results – Outfit Recommendation & Personalization**

| Test ID | UC | Precondition | Input or action | Expected result |
| --- | --- | --- | --- | --- |
| TC-011-A | [UC-011](#uc-011) | The user can read the wardrobe and context. | Select an occasion and request recommendations. A combination meets the mandatory constraints. | Rank valid outfits and explain the reasoning. The user can inspect each garment in the outfit. |
| TC-011-E | [UC-011](#uc-011) | The user can read the wardrobe and context. | Provide insufficient evidence to evaluate combinations. | Explain the limitation and show no outfit that violates constraints. |
| TC-011-B | [UC-011](#uc-011) | The user can read the wardrobe and context. | Supply two valid outfits and a permutation of the first. | Return two outfits without adding a duplicate. |
| TC-012-A | [UC-012](#uc-012) | A current outfit and valid context exist. | Select a slot and request Shuffle. A compatible alternative exists. | Replace exactly the selected slot. Display the new outfit in the same context. |
| TC-012-E | [UC-012](#uc-012) | An outfit needs a shoe change and a garment in another slot has just been removed. | Remove a fixed garment immediately before changing shoes. | Return no outfit containing the removed garment and require reassessment. |
| TC-012-B | [UC-012](#uc-012) | A current outfit and valid context exist. | Only the current garment qualifies. | Keep the original outfit without claiming a replacement. |
| TC-013-A | [UC-013](#uc-013) | The user has access to the specific source object. | Select Like on a suggestion or shared post. The action is permitted for this target. | Set a single feedback state. Display the effective feedback. |
| TC-013-E | [UC-013](#uc-013) | The post was withdrawn after the user opened it. | Submit feedback on the inaccessible post. | No new choice takes effect on the post. |
| TC-013-B | [UC-013](#uc-013) | The user has access to the specific source object. | Submit Dislike on a community post previously marked Like. | Reject the request and retain the previous Like. |
| TC-014-A | [UC-014](#uc-014) | A valid outfit consists of items currently in the wardrobe. | Select Wear this today →. The outfit is valid and the action is new. | Record the time, time zone, and outfit. One self-reported wear event is recorded. |
| TC-014-E | [UC-014](#uc-014) | The preview includes a hypothetical item outside the wardrobe. | Confirm an outfit with a hypothetical candidate. | Neither log wear nor increase the garment count. |
| TC-014-B | [UC-014](#uc-014) | A valid outfit consists of items currently in the wardrobe. | Submit the same key twice, then deliberately report another wear with a new key. | The log contains exactly two events. |

<a id="sec-4-3-6-4"></a>

#### 4.3.6.4 Wear History

<a id="tbl-4-12"></a>

**Table 4.12. Scenarios and expected results – Wear History**

| Test ID | UC | Precondition | Input or action | Expected result |
| --- | --- | --- | --- | --- |
| TC-015-A | [UC-015](#uc-015) | The user has access to the private log. | Open the calendar and select a date. Active records exist. | Present each event and its outfit details. The user can review events on the correct date. |
| TC-015-E | [UC-015](#uc-015) | The user has access to the private log. | Fail to retrieve a history page. | Report the loading error without claiming the outfit was never worn. |
| TC-015-B | [UC-015](#uc-015) | The user has access to the private log. | Change the device time zone and reopen the calendar. | The original date and individual events remain unchanged. |
| TC-016-A | [UC-016](#uc-016) | The user has selected an active event of their own. | Edit the outfit, occasion, or local time. The time falls on the original date and is not in the future. | Update the specific event selected. History and statistics reflect the correction. |
| TC-016-E | [UC-016](#uc-016) | The user has selected an active event of their own. | Set the new time after the current instant. | Retain the original time and leave statistics unchanged. |
| TC-016-B | [UC-016](#uc-016) | The user has selected an active event of their own. | Change 23:55 to 00:05 the next day. | Reject the change and create no event. |
| TC-017-A | [UC-017](#uc-017) | The account owner's intended event has been identified. | Choose deletion and confirm the wear event. The intended event is unchanged. | Exclude it from history and statistics. Only the selected event becomes inactive. |
| TC-017-E | [UC-017](#uc-017) | The caller knows a wear event ID from a different account. | Request removal of another user's event. | Deny the request and preserve the event. |
| TC-017-B | [UC-017](#uc-017) | The account owner's intended event has been identified. | Remove one of two events for the same outfit and date. | One valid event remains in the calendar and statistics. |

<a id="sec-4-3-6-5"></a>

#### 4.3.6.5 Wardrobe Intelligence

<a id="tbl-4-13"></a>

**Table 4.13. Scenarios and expected results – Wardrobe Intelligence**

| Test ID | UC | Precondition | Input or action | Expected result |
| --- | --- | --- | --- | --- |
| TC-018-A | [UC-018](#uc-018) | The user can access the wardrobe and history. | Select a reporting period. Evidence of use exists. | Calculate frequency, last wear, and diversity. Display indicators with the limits of the records. |
| TC-018-E | [UC-018](#uc-018) | The user can access the wardrobe and history. | Disconnect the history source during aggregation. | Do not display a frequency of 0 in place of an error. |
| TC-018-B | [UC-018](#uc-018) | The user can access the wardrobe and history. | One garment has two reports and another has none. | Distinguish two reported wears from absence of data. |
| TC-019-A | [UC-019](#uc-019) | The user can read the wardrobe and priorities. | Open Capsule coverage. A positive-priority need and sufficient evidence exist. | Aggregate the ratios by weight. Show the score and the needs that are met or underserved. |
| TC-019-E | [UC-019](#uc-019) | Common needs exist but every priority is excluded from scoring. | Set all priorities to 0. | Explain the insufficient basis and return no score. |
| TC-019-B | [UC-019](#uc-019) | The user can read the wardrobe and priorities. | A priority 3 need has two outfits and a priority 1 need has three. | The score is 75%, excluding priority 0 needs from the denominator. |
| TC-020-A | [UC-020](#uc-020) | The user can inspect the basis of coverage. | Select a need for analysis. A shortfall is substantiated. | Describe the missing capability and give an example. The user understands which need could be better served. |
| TC-020-E | [UC-020](#uc-020) | The user can inspect the basis of coverage. | Change a need while viewing an older analysis. | Refresh or flag the result as outdated before offering advice. |
| TC-020-B | [UC-020](#uc-020) | The user can inspect the basis of coverage. | The need already has three distinct suitable outfits. | Do not infer a gap merely because a specific product is absent. |

<a id="sec-4-3-6-6"></a>

#### 4.3.6.6 Strategic Shopping

<a id="tbl-4-14"></a>

**Table 4.14. Scenarios and expected results – Strategic Shopping**

| Test ID | UC | Precondition | Input or action | Expected result |
| --- | --- | --- | --- | --- |
| TC-021-A | [UC-021](#uc-021) | The user has access to the current wardrobe analysis. | Open candidates grouped by need. A useful candidate exists. | Present the rationale and conditions of use. The user can compare or dismiss options. |
| TC-021-E | [UC-021](#uc-021) | The user has access to the current wardrobe analysis. | Lose the basis for identifying a gap. | Stop recommendations that depend on that result. |
| TC-021-B | [UC-021](#uc-021) | The user has access to the current wardrobe analysis. | A candidate has a rationale but no price or URL. | Keep the rationale visible without inventing a link. |
| TC-022-A | [UC-022](#uc-022) | Advice or a gap identifies a candidate. | Choose to view incremental utility. Evaluation is complete on the same basis. | Count the set difference and list new outfits. Show the Wardrobe Multiplier and its basis. |
| TC-022-E | [UC-022](#uc-022) | Advice or a gap identifies a candidate. | Interrupt evaluation after forming the baseline set. | Do not report +0 or use partial results. |
| TC-022-B | [UC-022](#uc-022) | Advice or a gap identifies a candidate. | The expanded set contains two new outfits and one permutation. | Return +2 with two distinct previews and leave the wardrobe unchanged. |
| TC-023-A | [UC-023](#uc-023) | A recommendation and an authorized external destination exist. | Explicitly choose to open the link. The destination can be opened. | Hand off display to the external page. The user can return to the original advice. |
| TC-023-E | [UC-023](#uc-023) | The recommendation links to a destination that has just expired. | Open the expired destination. | Report the error and preserve the recommendation. |
| TC-023-B | [UC-023](#uc-023) | A recommendation and an authorized external destination exist. | Cancel navigation or return from the retailer. | Advice remains visible and no garment is created. |

<a id="sec-4-3-6-7"></a>

#### 4.3.6.7 Outfit Inspiration and Assisted Decisions

<a id="tbl-4-15"></a>

**Table 4.15. Scenarios and expected results – Outfit Inspiration and Assisted Decisions**

| Test ID | UC | Precondition | Input or action | Expected result |
| --- | --- | --- | --- | --- |
| TC-024-A | [UC-024](#uc-024) | The user has access to shared content. | Open the outfit feed. Authorized content exists. | Display the outfit and creator. The user can select an action for each post. |
| TC-024-E | [UC-024](#uc-024) | Viewing is permitted when the request begins. | Revoke access while the reader opens the post. | Do not show protected content on the new read. |
| TC-024-B | [UC-024](#uc-024) | The user has access to shared content. | Open an authorized post and request the creator's private original photo. | The published portion is readable and the original photo is inaccessible. |
| TC-025-A | [UC-025](#uc-025) | The user may publish the selected outfit. | Choose an outfit and preview the content and audience. The user confirms the exact representation for publication. | Store the shared representation and creator. The authorized audience can view the intended post. |
| TC-025-E | [UC-025](#uc-025) | The account has view-only rights to the selected outfit. | Attempt to publish an outfit without sharing rights. | No publication is created. |
| TC-025-B | [UC-025](#uc-025) | The user may publish the selected outfit. | Confirm an outfit with an item linked to a private photo. | The post contains neither private photo keys nor retrieval paths. |
| TC-026-A | [UC-026](#uc-026) | The user can view the source post. | Select Edit on shared inspiration. The source is still accessible. | Create an independent draft for the viewer. Edits can be made without affecting the original. |
| TC-026-E | [UC-026](#uc-026) | The post was initially viewable but copying permission has just been lost. | Withdraw the post immediately before duplication. | Create no draft from inaccessible content. |
| TC-026-B | [UC-026](#uc-026) | The user can view the source post. | Replace a garment in the copy and review the source post. | The original remains unchanged and the personal garment count does not increase. |
| TC-027-A | [UC-027](#uc-027) | A session exists and the user has access to their own conversation. | Enter a question or choose a follow-up suggestion. An appropriate reply is available. | Associate the reply and cards with the question turn. Continue in the same thread. |
| TC-027-E | [UC-027](#uc-027) | A session exists and the user has access to their own conversation. | The service fails to answer the current turn. | Allow retry without attaching the previous reply. |
| TC-027-B | [UC-027](#uc-027) | A session exists and the user has access to their own conversation. | Attach an image and cancel during garment review. | Neither image nor reply establishes ownership. |
| TC-028-A | [UC-028](#uc-028) | The user may view the selected outfit. | Select Try-On for a specific outfit. The result matches the current selection. | Display the illustration and its limitations. The outfit can be viewed on a generic model. |
| TC-028-E | [UC-028](#uc-028) | The user may view the selected outfit. | Choose outfit B while preview A is loading. | Never use A's delayed result for B. |
| TC-028-B | [UC-028](#uc-028) | The user may view the selected outfit. | Request a wear event for an outfit containing an unowned item. | Create no event. Allow the idea to be saved if authorized. |
| TC-029-A | [UC-029](#uc-029) | The user may access the catalog. | Enter keywords or change catalog filters. Matching results exist. | Display authorized descriptions and images. The user can open a preview. |
| TC-029-E | [UC-029](#uc-029) | The user may access the catalog. | Interrupt a search in progress. | Report the error separately without claiming no results. |
| TC-029-B | [UC-029](#uc-029) | The user may access the catalog. | Find a catalog item while the private wardrobe is empty. | The source can be viewed and the wardrobe stays empty. |
| TC-030-A | [UC-030](#uc-030) | A reference item is accessible. | Choose to add from the catalog preview. The user confirms a category and one color. | Save a private profile with provenance. The user owns one garment. |
| TC-030-E | [UC-030](#uc-030) | The item was withdrawn after the preview opened. | Confirm the withdrawn reference. | Reject creation from the invalid source and allow reselection. |
| TC-030-B | [UC-030](#uc-030) | A reference item is accessible. | Change the catalog price and color after confirmation. | The saved garment retains the reviewed color and user-reported price. |
| TC-031-A | [UC-031](#uc-031) | The user can access photos and the private wardrobe. | Select multiple photos and create an identifiable batch. The item is ready and confirmed. | Save the garment, attach the photo, and finalize the item in one transaction. The user knows each item's outcome. |
| TC-031-E | [UC-031](#uc-031) | The batch stopped after several successful acceptances. | Confirm an item in the stopped batch. | Accept no additional item and preserve previously accepted garments. |
| TC-031-B | [UC-031](#uc-031) | The user can access photos and the private wardrobe. | Use three items with one faulty photo and one response lost after commit. | Reconciliation retains each of the two valid garments exactly once and allows correction of the failed item. |

<a id="sec-4-3-7"></a>

### 4.3.7 Test Assessment

The main challenge in assessing CapsuleAI is that a change can appear correct on the current screen yet produce the wrong outcome on the next visit. For example, if connectivity fails after a wear event is written, an error on the screen does not prove that the event was lost. Unit tests identify the original submission intent, integration tests check the committed row count, and the E2E journey checks the history after reopening. All three observations must agree.

For private data, successful access by the correct account demonstrates only half the requirement. Tests must also verify denial after switching users, revoking a session, withdrawing a post, or removing a garment. For weather and commercial sources, the key test is whether work can continue without the dependency. For coverage and advice, it is essential to distinguish a completed evaluation that finds no outfits from an inability to evaluate.

The 93 scenarios in Section 4.3.6 cover three types of situation per use case. This number describes the scope of the test specification. Acceptance also requires a traceable link between the version run, the dataset, logs stripped of personal information, and the actual observed result of each test.

<a id="sec-5"></a>

# Chapter 5. Conclusion and Future Directions

<a id="sec-5-1"></a>

## 5.1 Conclusion

CapsuleAI organizes wardrobe management around verifiable user decisions. A user can photograph a shirt, correct its color, and confirm its addition to the wardrobe. When choosing an outfit for work, the user reviews valid combinations, replaces the shoes as needed, and confirms the outfit worn. If the time was recorded incorrectly, the user edits that specific event. The corrected history provides the basis for assessing wardrobe use.

Suppose a wardrobe contains many shirts but few outfits suitable for work. The system analyzes the unmet need and previews the outfits that could be created by adding a pair of neutral shoes. The user might discover that the shoes enable only one additional combination or that the existing choices are sufficient. Deciding against a purchase is still a useful outcome. Neither previewing the item nor visiting an external page increases the number of garments owned.

<a id="tbl-5-01"></a>

**Table 5.1. Project contributions in relation to business goals**

| Goal | How the project creates value | Basis for evaluation |
| --- | --- | --- |
| BG-01 | All three paths for adding garments, together with manual entry, lead to confirmed data. | Measure time to review readiness, time to confirmation, and the number of fields requiring correction. |
| BG-02 | Exclude invalid outfits before ranking and allow replacement of one item while preserving context. | Compare p95, distinct outfit counts, task completion, and self-reported effort. |
| BG-03 | Wear events retain their original time and can be edited or removed independently of feedback. | Compare the share of garments with recorded wear, distinct outfit counts, and repetition over the same observation period. |
| BG-04 | Connect underserved needs with candidate utility and additional outfits. | Compare the incremental count with the new outfit set and assess how well users understand the advice. |

Technically, ownership boundaries separate accounts, context, garment profiles, wear behavior, and derived results within one server application. Versioning protects against overwrites, intent keys guard against duplicate processing, and separating database transactions from photo cleanup keeps deletion obligations traceable. A major limitation of the analysis is its dependence on the completeness of the wardrobe and self-reported wear events. Every metric must therefore indicate the scope of the observed data.

<a id="sec-5-2"></a>

## 5.2 Future Directions

**Multiday planning.** Occasion-specific selection could extend to packing for a multiday trip. The new challenge would be to limit the number of garments packed while accounting for occasions, weather, and laundry time. Possible measures include the number of items required and the number of days with at least one usable outfit.

**Garment care and lifecycle.** Another direction is to track washing, repairs, and periods of temporary unavailability. The system would need to distinguish temporary unavailability from removal from ownership and assess whether fewer recommendations prove unusable in practice.

**Long-term impact.** A voluntary study across several seasons could examine the relationship between decisions to add garments and subsequent wardrobe use. The study design would require separate consent, data minimization principles, and aggregate indicators. Retention of personally identifiable data must not be extended solely to support long-term comparisons.

<a id="sec-6"></a>

# Chapter 6. References

<a id="ref-1"></a>

\[1\] CapsuleAI Team, “Business Requirements Document,” internal CapsuleAI project documentation, `docs/01-business/BRD.md`.

<a id="ref-2"></a>

\[2\] CapsuleAI Team, “Product Requirements Document,” internal CapsuleAI project documentation, `docs/02-product/PRD.md`.

<a id="ref-3"></a>

\[3\] Acloset, “[Your AI-Powered Smart Closet](https://www.acloset.app/),” [Online]. Accessed Dec. 27, 2026.

<a id="ref-4"></a>

\[4\] Whering, “[Whering](https://whering.co.uk/),” [Online]. Accessed Dec. 27, 2026.

<a id="ref-5"></a>

\[5\] Stylebook, “[Stylebook Features](https://www.stylebookapp.com/features.html),” [Online]. Accessed Dec. 27, 2026.

<a id="ref-6"></a>

\[6\] CapsuleAI Team, “Use Case Diagram, UC-001 through UC-031 Specifications, and Activity Diagrams,” internal CapsuleAI project documentation, `docs/03-requirements/use-cases/`, `docs/03-requirements/activity-diagrams/`.

<a id="ref-7"></a>

\[7\] CapsuleAI Team, “Software Requirements Specification,” internal CapsuleAI project documentation, `docs/03-requirements/SRS.md`.

<a id="ref-8"></a>

\[8\] CapsuleAI Team, “Image to Properties Extraction,” internal CapsuleAI project documentation, `Initial files/Image to Properties Extraction.md`.

<a id="ref-9"></a>

\[9\] CapsuleAI Team, “Business Rules and Controlled Vocabularies,” internal CapsuleAI project documentation, `docs/03-requirements/business-rules.md`, `docs/03-requirements/vocabularies/`.

<a id="ref-10"></a>

\[10\] CapsuleAI Team, “Architecturally Significant Requirements and Quality Attribute Analysis,” internal CapsuleAI project documentation, `docs/04-architecture/ASR.md`, `docs/04-architecture/quality-attribute-analysis.md`.

<a id="ref-11"></a>

\[11\] CapsuleAI Team, “Dependency Configuration and Application Source Code,” internal CapsuleAI project documentation, `backend/pom.xml`, `backend/src/main/`, `DA2-FE/package.json`, `DA2-FE/src/`.

<a id="ref-12"></a>

\[12\] Spring, “[Spring Boot Reference Documentation](https://docs.spring.io/spring-boot/reference/),” [Online]. Accessed Dec. 27, 2026.

<a id="ref-13"></a>

\[13\] Spring, “[OAuth 2.0 Resource Server JWT, Spring Security Reference](https://docs.spring.io/spring-security/reference/servlet/oauth2/resource-server/jwt.html),” [Online]. Accessed Dec. 27, 2026.

<a id="ref-14"></a>

\[14\] Spring, “[Using the JDBC Core Classes to Control Basic JDBC Processing and Error Handling](https://docs.spring.io/spring-framework/reference/data-access/jdbc/core.html),” [Online]. Accessed Dec. 27, 2026.

<a id="ref-15"></a>

\[15\] PostgreSQL Global Development Group, “[Transaction Isolation, PostgreSQL 17 Documentation](https://www.postgresql.org/docs/17/transaction-iso.html),” [Online]. Accessed Dec. 27, 2026.

<a id="ref-16"></a>

\[16\] Redgate, “[Versioned migrations, Flyway](https://documentation.red-gate.com/flyway/flyway-concepts/migrations/versioned-migrations),” [Online]. Accessed Dec. 27, 2026.

<a id="ref-17"></a>

\[17\] Amazon Web Services, “[Blocking public access to your Amazon S3 storage](https://docs.aws.amazon.com/AmazonS3/latest/userguide/access-control-block-public-access.html),” [Online]. Accessed Dec. 27, 2026.

<a id="ref-18"></a>

\[18\] J. Klensin, “[Simple Mail Transfer Protocol, RFC 5321, 2008](https://www.rfc-editor.org/rfc/rfc5321),” [Online]. Accessed Dec. 27, 2026.

<a id="ref-19"></a>

\[19\] Open-Meteo, “[Weather Forecast API](https://open-meteo.com/en/docs),” [Online]. Accessed Dec. 27, 2026.

<a id="ref-20"></a>

\[20\] OpenAPI Initiative, “[OpenAPI Specification v3.1.0, 2021](https://spec.openapis.org/oas/v3.1.0.html),” [Online]. Accessed Dec. 27, 2026.

<a id="ref-21"></a>

\[21\] React Native, “[Core Components and Native Components](https://reactnative.dev/docs/intro-react-native-components),” [Online]. Accessed Dec. 27, 2026.

<a id="ref-22"></a>

\[22\] Expo, “[Introduction to Expo Router](https://docs.expo.dev/router/introduction/),” [Online]. Accessed Dec. 27, 2026.

<a id="ref-23"></a>

\[23\] TanStack, “[Query Invalidation, TanStack Query](https://tanstack.com/query/latest/docs/framework/react/guides/query-invalidation),” [Online]. Accessed Dec. 27, 2026.

<a id="ref-24"></a>

\[24\] GitHub, “[Publishing Docker images](https://docs.github.com/en/actions/tutorials/publish-packages/publish-docker-images),” [Online]. Accessed Dec. 27, 2026.

<a id="ref-25"></a>

\[25\] CapsuleAI Team, “Architecture Design Document and Architecture Views,” internal CapsuleAI project documentation, `docs/04-architecture/ADD.md`, `docs/04-architecture/views/`.

<a id="ref-26"></a>

\[26\] CapsuleAI Team, “Architecture Decision Analysis,” internal CapsuleAI project documentation, `docs/04-architecture/architecture-decision-analysis.md`.

<a id="ref-27"></a>

\[27\] CapsuleAI Team, “Selected Architecture Decisions,” internal CapsuleAI project documentation, `docs/04-architecture/selected-architecture-decisions.md`.

<a id="ref-28"></a>

\[28\] CapsuleAI Team, “CapsuleAI OpenAPI Contract, version 0.17.0,” internal CapsuleAI project documentation, `docs/05-api/openapi.yaml`.

<a id="ref-29"></a>

\[29\] CapsuleAI Team, “Flyway Scripts V1–V15,” internal CapsuleAI project documentation, `backend/src/main/resources/db/migration/`.

<a id="ref-30"></a>

\[30\] CapsuleAI Team, “Mobile Application Design, Interface Components, and Navigation,” internal CapsuleAI project documentation, `DA2-FE/DESIGN.md`, `DA2-FE/design/final-v2.pen`, `DA2-FE/design/garments/`, `DA2-FE/src/app/`, `DA2-FE/src/features/`.

<a id="ref-31"></a>

\[31\] CapsuleAI Team, “Server Packaging, Verification, and Distribution Configuration,” internal CapsuleAI project documentation, `.github/workflows/backend-ci.yml`, `backend/Dockerfile`, `ops/ci/container-smoke-test.sh`.

<a id="ref-32"></a>

\[32\] CapsuleAI Team, “Test Strategy and Test Code,” internal CapsuleAI project documentation, `docs/07-testing/test-strategy.md`, `backend/src/test/`, `DA2-FE/src/`.
