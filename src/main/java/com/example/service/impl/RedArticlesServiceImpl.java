package com.example.service.impl;

import cn.hutool.core.bean.BeanUtil;
import com.baomidou.mybatisplus.core.metadata.OrderItem;
import com.baomidou.mybatisplus.core.toolkit.StringUtils;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.example.Result;
import com.example.domain.dto.PageDTO;
import com.example.domain.dto.RedArticlesDTO;
import com.example.domain.po.RedArticles;
import com.example.domain.query.RedArticlesQuery;
import com.example.domain.vo.RedArticlesVO;
import com.example.mapper.RedArticlesMapper;
import com.example.service.IRedArticlesService;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

/**
 * <p>
 * 红色文章表 服务实现类
 * </p>
 *
 * @author author
 * @since 2025-05-25
 */
@Service
public class RedArticlesServiceImpl extends ServiceImpl<RedArticlesMapper, RedArticles> implements IRedArticlesService {

    @Override
    public Result listAllRedArticles() {
        List<RedArticles> redArticlesList = list();
        List<RedArticlesVO> redArticlesVOS = BeanUtil.copyToList(redArticlesList, RedArticlesVO.class);
        return Result.success(redArticlesVOS);
    }

    @Override
    public Result addRedArticles(RedArticlesDTO redArticlesDTO) {
        RedArticles redArticles = BeanUtil.copyProperties(redArticlesDTO, RedArticles.class);
        redArticles.setCreateTime(LocalDateTime.now());
        redArticles.setUpdateTime(LocalDateTime.now());
        save(redArticles);
        return Result.success();
    }

    @Override
    public Result deleteRedArticles(List<Integer> ids) {
        removeByIds(ids);
        return Result.success();
    }

    @Override
    public Result getRedArticlesById(Integer id) {
        RedArticles redArticles = getById(id);
        if (redArticles == null) {
            return Result.error("文章不存在");
        }
        return Result.success(redArticles);
    }

    @Override
    public Result updateRedArticles(RedArticlesDTO redArticlesDTO) {
        RedArticles redArticles = BeanUtil.copyProperties(redArticlesDTO, RedArticles.class);
        redArticles.setUpdateTime(LocalDateTime.now());
        updateById(redArticles);
        return Result.success();
    }

    @Override
    public Result pageRedArticles(RedArticlesQuery query) {
        String title = query.getTitle();
        LocalDate beginTime = query.getBeginTime();
        LocalDate endTime = query.getEndTime();
        String sortBy = query.getSortBy();
        Integer status = query.getStatus();
        Page<RedArticles> page = new Page<>(query.getPageNum(), query.getPageSize());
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
        Page<RedArticles> p = lambdaQuery()
                .like(!StringUtils.isEmpty(title), RedArticles::getTitle, title)
                .ge(beginTime != null, RedArticles::getCreateTime, beginTime)
                .le(endTime != null, RedArticles::getCreateTime, endTime)
                .eq(status != null, RedArticles::getStatus, status)
                .page(page);
        List<RedArticles> records = p.getRecords();
        if (records.isEmpty()) {
            return Result.success(new PageDTO<>(p.getTotal(), p.getSize(), p.getPages(), (long) query.getPageNum(),
                    new ArrayList<>()));
        }
        return Result
                .success(new PageDTO<>(p.getTotal(), p.getSize(), p.getPages(), (long) query.getPageNum(), records));
    }
}
