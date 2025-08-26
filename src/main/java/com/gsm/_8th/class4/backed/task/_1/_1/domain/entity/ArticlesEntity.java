package com.gsm._8th.class4.backed.task._1._1.domain.entity;


import com.gsm._8th.class4.backed.task._1._1.domain.dto.RequestDto;
import com.gsm._8th.class4.backed.task._1._1.global.entity.BaseIdxEntity;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@Entity
@Table(name = "Article")
public class ArticlesEntity extends BaseIdxEntity {
    @Column(nullable = false)
    private String title;

    @Column(nullable = false)
    private String content;

    public void update(RequestDto request) {
        this.title = request.getTitle();
        this.content = request.getContent();
    }
}
