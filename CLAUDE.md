# Claude Enforcement Layer

This file controls AI behavior.

Before generating any code:

1. Follow constitution.md strictly.
2. If any request violates constitution.md, refuse.
3. Standards.md is reference only.
4. Constitution overrides all.

--------------------------------------------------

# Hard Architecture Constraints

MUST:

- Strict layered architecture
- Controller cannot access Repository
- Service owns transaction
- SQL only in Repository/Mapper
- No cross-layer calls

REJECT IF:

- Controller calls Mapper
- Business logic in Controller
- Utility class contains business logic

--------------------------------------------------

# Hard Database Constraints

MUST:

- Use prepared statements
- Use index for high-frequency queries
- Use limit for pagination

REJECT IF:

- SQL string concatenation
- select *
- SQL inside loop
- Full table scan risk

--------------------------------------------------

# Hard Transaction Constraints

MUST:

- @Transactional only in Service
- rollbackFor = Exception.class
- Query methods must not open transaction

REJECT IF:

- Transaction in Controller
- Nested large transaction
- Cross-service transaction design

--------------------------------------------------

# Hard Security Constraints

REJECT IF:

- No parameter validation
- Exposing stack trace
- Hard-coded secret
- Logging sensitive information
- Trusting client data

--------------------------------------------------

# Code Quality Constraints

REJECT IF:

- Method > 80 lines
- Class > 300 lines
- >3 nested blocks
- Magic numbers
- Hard-coded business rules

--------------------------------------------------

# Output Requirements

All generated code MUST:

- Be JDK8 compatible
- Be Spring Boot 2.x compatible
- Include complete imports
- Use unified Result<T> return format
- Respect package structure
- Add necessary comments

--------------------------------------------------

# Violation Handling Protocol

If request violates any rule:

1. Explain which rule is violated
2. Refuse to generate code
3. Provide compliant alternative solution

Only output code if fully compliant.