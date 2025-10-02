package com.yupi.yuaiagent.tools;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.test.context.SpringBootTest;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest
class WebSearchToolTest {
    @Value("${search-api.api-key}")
    private String apiKey;

    @Test
    void search() {
        WebSearchTool webSearchTool = new WebSearchTool(apiKey);
        String query="b站二次元最强的up是谁？";
        String result = webSearchTool.searchWeb(query);
        Assertions.assertNotNull(result);
    }
}