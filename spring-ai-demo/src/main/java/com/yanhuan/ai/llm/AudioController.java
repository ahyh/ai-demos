package com.yanhuan.ai.llm;

import jakarta.annotation.Resource;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.io.FileUtils;
import org.springframework.ai.openai.OpenAiAudioSpeechModel;
import org.springframework.ai.openai.OpenAiAudioSpeechOptions;
import org.springframework.ai.openai.api.OpenAiAudioApi;
import org.springframework.ai.openai.audio.speech.Speech;
import org.springframework.ai.openai.audio.speech.SpeechPrompt;
import org.springframework.ai.openai.audio.speech.SpeechResponse;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.io.File;

@Slf4j
@RestController
public class AudioController {

    @Resource
    private OpenAiAudioSpeechModel openAiAudioSpeechModel;


    @GetMapping("/audio")
    public void audio() throws Exception {
        OpenAiAudioSpeechOptions speechOptions = OpenAiAudioSpeechOptions.builder()
                .model("FunAudioLLM/CosyVoice2-0.5B")
                .responseFormat(OpenAiAudioApi.SpeechRequest.AudioResponseFormat.MP3)
                .voice("FunAudioLLM/CosyVoice2-0.5B:anna")
                .speed(1.0f)
                .build();

        SpeechPrompt speechPrompt = new SpeechPrompt("Hello, this is a text-to-speech example.", speechOptions);


        SpeechResponse response = openAiAudioSpeechModel.call(speechPrompt);

        Speech result = response.getResult();
        byte[] output = result.getOutput();

        FileUtils.writeByteArrayToFile(new File("./test.mp3"), output);

        log.info("success");
    }
}
