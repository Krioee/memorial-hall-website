package com.example.service;

import com.example.Result;
import com.example.domain.dto.PoliticalNoticeDTO;
import com.example.domain.po.PoliticalNotice;
import com.baomidou.mybatisplus.extension.service.IService;
import com.example.domain.query.PoliticalNoticeQuery;
import com.example.domain.vo.PoliticalNoticeVO;

import java.util.List;

/**
 * <p>
 * 政要通知表 服务类
 * </p>
 *
 * @author author
 * @since 2025-05-25
 */
public interface IPoliticalNoticeService extends IService<PoliticalNotice> {
    Result listAllPoliticalNotices();
    Result addPoliticalNotice(PoliticalNoticeDTO politicalNoticeDTO);
    Result deletePoliticalNotices(List<Integer> ids);
    Result getPoliticalNoticeById(Integer id);
    Result updatePoliticalNotice(PoliticalNoticeDTO politicalNoticeDTO);
    Result pagePoliticalNotices(PoliticalNoticeQuery query);
}
