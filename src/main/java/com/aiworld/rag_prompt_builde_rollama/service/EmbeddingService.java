package com.aiworld.rag_prompt_builde_rollama.service;

import com.aiworld.rag_prompt_builde_rollama.model.DocumentChunk;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class EmbeddingService {


    private final VectorStoreService vectorStore;
    private final MockEmbeddingClient mockEmbeddingClient;


    public EmbeddingService(VectorStoreService vectorStore, MockEmbeddingClient mockEmbeddingClient) {
        this.vectorStore = vectorStore;
        this.mockEmbeddingClient = mockEmbeddingClient;
    }

    public List<DocumentChunk> generateSingleEmbedding(
            List<DocumentChunk> chunks) {

        List<DocumentChunk> enriched = new ArrayList<>();
        for (DocumentChunk chunk : chunks) {
            List<Double> embedding =
                    mockEmbeddingClient.generateEmbedding(chunk.getContent());

            enriched.add(new DocumentChunk(
                    chunk.getIndex(),
                    chunk.getContent(),
                    embedding
            ));
        }

        vectorStore.save(enriched);
        return enriched;
    }

    public List<DocumentChunk> semanticSearch(String query, int topK) {
        List<Double> queryEmbedding =
                mockEmbeddingClient.generateEmbedding(query);
        return vectorStore.search(queryEmbedding, topK);
    }
}