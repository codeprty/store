package com.example.store;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.ResultActions;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@SpringBootTest
@AutoConfigureMockMvc
class StoreApplicationTests {

    @Autowired
    private MockMvc mockMvc;

    @Test
    void addsAndListsStore() throws Exception {
        addStore("""
                {"name":"emart Central","phone_number":"082-123456","localities":["Downtown"]}
                """).andExpect(status().isCreated());

        mockMvc.perform(get("/stores"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.length()").value(1))
                .andExpect(jsonPath("$[0].phone_number").value("082-123456"));
    }

    @Test
    void rejectsBlankName() throws Exception {
        addStore("""
                {"name":"","phone_number":"082-123456","localities":["Downtown"]}
                """).andExpect(status().isBadRequest());
    }

    @Test
    void rejectsMissingLocalities() throws Exception {
        addStore("""
                {"name":"emart North","phone_number":"082-654321"}
                """).andExpect(status().isBadRequest());
    }

    // Sends a POST /stores request with the given JSON body.
    private ResultActions addStore(String json) throws Exception {
        return mockMvc.perform(post("/stores")
                .contentType(MediaType.APPLICATION_JSON)
                .content(json));
    }
}