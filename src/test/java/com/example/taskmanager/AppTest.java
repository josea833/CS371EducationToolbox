// File: src/test/java/com/example/taskmanager/AppTest.java
package com.example.taskmanager;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;
import org.junit.jupiter.api.Test;

import com.example.taskmanager.model.Task;

class AppTest {

    @Test
    void testTaskCreation() {
        Task task = new Task("Sample Task", "Work");
        assertEquals("Sample Task", task.getName());
        assertEquals("Work", task.getCategory());
        assertFalse(task.isFinished());
        assertEquals(0, task.getTimeSeconds());
    }

    @Test
    void testTaskCompletion() {
        Task task = new Task("Sample Task", "Work");
        task.finishTask();
        assertTrue(task.isFinished());
    }

    /* 
    @Test
    void testTaskTimeIncrement() {
        Task task = new Task("Sample Task", "Work");
        task.incrementTime();
        assertEquals(1, task.getTimeSeconds());
    }
    */

    @Test
    void testSetTaskName() {
        Task task = new Task("Old Name", "Work");
        task.setName("New Name");
        assertEquals("New Name", task.getName());
    }
}
