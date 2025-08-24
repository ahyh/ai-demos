package com.yanhuan.ai.llm;

import jakarta.annotation.Resource;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.extern.slf4j.Slf4j;
import org.springframework.ai.image.ImagePrompt;
import org.springframework.ai.image.ImageResponse;
import org.springframework.ai.openai.OpenAiImageModel;
import org.springframework.ai.openai.OpenAiImageOptions;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.io.InputStream;
import java.net.URI;
import java.net.URL;

@Slf4j
@RestController
public class ImageController {

    @Resource
    private OpenAiImageModel openAiImageModel;

    @GetMapping("/image")
    public void testImage(HttpServletRequest request, HttpServletResponse response) {
        OpenAiImageOptions imageOptions = OpenAiImageOptions.builder()
                .model("Kwai-Kolors/Kolors")
                .responseFormat("jpg")
                .N(1)
                .quality("hd")
                .height(1024)
                .width(1024)
                .build();

        ImagePrompt imagePrompt = new ImagePrompt("A beautiful Chinese girl with her father sit in sofa read book", imageOptions);

        ImageResponse imageResponse = openAiImageModel.call(imagePrompt);

        String imageUrl = imageResponse.getResult().getOutput().getUrl();
        log.info(imageUrl);

        try {
            URL url = URI.create(imageUrl).toURL();
            InputStream inputStream = url.openStream();
            response.setHeader("Content-Type", MediaType.IMAGE_JPEG_VALUE);
            response.getOutputStream().write(inputStream.readAllBytes());
            response.getOutputStream().flush();
        } catch (Exception e) {
            log.error(e.getMessage());
        }
    }
}
