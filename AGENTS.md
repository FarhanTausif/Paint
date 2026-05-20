# AGENTS — Guidance for AI coding agents

Purpose: brief, actionable instructions to help an AI agent be productive in this small Java UI project.

- **Language & layout:** Java sources live under `edu/cmu/hcii/paint/`. Key classes: [edu/cmu/hcii/paint/PaintWindow.java](edu/cmu/hcii/paint/PaintWindow.java), [edu/cmu/hcii/paint/PaintCanvas.java](edu/cmu/hcii/paint/PaintCanvas.java), [edu/cmu/hcii/paint/PaintObject.java](edu/cmu/hcii/paint/PaintObject.java), [edu/cmu/hcii/paint/Actions.java](edu/cmu/hcii/paint/Actions.java), [edu/cmu/hcii/paint/PaintObjectConstructor.java](edu/cmu/hcii/paint/PaintObjectConstructor.java), [edu/cmu/hcii/paint/PencilPaint.java](edu/cmu/hcii/paint/PencilPaint.java), [edu/cmu/hcii/paint/EraserPaint.java](edu/cmu/hcii/paint/EraserPaint.java).

- **Build / run:** There is no build system or runnable `main` class in the repository. Recommended quick compile at project root:

  ```bash
  mkdir -p out
  javac -d out $(find . -name "*.java")
  ```

  To run the UI you will need a `public static void main(String[] args)` runner that constructs a `PaintWindow` (for example `new PaintWindow(width,height)`). Add it under the same package and run with:

  ```bash
  java -cp out edu.cmu.hcii.paint.YourRunner
  ```

- **Agent behavior guidelines:**
  - Preserve package declarations and public APIs; this code is organized by package paths.
  - Do not add or rename packages without clear reason; prefer adding new classes (runner, tests, build files) instead.
  - If adding a build system, prefer Gradle or Maven and include a short README with commands.
  - Prefer minimal, well-scoped changes and include tests where applicable.

- **Testing & CI:** No tests are present. If adding tests, use JUnit and keep test sources under `src/test/java` (or equivalent) and add a build config.

- **Style & compatibility notes:** The codebase is small and uses plain Swing; target Java 8+ for compatibility.

- **Missing documentation:** There is no README or CONTRIBUTING file. Link to this file from a future README rather than duplicating content.

- **When you are unsure:** Open one of the UI classes (start with `PaintWindow.java` and `PaintCanvas.java`) to understand interactions before refactoring.

---

If you want, I can also add a `.github/copilot-instructions.md` with stricter rules for automated agents (e.g., tests required for changes).