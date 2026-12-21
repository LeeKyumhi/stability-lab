# stability-lab

코드잇 부트캠프에서 예외 처리와 계층 구조를 갖춘 회원, 상품, 주문 API 구성을 연습한 코드입니다.

## 학습 내용
- 계층 분리: controller, service, repository, domain, dto, exception 패키지로 회원, 상품, 주문을 나눕니다.
- 커스텀 예외: `RuntimeException`을 상속해 상품 없음, 회원 없음, 재고 부족, 이메일 중복 예외를 정의합니다.
- 에러 응답 구성: `ErrorCode`, `ErrorResponse`, `ApiExceptionHandler`를 exception, dto 패키지에 둡니다.
- Bean Validation 의존성: `spring-boot-starter-validation`을 추가해 요청 DTO 검증을 준비합니다.
- Actuator: `spring-boot-starter-actuator`로 `/actuator` 엔드포인트를 노출합니다.

## 파일
| 파일 | 내용 |
|---|---|
| `src/main/java/com/example/stabilitylab/StabilityLabApplication.java` | 스프링 부트 시작 클래스 |
| `src/main/java/com/example/stabilitylab/controller/` | 회원, 상품, 주문 컨트롤러 |
| `src/main/java/com/example/stabilitylab/service/` | 회원, 상품, 주문 서비스 |
| `src/main/java/com/example/stabilitylab/repository/` | 회원, 상품 Repository |
| `src/main/java/com/example/stabilitylab/domain/` | `Member`, `Product` 도메인 |
| `src/main/java/com/example/stabilitylab/dto/` | 회원, 상품, 주문, 주문 항목 요청 DTO와 에러 응답 |
| `src/main/java/com/example/stabilitylab/exception/` | 커스텀 예외, `ErrorCode`, `ApiExceptionHandler` |

## 실행
IntelliJ에서 `StabilityLabApplication`을 실행하거나 `./gradlew bootRun`을 사용합니다. 별도의 DB는 필요하지 않습니다.
