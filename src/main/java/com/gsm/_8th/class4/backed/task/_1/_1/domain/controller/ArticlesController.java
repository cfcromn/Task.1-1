package com.gsm._8th.class4.backed.task._1._1.domain.controller;

import com.gsm._8th.class4.backed.task._1._1.domain.dto.RequestDto;
import com.gsm._8th.class4.backed.task._1._1.domain.dto.ResponseDto;
import com.gsm._8th.class4.backed.task._1._1.domain.service.ArticlesService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;


import java.util.List;


@RestController
@RequestMapping("/articles")
@RequiredArgsConstructor
public class ArticlesController {

    private final ArticlesService articlesService;

    @GetMapping
    public ResponseEntity<List<ResponseDto>> getAll(){
        return ResponseEntity.ok(articlesService.getAll());
    }

    @GetMapping("/{id}")
    public ResponseEntity<ResponseDto> getOne(@PathVariable("id") Long id) {
        return ResponseEntity.status(HttpStatus.OK).body(articlesService.getOne(id));
    }

    @PostMapping
    public ResponseEntity<ResponseDto> createArticles(@RequestBody RequestDto requestDto) {
        ResponseDto responseDto = articlesService.saveArticles(requestDto);
        return ResponseEntity.status(HttpStatus.CREATED).body(responseDto);
    }

    @PatchMapping("/{id}")
    public ResponseEntity<ResponseDto> updateArticles(@PathVariable("id") Long id, @RequestBody RequestDto requestDto) {
        ResponseDto responseDto = articlesService.updateArticles(id, requestDto);
        return ResponseEntity.status(HttpStatus.OK).body(responseDto);
    }


    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteArticles(@PathVariable("id") Long id) {
        articlesService.deleteArticles(id);
        return ResponseEntity.noContent().build();
    }
}
