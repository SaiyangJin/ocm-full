package com.heima.ocmcatmanagement.controller;

import com.heima.ocmcatmanagement.annotate.RequirePermission;
import com.heima.ocmcatmanagement.domain.dto.AddCategoryDTO;
import com.heima.ocmcatmanagement.domain.dto.AddNoticeDTO;
import com.heima.ocmcatmanagement.entity.Result;
import com.heima.ocmcatmanagement.service.IImageService;
import com.heima.ocmcatmanagement.service.INoticeService;
import jakarta.annotation.Resource;
import org.springframework.web.bind.annotation.*;

/**
 * <p>
 *  前端控制器
 * </p>
 *
 * @author computer114514
 * @since 2026-04-23
 */
@RestController
@RequestMapping("/notice")
public class NoticeController {
    @Resource
    private INoticeService iNoticeService;

    @GetMapping("/getNoticeList/{page}")
    @RequirePermission(ruleName = "getNoticeList",desc="获取通知列表",level = 0)
    public Result getNoticeList(@PathVariable Integer page){
        return iNoticeService.getNoticeList(page);
    }

    @PostMapping("/addNotice")
    @RequirePermission(ruleName = "addNotice",desc="添加公告",level = 0)
    public Result addNotice(@RequestBody AddNoticeDTO addNoticeDTO){
        return iNoticeService.addNotice(addNoticeDTO);
    }
    @PostMapping("/changeNotice/{id}")
    @RequirePermission(ruleName = "changeNotice",desc="修改公告",level = 0)
    public Result changeNotice(@PathVariable Integer id,@RequestBody AddNoticeDTO addNoticeDTO){
        return iNoticeService.changeNotice(id,addNoticeDTO);
    }
    @PostMapping("/deleteNotice/{id}")
    @RequirePermission(ruleName = "deleteNotice",desc="删除公告",level = 0)
    public Result deleteNotice(@PathVariable Integer id){
        return iNoticeService.deleteNotice(id);
    }

}
