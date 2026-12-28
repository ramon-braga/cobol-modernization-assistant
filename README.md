# COBOL Modernization Assistant

Personal project (work in progress). It takes a COBOL snippet, explains the business rule and suggests the Java equivalent, using a local language model.

**Stack:** Java 25, Spring Boot 4.2, Spring AI 2.1, Ollama, Vue 3.

## How to run

Requirements: JDK 25, Maven, Node 22 and [Ollama](https://ollama.com).

1. Download the model: `ollama pull qwen2.5-coder:7b`
2. Backend: `cd backend && mvn spring-boot:run`
3. Frontend, in another terminal: `cd frontend && npm install && npm run dev`
4. Open the address shown by Vite and paste the contents of `examples/discount.cbl`.

If your computer cannot handle the model, use a smaller one (e.g. `qwen2.5-coder:3b`) and update `application.yml`.

## Limitations

- The model's answer may be wrong and needs human review.
- No support for copybooks or large programs (12,000 character limit).
- Use sample code only, never client or company code.
- Percentages in the explanation may be wrong, so always check them.

## Next steps

- [ ] Automated tests
- [ ] Compare the output of the suggested Java with the COBOL output
- [ ] Copybook support
- [ ] Analysis history
