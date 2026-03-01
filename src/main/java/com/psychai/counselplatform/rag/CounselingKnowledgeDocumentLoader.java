package com.psychai.counselplatform.rag;

import lombok.extern.slf4j.Slf4j;
import org.springframework.ai.document.Document;
import org.springframework.ai.reader.markdown.MarkdownDocumentReader;
import org.springframework.ai.reader.markdown.config.MarkdownDocumentReaderConfig;
import org.springframework.core.io.Resource;
import org.springframework.core.io.support.ResourcePatternResolver;
import org.springframework.stereotype.Component;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

/**
 * 心理咨询平台知识文档加载器
 */
@Component
@Slf4j
public class CounselingKnowledgeDocumentLoader {

    private final ResourcePatternResolver resourcePatternResolver;

    public CounselingKnowledgeDocumentLoader(ResourcePatternResolver resourcePatternResolver) {
        this.resourcePatternResolver = resourcePatternResolver;
    }

    /**
     * 鍔犺浇澶氱瘒 Markdown 鏂囨。
     * @return
     */
    public List<Document> loadMarkdowns() {
        List<Document> allDocuments = new ArrayList<>();
        try {
            Resource[] resources = resourcePatternResolver.getResources("classpath:document/*.md");
            for (Resource resource : resources) {
                String filename = resource.getFilename();
                String category = extractCategory(filename);
                MarkdownDocumentReaderConfig config = MarkdownDocumentReaderConfig.builder()
                        .withHorizontalRuleCreateDocument(true)
                        .withIncludeCodeBlock(false)
                        .withIncludeBlockquote(false)
                        .withAdditionalMetadata("filename", filename)
                        .withAdditionalMetadata("category", category)
                        .build();
                MarkdownDocumentReader markdownDocumentReader = new MarkdownDocumentReader(resource, config);
                allDocuments.addAll(markdownDocumentReader.get());
            }
        } catch (IOException e) {
           log.error("Markdown 鏂囨。鍔犺浇澶辫触", e);
        }
        return allDocuments;
    }

    private static String extractCategory(String filename) {
        if (filename == null || filename.isBlank()) {
            return "general";
        }
        String name = filename.replaceAll("\\.(?i)md$", "");
        int lastSeparator = name.lastIndexOf(" - ");
        if (lastSeparator < 0) {
            lastSeparator = name.lastIndexOf("-");
        }
        if (lastSeparator >= 0 && lastSeparator + 1 < name.length()) {
            String category = name.substring(lastSeparator).replace("-", "").trim();
            if (!category.isBlank()) {
                return category;
            }
        }
        return "general";
    }
}
