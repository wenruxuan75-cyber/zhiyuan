package com.example.zhiyuan.entity;

import com.baomidou.mybatisplus.annotation.*;
import lombok.Data;
import java.math.BigDecimal;
import java.time.LocalDateTime;

@Data
@TableName("major")
public class Major {

    @TableId(type = IdType.AUTO)
    private Long id;

    private String name;

    private Long collegeId;

    private String subjectType;

    private String duration;

    private BigDecimal tuition;

    private String subjectRequirement;

    private String description;

    @TableField(fill = FieldFill.INSERT)
    private LocalDateTime createTime;

    @TableField(fill = FieldFill.INSERT_UPDATE)
    private LocalDateTime updateTime;

    /** 非数据库字段：院校名称（关联查询用） */
    @TableField(exist = false)
    private String collegeName;
}
