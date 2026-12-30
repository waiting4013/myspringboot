package com.crazy.myspringboot.controller;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.chat.model.ChatModel;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

/**
 * @author lizhiqiang
 */
@RestController
public class ChatClientController {

    private final ChatClient dashScopeChatClient;

    public ChatClientController(@Qualifier("dashScopeChatModel") ChatModel dashScopeChatModel) {
        this.dashScopeChatClient = ChatClient.builder(dashScopeChatModel).build();
    }
    @GetMapping("/chat")
    public String doChat(@RequestParam(name="msg", defaultValue = "2+1等于") String msg) {
        return dashScopeChatClient.prompt().user(msg).call().content();
    }
}
