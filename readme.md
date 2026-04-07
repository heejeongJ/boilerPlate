## 프로젝트 구조

```text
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
    │   │   │   ├── JwtProvider.java
    │   │   │   └── JwtProperties.java
    │   │   ├── filter/
    │   │   │   └── JwtAuthenticationFilter.java
    │   │   └── handler/
    │   │       ├── JwtAuthenticationEntryPoint.java
    │   │       └── JwtAccessDeniedHandler.java
    │   ├── domain/
    │   │   ├── member/
    │   │   └── board/
    │   ├── dto/
    │   │   ├── request/
    │   │   └── response/
    │   ├── mapper/
    │   ├── service/
    │   ├── controller/
    │   └── common/
    │       ├── response/
    │       ├── exception/
    │       └── util/
    └── resources/
        ├── application.yml
        ├── schema.sql
        └── mapper/
            ├── MemberMapper.xml
            └── BoardMapper.xml
