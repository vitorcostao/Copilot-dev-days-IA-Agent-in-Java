🌐 [Português (BR)](README.pt_BR.md) | [Español](README.es.md)

# Soc Ops

**A social bingo experience powered by GitHub Copilot Agent Mode.**
This Java workshop combines a playable Social Bingo app with guided exercises for building, designing, and exploring AI-driven agent workflows.

📌 **Why it exists**
- Teach how to use VS Code Copilot Agents in a real project
- Show how cloud agents, background agents, and custom workflows work together
- Deliver a modern Java + Spring Boot app with a fresh interactive UI

📚 **Start the workshop:** [workshop/GUIDE.md](workshop/GUIDE.md)

---

## 🚀 What you’ll build

- A playable Social Bingo web app for in-person mixers
- A dynamic board that turns theme prompts into bingo cards
- A quiz generation workflow driven by custom Copilot agents
- A multi-agent development process using TDD, design review, and cloud exploration

---

## 🌟 Highlights

- **Interactive learning experience** with step-by-step workshop content
- **Custom agents** in `.github/agents/` for specialized tasks like quiz creation and UI review
- **Cloud-friendly exploration** with prompts under `.github/prompts/`
- **Ready-to-run Java app** using Spring Boot and a self-contained Maven wrapper

---

## 🧭 Workshop roadmap

| Step | Focus |
|------|-------|
| [**00**](workshop/00-overview.md) | Overview & checklist |
| [**01**](workshop/01-setup.md) | Setup & context engineering |
| [**02**](workshop/02-design.md) | Design-first frontend |
| [**03**](workshop/03-quiz-master.md) | Custom Quiz Master |
| [**04**](workshop/04-multi-agent.md) | Multi-agent development |

> All training content is available offline in the `workshop/` folder.

---

## ⚡ Quick start

```bash
cd socops
./mvnw spring-boot:run
```

Then navigate to `http://localhost:8080`.

---

## 🛠️ Build & test

```bash
cd socops
./mvnw clean package
```

```bash
cd socops
./mvnw test
```

---

## 📦 Project structure

- `socops/src/main/java` — backend logic and REST controller
- `socops/src/main/resources/templates` — app UI template
- `socops/src/main/resources/static/css` — app styling
- `.github/agents/` — custom Copilot agent definitions
- `.github/prompts/` — reusable prompt templates for cloud agent workflows
- `workshop/` — guided training content and lab exercises

---

## 📣 Get started

Open the workshop guide and run the app locally. Then try a cloud agent or background agent to explore the codebase in parallel.

> Deploys automatically to GitHub Pages on push to `main`.
