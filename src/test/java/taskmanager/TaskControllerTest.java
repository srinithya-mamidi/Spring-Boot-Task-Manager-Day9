package taskmanager;

import static org.mockito.Mockito.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

import java.util.List;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.webmvc.test.autoconfigure.WebMvcTest;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

@WebMvcTest(TaskController.class)
class TaskControllerTest {

    @Autowired
    private MockMvc mvc;

    @MockitoBean
    private TaskService service;

    @Test
    void getAllTasks() throws Exception {

        when(service.all()).thenReturn(
            List.of(new Task("Study Java", "TODO"))
        );

        mvc.perform(get("/api/tasks"))
            .andExpect(status().isOk())
            .andExpect(jsonPath("$[0].title")
                .value("Study Java"));
    }

    @Test
    void createTask() throws Exception {

        when(service.create(any(Task.class)))
            .thenReturn(new Task("Learn Spring", "TODO"));

        mvc.perform(post("/api/tasks")
                .contentType(MediaType.APPLICATION_JSON)
                .content("""
                    {
                        "title": "Learn Spring",
                        "status": "TODO"
                    }
                    """))
            .andExpect(status().isCreated())
            .andExpect(jsonPath("$.title")
                .value("Learn Spring"));
    }

    @Test
    void getTaskById() throws Exception {

        when(service.get(1L))
            .thenReturn(new Task("Practice", "TODO"));

        mvc.perform(get("/api/tasks/1"))
            .andExpect(status().isOk())
            .andExpect(jsonPath("$.title")
                .value("Practice"));
    }
}