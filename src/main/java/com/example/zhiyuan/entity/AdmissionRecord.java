package com.example.zhiyuan.entity;

import com.baomidou.mybatisplus.annotation.*;
import lombok.Data;
import java.time.LocalDateTime;

@Data
@TableName("admission_record")
public class AdmissionRecord {

    @TableId(type = IdType.AUTO)
    private Long id;

    private Long collegeId;

    private Long majorId;

    private Integer year;

    private Integer minScore;

    private Integer minRank;

    private Integer enrollment;

    @TableField(fill = FieldFill.INSERT)
    private LocalDateTime createTime;

    @TableField(fill = FieldFill.INSERT_UPDATE)
    private LocalDateTime updateTime;

    /** 非数据库字段：院校名称 */
    @TableField(exist = false)
    private String collegeName;

    /** 非数据库字段：专业名称 */
    @TableField(exist = false)
    private String majorName;
}
