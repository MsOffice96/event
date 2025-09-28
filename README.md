### 레이어드 아키텍처(Layered Architecture) 기반 패키지 구조
com.example.project

   ├─ config          # 설정 클래스 (보안, CORS, 데이터베이스 등)

   ├─ controller      # API 엔드포인트 (Web, REST)

   ├─ service         # 비즈니스 로직

   ├─ repository      # 데이터 접근 계층 (JPA, MyBatis, MongoDB 등)

   ├─ dto             # 데이터 전송 객체 (Request, Response)

   ├─ entity          # JPA 엔티티 클래스

   ├─ exception       # 사용자 정의 예외 및 처리 클래스

   ├─ util            # 공통 유틸리티 클래스

   ├─ scheduler       # 스케줄러 (예: @Scheduled)

   ├─ event           # 이벤트 리스너 및 이벤트 클래스 (예: Spring Event)

   └─ security        # 인증 및 권한 (예: JWT, OAuth)

### 도메인 중심(Domain-Driven Design, DDD) 패키지 구조
#### (Event-Driven, CQRS(Command and Query Responsibility Segregation), DDD(Domain-Driven Design))
com.example.project

├─ common          # 공통 설정 및 유틸리티

│   ├─ config      # 전역 설정 (보안, CORS, DB 설정 등)

│   ├─ dto         # 공통 DTO (페이징, 공통 응답 등)

│   ├─ exception   # 글로벌 예외 처리

│   └─ util        # 공통 유틸리티 클래스

├─ domain

│   ├─ user        # User 도메인 관련 모든 클래스

│   │   ├─ UserController.java

│   │   ├─ UserService.java

│   │   ├─ UserRepository.java

│   │   ├─ User.java           # Entity

│   │   ├─ UserRequestDto.java # DTO

│   │   ├─ UserResponseDto.java

│   │   ├─ UserMapper.java     # MapStruct 등 사용 시

│   │   ├─ UserValidator.java  # 검증 로직

│   │   └─ UserEventListener.java # 이벤트 리스너

│   └─ order       # Order 도메인 관련 클래스

│       ├─ OrderController.java

│       ├─ OrderService.java

│       ├─ OrderRepository.java

│       ├─ Order.java           # Entity

│       ├─ OrderDto.java        # DTO

│       ├─ OrderMapper.java

│       └─ OrderEventListener.java

├─ scheduler       # 전체 시스템 스케줄링

└─ security        # 인증 및 권한 (예: JWT, OAuth)

### architecture
>controller -> service -> event router -> EventPublisher (publish event) 
-> EventSubscriber(subscribe Thread or Virtual thread)

#### todo
>* event Outbox Table + Scheduler publish event system 