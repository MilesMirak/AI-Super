package com.yupi.yuaiagent.rag;

import jakarta.annotation.Resource;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.springframework.ai.document.Document;
import org.springframework.ai.vectorstore.SearchRequest;
import org.springframework.ai.vectorstore.VectorStore;
import org.springframework.boot.test.context.SpringBootTest;

import java.util.List;
import java.util.Map;

@SpringBootTest
class PgVectorVectorStoreConfigTest {

    @Resource(name = "pgVectorStore")
    private VectorStore pgVectorStore;
    @Test
    void pgVectorStore() {
        List<Document> documents =List.of(
                new Document(("小木"), Map.of("met1","met1")),
                new Document("小美"),
                new Document(("小固"), Map.of("met2","met2")));
        //文档加载到数据库
        pgVectorStore.add(documents);
        //相似度查询
        List<Document> similarDocuments = pgVectorStore.similaritySearch(SearchRequest.builder().query("小").topK(2).build());
        Assertions.assertNotNull(similarDocuments);
    }
}