package com.crazy.myspringboot.controller;

import jakarta.annotation.Resource;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.chat.model.ChatModel;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import reactor.core.publisher.Flux;

/**
 * @author lizhiqiang
 */
@RestController
public class ChatHelloController {

    @Resource
    @Qualifier("dashScopeChatModel")
    private ChatModel dashScopeChatModel;

    @Resource
    @Qualifier("deepSeek")
    private ChatModel deepSeekModel;

    @Resource
    private ChatClient chatClient;
    /**
     * @param msg
     * @return
     */
    @GetMapping(value = "hello/doChat")
    private String doChat(@RequestParam(name="msg", defaultValue = "你是谁") String msg){
        return dashScopeChatModel.call(msg);
    }

    @GetMapping(value = "hello/streamChat", produces = "text/plain;charset=UTF-8")
    private Flux<String> stream(@RequestParam(name="msg", defaultValue = "你是谁") String msg){
        return dashScopeChatModel.stream(msg);
    }

    @GetMapping("/chatClient")
    public String chatClient(@RequestParam(name="msg", defaultValue = "2+1等于") String msg) {
        return chatClient.prompt().user(msg).call().content();
    }

}
