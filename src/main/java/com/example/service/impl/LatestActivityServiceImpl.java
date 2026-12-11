package com.example.service.impl;

import cn.hutool.core.bean.BeanUtil;
import com.baomidou.mybatisplus.core.metadata.OrderItem;
import com.baomidou.mybatisplus.core.toolkit.StringUtils;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.example.Result;
import com.example.domain.dto.LatestActivityDTO;
import com.example.domain.dto.PageDTO;
import com.example.domain.po.LatestActivity;
import com.example.domain.query.LatestActivityQuery;
import com.example.domain.vo.LatestActivityVO;
import com.example.mapper.LatestActivityMapper;
import com.example.service.ILatestActivityService;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

/**
 * <p>
 * 最新活动表 服务实现类
 * </p>
 *
 * @author author
 * @since 2025-05-25
 */
@Service
public class LatestActivityServiceImpl extends ServiceImpl<LatestActivityMapper, LatestActivity>
        implements ILatestActivityService {
    // 新增最新活动
    public void add(LatestActivityDTO latestActivityDTO) {
        LatestActivity latestActivity = BeanUtil.copyProperties(latestActivityDTO, LatestActivity.class);
        latestActivity.setCreateTime(LocalDateTime.now());
        latestActivity.setUpdateTime(LocalDateTime.now());
        save(latestActivity);
    }

    @Override

    public Result pageLatestActivities(LatestActivityQuery query) {
        String title = query.getTitle(); // 获取查询条件：标题
        LocalDate beginTime = query.getBeginTime(); // 获取查询条件：开始时间
        LocalDate endTime = query.getEndTime(); // 获取查询条件：结束时间
        String sortBy = query.getSortBy(); // 获取排序字段
        Integer status = query.getStatus(); // 获取状态
        Page<LatestActivity> page = new Page<>(query.getPageNum(), query.getPageSize()); // 创建分页对象
        if (sortBy != null) { // 如果有指定排序字段
            OrderItem orderItem = new OrderItem(); // 创建排序对象
            orderItem.setColumn(query.getSortBy()); // 设置排序字段
            orderItem.setAsc(query.getIsAsc()); // 设置排序顺序（升序或降序）
            page.addOrder(orderItem); // 添加排序规则到分页对象
        } else { // 如果没有指定排序字段，默认按更新时间降序
            OrderItem orderItem = new OrderItem(); // 创建排序对象
            orderItem.setColumn("update_time"); // 设置默认排序字段为update_time
            orderItem.setAsc(false); // 设置为降序
            page.addOrder(orderItem); // 添加排序规则到分页对象
        }
        Page<LatestActivity> p = lambdaQuery() // 构建lambda查询
                .like(!StringUtils.isEmpty(title), LatestActivity::getTitle, title) // 如果标题不为空，模糊查询标题
                .ge(beginTime != null, LatestActivity::getCreateTime, beginTime) // 如果开始时间不为空，查询更新时间大于等于开始时间
                .le(endTime != null, LatestActivity::getCreateTime, endTime) // 如果结束时间不为空，查询更新时间小于等于结束时间
                .eq(status != null, LatestActivity::getStatus, status) // 如果状态不为空，查询指定状态
                .page(page); // 执行分页查询
        List<LatestActivity> records = p.getRecords(); // 获取查询结果列表
        if (records.isEmpty()) { // 如果结果为空
            return Result
                    .success(new PageDTO<>(p.getTotal(), p.getSize(), p.getPages(), (long) query.getPageNum(),
                            new ArrayList<>())); // 返回空数据的分页结果
        }
        return Result
                .success(new PageDTO<>(p.getTotal(), p.getSize(), p.getPages(), (long) query.getPageNum(), records)); // 返回查询到的数据分页结果
    }
}
