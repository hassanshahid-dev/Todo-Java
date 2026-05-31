package todo.test;

import todo.model.TodoManager;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class TodoManagerTest {

    private TodoManager manager;

    @BeforeEach
    void setUp() {
        manager = new TodoManager();
    }

    @Test
    void testAddTask_ValidTask_IncreasesCount() {
        manager.addTask("Buy groceries");
        assertEquals(1, manager.getTaskCount());
    }

    @Test
    void testAddTask_EmptyTask_ThrowsException() {
        assertThrows(IllegalArgumentException.class,
            () -> manager.addTask(""));
    }

    @Test
    void testMarkDone_ValidIndex_MarksCompleted() {
        manager.addTask("Do laundry");
        manager.markDone(0);
        assertTrue(manager.getAllTasks().get(0).isCompleted());
    }

    @Test
    void testMarkDone_InvalidIndex_ThrowsException() {
        assertThrows(IllegalArgumentException.class,
            () -> manager.markDone(5));
    }

    @Test
    void testDeleteTask_ValidIndex_RemovesTask() {
        manager.addTask("Clean room");
        manager.deleteTask(0);
        assertEquals(0, manager.getTaskCount());
    }

    @Test
    void testDeleteTask_InvalidIndex_ThrowsException() {
        assertThrows(IllegalArgumentException.class,
            () -> manager.deleteTask(0));
    }
}