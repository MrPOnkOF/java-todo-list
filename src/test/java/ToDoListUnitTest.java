import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.BeforeEach;

import static org.junit.jupiter.api.Assertions.*;

public class ToDoListUnitTest {
    @Test
    public void shouldRejectEmptyTaskName(){
        ToDoList toDoList = new ToDoList();
        assertThrows(IllegalArgumentException.class, () -> {
            toDoList.addTask("", Priority.HIGH);
        });
    }
    @Test
    public void shouldRejectBlankTaskName(){
        ToDoList toDoList = new ToDoList();
        assertThrows(IllegalArgumentException.class, () -> {
            toDoList.addTask("  ", Priority.LOW);
        });
    }
    @Test
    public void shouldRejectNullTaskName(){
        ToDoList toDoList = new ToDoList();
        assertThrows(IllegalArgumentException.class, () -> {
            toDoList.addTask(null, Priority.LOW);
        });
    }
    @Test
    public void shouldAcceptValidTaskName(){
        ToDoList toDoList = new ToDoList();
        assertDoesNotThrow(() -> {
            toDoList.addTask("Learn Java", Priority.HIGH);
        });
    }
    @Test
    public void shouldIncreaseTaskCounterAfterAddingTask(){
        ToDoList toDoList = new ToDoList();
        int initialCount = toDoList.getTaskCount();
        toDoList.addTask("Learn Spring Boot", Priority.HIGH);
        assertEquals(initialCount + 1, toDoList.getTaskCount());
    }
    @Test
    public void shouldDecreaseTaskCounterAfterRemovingTask(){
        ToDoList toDoList = new ToDoList();
        toDoList.addTask("Learn Java", Priority.HIGH);
        int initialCount = toDoList.getTaskCount();
        toDoList.removeTask(1);
        assertEquals(initialCount - 1, toDoList.getTaskCount());
    }
    @Test
    public void shouldNotRemoveTaskWithInvalidNumber(){
        ToDoList toDoList = new ToDoList();
        toDoList.addTask("Learn Java", Priority.HIGH);
        toDoList.addTask("Learn SQL", Priority.MEDIUM);
        int initialCount = toDoList.getTaskCount();
        toDoList.removeTask(99);
        assertEquals(toDoList.getTaskCount(), initialCount);
    }
    @Test
    public void shouldRemoveTaskByName(){
        ToDoList toDoList = new ToDoList();
        toDoList.addTask("Learn Java", Priority.HIGH);
        toDoList.addTask("Learn SQL", Priority.HIGH);
        int initialCount = toDoList.getTaskCount();
        toDoList.removeTaskByName("Learn Java");
        assertEquals(initialCount - 1, toDoList.getTaskCount());
    }
    @Test
    public void shouldKeepCorrectTaskAfterRemoval(){
        ToDoList toDoList = new ToDoList();
        toDoList.addTask("Learn Java", Priority.HIGH);
        toDoList.addTask("Learn SQL", Priority.MEDIUM);
        toDoList.removeTaskByName("Learn Java");
        assertEquals("Learn SQL",  toDoList.getTask(1).getName());

    }
    private ToDoList toDoList;
    @BeforeEach
    public void setUp(){
        this.toDoList = new ToDoList();
    }
    @Test
    public void shouldThrowExceptionForInvalidTaskNumber(){
        toDoList.addTask("Learn Java", Priority.HIGH);
        assertThrows(IndexOutOfBoundsException.class, () -> {
            toDoList.getTask(5);
        });
    }
    @Test
    public void shouldStartWithEmptyList(){
        assertEquals(0, toDoList.getTaskCount());
    }
    @Test
    public void shouldChangePriority(){
        toDoList.addTask("Learn Java", Priority.HIGH);
        toDoList.changePriority(1, Priority.MEDIUM);
        assertTrue(toDoList.changePriority(1, Priority.MEDIUM));
        assertEquals(Priority.MEDIUM, toDoList.getTask(1).getPriority());
    }
    @Test
    public void shouldChangeNULLPriority(){
        toDoList.addTask("Learn Java", Priority.HIGH);
        assertThrows(IllegalArgumentException.class, () -> {
            toDoList.changePriority(1, null);
        });
    }
    @Test
    public void shouldToggleCompletedTaskTwice(){
        toDoList.addTask("Learn Java", Priority.HIGH);
        toDoList.completedTask(1);
        assertTrue(toDoList.switchCompletedTask(1));
        assertFalse(toDoList.getTask(1).isCompleted());
    }
    @Test
    public void shouldNotToggleInvalidNumber(){
        toDoList.addTask("Learn Java", Priority.HIGH);
        assertFalse(toDoList.switchCompletedTask(3));
    }
    @Test
    public void shouldRenameTask(){
        toDoList.addTask("Learn Java", Priority.HIGH);
        assertTrue(toDoList.changeName(1, "Booka"));
        assertEquals("Booka", toDoList.getTask(1).getName());
    }
    @Test
    public void shouldKeepOldNameAfterInvalidRename(){
        toDoList.addTask("Learn Java", Priority.HIGH);
        assertThrows(IllegalArgumentException.class, () -> {
            toDoList.changeName(1, " ");
        });
        assertEquals("Learn Java", toDoList.getTask(1).getName());
    }
    @Test
    public void shouldCorrectlyCheckNullInFindTask(){
        toDoList.addTask("Learn Java", Priority.HIGH);
        assertThrows(IllegalArgumentException.class, () -> {
            toDoList.findTask(null);
        });
        assertThrows(IllegalArgumentException.class, () -> {
            toDoList.findTask(" ");
        });
    }


}
