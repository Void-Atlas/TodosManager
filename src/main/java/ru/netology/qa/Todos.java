package ru.netology.qa;

public class Todos {
    private Tasks[] tasks = new Tasks[0];

    private Tasks[] addToArray(Tasks[] current, Tasks task) {
        Tasks[] tmp = new Tasks[current.length + 1];
        System.arraycopy(current, 0, tmp, 0, current.length);
        tmp[current.length] = task;
        return tmp;
    }

    public void add(Tasks task) {
        tasks = addToArray(tasks, task);
    }

    public Tasks[] findAll() {
        return tasks.clone();
    }

    public Tasks[] search(String query) {
        Tasks[] result = new Tasks[0];
        for (Tasks task : tasks) {
            if (task.matches(query)) {
                result = addToArray(result, task);
            }
        }
        return result;
    }
}