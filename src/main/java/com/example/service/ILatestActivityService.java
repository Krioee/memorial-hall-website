package com.example.service;

import com.example.Result;
import com.example.domain.dto.LatestActivityDTO;
import com.example.domain.po.LatestActivity;
import com.baomidou.mybatisplus.extension.service.IService;
import com.example.domain.query.LatestActivityQuery;
import com.example.domain.dto.PageDTO;

/**
 * <p>
 * 最新活动表 服务类
 * </p>
 *
 * @author author
 * @since 2025-05-25
 */
public interface ILatestActivityService extends IService<LatestActivity> {

    void add(LatestActivityDTO latestActivityDTO);
    Result pageLatestActivities(LatestActivityQuery query);
}
