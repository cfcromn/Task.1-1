package com.gsm._8th.class4.backed.task._1._1.domain.service;


import com.gsm._8th.class4.backed.task._1._1.domain.dto.RequestDto;
import com.gsm._8th.class4.backed.task._1._1.domain.dto.ResponseDto;
import com.gsm._8th.class4.backed.task._1._1.domain.entity.ArticlesEntity;
import com.gsm._8th.class4.backed.task._1._1.domain.repository.ArticlesRepository;
import lombok.Getter;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;


import java.util.List;


@Getter
@RequiredArgsConstructor
@Service

public class ArticlesServiceImpl implements ArticlesService {


    private final ArticlesRepository articlesRepository;

    @Override
    @Transactional
    public List<ResponseDto> getAll(){
        List<ArticlesEntity> entities = articlesRepository.findAll();
        List<ResponseDto> responseDtos = entities.stream()
                .map(entity -> ResponseDto.builder()
                        .title(entity.getTitle())
                        .content(entity.getContent())
                        .build())
                .toList();

        return responseDtos;
    }

    @Override
    @Transactional
    public ResponseDto getOne(Long id){
        ArticlesEntity entity = articlesRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Article not found" + id));
        return ResponseDto.builder()
                .title(entity.getTitle())
                .content(entity.getContent())
                .build();
    }

    @Override
    @Transactional
    public ResponseDto saveArticles(RequestDto request) {
        ArticlesEntity entity = new ArticlesEntity(request.getTitle(), request.getContent());
        ArticlesEntity savedEntity = articlesRepository.save(entity);
        return ResponseDto.builder()
                .title(savedEntity.getTitle())
                .content(savedEntity.getContent())
                .build();
    }


    @Override
    @Transactional
    public ResponseDto updateArticles(Long id, RequestDto request) {
        ArticlesEntity entity = articlesRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Article not found" + id));
        entity.update(request);
        ArticlesEntity updatedEntity = articlesRepository.save(entity);
        return ResponseDto.builder()
                .title(updatedEntity.getTitle())
                .content(updatedEntity.getContent())
                .build();
    }

    @Override
    public void deleteArticles(Long id) {
        ArticlesEntity entity = articlesRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Article not found"));
        articlesRepository.delete(entity);
    }
}
