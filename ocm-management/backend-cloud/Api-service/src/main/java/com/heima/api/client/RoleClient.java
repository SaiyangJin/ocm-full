package com.heima.api.client;

import com.heima.api.config.DefaultFeignConfiguration;
import com.heima.common.annotate.RequirePermission;
import com.heima.common.entity.Result;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;

import java.util.List;

@FeignClient(value="socm-role-service",configuration = DefaultFeignConfiguration.class)
public interface RoleClient {
    @GetMapping("/getRoles")
    Result getRoles();
}
