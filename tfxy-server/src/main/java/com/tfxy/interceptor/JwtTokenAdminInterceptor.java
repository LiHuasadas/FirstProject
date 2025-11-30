package com.tfxy.interceptor;

import com.tfxy.constant.JwtClaimsConstant;
import com.tfxy.context.BaseContext;
import com.tfxy.properties.JwtProperties;
import com.tfxy.util.JwtUtil;
import io.jsonwebtoken.Claims;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;
import org.springframework.web.method.HandlerMethod;
import org.springframework.web.servlet.HandlerInterceptor;

import javax.annotation.Resource;


/**
 * JWT令牌校验的拦截器
 */
@Component
@Slf4j
public class JwtTokenAdminInterceptor implements HandlerInterceptor {

    @Resource
    private JwtProperties jwtProperties;


    /**
     * 校验jwt
     *
     * @param request
     * @param response
     * @param handler
     * @return
     * @throws Exception
     */
    public boolean preHandle(HttpServletRequest request, HttpServletResponse response, Object handler){

        log.info("JwtTokenAdminInterceptor执行，请求路径：{}", request.getRequestURI());

        if (handler instanceof HandlerMethod) {
            log.info("当前请求不是Controller方法，handler类型：{}，直接放行", handler.getClass().getSimpleName());
            return true;
        }

        //从请求头中获取令牌
        String token = request.getHeader(jwtProperties.getAdminTokenName());

        try {
            //校验令牌
            log.info("jwt校验：{}",token);
            Claims claims = JwtUtil.parseJWT(jwtProperties.getAdminSecretKey(),token);

            Long adminId = Long.valueOf(claims.get(JwtClaimsConstant.ADMIN_ID).toString());
            log.info("当前管理员Id:{}",adminId);
            BaseContext.setCurrentId(adminId);
            //通过放行
            return true;
        } catch (Exception ex) {
            //不通过，响应401状态码
            response.setStatus(401);
            return false;
        }
    }
}
