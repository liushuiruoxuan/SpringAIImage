package com.example.springaiimage.service;

import jakarta.annotation.Resource;
import org.springframework.ai.image.*;
import org.springframework.ai.zhipuai.ZhiPuAiImageModel;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ImageService {
    @Resource
    private ZhiPuAiImageModel imageModel;
    public Image generateImage(String prompt) {
        ImageOptions options  = ImageOptionsBuilder.builder()
//                .model("cogview-3")
                .N(1)
                .width(512)
                .height(512)
                .build();
        // 创建 ImagePrompt 对象，用于封装本次图像生成请求
        ImagePrompt ip = new ImagePrompt(List.of(new ImageMessage(prompt)), options);
        //调用 ZhiPuAiImageModel 的 call() 方法，传入 ImagePrompt
        ImageResponse resp  = imageModel.call(ip);
        System.out.println("返回图片信息"+resp.getResult().getOutput());
        return resp.getResult().getOutput();
    }
}
