package com.example.controller.admin;
import cn.hutool.core.bean.BeanUtil;
import com.baomidou.mybatisplus.core.metadata.OrderItem;
import com.baomidou.mybatisplus.core.toolkit.StringUtils;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.example.Result;
import com.example.domain.query.LatestActivityQuery;
import com.example.domain.dto.LatestActivityDTO;
import com.example.domain.dto.PageDTO;
import com.example.domain.po.LatestActivity;
import com.example.domain.vo.LatestActivityVO;
import com.example.service.ILatestActivityService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
/**
 * <p>
 * 最新活动表 前端控制器
 * </p>
 * @author author
 * @since 2025-05-25
 */
@Tag(name = "管理员最新活动接口")
 @RestController
@RequestMapping("/admin/latest-activity")
public class LatestActivityController {
    @Autowired
    private ILatestActivityService latestActivityService;
    // 查询所有最新活动
    @Operation(summary = "查询所有最新活动")
    @GetMapping("/list")
    public Result list() {
        List<LatestActivity> latestActivityList = latestActivityService.list();
        return Result.success(latestActivityList);
    }

    // 新增最新活动
    @Operation(summary = "新增最新活动")
    @PostMapping("/add")
    public Result add(@RequestBody LatestActivityDTO latestActivityDTO) {
            LatestActivity latestActivity = BeanUtil.copyProperties(latestActivityDTO, LatestActivity.class);
            latestActivity.setCreateTime(LocalDateTime.now());
            latestActivity.setUpdateTime(LocalDateTime.now());
            latestActivityService.save(latestActivity);
            return Result.success();
    }

    // 根据id批量删除最新活动
    @Operation(summary = "根据id批量删除最新活动")
    @PutMapping("/delete")
    public Result delete(@RequestParam("ids") List<Integer> ids) {
        latestActivityService.lambdaUpdate()
                .in(LatestActivity::getId, ids)
                .set(LatestActivity::getStatus, 3)
                .update();
        return Result.success();
    }

    // 根据id查询最新活动
    @Operation(summary = "根据id查询最新活动")
    @GetMapping("/get/{id}")
    public Result get(@PathVariable Integer id) {
        LatestActivity latestActivity = latestActivityService.getById(id);
        return Result.success(latestActivity);
    }

    // 修改最新活动
    @Operation(summary = "修改最新活动")
    @PutMapping("/update")
    public Result update(@RequestBody LatestActivityDTO latestActivityDTO) {
            LatestActivity latestActivity = BeanUtil.copyProperties(latestActivityDTO, LatestActivity.class);
            latestActivity.setUpdateTime(LocalDateTime.now());
            latestActivityService.updateById(latestActivity);
            return Result.success();
    }
    //分页查询
    @Operation(summary = "分页查询")
    @GetMapping("/page")
    public Result page(LatestActivityQuery query) {
       return latestActivityService.pageLatestActivities(query);
    }

    // 根据id批量删除最新活动(强制删除)
    @Operation(summary = "根据id批量强制删除最新活动")
    @DeleteMapping("/force-delete")
    public Result forceDelete(@RequestParam("ids") List<Integer> ids) {
        latestActivityService.removeByIds(ids);
        return Result.success();
    }
}
