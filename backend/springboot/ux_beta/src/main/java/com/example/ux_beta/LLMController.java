package com.example.ux_beta;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.time.Instant;

@RestController
@RequestMapping("/api/llm")
public class LLMController {
    @Autowired
    private LLMService llmService;
    @Autowired
    private QuestionRepository questionRepository;

    @PostMapping("/query")
    public QueryResponse queryLLM(@RequestBody QueryRequest request) {
        // Save the question to the database
        Question q = new Question();
        q.setTitle(request.getQuestion());
        q.setCreatedAt(Instant.now());
        // Optionally set other fields (status, etc.)
        q = questionRepository.save(q);

        // Call FastAPI and get the LLM response
        QueryResponse llmResponse = llmService.queryLLM(request);

        // Save the LLM answer to the question
        q.setResponse(llmResponse.getAnswer());
        questionRepository.save(q);

        return llmResponse;
    }
} 