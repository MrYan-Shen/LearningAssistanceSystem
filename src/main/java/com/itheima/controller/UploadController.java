package com.itheima.controller;

import com.itheima.pojo.Result;
import com.itheima.utils.AliyunOSSOperator;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;
import java.io.File;
import java.util.UUID;

@Slf4j
@RestController
public class UploadController {

//    本地磁盘上传
//    private static final String UPLOAD_DIR = "D:/images/";
//    /**
//     * 上传文件 - 参数名file
//     * MultipartFile 常见方法：
//     * - String  getOriginalFilename();  //获取原始文件名
//     * - void  transferTo(File dest);    //将接收的文件转存到磁盘文件中
//     * - long  getSize();   //获取文件的大小，单位：字节
//     * - byte[]  getBytes();    //获取文件内容的字节数组
//     * - InputStream  getInputStream();    //获取接收到的文件内容的输入流
//     */
//    @PostMapping("/upload")
//    public Result upload(MultipartFile file) throws Exception {
//        log.info("上传文件: {}",  file);
//        if (!file.isEmpty()) {
//            // 生成唯一文件名
//            String originalFilename = file.getOriginalFilename();
//            String extName = originalFilename.substring(originalFilename.lastIndexOf("."));
//            String uniqueFileName = UUID.randomUUID().toString().replace("-", "") + extName;
//            // 拼接完整的文件路径
//            File targetFile = new File(UPLOAD_DIR + uniqueFileName);
//
//            // 如果目标目录不存在，则创建它
//            if (!targetFile.getParentFile().exists()) {
//                targetFile.getParentFile().mkdirs();
//            }
//            // 保存文件
//            file.transferTo(targetFile);
//        }
//        return Result.success();
//    }
    @Autowired
    private AliyunOSSOperator aliyunOSSOperator;

    @PostMapping("/upload")
    public Result upload(MultipartFile file) throws Exception {
        log.info("文件上传: {}", file.getOriginalFilename());

        //将文件交给OSS存储管理
        //要在OSS管理中把读写权限改成公共读
        String url = aliyunOSSOperator.upload(file.getBytes(), file.getOriginalFilename());
        log.info("文件上传OSS, url: {}", url);

        return Result.success(url);
    }
}
