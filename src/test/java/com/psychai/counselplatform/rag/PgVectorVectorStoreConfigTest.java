package com.psychai.counselplatform.rag;

import jakarta.annotation.Resource;
import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;
import org.springframework.ai.document.Document;
import org.springframework.ai.vectorstore.SearchRequest;
import org.springframework.ai.vectorstore.VectorStore;
import org.springframework.boot.test.context.SpringBootTest;

import java.util.List;
import java.util.Map;

import static org.junit.jupiter.api.Assertions.assertNotNull;

@SpringBootTest
@Disabled("Requires PgVector configuration and database connection to run.")
class PgVectorVectorStoreConfigTest {

    @Resource
    private VectorStore pgVectorVectorStore;

    @Test
    void pgVectorVectorStore() {
        List<Document> documents = List.of(
                new Document("压力与焦虑会影响睡眠质量，可尝试睡前放松训练与睡眠卫生管理。", Map.of("meta1", "meta1")),
                new Document("情绪调节可以从识别触发因素、重建认知、行为激活等角度入手。"),
                new Document("当情绪困扰持续时间较长且影响功能时，建议寻求专业心理咨询支持。", Map.of("meta2", "meta2"))
        );

        pgVectorVectorStore.add(documents);
        List<Document> results = pgVectorVectorStore.similaritySearch(
                SearchRequest.builder().query("如何缓解失眠和压力？").topK(3).build()
        );
        assertNotNull(results);
    }
}
