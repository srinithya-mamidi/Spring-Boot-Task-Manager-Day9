package taskmanager;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

import java.util.List;
import java.util.Optional;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

@ExtendWith(MockitoExtension.class)
class TaskServiceTest {

    @Mock
    TaskRepository repo;

    @InjectMocks
    TaskService service;

    @Test
    void allReturnsTasks() {

        when(repo.findAll())
            .thenReturn(List.of(new Task( "Study", "TODO")));

        List<Task> result = service.all();

        assertEquals(1, result.size());
        verify(repo).findAll();
    }
    @Test
void createSavesTask() {

    Task task = new Task("Java Practice", "TODO");

    when(repo.save(task)).thenReturn(task);

    Task result = service.create(task);

    assertEquals("Java Practice", result.getTitle());
    verify(repo, times(1)).save(task);
}
@Test
void deleteRemovesTask() {

    Task task = new Task("Java Practice", "TODO");

    when(repo.findById(1L)).thenReturn(Optional.of(task));

    service.delete(1L);

    verify(repo).delete(task);
}
}