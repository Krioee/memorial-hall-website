package com.example.controller.admin;
import com.example.Result;
import com.example.domain.query.PoliticalNoticeQuery;
import com.example.domain.dto.PoliticalNoticeDTO;
import com.example.service.IPoliticalNoticeService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.util.List;
import com.example.domain.po.PoliticalNotice;
/**
 * <p>
 * 政要通知表 前端控制器
 * </p>
 *
 * @author author
 * @since 2025-05-25
 */
@Tag(name = "管理员政要通知接口")
@RestController
@RequestMapping("/admin/political-notice")
public class PoliticalNoticeController {

    @Autowired
    private IPoliticalNoticeService politicalNoticeService;

    // 查询所有政要通知
    @Operation(summary = "查询所有政要通知")
    @GetMapping("/list")
    public Result list() {
        return politicalNoticeService.listAllPoliticalNotices();
    }

    // 新增政要通知
    @Operation(summary = "新增政要通知")
    @PostMapping("/add")
    public Result add(@RequestBody PoliticalNoticeDTO politicalNoticeDTO) {
        return politicalNoticeService.addPoliticalNotice(politicalNoticeDTO);
    }

    // 根据id批量删除政要通知（状态改为3）
    @Operation(summary = "根据id批量删除政要通知")
    @PutMapping("/delete")
    public Result delete(@RequestParam("ids") List<Integer> ids) {
        politicalNoticeService.lambdaUpdate()
                .in(PoliticalNotice::getId, ids)
                .set(PoliticalNotice::getStatus, 3) //状态3表示已删除
                .update();
        return Result.success();
    }

    // 根据id查询政要通知
    @Operation(summary = "根据id查询政要通知")
    @GetMapping("/get/{id}")
    public Result get(@PathVariable Integer id) {
        return politicalNoticeService.getPoliticalNoticeById(id);
    }

    // 修改政要通知
    @Operation(summary = "修改政要通知")
    @PutMapping("/update")
    public Result update(@RequestBody PoliticalNoticeDTO politicalNoticeDTO) {
        return politicalNoticeService.updatePoliticalNotice(politicalNoticeDTO);
    }

    //分页查询
    @Operation(summary = "分页查询")
    @GetMapping("/page")
    public Result page(PoliticalNoticeQuery query) {
        return politicalNoticeService.pagePoliticalNotices(query);
    }

    //根据id批量删除政要通知(强制删除)
    @Operation(summary = "根据id批量强制删除政要通知")
    @DeleteMapping("/force-delete")
    public Result forceDelete(@RequestParam("ids") List<Integer> ids) {
         politicalNoticeService.lambdaUpdate()
                .in(PoliticalNotice::getId, ids)
                .remove(); // 强制删除
        return Result.success();
    }
}
