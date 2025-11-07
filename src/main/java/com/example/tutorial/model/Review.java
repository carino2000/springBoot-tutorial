package com.example.tutorial.model;

import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;

@Getter
@Setter
public class Review {
    int no;
    String comment;
    double score;
    LocalDateTime createdAt;


    public Review() {}

    public Review(String comment, double score) {
        this.comment = comment;
        this.score = score;
    }
}
