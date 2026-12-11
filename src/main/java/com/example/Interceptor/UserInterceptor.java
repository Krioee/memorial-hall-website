package com.example.Interceptor;

import com.example.Context.UserContext;
import com.example.config.JWTConfig;
import com.example.Context.AdminContext;
import com.example.util.JwtUtil;
import io.jsonwebtoken.Claims;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import org.springframework.web.servlet.HandlerInterceptor;
@Component
@Slf4j
public class UserInterceptor implements HandlerInterceptor {
    @Autowired
    private JWTConfig jwtConfig;
    public boolean preHandle(HttpServletRequest request, HttpServletResponse response, Object handler) throws Exception {
         log.info("开始进行用户权限校验");
         log .info("{}",jwtConfig.getUserTokenName());
        String token = request.getHeader(jwtConfig.getUserTokenName());
        if(StringUtils.isBlank(token)){
            log.info("未携带token");
            response.setStatus(401);
            return false;
        }
        try {
            log.info("jwt校验:{}",token);
            Claims claims = JwtUtil.parseToken(token, jwtConfig.getUserSecretKey());
            Integer id = (Integer) claims.get("userId"); // 这里是userId而不是adminId
            UserContext.setCurrentId(id);
            log.info("当前用户id为:{}",id);
            return true;
        }
        catch (Exception e){
            log.info("jwt校验失败");
            response.setStatus(401);
            return false;
        }
    }
    public void afterCompletion(HttpServletRequest request, HttpServletResponse response, Object handler, Exception ex) throws Exception {
        log.info("清理线程");
        UserContext.clear();
    }
}
