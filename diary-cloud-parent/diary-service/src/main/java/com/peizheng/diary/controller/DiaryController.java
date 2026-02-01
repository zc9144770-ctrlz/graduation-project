package com.peizheng.diary.controller;

import com.peizheng.diary.common.Result;
import com.peizheng.diary.dto.DiaryDTO;
import com.peizheng.diary.entity.Diary;
import com.peizheng.diary.service.DiaryService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/diaries")
public class DiaryController {

    @Autowired
    private DiaryService diaryService;

    @PostMapping
    public Result<Diary> createDiary(@RequestBody DiaryDTO diaryDTO, @RequestHeader("X-User-Id") Long userId) {
        Diary diary = diaryService.createDiary(diaryDTO, userId);
        return Result.success(diary);
    }

    @GetMapping
    public Result<List<Diary>> getMyDiaries(@RequestHeader("X-User-Id") Long userId) {
        List<Diary> diaries = diaryService.getDiariesByUserId(userId);
        return Result.success(diaries);
    }

    @GetMapping("/search")
    public Result<List<Diary>> searchDiaries(@RequestHeader("X-User-Id") Long userId, @RequestParam String keyword) {
        List<Diary> diaries = diaryService.searchDiaries(userId, keyword);
        return Result.success(diaries);
    }
}
