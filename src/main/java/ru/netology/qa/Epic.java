package ru.netology.qa;

public class Epic extends Tasks {
    private final String[] subtasks;

    public Epic(int id, String[] subtasks) {
        super(id);
        this.subtasks = subtasks.clone();
    }

    public String[] getSubtasks() {
        return subtasks.clone(); // возвращаем копию
    }

    @Override
    public boolean matches(String query) {
        for (String subtask : subtasks) {
            if (subtask.contains(query)) {
                return true;
            }
        }
        return false;
    }
}