package com.gsm._8th.class4.backed.task._1._1.domain.service;

import com.gsm._8th.class4.backed.task._1._1.domain.dto.RequestDto;
import com.gsm._8th.class4.backed.task._1._1.domain.dto.ResponseDto;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public interface ArticlesService {
    //게시글 전체 조회
    List<ResponseDto> getAll();
    //단일 조회
    ResponseDto getOne(Long id);
    //게시글 생성
    ResponseDto saveArticles(RequestDto request);
    //게시글 수정
    ResponseDto updateArticles(Long id, RequestDto request);
    //게시글 삭제
    void deleteArticles(Long id);
}
