package com.example.zhiyuan.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.example.zhiyuan.entity.SysConfig;

public interface SysConfigService extends IService<SysConfig> {

    String getConfigValue(String key);

    void updateConfig(String key, String value);
}
