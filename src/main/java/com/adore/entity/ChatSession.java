package com.adore.entity;

import lombok.experimental.FieldDefaults;

import java.time.Instant;

@FieldDefaults(level = lombok.AccessLevel.PRIVATE)
public class ChatSession {
    Project project;
    User user;
    String title;
    Instant createdAt;
    Instant updatedAt;
    Instant deletedAt;
}
