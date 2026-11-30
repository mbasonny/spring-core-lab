# Contributing to Spring Core Lab

Thanks for your interest! New exercises, clearer explanations and bug fixes are all welcome.

## Workflow

1. **Fork** the repository and clone your fork.
2. Create a branch from `main` using one of these prefixes:
   - `feat/<short-name>` — a new exercise or feature (e.g. `feat/ioc-profiles`)
   - `fix/<short-name>` — a bug fix
   - `docs/<short-name>` — documentation only
   - `test/<short-name>`, `refactor/<short-name>`, `chore/<short-name>`
3. Commit using [Conventional Commits](https://www.conventionalcommits.org/):
   `feat(ioc): add @Profile exercise`, `fix(web): keep selected tab after run`, `docs: clarify dev mode`.
4. **Run the whole test suite before opening a pull request:**
   ```bash
   ./mvnw verify
   ```
5. Open a pull request against `main` describing *what* and *why*. CI must be green.

## Adding an exercise

1. Put the demo classes in the module that matches the concept (`lab-coupling`, `lab-ioc` or `lab-injection`).
2. Implement `com.sonnymba.springcorelab.core.LabExercise`:
   - `info()` — id, module/order, title, concept, takeaway, parameters, source files;
   - `execute(params, trace)` — build the context with `LabContexts.xml(...)` or `LabContexts.annotations(...)`
     inside a try-with-resources and record what happens in the `Trace`.
3. Register it as a `@Bean` in the module's `*LabModule` configuration class.
4. Add a unit test in the module (`ExerciseRunner` + AssertJ). The web smoke test runs every exercise automatically.

## Code style

- Java 11, 4-space indentation, no wildcard imports.
- Prefer constructor injection, programming to interfaces and small classes — this is what the lab teaches.
- Demo data must stay fictional.
