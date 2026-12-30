package com.crazy.myspringboot.ai;


import com.alibaba.cloud.ai.dashscope.api.DashScopeApi;
import com.alibaba.cloud.ai.dashscope.chat.DashScopeChatModel;
import com.alibaba.cloud.ai.graph.agent.ReactAgent;
import com.alibaba.cloud.ai.graph.checkpoint.savers.MemorySaver;
import org.springframework.ai.chat.messages.AssistantMessage;
import org.springframework.ai.chat.model.ChatModel;


/**
 * @author lizhiqiang
 *
 * ReactAgent：构建具有推理和行动能力的智能代理，遵循 ReAct（推理 + 行动）范式，用于迭代解决问题。
 * 多代理编排：使用内置模式（包括 SequentialAgent1、ParallelAgent、LlmRoutingAgent和LoopAgent`）组合多个代理，以执行复杂的任务。
 * 上下文工程：内置快速工程、上下文管理和对话流控制的最佳实践，以提高代理的可靠性和性能。
 * 人机协同：将人工反馈和审批步骤无缝集成到代理工作流程中，从而实现关键工具和操作的监督执行。
 * 流式传输支持：代理响应的实时流式传输
 * 错误处理：强大的错误恢复和重试机制
 * 基于图的工作流：基于图的工作流运行时和 API，用于条件路由、嵌套图、并行执行和状态管理。可将工作流导出为 PlantUML 和 Mermaid 格式。
 * A2A 支持：通过 Nacos 集成支持代理间通信，实现跨服务的分布式代理协调和协作。
 * 丰富的模型、工具和 MCP 支持：利用 Spring AI 的核心概念，支持多种 LLM 提供程序（DashScope、OpenAI 等）、工具调用和模型上下文协议 (MCP)。
 */
public class AgentExample {

    public static void main(String[] args) throws Exception {
        // 创建模型实例
        String apiKey = System.getenv("AI_DASHSCOPE_API_KEY");
        DashScopeApi dashScopeApi = DashScopeApi.builder()
                .apiKey(apiKey)
                .build();
        ChatModel chatModel = DashScopeChatModel.builder()
                .dashScopeApi(dashScopeApi)
                .build();


        // 创建 Agent
        ReactAgent agent = ReactAgent.builder()
                .name("weather_agent")
                .model(chatModel)
                .systemPrompt("You are a helpful assistant")
                .saver(new MemorySaver())
                .build();
        // 运行 Agent
        AssistantMessage call = agent.call("what is the weather in Hangzhou?");
        System.out.println(call.getText());

    }
}
