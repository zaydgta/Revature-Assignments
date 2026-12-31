package com.revature.springbootapp;

import com.revature.springbootapp.repository.StudentRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.web.context.WebApplicationContext;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.setup.MockMvcBuilders;

import static org.junit.jupiter.api.Assertions.assertNotEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.delete;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.content;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@SpringBootTest
class StudentIntegrationTest {

    private MockMvc mockMvc;

    @Autowired
    private WebApplicationContext webApplicationContext;

    @Autowired
    private StudentRepository studentRepository;

    @BeforeEach
    void clearStudents() {
        mockMvc = MockMvcBuilders.webAppContextSetup(webApplicationContext).build();
        studentRepository.findAll().forEach(student -> studentRepository.deleteById(student.getId()));
    }

    @Test
    @DisplayName("RULE-001: Accept student names at minimum and maximum lengths and reject values outside them")
    void validatesStudentNameLengthAndPreservesStorageWhenRejected() throws Exception {
        String minimumName = "Ava";
        String maximumName = "ABCDEFGHIJKLMNOPQRSTUVWXYZ1234";
        addStudent(minimumName, 18, "minimum@example.com");
        addStudent(maximumName, 60, "maximum@example.com");

        assertRejectedCreateUnchanged("{\"name\":\"AB\",\"age\":18,\"email\":\"short@example.com\"}", 400);
        assertRejectedCreateUnchanged("{\"name\":\"ABCDEFGHIJKLMNOPQRSTUVWXYZ12345\",\"age\":18,\"email\":\"long@example.com\"}", 400);
        assertRejectedCreateUnchanged("{\"name\":null,\"age\":18,\"email\":\"missing-name@example.com\"}", 400);
    }

    @Test
    @DisplayName("RULE-002: Accept ages 18 and 60 and reject ages immediately outside the range")
    void validatesAgeBoundariesAndPreservesStorageWhenRejected() throws Exception {
        addStudent("Young Adult", 18, "age-min@example.com");
        addStudent("Older Adult", 60, "age-max@example.com");

        assertRejectedCreateUnchanged("{\"name\":\"Underage\",\"age\":17,\"email\":\"age-low@example.com\"}", 400);
        assertRejectedCreateUnchanged("{\"name\":\"Overage\",\"age\":61,\"email\":\"age-high@example.com\"}", 400);
        assertRejectedCreateUnchanged("{\"name\":\"No Age\",\"email\":\"age-missing@example.com\"}", 400);
    }

    @Test
    @DisplayName("RULE-003: Require a valid student email and preserve storage for invalid email requests")
    void validatesEmailAndPreservesStorageWhenRejected() throws Exception {
        addStudent("Valid Student", 30, "valid@example.com");

        assertRejectedCreateUnchanged("{\"name\":\"Invalid Email\",\"age\":30,\"email\":\"not-an-email\"}", 400);
        assertRejectedCreateUnchanged("{\"name\":\"Missing Email\",\"age\":30}", 400);
        assertRejectedCreateUnchanged("{\"name\":\"Null Email\",\"age\":30,\"email\":null}", 400);
    }

    @Test
    @DisplayName("RULE-004: Reject duplicate email addresses without changing stored students")
    void rejectsCaseInsensitiveDuplicateEmailWithoutChangingStorage() throws Exception {
        addStudent("First Student", 25, "Student@example.com");

        assertRejectedCreateUnchanged("{\"name\":\"Second Student\",\"age\":26,\"email\":\"student@EXAMPLE.com\"}", 409);
    }

    @Test
    @DisplayName("RULE-005: Generate a unique ID for each successfully created student")
    void generatesUniqueStudentIds() throws Exception {
        long firstId = addStudent("First Student", 20, "first@example.com");
        long secondId = addStudent("Second Student", 21, "second@example.com");

        assertNotEquals(firstId, secondId);
        assertNotNull(studentRepository.findById(firstId).orElse(null));
        assertNotNull(studentRepository.findById(secondId).orElse(null));
    }

    @Test
    @DisplayName("RULE-006: Return 404 when a student ID does not exist for GET or DELETE")
    void returnsNotFoundForMissingStudentAndPreservesStorage() throws Exception {
        addStudent("Existing Student", 25, "existing@example.com");
        String before = allStudentsJson();

        mockMvc.perform(get("/students/{id}", Long.MAX_VALUE))
                .andExpect(status().isNotFound());
        mockMvc.perform(delete("/students/{id}", Long.MAX_VALUE))
                .andExpect(status().isNotFound());

        mockMvc.perform(get("/students"))
                .andExpect(status().isOk())
                .andExpect(content().json(before));
    }

    @Test
    @DisplayName("RULE-007: Rejected requests leave existing student records unchanged")
    void rejectedCreateRequestsDoNotChangeExistingRecords() throws Exception {
        addStudent("Stored Student", 32, "stored@example.com");
        String before = allStudentsJson();

        assertRejectedCreateUnchanged("{\"name\":\"Bad\",\"age\":17,\"email\":\"bad-age@example.com\"}", 400);
        assertRejectedCreateUnchanged("{\"name\":\"Duplicate Student\",\"age\":32,\"email\":\"STORED@example.com\"}", 409);

        mockMvc.perform(get("/students"))
                .andExpect(status().isOk())
                .andExpect(content().json(before));
    }

    @Test
    @DisplayName("RULE-005: Create and retrieve students and list all students")
    void createsRetrievesAndListsStudents() throws Exception {
        long id = addStudent("Listed Student", 28, "listed@example.com");

        mockMvc.perform(get("/students/{id}", id))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id").value(id))
                .andExpect(jsonPath("$.name").value("Listed Student"))
                .andExpect(jsonPath("$.age").value(28))
                .andExpect(jsonPath("$.email").value("listed@example.com"));

        mockMvc.perform(get("/students"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$[0].id").value(id));
    }

    @Test
    @DisplayName("RULE-006: Delete an existing student and return 204")
    void deletesExistingStudent() throws Exception {
        long id = addStudent("To Delete", 24, "delete@example.com");

        mockMvc.perform(delete("/students/{id}", id))
                .andExpect(status().isNoContent());

        mockMvc.perform(get("/students"))
                .andExpect(status().isOk())
                .andExpect(content().json("[]"));
    }

    private long addStudent(String name, int age, String email) throws Exception {
        String response = mockMvc.perform(post("/students")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("{\"name\":\"" + name + "\",\"age\":" + age + ",\"email\":\"" + email + "\"}"))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.id").isNumber())
                .andReturn()
                .getResponse()
                .getContentAsString();

        return studentRepository.findAll().stream()
                .filter(student -> student.getEmail().equalsIgnoreCase(email))
                .map(student -> student.getId())
                .findFirst()
                .orElseThrow(() -> new AssertionError("Created student was not stored: " + response));
    }

    private void assertRejectedCreateUnchanged(String requestBody, int expectedStatus) throws Exception {
        String before = allStudentsJson();

        mockMvc.perform(post("/students")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(requestBody))
                .andExpect(status().is(expectedStatus));

        mockMvc.perform(get("/students"))
                .andExpect(status().isOk())
                .andExpect(content().json(before));
    }

    private String allStudentsJson() throws Exception {
        return mockMvc.perform(get("/students"))
                .andExpect(status().isOk())
                .andReturn()
                .getResponse()
                .getContentAsString();
    }
}
