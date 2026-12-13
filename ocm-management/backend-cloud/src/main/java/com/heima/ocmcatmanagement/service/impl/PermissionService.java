package com.heima.ocmcatmanagement.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.heima.ocmcatmanagement.entity.PermissionEntity;
import com.heima.ocmcatmanagement.mapper.PermissionMapper;
import com.heima.ocmcatmanagement.service.IPermissionService;
import io.swagger.v3.oas.annotations.Operation;
import jakarta.annotation.Resource;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@Service
public class PermissionService extends ServiceImpl<PermissionMapper,PermissionEntity> implements IPermissionService {
    @Resource
    private PermissionMapper permissionMapper;
    @Override
    public void syncPermissions(ArrayList<PermissionEntity> scanList) {
        //1,健壮性检查
        if(scanList.isEmpty()){
            return ;
        }
        //2,获取数据库里的所有权限。
        List<PermissionEntity> dbList = permissionMapper.selectList(new LambdaQueryWrapper<>());
        //3,转化为map,key是rulename，value是实体对象，方便查找
        Map<String, PermissionEntity> dbMap = dbList.stream().collect(Collectors.toMap(PermissionEntity::getRuleName, p -> p));

        //4,循环参入的scanList，
        for (PermissionEntity permissionEntity : scanList) {
            //4.1,看看demap里面有没有这个code，
            String ruleName = permissionEntity.getRuleName();
            if (dbMap.containsKey(ruleName)) {
                //4.2有，说明数据库里面有，就执行更新操作,先把那个查到的，set一遍.
                PermissionEntity entityInDb = dbMap.get(ruleName);
                entityInDb.setRuleName(ruleName);
                entityInDb.setDescription(permissionEntity.getDescription());
                entityInDb.setHttpMethod(permissionEntity.getHttpMethod());
                entityInDb.setApiPath(permissionEntity.getApiPath());
                entityInDb.setPermissionLevel(permissionEntity.getPermissionLevel());
                //4.2.1插入数据库
                permissionMapper.delete(new LambdaQueryWrapper<PermissionEntity>().eq(PermissionEntity::getRuleName,ruleName));
                permissionMapper.insert(entityInDb);
                //4.2.2从dbMap中移除,方便清理垃圾。
                dbMap.remove(ruleName);
            }else{
                //4.3没有，执行插入操作。
                permissionMapper.insert(permissionEntity);
            }
        }
        //5,剩下的就是垃圾了，清理掉。
        for (PermissionEntity garbage : dbMap.values()) {
            String ruleName = garbage.getRuleName();
            permissionMapper.delete(new LambdaQueryWrapper<PermissionEntity>().eq(PermissionEntity::getRuleName,ruleName));
        }
    }
}
