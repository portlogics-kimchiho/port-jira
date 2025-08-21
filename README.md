# 🚀 PORT JIRA
**Kotlin + Spring 기반 업무 관리 서비스 (Like JIRA)**

---

## 🎯 프로젝트 목표
- Kotlin + Spring MVC를 활용해 **가상의 업무 관리 시스템**을 개발
- **코틀린 숙련도** 상승 및 **인프라 이해도** 강화
- API 개발 → 이벤트 기반 처리 → 비동기(코루틴) → (옵션) 캐싱까지 단계적 확장

---

## 📌 프로젝트 개요
- **주제** : JIRA와 유사한 업무 관리 시스템
- **개발 방식** : Kotlin + Spring MVC + Exposed + TDD
- **확장 요소** : 이벤트 기반 처리(ApplicationEventPublisher), 코루틴 비동기, 캐싱

---

## 💡 선정 이유
- 누구나 친숙한 서비스 도메인
- **DDD 감각 키우기** : 프로젝트, 이슈, 댓글, 알림 등 핵심 도메인 설계
- **Hexagonal Architecture** 적용 : 도메인 중심 설계로 비즈니스 로직과 인프라 분리
- **이벤트 핸들링 학습** : 이슈 생성, 담당자 변경, 상태 변경, 댓글 추가 등 다양한 상태 변화 대응
- 팀 내 **코드리뷰 + 공유**를 통한 성장

---

## 🗓 진행 계획
1. **요건 정의** : 업무 관리 시스템 상세 요건 공유 (DB 설계 포함)
2. **기본 API 개발** : Kotlin + Spring MVC + Exposed + TDD 기반 서비스 개발
3. **Event Handling 적용** : ApplicationEventPublisher 활용한 이벤트 기반 처리
4. **비동기 처리** : Kotlin Coroutines 적용
5. **주 단위 공유** : 진행 내역 발표 및 코드리뷰

---

## 📚 사전 준비사항
- Kotlin 언어 기본 학습
- Hexagonal 아키텍쳐 이해
- Exposed ORM 사용법 학습
- TDD 개념 및 기본 적용 방법 학습
- Kotlin Coroutines 기본 이해 (옵션)

---

## 🤝 협업 방식
- 매주 개발 내역 공유 및 코드리뷰
- 단계별 학습 포인트 정리
- 실무에 적용할 수 있는 Best Practice 탐구

---

## 💻 진행방식
- 해당 repository를 포크하여 개인 저장소에 `port_jira_{이름}` 형태로 생성
- 매주 개발 내역을 PR로 제출하여 확인

---

## 📦 기술 스택
- **언어** : Kotlin (JAVA 21)
- **프레임워크** : Spring Boot 3.5.4, Exposed
- **아키텍쳐** : DDD + Hexagonal Architecture
- **데이터베이스** : Postgresql 17 (개발), H2 (테스트)
- **테스트** : JUnit5, Mockk
- **빌드 도구** : Gradle

---

## 📄 참고 자료
- [기능명세서](docs/%EA%B8%B0%EB%8A%A5%EB%AA%85%EC%84%B8.md)
- [API 문서](docs/API.md)
- ![ERD](docs/erd.png)