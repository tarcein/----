# AGENTS.md

## 프로젝트 목적

이 프로젝트는 간단한 운동 기록 서비스 구현을 위한 Mini Project다.

현재 목표는 다음 두 기능이다.

1. 운동 기록 등록
2. 운동 기록 목록 조회

요청되지 않은 기능을 미리 구현하거나 구조를 과도하게 확장하지 않는다.

## 프로젝트 구조

- `front/`: Frontend 프로젝트
- `back/`: Backend 프로젝트

Frontend와 Backend는 각각 독립적으로 실행할 수 있어야 한다.

## Frontend 기술

- React
- Vite
- JavaScript
- npm

Frontend는 Backend의 REST API를 호출해 데이터를 등록하고 조회한다.

별도 상태 관리, 라우팅, HTTP 클라이언트 라이브러리는 실제로 필요해질 때만 추가한다. 기본 API 호출은 우선 브라우저의 `fetch`를 사용한다.

## Backend 기술

- Java 21
- Spring Boot
- Gradle
- Oracle Database 21c

JPA와 Oracle 드라이버는 데이터베이스 연동을 구현하는 시점에만 추가한다.

## Backend 기본 구조

기본 Java 패키지는 다음과 같다.

```text
com.example.workout
├─ WorkoutApplication.java
└─ workout/
   ├─ Workout.java
   ├─ WorkoutRepository.java
   └─ WorkoutController.java
```

각 파일의 역할은 다음과 같다.

- `WorkoutApplication`: Spring Boot 애플리케이션 실행
- `Workout`: 운동 기록 엔티티
- `WorkoutRepository`: 운동 기록 저장 및 조회
- `WorkoutController`: REST API 요청 처리

현재 기능이 단순하므로 별도의 `Service`, `DTO`, 공통 응답 객체, 예외 처리 계층을 미리 만들지 않는다. 비즈니스 규칙이 복잡해질 때 필요한 계층만 추가한다.

## REST API

Frontend와 Backend 간 통신에는 JSON 기반 REST API를 사용한다.

예정된 API는 다음과 같다.

- `POST /api/workouts`: 운동 기록 등록
- `GET /api/workouts`: 운동 기록 목록 조회

API 경로와 HTTP 메서드는 일관되게 사용한다. 새로운 API를 추가할 때는 기존 규칙을 먼저 확인한다.

## 의존성 관리

불필요한 Library를 추가하지 않는다.

새 Library를 추가하기 전에 다음 사항을 확인한다.

1. 표준 기능이나 현재 설치된 Library로 해결할 수 있는가?
2. 프로젝트의 현재 기능에 실제로 필요한가?
3. 직접 작성하는 것보다 유지보수 비용이 낮은가?

Library를 추가했다면 작업 결과에 이름과 추가 이유를 설명한다.

## Secret 관리

데이터베이스 비밀번호, API Key, Token 등의 Secret을 코드나 Git 추적 파일에 직접 작성하지 않는다.

Secret은 환경 변수 또는 Git에서 제외된 로컬 설정 파일로 관리한다.

예시:

```yaml
spring:
  datasource:
    url: ${DB_URL}
    username: ${DB_USERNAME}
    password: ${DB_PASSWORD}
```

실제 Secret 값을 예제 파일, 테스트 코드, 로그 또는 문서에 남기지 않는다.

## 기존 파일 보호

기존 파일을 대량으로 삭제하거나 덮어쓰지 않는다.

삭제가 필요한 경우 다음 순서로 진행한다.

1. 삭제 대상과 영향 범위를 확인한다.
2. 삭제 이유를 사용자에게 설명한다.
3. 큰 삭제는 사용자 확인 후 진행한다.

현재 작업과 관련 없는 기존 변경 사항은 수정하거나 되돌리지 않는다.

## 변경 전 계획

여러 파일, 프로젝트 구조, 데이터베이스 스키마, API 규격 또는 의존성에 영향을 주는 큰 변경은 구현 전에 계획을 먼저 설명한다.

작은 변경은 바로 진행할 수 있지만, 작업 범위를 불필요하게 넓히지 않는다.

## Build 및 테스트

구현 후 변경 범위에 맞는 Build 또는 테스트를 실행한다.

Frontend:

```powershell
cd front
npm run build
```

Backend:

```powershell
cd back
.\gradlew.bat build
```

테스트가 존재한다면 관련 테스트도 실행한다. 실행하지 못했거나 실패했다면 해당 사실과 오류 내용을 숨기지 않고 설명한다.

## 작업 완료 보고

작업 마지막에는 다음 내용을 설명한다.

- 구현하거나 변경한 내용
- 변경한 파일
- 추가하거나 제거한 Library
- 실행한 Build 또는 테스트와 결과
- 남아 있는 오류나 확인이 필요한 사항

요청하지 않은 기능이나 구조는 추가하지 않는다.
