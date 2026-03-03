---
description: Generate JavaDoc comments for a specified Java class and its key methods
argument-hint: [full_class_name]
---

# Generate Java Comments Command

When invoked:

/generate-comment <ClassName>

You must:

1. Locate the specified class in the repository.
2. Add JavaDoc comments to:
   - The class
   - All public methods
   - All protected methods
   - Important private business methods
3. Do NOT modify any logic.
4. Do NOT refactor.
5. Preserve formatting and annotations.
6. Maintain Java 8 compatibility.

---

## Comment Rules

Use standard JavaDoc format:

### Class Template

/**
 * <ClassName> - Brief responsibility description.
 *
 * High-level explanation of its role in the system.
 *
 * @author
 * @since 1.0
 */

### Method Template

/**
 * One-line summary of method responsibility.
 *
 * Detailed explanation if method contains complex logic.
 *
 * @param paramName description
 * @return description (if not void)
 * @throws ExceptionType description (if declared)
 */

---

## Scope Restrictions

Do NOT generate comments for:

- DTO classes with only getters/setters
- Simple POJOs without business logic
- Test classes

---

## Output Rules

- Return the full updated class code.
- Do not include explanation text unless errors occur.
- If class not found, respond:
  "Specified class not found."

- If class already fully documented:
  "Class already sufficiently documented."