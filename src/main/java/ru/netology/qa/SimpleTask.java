package ru.netology.qa;

public class SimpleTask extends Tasks {
    private final String title;

    public SimpleTask(int id, String title) {
        super(id);
        this.title = title;
    }

    public String getTitle() {
        return title;
    }

    @Override
    public boolean matches(String query) {
        return title.contains(query);
    }
}