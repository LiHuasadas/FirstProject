package com.tfxy.service;

import dev.langchain4j.service.SystemMessage;
import dev.langchain4j.service.UserMessage;
import dev.langchain4j.service.spring.AiService;
import dev.langchain4j.service.spring.AiServiceWiringMode;
import reactor.core.publisher.Flux;


@AiService(
          wiringMode = AiServiceWiringMode.EXPLICIT,
          chatModel = "openAiChatModel",
         streamingChatModel = "openAiStreamingChatModel",
          //chatMemory = "chatMemory" //配置会话记忆对象
          chatMemoryProvider = "chatMemoryProvider", //配置会话记忆对象创建者
          contentRetriever = "contentRetriever", //配置向量数据库检索对象
          tools = "reservationTool" //配置工具对象
)
public interface ConsultantService {

    @SystemMessage(fromResource = "system.txt")
    //用于聊天的方法，message为用户输入的内容
    public Flux<String> chat(@UserMessage String message);

}

//@SystemMessage("你是邓哥的助手，小西财，聪明能干！")
//@UserMessage("你是邓哥的助手，小西财，聪明能干！{{it}}")
//@UserMessage("你是邓哥的助手，小西财，聪明能干！{{msg}}")
//public Flux<String> chat(@V("msg") String message);
//    public String chat(String message);
/**
 * @AiService(
 *         wiringMode = AiServiceWiringMode.EXPLICIT,
 *         chatModel = "openAiChatModel",
 *         streamingChatModel = "openAiStreamingChatModel",
 *         //chatMemory = "chatMemory" //配置会话记忆对象
 *         chatMemoryProvider = "chatMemoryProvider", //配置会话记忆对象创建者
 *         contentRetriever = "contentRetriever", //配置向量数据库检索对象
 *         tools = "reservationTool" //配置工具对象 mapper调用
 * )
 */