package ru.netology.qa;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class TodosTest {

    @Test
    public void shouldAddThreeTasksOfDifferentType() {
        SimpleTask simpleTask = new SimpleTask(5, "Позвонить родителям");

        String[] subtasks = { "Молоко", "Яйца", "Хлеб" };
        Epic epic = new Epic(55, subtasks);

        Meeting meeting = new Meeting(
                555,
                "Выкатка 3й версии приложения",
                "Приложение НетоБанка",
                "Во вторник после обеда"
        );

        Todos todos = new Todos();

        todos.add(simpleTask);
        todos.add(epic);
        todos.add(meeting);

        Tasks[] expected = { simpleTask, epic, meeting };
        Tasks[] actual = todos.findAll();
        assertArrayEquals(expected, actual);
    }

    @Test
    public void shouldFindTasksByQuery() {
        Todos todos = new Todos();

        todos.add(new SimpleTask(1, "Выучить Java"));
        todos.add(new SimpleTask(2, "Погулять с собакой"));

        String[] subtasks = {"Написать код", "Пройти код-ревью", "Java - лучший язык"};
        todos.add(new Epic(3, subtasks));

        todos.add(new Meeting(4, "Ретроспектива", "Java-проект", "Пятница"));

        Tasks[] found = todos.search("Java");

        assertEquals(3, found.length); // SimpleTask(1), Epic(3), Meeting(4)
    }

    @Test
    public void shouldReturnEmptyWhenNothingMatches() {
        Todos todos = new Todos();
        todos.add(new SimpleTask(1, "Сделать зарядку"));
        todos.add(new Epic(2, new String[]{"Почистить зубы"}));

        Tasks[] found = todos.search("Netflix");
        assertEquals(0, found.length);
    }
}