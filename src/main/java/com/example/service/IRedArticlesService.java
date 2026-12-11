package com.example.service;

import com.example.Result;
import com.example.domain.dto.RedArticlesDTO;
import com.example.domain.po.RedArticles;
import com.baomidou.mybatisplus.extension.service.IService;
import com.example.domain.query.RedArticlesQuery;
import com.example.domain.vo.RedArticlesVO;

import java.util.List;

/**
 * <p>
 * 红色文章表 服务类
 * </p>
 *
 * @author author
 * @since 2025-05-25
 */
public interface IRedArticlesService extends IService<RedArticles> {
    Result listAllRedArticles();
    Result addRedArticles(RedArticlesDTO redArticlesDTO);
    Result deleteRedArticles(List<Integer> ids);
    Result getRedArticlesById(Integer id);
    Result updateRedArticles(RedArticlesDTO redArticlesDTO);
    Result pageRedArticles(RedArticlesQuery query);
}
