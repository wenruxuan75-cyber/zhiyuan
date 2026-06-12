package com.example.zhiyuan.entity;

import com.baomidou.mybatisplus.annotation.*;
import lombok.Data;
import java.time.LocalDateTime;

@Data
@TableName("college")
public class College {

    @TableId(type = IdType.AUTO)
    private Long id;

    private String name;

    private String province;

    private String level;

    private String type;

    private String description;

    @TableField(fill = FieldFill.INSERT)
    private LocalDateTime createTime;

    @TableField(fill = FieldFill.INSERT_UPDATE)
    private LocalDateTime updateTime;
}
