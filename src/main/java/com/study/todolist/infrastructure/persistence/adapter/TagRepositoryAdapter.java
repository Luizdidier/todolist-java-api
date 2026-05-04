package com.study.todolist.infrastructure.persistence.adapter;

import java.util.Optional;

import org.springframework.stereotype.Repository;

import com.study.todolist.domain.model.Tag;
import com.study.todolist.domain.repository.TagRepository;
import com.study.todolist.infrastructure.persistence.mapper.TagMapper;
import com.study.todolist.infrastructure.persistence.repository.JpaTagRepository;

@Repository
public class TagRepositoryAdapter implements TagRepository {
    private final JpaTagRepository jpaTagRepository;

    public TagRepositoryAdapter(JpaTagRepository jpaTagRepository) {
        this.jpaTagRepository = jpaTagRepository;
    }

    @Override
    public Optional<Tag> findByName(String name) {
        return jpaTagRepository.findByName(name).map(TagMapper::toDomain);
    }

    @Override
    public Tag save(Tag tag) {
        return TagMapper.toDomain(jpaTagRepository.save(TagMapper.toEntity(tag)));
    }
}
