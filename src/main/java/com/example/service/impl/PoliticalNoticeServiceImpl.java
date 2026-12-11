package com.example.service.impl;

import cn.hutool.core.bean.BeanUtil;
import com.baomidou.mybatisplus.core.metadata.OrderItem;
import com.baomidou.mybatisplus.core.toolkit.StringUtils;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.example.Result;
import com.example.domain.dto.PageDTO;
import com.example.domain.dto.PoliticalNoticeDTO;
import com.example.domain.po.PoliticalNotice;
import com.example.domain.query.PoliticalNoticeQuery;
import com.example.domain.vo.PoliticalNoticeVO;
import com.example.mapper.PoliticalNoticeMapper;
import com.example.service.IPoliticalNoticeService;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

/**
 * <p>
 * 政要通知表 服务实现类
 * </p>
 *
 * @author author
 * @since 2025-05-25
 */
@Service
public class PoliticalNoticeServiceImpl extends ServiceImpl<PoliticalNoticeMapper, PoliticalNotice>
        implements IPoliticalNoticeService {

    @Override
    public Result listAllPoliticalNotices() {
        List<PoliticalNotice> politicalNoticeList = list();
        List<PoliticalNoticeVO> politicalNoticeVOS = BeanUtil.copyToList(politicalNoticeList, PoliticalNoticeVO.class);
        return Result.success(politicalNoticeVOS);
    }

    @Override
    public Result addPoliticalNotice(PoliticalNoticeDTO politicalNoticeDTO) {
        PoliticalNotice politicalNotice = BeanUtil.copyProperties(politicalNoticeDTO, PoliticalNotice.class);
        politicalNotice.setCreateTime(LocalDateTime.now());
        politicalNotice.setUpdateTime(LocalDateTime.now());
        save(politicalNotice);
        return Result.success();
    }

    @Override
    public Result deletePoliticalNotices(List<Integer> ids) {
        removeByIds(ids);
        return Result.success();
    }

    @Override
    public Result getPoliticalNoticeById(Integer id) {
        PoliticalNotice politicalNotice = getById(id);
        if (politicalNotice == null) {
            return Result.error("通知不存在");
        }
        return Result.success(politicalNotice);
    }

    @Override
    public Result updatePoliticalNotice(PoliticalNoticeDTO politicalNoticeDTO) {
        PoliticalNotice politicalNotice = BeanUtil.copyProperties(politicalNoticeDTO, PoliticalNotice.class);
        politicalNotice.setUpdateTime(LocalDateTime.now());
        updateById(politicalNotice);
        return Result.success();
    }

    @Override
    public Result pagePoliticalNotices(PoliticalNoticeQuery query) {
        String title = query.getTitle();
        LocalDate beginTime = query.getBeginTime();
        LocalDate endTime = query.getEndTime();
        String sortBy = query.getSortBy();
        Integer status = query.getStatus();
        Page<PoliticalNotice> page = new Page<>(query.getPageNum(), query.getPageSize());
        if (sortBy != null) {
            OrderItem orderItem = new OrderItem();
            orderItem.setColumn(query.getSortBy());
            orderItem.setAsc(query.getIsAsc());
            page.addOrder(orderItem);
        } else {
            OrderItem orderItem = new OrderItem();
            orderItem.setColumn("update_time");
            orderItem.setAsc(false);
            page.addOrder(orderItem);
        }
        Page<PoliticalNotice> p = lambdaQuery()
                .like(!StringUtils.isEmpty(title), PoliticalNotice::getTitle, title)
                .ge(beginTime != null, PoliticalNotice::getCreateTime, beginTime)
                .le(endTime != null, PoliticalNotice::getCreateTime, endTime)
                .eq(status != null, PoliticalNotice::getStatus, status)
                .page(page);
        List<PoliticalNotice> records = p.getRecords();
        if (records.isEmpty()) {
            return Result.success(new PageDTO<>(p.getTotal(), p.getSize(), p.getPages(), (long) query.getPageNum(),
                    new ArrayList<>()));
        }
        return Result
                .success(new PageDTO<>(p.getTotal(), p.getSize(), p.getPages(), (long) query.getPageNum(), records));
    }
}
