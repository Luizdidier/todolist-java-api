package com.study.todolist.infrastructure.persistence.mapper;

import java.util.LinkedHashSet;
import java.util.Set;

import com.study.todolist.domain.model.Tag;
import com.study.todolist.infrastructure.persistence.entity.TagEntity;

public final class TagMapper {
    private TagMapper() {
    }

    public static Tag toDomain(TagEntity entity) {
        if (entity == null) {
            return null;
        }
        Tag tag = new Tag();
        tag.setId(entity.getId());
        tag.setName(entity.getName());
        return tag;
    }

    public static TagEntity toEntity(Tag domain) {
        if (domain == null) {
            return null;
        }
        TagEntity entity = new TagEntity();
        entity.setId(domain.getId());
        entity.setName(domain.getName());
        return entity;
    }

    public static Set<Tag> toDomainSet(Set<TagEntity> entities) {
        Set<Tag> tags = new LinkedHashSet<>();
        if (entities != null) {
            for (TagEntity entity : entities) {
                tags.add(toDomain(entity));
            }
        }
        return tags;
    }

    public static Set<TagEntity> toEntitySet(Set<Tag> tags) {
        Set<TagEntity> entities = new LinkedHashSet<>();
        if (tags != null) {
            for (Tag tag : tags) {
                entities.add(toEntity(tag));
            }
        }
        return entities;
    }
}
