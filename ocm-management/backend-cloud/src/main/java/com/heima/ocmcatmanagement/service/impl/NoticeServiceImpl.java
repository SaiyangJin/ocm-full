package com.heima.ocmcatmanagement.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.LambdaUpdateWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.heima.ocmcatmanagement.domain.dto.AddCategoryDTO;
import com.heima.ocmcatmanagement.domain.dto.AddNoticeDTO;
import com.heima.ocmcatmanagement.domain.vo.PageVO;
import com.heima.ocmcatmanagement.entity.Notice;
import com.heima.ocmcatmanagement.entity.Result;
import com.heima.ocmcatmanagement.mapper.NoticeMapper;
import com.heima.ocmcatmanagement.service.INoticeService;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import jakarta.annotation.Resource;
import org.springframework.stereotype.Service;

import static com.heima.ocmcatmanagement.constant.NoticeConstant.NOTICE_LIMIT;

/**
 * <p>
 *  服务实现类
 * </p>
 *
 * @author computer114514
 * @since 2026-04-23
 */
@Service
public class NoticeServiceImpl extends ServiceImpl<NoticeMapper, Notice> implements INoticeService {
    @Resource
    private NoticeMapper noticeMapper;
    @Override
    public Result getNoticeList(Integer page) {
        Page<Notice> noticePage = new Page<Notice>(page,NOTICE_LIMIT);
        Page<Notice> noticeListPage = noticeMapper.selectPage(noticePage, new LambdaQueryWrapper<Notice>().orderByDesc(Notice::getUpdateTime));
        PageVO<Notice> noticeListVO = new PageVO<>();
        noticeListVO.setRecords(noticeListPage.getRecords());
        noticeListVO.setCount(noticeListPage.getTotal());
        return Result.success(noticeListVO);
    }

    @Override
    public Result addNotice(AddNoticeDTO addNoticeDTO) {
        Notice notice = new Notice();
        notice.setTitle(addNoticeDTO.getTitle());
        notice.setContent(addNoticeDTO.getContent());
        noticeMapper.insert(notice);
        return Result.success();
    }

    @Override
    public Result changeNotice(Integer id, AddNoticeDTO addNoticeDTO) {
        String content = addNoticeDTO.getContent();
        String title = addNoticeDTO.getTitle();
        LambdaUpdateWrapper<Notice> noticeLambdaUpdateWrapper = new LambdaUpdateWrapper<Notice>()
                .set(Notice::getTitle, title)
                .set(Notice::getContent, content)
                .eq(Notice::getId, id);
        int update = noticeMapper.update(noticeLambdaUpdateWrapper);

        return Result.success();
    }

    @Override
    public Result deleteNotice(Integer id) {
        boolean b = this.removeById(id);
        if(!b){
            return Result.error("删除失败");
        }
        return Result.success();
    }
}
