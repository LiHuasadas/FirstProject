package com.tfxy.api.config;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.SerializationFeature;
import com.fasterxml.jackson.datatype.jsr310.JavaTimeModule;
import com.fasterxml.jackson.datatype.jsr310.deser.LocalDateTimeDeserializer;
import com.fasterxml.jackson.datatype.jsr310.ser.LocalDateTimeSerializer;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.converter.json.MappingJackson2HttpMessageConverter;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.text.SimpleDateFormat;

@Configuration
public class JacksonConfig {

    // 定义日期时间格式（与传入的字符串格式一致）
    private static final String DATE_TIME_FORMAT = "yyyy-MM-dd HH:mm";

    @Bean
    public MappingJackson2HttpMessageConverter mappingJackson2HttpMessageConverter() {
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
        // 配置Date类型的格式化（如果需要）
        objectMapper.setDateFormat(new SimpleDateFormat(DATE_TIME_FORMAT));
        
        return new MappingJackson2HttpMessageConverter(objectMapper);
    }
}