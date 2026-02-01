package com.peizheng.diary.dto;

import lombok.Data;

import java.time.LocalDate;
import java.util.List;

@Data
public class DiaryDTO {
    private String title;
    private String content;
    private String weather;
    private String location;
    private LocalDate date;
    private List<String> tags;
}
