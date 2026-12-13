package com.heima.ocmcatmanagement.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.heima.ocmcatmanagement.entity.PermissionEntity;

import java.util.ArrayList;

public interface IPermissionService extends IService<PermissionEntity> {
    void syncPermissions(ArrayList<PermissionEntity> ruleNames);
}
