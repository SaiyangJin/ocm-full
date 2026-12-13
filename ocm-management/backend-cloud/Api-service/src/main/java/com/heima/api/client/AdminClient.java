package com.heima.api.client;

import com.heima.api.config.DefaultFeignConfiguration;
import com.heima.common.entity.Result;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

@FeignClient(value="socm-admin-service",configuration = DefaultFeignConfiguration.class)
//指定服务名和默认配置
public interface AdminClient {
    @GetMapping("/admin/getAdmin/{id}")
    Result getAdmin(@PathVariable("id") Integer id);

    @GetMapping("/admin/getByRoleId/{od}")
    Result getAdminByRoleId(@PathVariable Integer roleId);
}
