# Deliverables

- **SPEC.md:** [SPEC.md](./SPEC.md)
- **AGENTS.md:** [AGENTS.md](./AGENTS.md)
- **Spring Boot source code:** [src/main/java/com/springbootapp/](./src/main/java/com/springbootapp/)
  - Application entry point: [Main.java](./src/main/java/com/springbootapp/Main.java)
  - Student model: [Student.java](./src/main/java/com/springbootapp/model/Student.java)
  - Repository: [StudentRepository.java](./src/main/java/com/springbootapp/repository/StudentRepository.java)
  - Service: [StudentService.java](./src/main/java/com/springbootapp/service/StudentService.java)
  - Controller: [StudentController.java](./src/main/java/com/springbootapp/controller/StudentController.java)
- **Integration test class:** [StudentIntegrationTest.java](./src/test/java/com/springbootapp/StudentIntegrationTest.java)
- **Screenshot of successful test execution:** [Terminal Test Results.png](<./Terminal Test Results.png>)

## How Copilot Used the Instruction Files

Copilot used [SPEC.md](./SPEC.md) as the source for the student fields, API endpoints, validation rules, duplicate-email behavior, and expected HTTP statuses. It used [AGENTS.md](./AGENTS.md) to follow the simple controller-service-repository structure with in-memory `ArrayList` storage, and to guide the integration tests toward rule coverage, boundary checks, and verifying storage after rejected requests.
