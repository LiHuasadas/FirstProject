package com.tfxy;
import com.tfxy.api.config.DefaultFeignConfig;
import org.mybatis.spring.annotation.MapperScan;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cache.annotation.EnableCaching;
import org.springframework.cloud.openfeign.EnableFeignClients;
import org.springframework.transaction.annotation.EnableTransactionManagement;

@SpringBootApplication
@EnableTransactionManagement //开启注解方式的事务管理
@EnableCaching//开发缓存注解功能
@MapperScan("com.tfxy.mapper")
@EnableFeignClients(basePackages = "com.tfxy.api.client",defaultConfiguration = DefaultFeignConfig.class)
public class TfxyVolunteerApplication {

    public static void main(String[] args) {
        SpringApplication.run(TfxyVolunteerApplication.class, args);
    }

}
