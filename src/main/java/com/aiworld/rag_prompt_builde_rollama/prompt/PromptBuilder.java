package com.aiworld.rag_prompt_builde_rollama.prompt;

public class PromptBuilder {

    public static String build(String context, String question) {
        return """
        You are a helpful AI assistant.
        Answer ONLY using the provided context.
        If the answer is not present in the context, say:
        "I don't know based on the provided documents."

        CONTEXT:
        %s

        USER QUESTION:
        %s
        """.formatted(context, question);
    }
}
