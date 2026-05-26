package com.tfxy.api.config;
import com.fasterxml.jackson.databind.DeserializationFeature;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.SerializationFeature;
import com.fasterxml.jackson.datatype.jsr310.JavaTimeModule;
import com.fasterxml.jackson.datatype.jsr310.deser.LocalDateTimeDeserializer;
import com.fasterxml.jackson.datatype.jsr310.ser.LocalDateTimeSerializer;
import com.tfxy.constant.MessageConstant;
import com.tfxy.context.BaseContext;
import feign.Logger;
import feign.RequestInterceptor;
import feign.RequestTemplate;
import feign.codec.Decoder;
import feign.codec.Encoder;
import feign.jackson.JacksonDecoder;  // 添加正确导入
import feign.jackson.JacksonEncoder;
import jakarta.servlet.http.HttpServletRequest;
import lombok.extern.slf4j.Slf4j;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.context.request.RequestAttributes;
import org.springframework.web.context.request.RequestContextHolder;
import org.springframework.web.context.request.ServletRequestAttributes;


import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

@Slf4j
@Configuration
public class DefaultFeignConfig {

    // 定义日期时间格式（与传入的字符串格式一致）
    private static final String DATE_TIME_FORMAT = "yyyy-MM-dd HH:mm";

    @Bean
    public RequestInterceptor userInfoRequestInterceptor() {
        return template -> {
            Long userId = null;
            // 方式1：从 UserContextManager 获取
            userId = BaseContext.getCurrentId();
//            // 方式2：如果方式1没有，尝试从请求上下文获取
//            if (userId == null) {
//                ServletRequestAttributes attributes = (ServletRequestAttributes)
//                        RequestContextHolder.getRequestAttributes();
//                if (attributes != null) {
//                    String userInfo = (String) attributes.getAttribute("FEIGN_USER_ID",
//                            RequestAttributes.SCOPE_REQUEST);
//                    if (userInfo != null) {
//                        userId = Long.valueOf(userInfo);
//                    }
//                }
//            }
//            // 方式3：如果还没有，从请求头获取（作为最后的兜底）
//            if (userId == null) {
//                ServletRequestAttributes attributes = (ServletRequestAttributes)
//                        RequestContextHolder.getRequestAttributes();
//                if (attributes != null) {
//                    HttpServletRequest request = attributes.getRequest();
//                    String userInfo = request.getHeader(MessageConstant.HEADER_USER_INFO);
//                    if (userInfo != null && !userInfo.trim().isEmpty()) {
//                        userId = Long.valueOf(userInfo);
//                    }
//                }
//            }
            if (userId != null) {
                template.header(MessageConstant.HEADER_USER_INFO, userId.toString());
                log.info("Feign调用传递用户ID：{}，目标URL：{}", userId, template.url());
            } else {
                log.warn("Feign调用未找到用户ID，目标URL：{}", template.url());
            }
        };
    }
//    @Bean
//    public RequestInterceptor userInfoRequestInterceptor(){
//        return new RequestInterceptor() {
//            @Override
//            public void apply(RequestTemplate template) {
//                // 获取登录用户
//                //?上下文丢失了
//                Long userId = BaseContext.getCurrentId();
//                if(userId == null) {
//                    return;// 如果为空则直接跳过
//                }
//                // 如果不为空则放入请求头中，传递给下游微服务
//                template.header(MessageConstant.HEADER_USER_INFO, userId.toString());
//            }
//        };
//    }
    @Bean
    public Logger.Level feignLogLevel(){
        return Logger.Level.FULL;
    }
    @Bean
    public Encoder feignEncoder() {
        return new JacksonEncoder(customObjectMapper());
    }

    @Bean
    public Decoder feignDecoder() {
        return new JacksonDecoder(customObjectMapper());
    }

    private ObjectMapper customObjectMapper() {
        ObjectMapper objectMapper = new ObjectMapper();

        // 配置Java 8时间模块（关键：处理LocalDateTime）
        JavaTimeModule javaTimeModule = new JavaTimeModule();
        // 序列化（对象转字符串）
        javaTimeModule.addSerializer(LocalDateTime.class,
                new LocalDateTimeSerializer(DateTimeFormatter.ofPattern(DATE_TIME_FORMAT)));
        // 反序列化（字符串转对象）
        javaTimeModule.addDeserializer(LocalDateTime.class,
                new LocalDateTimeDeserializer(DateTimeFormatter.ofPattern(DATE_TIME_FORMAT)));
        objectMapper.registerModule(javaTimeModule);

        // 关闭时间戳序列化（可选，针对Date类型）
        objectMapper.disable(SerializationFeature.WRITE_DATES_AS_TIMESTAMPS);
        // 忽略未知属性
        objectMapper.configure(DeserializationFeature.FAIL_ON_UNKNOWN_PROPERTIES, false);

        return objectMapper;
    }

}