package com.aiworld.rag_prompt_builde_rollama.controller;

import com.aiworld.rag_prompt_builde_rollama.model.ChatRequest;
import com.aiworld.rag_prompt_builde_rollama.model.DocumentChunk;
import com.aiworld.rag_prompt_builde_rollama.model.SearchRequest;
import com.aiworld.rag_prompt_builde_rollama.model.SearchResponse;
import com.aiworld.rag_prompt_builde_rollama.service.ChatService;
import com.aiworld.rag_prompt_builde_rollama.service.ChunkingService;
import com.aiworld.rag_prompt_builde_rollama.service.DocumentService;
import com.aiworld.rag_prompt_builde_rollama.service.EmbeddingService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("api/rag")
public class RagController {


    @Autowired
    private DocumentService documentService;

    @Autowired
    private ChunkingService chunkingService;

    @Autowired
    EmbeddingService embeddingService;

    @Autowired
    ChatService chatService;

    @PostMapping("/upload")
    public List<DocumentChunk> upload(@RequestParam MultipartFile file) {
        String text = documentService.extractText(file);       // STEP-2
        List<DocumentChunk> chunks = chunkingService.chunkText(text); // STEP-3
        return embeddingService.generateSingleEmbedding(chunks);   // STEP-4
    }

    @PostMapping("/search")
    public List<SearchResponse> search(@RequestBody SearchRequest request) {
        return embeddingService.semanticSearch(
                        request.getQuery(),
                        request.getTopK()
                ).stream()
                .map(c -> new SearchResponse(c.getIndex(), c.getContent()))
                .toList();
    }

    @PostMapping("/chat")
    public Map<String, String> chat(@RequestBody ChatRequest request) {
        String res = chatService.chat(request.getQuestion());
        return Map.of("answer", res);
    }
}
