package com.example.tutorial.request;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class WriteReviewRequest {
    String comment;
    double score;
}
