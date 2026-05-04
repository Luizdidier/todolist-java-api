package com.study.todolist.domain.repository;

import java.util.Optional;

import com.study.todolist.domain.model.Tag;

public interface TagRepository {
    Optional<Tag> findByName(String name);

    Tag save(Tag tag);
}
