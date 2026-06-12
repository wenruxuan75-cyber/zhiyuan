package com.example.zhiyuan.entity;

import com.baomidou.mybatisplus.annotation.*;
import lombok.Data;
import java.time.LocalDateTime;

@Data
@TableName("user_volunteer")
public class UserVolunteer {

    @TableId(type = IdType.AUTO)
    private Long id;

    private Long userId;

    private Long collegeId;

    private Long majorId;

    private Integer sortNum;

    private String volunteerType;

    private String batch;

    private Integer status;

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
