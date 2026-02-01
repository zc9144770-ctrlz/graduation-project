package com.peizheng.diary.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import lombok.Data;

@Data
public class DiaryTag {
    @TableId(type = IdType.AUTO)
    private Long id;
    private Long diaryId;
    private Long tagId;
}
