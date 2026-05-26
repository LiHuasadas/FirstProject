package com.tfxy;
import com.tfxy.api.config.DefaultFeignConfig;
import org.mybatis.spring.annotation.MapperScan;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cache.annotation.EnableCaching;
import org.springframework.cloud.openfeign.EnableFeignClients;
import org.springframework.transaction.annotation.EnableTransactionManagement;

@EnableFeignClients(basePackages = "com.tfxy.api.client",defaultConfiguration = DefaultFeignConfig.class)
@SpringBootApplication
@EnableTransactionManagement //开启注解方式的事务管理
@EnableCaching//开发缓存注解功能
@MapperScan("com.tfxy.mapper")
public class TfxyServerApplication {

    public static void main(String[] args) {
        SpringApplication.run(TfxyServerApplication.class, args);
    }

}
