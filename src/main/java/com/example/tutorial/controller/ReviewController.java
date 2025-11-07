package com.example.tutorial.controller;

import com.example.tutorial.mapper.ReviewMapper;
import com.example.tutorial.model.Review;
import com.example.tutorial.request.WriteReviewRequest;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import java.util.List;

@Controller
@RequestMapping("/review")
@RequiredArgsConstructor
public class ReviewController {

    final ReviewMapper reviewMapper;

    //@Autowired //이게 있어야 Mapper 인터페이스 쓸 수 있음. 하지만 추천 X
    //이런 생성자로 하는게 일반적. spring 입장에서 생각해서 이해!(우리는 객체, spring이 내가 된다는 느낌..)
    /*  public ReviewController(ReviewMapper reviewMapper) { //근데 사실 이것도 안씀!! @RequiredArgsConstructor랑 final만 있으면 그냥 필드선언만 하면 된다는거임!!(파이널이 붙어있어야 필수 객체 요소로 취급?)
        this.reviewMapper = reviewMapper;
    }*/

    @GetMapping("/main")
    public String reviewMainHandler(Model model) {
        List<Review> reviewList = reviewMapper.selectAllReviews();
        /*
            view 로 값 넘겨주기
            1. HttpServletRequest req.setAttribute로 넘겨주기(권장X)
            2. Model 객체를 활용
         */
        model.addAttribute("total", reviewList.size());
        model.addAttribute("reviewList", reviewList); //(model 객체에 추가만 해두면 spring이 알아서 return 경로로 넘겨줌)
        return "review/main";
    }

    @PostMapping("/proceed")
    public String reviewProceedHandler(@ModelAttribute WriteReviewRequest wr) {
        System.out.println("review comment: " + wr.getComment());
        System.out.println("review score: " + wr.getScore());
        Review review = new Review(wr.getComment(), wr.getScore());
        int result = reviewMapper.insertReview(review);

        return "redirect:/review/main";
    }
}
