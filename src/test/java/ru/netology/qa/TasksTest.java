package ru.netology.qa;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class TasksTest {

    @Test
    public void simpleTaskMatches() {
        SimpleTask task = new SimpleTask(1, "Позвонить маме");
        assertTrue(task.matches("маме"));
        assertTrue(task.matches("Позвонить"));
        assertFalse(task.matches("папе"));
    }

    @Test
    public void epicMatches() {
        String[] subtasks = {"Купить молоко", "Купить хлеб", "Помыть посуду"};
        Epic epic = new Epic(2, subtasks);

        assertTrue(epic.matches("молоко"));
        assertTrue(epic.matches("хлеб"));
        assertFalse(epic.matches("макароны"));
    }

    @Test
    public void meetingMatches() {
        Meeting meeting = new Meeting(3, "Обсуждение спринта", "Проект Альфа", "Завтра в 14:00");

        assertTrue(meeting.matches("спринта"));
        assertTrue(meeting.matches("Альфа"));
        assertFalse(meeting.matches("Бета"));
    }
}