# futsal-club

Futsal club management system — scheduling, stats, and retrospectives

## 구조

이 저장소는 백엔드와 프론트엔드를 함께 관리하는 모노레포입니다.

- `backend/`: Spring Boot 3, Java 17, Spring Data JPA 기반 API 서버
- `frontend/`: Vue 3 + TypeScript 기반 웹 클라이언트

## MVP 설계 원칙

- `MatchClass`는 반복 일정 템플릿, `Match`는 실제 경기 인스턴스입니다.
- `MatchParticipant`는 득점 수와 골키퍼 여부를 자체 속성으로 갖는 독립 엔티티입니다.
- 모든 JPA `@ManyToOne` 관계는 `FetchType.LAZY`를 명시합니다.
- enum 필드는 `EnumType.STRING`으로 저장합니다.
- 통산 득점 같은 집계 값은 저장하지 않고 조회 시점에 계산합니다.
- 경기 회고 코멘트는 `MatchComment`로 관리하며, 한 회원이 같은 경기에 여러 코멘트를 작성할 수 있습니다.
- MVP 투표 기능은 스코프에서 제외합니다.

## 로컬 실행

```bash
gradle :backend:bootRun
```

```bash
cd frontend
npm install
npm run dev
```
