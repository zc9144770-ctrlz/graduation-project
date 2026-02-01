package com.peizheng.diary.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.peizheng.diary.dto.DiaryDTO;
import com.peizheng.diary.entity.Diary;
import com.peizheng.diary.entity.DiaryTag;
import com.peizheng.diary.entity.Tag;
import com.peizheng.diary.mapper.DiaryMapper;
import com.peizheng.diary.mapper.DiaryTagMapper;
import com.peizheng.diary.mapper.TagMapper;
import com.peizheng.diary.service.DiaryService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class DiaryServiceImpl implements DiaryService {

    @Autowired
    private DiaryMapper diaryMapper;

    @Autowired
    private TagMapper tagMapper;

    @Autowired
    private DiaryTagMapper diaryTagMapper;

    @Override
    @Transactional
    public Diary createDiary(DiaryDTO diaryDTO, Long userId) {
        Diary diary = new Diary();
        diary.setUserId(userId);
        diary.setTitle(diaryDTO.getTitle());
        diary.setContent(diaryDTO.getContent());
        diary.setWeather(diaryDTO.getWeather());
        diary.setLocation(diaryDTO.getLocation());
        diary.setDate(diaryDTO.getDate());
        diary.setCreateTime(LocalDateTime.now());
        diary.setUpdateTime(LocalDateTime.now());
        diaryMapper.insert(diary);

        for (String tagName : diaryDTO.getTags()) {
            Tag tag = tagMapper.selectOne(new QueryWrapper<Tag>().eq("name", tagName));
            if (tag == null) {
                tag = new Tag();
                tag.setName(tagName);
                tagMapper.insert(tag);
            }
            DiaryTag diaryTag = new DiaryTag();
            diaryTag.setDiaryId(diary.getId());
            diaryTag.setTagId(tag.getId());
            diaryTagMapper.insert(diaryTag);
        }

        return diary;
    }

    @Override
    public List<Diary> getDiariesByUserId(Long userId) {
        return diaryMapper.selectList(new QueryWrapper<Diary>().eq("user_id", userId));
    }

    @Override
    public List<Diary> searchDiaries(Long userId, String keyword) {
        return diaryMapper.selectList(new QueryWrapper<Diary>()
                .eq("user_id", userId)
                .and(wrapper -> wrapper.like("title", keyword).or().like("content", keyword)));
    }
}
