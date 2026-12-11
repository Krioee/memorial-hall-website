package com.example.controller.admin;

import com.example.Result;
import com.example.domain.query.RedArticlesQuery;
import com.example.domain.dto.RedArticlesDTO;
import com.example.service.IRedArticlesService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import com.example.domain.po.RedArticles;
import java.util.List;

/**
 * <p>
 * 红色文章表 前端控制器
 * </p>
 *
 * @author author
 * @since 2025-05-25
 */
@Tag(name = "管理员红色文章接口")
@RestController
@RequestMapping("/admin/red-articles")
public class RedArticlesController {

    @Autowired
    private IRedArticlesService redArticlesService;

    // 查询所有红色文章
    @Operation(summary = "查询所有红色文章")
    @GetMapping("/list")
    public Result list() {
        return redArticlesService.listAllRedArticles();
    }

    // 新增红色文章
    @Operation(summary = "新增红色文章")
    @PostMapping("/add")
    public Result add(@RequestBody RedArticlesDTO redArticlesDTO) {
        return redArticlesService.addRedArticles(redArticlesDTO);
    }

    // 根据id批量删除红色文章
    @Operation(summary = "根据id批量删除红色文章")
    @PutMapping("/delete")
    public Result delete(@RequestParam("ids") List<Integer> ids) {
        redArticlesService.lambdaUpdate()
                .in(RedArticles::getId, ids)
                .set(RedArticles::getStatus, 3) // 状态3表示已删除
                .update();
        return Result.success();
    }

    // 根据id查询红色文章
    @Operation(summary = "根据id查询红色文章")
    @GetMapping("/get/{id}")
    public Result get(@PathVariable Integer id) {
        return redArticlesService.getRedArticlesById(id);
    }

    // 修改红色文章
    @Operation(summary = "修改红色文章")
    @PutMapping("/update")
    public Result update(@RequestBody RedArticlesDTO redArticlesDTO) {
        return redArticlesService.updateRedArticles(redArticlesDTO);
    }

    //分页查询
    @Operation(summary = "分页查询")
    @GetMapping("/page")
    public Result page(RedArticlesQuery query) {
        return redArticlesService.pageRedArticles(query);
    }

    //根据id批量删除红色文章（强制删除）
    @Operation(summary = "根据id批量强制删除红色文章")
    @DeleteMapping("/force-delete")
    public Result forceDelete(@RequestParam("ids") List<Integer> ids) {
        redArticlesService.lambdaUpdate()
                .in(RedArticles::getId, ids)
                .remove();
        return Result.success();
    }
}
