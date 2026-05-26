package com.tfxy.properties;

import lombok.Data;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.stereotype.Component;

@Component
@ConfigurationProperties(prefix = "tfxy.jwt")
@Data
public class JwtProperties {

    /**
     * 管理端生成Jwt令牌的相关配置
     */
    private String adminSecretKey;
    private long adminTtl;
    private String adminTokenName;

    /**
     * 用户端生成Jwt令牌的相关配置
     */
    private String userSecretKey;
    private long userTtl;
    private String userTokenName;
}
