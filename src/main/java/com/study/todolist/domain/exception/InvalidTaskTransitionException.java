package com.study.todolist.domain.exception;

public class InvalidTaskTransitionException extends BusinessException {
    public InvalidTaskTransitionException(String message) {
        super(message);
    }
}
