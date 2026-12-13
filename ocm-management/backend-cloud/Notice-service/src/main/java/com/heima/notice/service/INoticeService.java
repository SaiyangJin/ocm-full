package com.heima.notice.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.heima.common.entity.Result;
import com.heima.notice.domain.dto.AddNoticeDTO;
import com.heima.notice.entity.Notice;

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
