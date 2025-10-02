package com.example.secondproject.entity;

import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDateTime;

@Entity
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Article {

    @Id
    @GeneratedValue(strategy= GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, length=150)
    private String title;

    @Column(nullable = false, columnDefinition="TEXT")
    private String content;

    @Column(nullable = false, length=50)
    private String author;

    private LocalDateTime createdAt;

    @PrePersist
    public void onCreate(){
        if(this.createdAt == null){
            this.createdAt = LocalDateTime.now();
        }
    }
}
