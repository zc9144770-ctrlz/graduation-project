package com.peizheng.diary.service;

import com.peizheng.diary.dto.DiaryDTO;
import com.peizheng.diary.entity.Diary;

import java.util.List;

public interface DiaryService {
    Diary createDiary(DiaryDTO diaryDTO, Long userId);
    List<Diary> getDiariesByUserId(Long userId);
    List<Diary> searchDiaries(Long userId, String keyword);
}
