package com.example.demo.event;

import lombok.AllArgsConstructor;
import lombok.Getter;

@Getter
@AllArgsConstructor
public class EventResponseDto {
    private Long id;
    private String title;
    private String summary;
    private String content;
    private String startDate;
    private String endDate;
    private boolean active;
    private String imageUrl;
}