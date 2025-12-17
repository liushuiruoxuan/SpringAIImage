package com.example.springaiimage.controller;

import com.example.springaiimage.service.ImageService;
import jakarta.annotation.Resource;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.ai.image.Image;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.io.IOException;

@RestController
@RequestMapping("/ai")
public class ImageController {
    @Resource
    private ImageService svc;

    @GetMapping("/generateImage")
    public void genRedirect(@RequestParam(value = "prompt",defaultValue = "画一只小狗") String prompt, HttpServletResponse response) throws IOException {
        //调用service 生成图片 Image对象
        Image image = svc.generateImage(prompt);
        //获取图片的 URL
        String url = image.getUrl();
        //直接将浏览器重定向到URL
        if (url == null){
            response.sendError(HttpServletResponse.SC_NOT_FOUND,"图片生成失败");
        }else{
            // 直接重定向，浏览器会去加载该 URL 并展示图像
            response.sendRedirect(url);
        }
    }
}
