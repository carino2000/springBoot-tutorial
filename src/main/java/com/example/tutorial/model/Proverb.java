package com.example.tutorial.model;

import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;

@Getter
@Setter
public class Proverb {
    int id;
    String text;
    String meaning;
    LocalDateTime createdAt;

    public Proverb(){}

    public Proverb(String text, String meaning) {
        this.text = text;
        this.meaning = meaning;
    }
}
