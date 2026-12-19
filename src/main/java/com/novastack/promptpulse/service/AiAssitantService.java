package com.novastack.promptpulse.service;

import io.modelcontextprotocol.client.McpClient;
import io.modelcontextprotocol.client.McpSyncClient;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.mcp.SyncMcpToolCallbackProvider;
import org.springframework.ai.session.SessionService;
import org.springframework.ai.session.advisor.SessionAdvisors;
import org.springframework.ai.tool.ToolCallback;
import org.springframework.stereotype.Service;
import reactor.core.publisher.Flux;

import java.util.List;

@Service
public class AiAssitantService {
    private final ChatClient chatClient;
    private final ToolCallback[] tools;

    public AiAssitantService(ChatClient.Builder builder , SessionService session ,  List<McpSyncClient> mcpClients) {
        this.chatClient = builder.defaultAdvisors(SessionAdvisors.builder(session).build()).build();

        SyncMcpToolCallbackProvider toolCallbackProvider = new SyncMcpToolCallbackProvider(mcpClients);
        this.tools = toolCallbackProvider.getToolCallbacks();

        for (ToolCallback tool : tools) {
            System.out.println(tool.getToolDefinition().name());
        }

    }

    public String ask(String message ,String id){
        return chatClient.prompt()
                .system("""
                You are the PromptPulse assistant.
            
                You have access to tools that retrieve real data
                from the PromptPulse database.
                """)
                .advisors(SessionAdvisors.session(id))
                .user(message)
                .tools(tools)
                .call().content();
    }

    public Flux<String> stream(String message , String id){
        return chatClient.prompt()
                .system("it is the PromptPulse assistant and must not invent database usage figures")
                .advisors(SessionAdvisors.session(id))
                .user(message)
                .tools(tools)
                .stream().content();
    }

}
