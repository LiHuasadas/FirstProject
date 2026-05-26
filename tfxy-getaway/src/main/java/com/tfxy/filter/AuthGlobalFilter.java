package com.tfxy.filter;

import com.alibaba.nacos.common.utils.CollectionUtils;
import com.tfxy.config.AuthProperties;
import com.tfxy.config.JwtProperties;
import com.tfxy.constant.JwtClaimsConstant;
import com.tfxy.constant.MessageConstant;
import com.tfxy.util.JwtUtil;
import io.jsonwebtoken.Claims;
import lombok.RequiredArgsConstructor;
import org.springframework.boot.context.properties.EnableConfigurationProperties;
import org.springframework.cloud.gateway.filter.GatewayFilterChain;
import org.springframework.cloud.gateway.filter.GlobalFilter;
import org.springframework.core.Ordered;
import org.springframework.http.server.reactive.ServerHttpRequest;
import org.springframework.http.server.reactive.ServerHttpResponse;
import org.springframework.stereotype.Component;
import org.springframework.util.AntPathMatcher;
import org.springframework.web.server.ServerWebExchange;
import reactor.core.publisher.Mono;

import java.util.List;

@Component
@RequiredArgsConstructor
@EnableConfigurationProperties({JwtProperties.class,AuthProperties.class})
public class AuthGlobalFilter implements GlobalFilter, Ordered {

    private final AuthProperties authProperties;
    private final JwtProperties jwtProperties;
    private final AntPathMatcher antPathMatcher = new AntPathMatcher();

    @Override
    public Mono<Void> filter(ServerWebExchange exchange, GatewayFilterChain chain) {
        // 1.获取Request
        ServerHttpRequest request = exchange.getRequest();
        // 2.判断是否不需要拦截
        if(isExclude(request.getPath().toString())){
            // 无需拦截，直接放行
            return chain.filter(exchange);
        }
        // 3.获取请求头中的token并校验解析
        Long userId = null;
        String token = null;
        try {
            // 首先尝试获取管理员token
            List<String> adminHeaders = request.getHeaders().get(jwtProperties.getAdminTokenName());
            if (!CollectionUtils.isEmpty(adminHeaders)) {
                token = adminHeaders.get(0);
                Claims claims = JwtUtil.parseJWT(jwtProperties.getAdminSecretKey(), token);
                userId = Long.valueOf(claims.get(JwtClaimsConstant.ADMIN_ID).toString());
            } else {
                // 如果没有管理员token，尝试获取用户token
                List<String> userHeaders = request.getHeaders().get(jwtProperties.getUserTokenName());
                if (!CollectionUtils.isEmpty(userHeaders)) {
                    token = userHeaders.get(0);
                    Claims claims = JwtUtil.parseJWT(jwtProperties.getUserSecretKey(), token);
                    userId = Long.valueOf(claims.get(JwtClaimsConstant.USER_ID).toString());
                }
            }
            // 如果都没有获取到有效的token，返回401
            if (userId == null) {
                ServerHttpResponse response = exchange.getResponse();
                response.setRawStatusCode(401);
                return response.setComplete();
            }
        } catch (Exception e) {
            // token解析失败，返回401
            ServerHttpResponse response = exchange.getResponse();
            response.setRawStatusCode(401);
            return response.setComplete();
        }

        //5.如果有效，传递用户信息
        String userInfo = userId.toString();
        ServerWebExchange ex = exchange.mutate()
                .request(b -> b.header(MessageConstant.HEADER_USER_INFO, userInfo))
                .build();
        // 6.放行
        return chain.filter(ex);
    }

    //排除路径
    private boolean isExclude(String antPath) {
        for (String pathPattern : authProperties.getExcludePaths()) {
            if(antPathMatcher.match(pathPattern, antPath)){
                return true;
            }
        }
        return false;
    }
    //设置权重
    @Override
    public int getOrder() {
        return 0;
    }
}