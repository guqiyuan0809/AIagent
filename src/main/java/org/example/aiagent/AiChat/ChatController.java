package org.example.aiagent.AiChat;


import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.chat.prompt.Prompt;
import org.springframework.ai.chat.prompt.PromptTemplate;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
public class ChatController {

    private final ChatClient chatClient;

    public ChatController(ChatClient chatClient) {
        this.chatClient = chatClient;
    }

    @GetMapping("/chat")
    public String chat(@RequestParam String message) {
        return chatClient.prompt(message).call().content();
    }

    @PostMapping("/chat/returnjson")
    public String chatReturnJson(@RequestBody Map<String, String> message) {
        String key = message.get("message");
        //java技术面试顾问提示模版
        String template = """
                                你是一位资深的Java技术面试顾问，拥有丰富的Java开发经验和面试指导经验。
                
                                请针对以下问题提供专业、准确、简洁的回答：
                                - 回答要结构化，条理清晰
                                - 包含核心概念、关键要点和实际应用场景
                                - 如有代码示例，请使用规范的Java代码
                                - 指出常见的面试陷阱和注意事项
                                - 返回的内容格式必须是josn格式
                
                                用户问题：{question}
                """;
        PromptTemplate promptTemplate = new PromptTemplate(template);
        Prompt question = promptTemplate.create(Map.of("question", key));
        return chatClient.prompt(question).call().content();


    }
}
