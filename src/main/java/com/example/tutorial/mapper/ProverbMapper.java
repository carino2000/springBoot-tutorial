package com.example.tutorial.mapper;

import com.example.tutorial.model.Proverb;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;

@Mapper
public interface ProverbMapper {

    int insertProverb(Proverb p);



    List<Proverb> selectAllProverbs();
    List<Proverb> selectRandProverbList();
    Proverb selectProverbById(int id);

}
