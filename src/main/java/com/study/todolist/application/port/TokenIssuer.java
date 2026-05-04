package com.study.todolist.application.port;

import java.util.Collection;

public interface TokenIssuer {
    String issueToken(String subject, Collection<String> authorities);
}
