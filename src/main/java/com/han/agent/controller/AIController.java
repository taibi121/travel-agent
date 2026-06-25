package com.han.agent.controller;

import com.han.agent.common.Result;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class AIController {

    private final ChatClient chatClient;

    public AIController(ChatClient.Builder builder) {
        this.chatClient = builder.build();
    }

    @GetMapping("/ai/chat")
    public Result<String> chat(@RequestParam(defaultValue = "你好，请用一句话介绍你自己") String message) {
        return Result.success(chatClient.prompt(message)
                .call()
                .content());
    }
}
