# PROJECT_BRIEF: English2CN Translator

## 1. Project Overview
This demo project builds an English → Chinese translator service. The goal is to produce a small, maintainable Java-based translator that demonstrates ingestion of English input, translation logic (local or LLM-backed), and presentation of Chinese output.

## 2. Concept / Product Description
A simple translation service and demo application that accepts English text and returns high-quality Chinese translations. The system will be built as a Java service with a minimal web UI for testing and demo. The project will focus on correctness, reproducibility, and a clear pipeline for model or rule-based translation.

## 3. Tech Stack
- Java (current project uses Spring Boot)  
- Build: Maven  
- Optional: external translation API or local LLM connector (configurable)  
- Test: JUnit / integration test harness  

## 4. Primary repo URL
- `https://github.com/MagicChenyiyi/english2cn-translator`

## 5. Team Roles
- Team lead / contact: Rock Chen — rock@test.com
- Suggested roles (adjust as needed):  
  - Producer (planning/triage)  
  - Backend engineer (Java service + API)  
  - Frontend engineer (small demo UI)  
  - QA engineer (tests, playthroughs)  
  - DevOps (CI, packaging)

## 6. Sprint Status
- Sprint 1 (planned): scaffold service, basic translate endpoint, sample UI, sample dataset, unit tests.  
- Progress: Not started.

## 7. Current State
- Initial codebase exists in the workspace (this repo).  
- No translator logic implemented yet for this demo; initial scaffolding and plan will be created in Sprint 1.

## 8. Security Rules
- No production secrets checked into source.  
- Any API keys or credentials must be stored in environment variables or a secure vault.  
- PII handling: Do not store user-provided content persistently unless explicitly cleared and approved.  

## 9. How to Run Locally
1. Install JDK (11+ recommended) and Maven.  
2. From project root (if the translator is added to `google-login-java` or a dedicated module), run:  
```bash
mvn -pl google-login-java -am spring-boot:run
```  
(Adjust module path if creating a new module `english2cn-service`.)  
3. Open the demo UI at `http://localhost:8080` (if UI provided).

## 10. How to Deploy
- Containerize with a simple Dockerfile and push to your registry.  
- CI/CD: GitHub Actions (or internal pipeline) to build, test, and publish image.

## 11. Cross-Chat Handoff Protocol
- Each agent/team must update `PROJECT_BRIEF.md` (sections 6-7) and `docs/sprint-N/progress.md` before closing a chat session.  
- Use short, deterministic handoff notes: what changed, what remains, blockers, and where to pick up.

## 12. Bug & Fix Tracking
- Use GitHub Issues as single source of truth for bugs and feature requests.  
- Reference issues in commits: `fix: message (Fixes #NN)`.

## 13. Multi-Repo / Clone Setup
For parallel workstreams (dev / qa / devops), use separate clones:
```bash
git clone <repo> english2cn-dev
git clone <repo> english2cn-qa
git clone <repo> english2cn-devops
```
Branch strategy: `main` / feature branches `feature/<name>`; prefer merge commits for history preservation.

## 17. GitHub Commit & PR Plan
- Initialize repository in `english2cn-translator/` and push to GitHub under `english2cn-translator`.
- Use a feature branch like `feature/sprint-1-scaffold`.
- Commit each logical change with a clear message, e.g. `feat: add translator skeleton and docs`.
- Open a Pull Request against `main` and request review.

## 14. Key Files Map
- `PROJECT_BRIEF.md` — this file (source of truth)  
- `docs/sprint-1/plan.md` — sprint plan  
- `docs/sprint-1/progress.md` — live progress tracker  
- `src/main/java/...` — Java service code  
- `src/test/java/...` — unit and integration tests  

## 15. Success Criteria (Sprint 1)
- A running Java service exposing `/translate` that accepts English text and returns Chinese text.  
- A small demo UI or CLI to exercise translations.  
- Unit tests for core translation path.  

## 16. Cross-Chat Handoff Example
- "Sprint 1: scaffold complete. Next: implement translator adapter (LLM vs API). Blocker: choice of translation backend. Assigned to Rock."

---

*Created by AI Team Orchestration helper. Update sections 6-7 as work progresses.*
