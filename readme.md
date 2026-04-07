project/
├── build.gradle
├── settings.gradle
└── src/main/
├── java/com/example/app/
│   ├── AppApplication.java
│   ├── config/
│   │   └── SecurityConfig.java
│   ├── security/
│   │   ├── CustomUserDetails.java
│   │   ├── CustomUserDetailsService.java
│   │   ├── jwt/
│   │   │   ├── JwtProvider.java       // 토큰 생성/검증
│   │   │   └── JwtProperties.java     // yml 바인딩
│   │   ├── filter/
│   │   │   └── JwtAuthenticationFilter.java
│   │   └── handler/
│   │       ├── JwtAuthenticationEntryPoint.java  // 401
│   │       └── JwtAccessDeniedHandler.java       // 403
│   ├── domain/
│   │   ├── member/  Member, MemberRole
│   │   └── board/   Board
│   ├── dto/
│   │   ├── request/  AuthRequest, BoardRequest
│   │   └── response/ TokenResponse, MemberResponse, BoardResponse
│   ├── mapper/       MemberMapper, BoardMapper
│   ├── service/      AuthService, MemberService, BoardService
│   ├── controller/   AuthController, MemberController, BoardController
│   └── common/
│       ├── response/ ApiResponse, PageResponse
│       ├── exception/ CustomException, ErrorCode, GlobalExceptionHandler
│       └── util/     SecurityUtil
└── resources/
├── application.yml
├── schema.sql         // Oracle DDL 스크립트
└── mapper/
├── MemberMapper.xml
└── BoardMapper.xml