package ru.yandex.practicum.catsgram.model;

import java.time.Instant;

import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;

@EqualsAndHashCode(of = {"email"})
@Getter
@Setter
public class User {
    Long id;
    String username;
    String email;
    String password;
    Instant registrationDate;
}
