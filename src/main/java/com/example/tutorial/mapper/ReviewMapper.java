package com.example.tutorial.mapper;

import com.example.tutorial.model.Review;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;

@Mapper
public interface ReviewMapper {
    int insertReview(Review review);

    List<Review> selectAllReviews();

    Review selectReviewByNo(int no);


}

/*
    spring-mybatis 에서는 @Mapper 라는 애가 사용해야될
    매퍼의 namespace는 해당 interface의 FQCN으로 연동
    (FQCN : Fully Qualified Class Name : 전체경로를 포함한 이름 - 패키지명을 포함한)
 */