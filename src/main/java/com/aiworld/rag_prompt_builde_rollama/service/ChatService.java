package com.aiworld.rag_prompt_builde_rollama.service;

import com.aiworld.rag_prompt_builde_rollama.model.DocumentChunk;
import com.aiworld.rag_prompt_builde_rollama.prompt.PromptBuilder;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class ChatService {

    private final EmbeddingService embeddingService;
    private final OllamaLLMService llmService;

    public ChatService(EmbeddingService embeddingService, OllamaLLMService llmService) {
        this.embeddingService = embeddingService;
        this.llmService = llmService;
    }

    public String chat(String question) {

        List<DocumentChunk> chunks =
                embeddingService.semanticSearch(question, 3);
        String context = buildContext(chunks);
        String prompt = PromptBuilder.build(context, question);
        return llmService.ask(prompt);
    }

    public String buildContext(List<DocumentChunk> chunks) {
        return chunks.stream()
                .map(DocumentChunk::getContent)
                .collect(Collectors.joining("\n\n"));
    }
}
