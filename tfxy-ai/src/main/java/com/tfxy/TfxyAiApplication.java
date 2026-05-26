package com.tfxy;

import com.tfxy.api.config.DefaultFeignConfig;
import lombok.extern.slf4j.Slf4j;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.autoconfigure.jdbc.DataSourceAutoConfiguration;
import org.springframework.cloud.openfeign.EnableFeignClients;


@EnableFeignClients(basePackages = "com.tfxy.api.client",defaultConfiguration = DefaultFeignConfig.class)
@Slf4j
@SpringBootApplication(exclude = {DataSourceAutoConfiguration.class})  // 排除数据源自动配置
public class TfxyAiApplication {

    public static void main(String[] args) {
        SpringApplication.run(TfxyAiApplication.class, args);
    }

}
