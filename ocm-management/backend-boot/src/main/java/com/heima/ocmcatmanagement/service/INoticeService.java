package com.heima.ocmcatmanagement.service;

import com.heima.ocmcatmanagement.domain.dto.AddCategoryDTO;
import com.heima.ocmcatmanagement.domain.dto.AddNoticeDTO;
import com.heima.ocmcatmanagement.entity.Notice;
import com.baomidou.mybatisplus.extension.service.IService;
import com.heima.ocmcatmanagement.entity.Result;

/**
 * <p>
 *  服务类
 * </p>
 *
 * @author computer114514
 * @since 2026-04-23
 */
public interface INoticeService extends IService<Notice> {

    Result getNoticeList(Integer page);

    Result addNotice(AddNoticeDTO addNoticeDTO);

    Result changeNotice(Integer id, AddNoticeDTO addNoticeDTO);

    Result deleteNotice(Integer id);
}
