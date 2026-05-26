package com.tfxy.controller;

import com.tfxy.constant.MessageConstant;
import com.tfxy.result.Result;
import com.tfxy.util.AliOssUtil;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

import javax.annotation.Resource;
import java.io.IOException;
import java.util.UUID;

/**
 * 通用接口
 */
@Slf4j
@RestController
@RequestMapping("/volunteer")
@Tag(name = "通用接口")
public class CommonController {

    @Resource
    private AliOssUtil aliOssUtil;

    //!在提交表单之前，将存储到aliOSS的图片地址，先一步返回给前端，之后前端将新增数据，以及图片url一并提交到后端
    @PostMapping("/upload")
    @Operation(summary = "文件上传", description = "文件上传")
    public Result<String> upload(MultipartFile file){
        log.info("文件上传：{}",file);

        try {
            //文件原始名
            String originalFilename =  file.getOriginalFilename();
            //截取文件名的后缀 .jpg
            String extension = originalFilename.substring(originalFilename.lastIndexOf("."));
            //构建新文件的名称
            String  objectName = UUID.randomUUID().toString() + extension;
            //文件的请求路径
            String filePath = aliOssUtil.upload(file.getBytes(),objectName);

            return Result.success(filePath);

        } catch (IOException e) {

            log.error("文件上传失败：{}",e);
        }
        return Result.error(MessageConstant.UPLOAD_FAILED);
    }
}
