package taskmanager;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

class TaskTest {

    @Test
    void createsTask() {

        Task task = new Task("Study", "TODO");

        assertEquals("Study", task.getTitle());
        assertEquals("TODO", task.getStatus());
    }
}