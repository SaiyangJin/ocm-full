package com.heima.common.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.heima.common.entity.PermissionEntity;

import java.util.ArrayList;

public interface IPermissionService extends IService<PermissionEntity> {
    void syncPermissions(ArrayList<PermissionEntity> ruleNames);
}
