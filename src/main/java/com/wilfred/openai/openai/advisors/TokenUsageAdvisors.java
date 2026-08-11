package com.wilfred.openai.openai.advisors;

import org.springframework.ai.chat.client.ChatClientRequest;
import org.springframework.ai.chat.client.ChatClientResponse;
import org.springframework.ai.chat.client.advisor.api.CallAdvisor;
import org.springframework.ai.chat.client.advisor.api.CallAdvisorChain;
import org.springframework.ai.chat.metadata.Usage;
import org.springframework.ai.chat.model.ChatResponse;

public class TokenUsageAdvisors implements CallAdvisor {

    @Override
    public ChatClientResponse adviseCall(ChatClientRequest chatClientRequest, CallAdvisorChain callAdvisorChain) {
        ChatClientResponse chatClientResponse = callAdvisorChain.nextCall(chatClientRequest);
        ChatResponse chatResponse = chatClientResponse.chatResponse();
        if(chatResponse.getMetadata()!=null){
            String totalTokens = chatResponse.getMetadata().get("total_tokens");
            System.out.println("Total tokens used: " + totalTokens);
            Usage usage = chatResponse.getMetadata().getUsage();
            if(usage!=null){
                System.out.println("Prompt tokens used: " + usage.getPromptTokens());
                System.out.println("Completion tokens used: " + usage.getCompletionTokens());
                System.out.println(usage.toString());
            }
        }
        return  chatClientResponse;
    }

    @Override
    public String getName() {
        return "TokenUsageAdvisorAudit";
    }

    @Override
    public int getOrder() {
        return 1;
    }
}
