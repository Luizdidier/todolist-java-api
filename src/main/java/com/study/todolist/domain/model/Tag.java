package com.study.todolist.domain.model;

import java.util.Objects;
import java.util.UUID;

public class Tag {
    private UUID id;
    private String name;

    public Tag() {
    }

    public Tag(UUID id, String name) {
        this.id = id;
        this.name = normalize(name);
    }

    public static Tag of(String name) {
        return new Tag(null, name);
    }

    private String normalize(String value) {
        return value == null ? null : value.trim().toLowerCase();
    }

    public UUID getId() {
        return id;
    }

    public void setId(UUID id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = normalize(name);
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof Tag tag)) {
            return false;
        }
        if (id != null && tag.id != null) {
            return Objects.equals(id, tag.id);
        }
        return Objects.equals(name, tag.name);
    }

    @Override
    public int hashCode() {
        return id != null ? Objects.hash(id) : Objects.hash(name);
    }
}
