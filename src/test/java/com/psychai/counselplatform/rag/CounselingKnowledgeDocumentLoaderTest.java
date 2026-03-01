package com.psychai.counselplatform.rag;

import jakarta.annotation.Resource;
import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest
class CounselingKnowledgeDocumentLoaderTest {

    @Resource
    private CounselingKnowledgeDocumentLoader counselingKnowledgeDocumentLoader;

    @Test
    void loadMarkdowns() {
        counselingKnowledgeDocumentLoader.loadMarkdowns();
    }
}
