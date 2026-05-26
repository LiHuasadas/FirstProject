package com.tfxy.interceptor;

import cn.hutool.core.util.StrUtil;
import com.tfxy.constant.MessageConstant;
import com.tfxy.context.BaseContext;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;
import org.springframework.web.servlet.HandlerInterceptor;

/**
 * JWT令牌校验的拦截器
 */
@Component
@Slf4j
public class JwtTokenInterceptor implements HandlerInterceptor {
    public boolean preHandle(HttpServletRequest request, HttpServletResponse response, Object handler) {
        String userInfo = request.getHeader(MessageConstant.HEADER_USER_INFO);
        if(StrUtil.isNotBlank(userInfo)){
            Long userId = Long.valueOf(userInfo);
            // 设置到所有上下文管理器
            BaseContext.setCurrentId(userId);
            BaseContext.setCurrentId(userId);
            // 同时设置到请求属性
            request.setAttribute("FEIGN_USER_ID", userId.toString());
            log.info("设置用户上下文：{}", userId);
        }
        return true;
    }
    @Override
    public void afterCompletion(HttpServletRequest request, HttpServletResponse response, Object handler, Exception ex) {
        BaseContext.removeCurrentId();
        BaseContext.removeCurrentId();
    }
}
//@Component
//@Slf4j
//public class JwtTokenInterceptor implements HandlerInterceptor {
//
//    /**
//     * 校验jwt
//     * @throws Exception
//     */
//    public boolean preHandle(HttpServletRequest request, HttpServletResponse response, Object handler) throws Exception{
//
//        log.info("JwtTokenInterceptor执行，请求路径：{}", request.getRequestURI());
//        String userInfo = request.getHeader(MessageConstant.HEADER_USER_INFO);
//        if(StrUtil.isNotBlank(userInfo)){
//            BaseContext.setCurrentId(Long.valueOf(userInfo));
//            Long id = BaseContext.getCurrentId();
//            log.info("当前用户id：{}", id);
//        }
//        return true;
//    }
//
//    @Override
//    public void afterCompletion(HttpServletRequest request, HttpServletResponse response, Object handler, Exception ex) throws Exception {
//        // 移除用户
//        BaseContext.removeCurrentId();
//    }
//}
