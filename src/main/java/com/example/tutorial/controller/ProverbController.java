package com.example.tutorial.controller;

import com.example.tutorial.mapper.ProverbMapper;
import com.example.tutorial.model.Proverb;
import com.example.tutorial.request.ProverbQuestionRequest;
import com.example.tutorial.request.ProverbRequest;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

@Controller
@RequestMapping("/proverb")
@RequiredArgsConstructor
public class ProverbController {
    final ProverbMapper proverbMapper;

    @GetMapping("/main")
    public String proverbMainHandler(Model model) {
        List<Proverb> proverbs = proverbMapper.selectAllProverbs();
        model.addAttribute("proverbs", proverbs);

        return "proverb/main";
    }

    @PostMapping("/proceed")
    public String proverbProceedHandler(@ModelAttribute ProverbRequest pr) {
        Proverb p = new Proverb(pr.getText(), pr.getMeaning());
        proverbMapper.insertProverb(p);

        return "redirect:/proverb/main";
    }


    @GetMapping("/game")
    public String proverbGameHandler(Model model) {
        List<Proverb> randProverbs = proverbMapper.selectRandProverbList();
        model.addAttribute("randProverbs", randProverbs);
        return "proverb/game";
    }

    @PostMapping("/game-proceed")
    public String proverbGameProceedHandler(Model model,
                                            @RequestParam String[] answer,String[] question, int[] id) {
        List<Proverb> wrongProverb = new ArrayList<>();
        for(int i = 0 ; i < question.length; i++) {
            if(!question[i].equals(answer[i])) {
                wrongProverb.add(proverbMapper.selectProverbById(id[i]));
            }
        }
        model.addAttribute("wrongProverb", wrongProverb);
        model.addAttribute("correct", question.length - wrongProverb.size());
        model.addAttribute("wrong", wrongProverb.size());
        return "proverb/game-result";
    }

}
