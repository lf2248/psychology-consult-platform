package com.psychai.counselplatform.rag;

import jakarta.annotation.Resource;
import org.springframework.ai.document.Document;
import org.springframework.ai.embedding.EmbeddingModel;
import org.springframework.ai.vectorstore.SimpleVectorStore;
import org.springframework.ai.vectorstore.VectorStore;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.util.List;

/**
 * 鎭嬬埍澶у笀鍚戦噺鏁版嵁搴撻厤缃紙鍒濆鍖栧熀浜庡唴瀛樼殑鍚戦噺鏁版嵁搴?Bean锛? */
@Configuration
public class CounselingVectorStoreConfig {

    @Resource
    private CounselingKnowledgeDocumentLoader counselingKnowledgeDocumentLoader;

    @Resource
    private MyTokenTextSplitter myTokenTextSplitter;

    @Resource
    private MyKeywordEnricher myKeywordEnricher;

    @Bean
    VectorStore counselingVectorStore(EmbeddingModel dashscopeEmbeddingModel) {
        SimpleVectorStore simpleVectorStore = SimpleVectorStore.builder(dashscopeEmbeddingModel).build();
        // 鍔犺浇鏂囨。
        List<Document> documentList = counselingKnowledgeDocumentLoader.loadMarkdowns();
        // 鑷富鍒囧垎鏂囨。
//        List<Document> splitDocuments = myTokenTextSplitter.splitCustomized(documentList);
        // 鑷姩琛ュ厖鍏抽敭璇嶅厓淇℃伅
        List<Document> enrichedDocuments = myKeywordEnricher.enrichDocuments(documentList);
        simpleVectorStore.add(enrichedDocuments);
        return simpleVectorStore;
    }
}
