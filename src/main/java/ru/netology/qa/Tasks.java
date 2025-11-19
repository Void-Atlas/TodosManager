package ru.netology.qa;

import java.util.Objects;

public class Tasks {
    protected final int id;

    public Tasks(int id) {
        this.id = id;
    }

    public int getId() {
        return id;
    }

    public boolean matches(String query) {
        return false; // по умолчанию ничего не подходит
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Tasks task = (Tasks) o;
        return id == task.id;
    }

    @Override
    public int hashCode() {
        return Objects.hash(id);
    }
}