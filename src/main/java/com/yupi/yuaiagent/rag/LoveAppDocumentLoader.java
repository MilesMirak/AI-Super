package com.yupi.yuaiagent.rag;

import lombok.extern.slf4j.Slf4j;
import org.commonmark.renderer.markdown.MarkdownRenderer;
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
 * 恋爱大师应用文档加载器
 */
@Component
@Slf4j
public class LoveAppDocumentLoader {
    private final ResourcePatternResolver resourcePatternResolver;

    public LoveAppDocumentLoader(ResourcePatternResolver resourcePatternResolver) {
        this.resourcePatternResolver = resourcePatternResolver;
    }
    /**
     * 加载多篇 Markdown 文档
     */
    public List<Document> loadMarkdownDocuments() {
        List<Document> documents = new ArrayList<>();
        try {
            Resource[] resources = resourcePatternResolver.getResources("classpath:document/*.md");
            for (Resource resource : resources){
                String filename = resource.getFilename();
                String status = filename.substring(filename.length() - 6, filename.length() - 4);
                MarkdownDocumentReaderConfig config = MarkdownDocumentReaderConfig.builder()
                        .withHorizontalRuleCreateDocument(true)
                        .withIncludeCodeBlock(false)
                        .withIncludeBlockquote(false)
                        // 添加额外的元数据（文件名） 可以在后面实现按文件名搜索
                        .withAdditionalMetadata("filename", filename)
                        // 添加额外的元数据（状态） 可以在后面实现按文件名搜索
                        .withAdditionalMetadata("status", status)
                        .build();
                MarkdownDocumentReader reader=new MarkdownDocumentReader(resource,config);
                documents.addAll(reader.get());
            }
        } catch (IOException e) {
            log.error("Markdown 文档加载失败: " + e);
        }
        return documents;
    }
}
