# AGENTS.md — TaskFlow (todo-list)

## Stack
Spring Boot 4.1 + Java 21 + Thymeleaf + HTMX + Tailwind CDN + H2.

## Package
`com.projects.todo_list` — base package for all Java classes.

## SB4 modularization
- `spring-boot-starter-webmvc` (not `web`)
- `spring-boot-h2console` (separate from H2 driver)
- `spring-boot-starter-data-jpa-test`
- `spring-boot-starter-webmvc-test`

**Verify before assuming** — all exist on Maven Central.

## Commands
```bash
./mvnw spring-boot:run                    # dev (H2 mem)
./mvnw test                                # 8 tests
./mvnw compile                             # compile only
./mvnw package -DskipTests                 # build jar
java -jar target/todo-list-0.0.1-SNAPSHOT.jar --spring.profiles.active=prod
```

## Profiles
| Profile | Database | Activation |
|---|---|---|
| `dev` (default) | `jdbc:h2:mem:testdb` | none |
| `prod` | `jdbc:h2:file:./data/todolist` | `--spring.profiles.active=prod` |

## Architecture
- `RootController` — `GET /` → `redirect:/html/` (avoids WelcomePageHandlerMapping bypass)
- `TodoHTMLController` (`/html`) — HTMX endpoints, Thymeleaf fragments
- `TodoRESTController` (`/api/todos`) — JSON API, `@Valid CreateTodoRequest`
- `listWithStats` fragment includes OOB swap for `#stats-panel`
- `spring.jpa.open-in-view=false` (no lazy relationships, safe)
- `@Transactional(readOnly=true)` on reads, `@Transactional` on writes

## Frontend
- Tailwind Play CDN (JIT) — no build step
- `components.css` — plain CSS + custom properties (`:root`/`.dark`), no `@apply`
- Lucide: re-created on `htmx:afterSwap`
- HTMX swaps use `outerHTML`
- Dark mode: `.dark` on `<html>`, `localStorage`, fallback `prefers-color-scheme`

## Templates
- `fragments/todo-list.html` — `list(todos)`, `listWithStats(todos, stats)`, `descriptionPreview(draft, rendered)`
- `fragments/stats.html` — `statsPanel(stats, oob)`

## Decision rules
1. **Verify before assuming** — search web/docs/ask before claiming something doesn't exist
2. **YAGNI** — don't add what isn't needed
3. **Leverage framework** — stdlib/Spring/browser APIs first
4. **Minimum change** — prefer one-line fixes over new abstractions
5. **CSS changes** — put shared classes in `components.css`, theme vars in `:root`/`.dark`
6. **Never skip** — validation, error handling, accessibility, security
7. **State Management** Prefer have states in the server side, not in user interface.

