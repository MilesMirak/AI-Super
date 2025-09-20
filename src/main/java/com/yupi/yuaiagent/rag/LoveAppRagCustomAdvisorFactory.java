package com.yupi.yuaiagent.rag;

import org.springframework.ai.chat.client.advisor.RetrievalAugmentationAdvisor;
import org.springframework.ai.chat.client.advisor.api.Advisor;
import org.springframework.ai.rag.retrieval.search.VectorStoreDocumentRetriever;
import org.springframework.ai.vectorstore.VectorStore;
import org.springframework.ai.vectorstore.filter.Filter;
import org.springframework.ai.vectorstore.filter.FilterExpressionBuilder;

/**
 * 创建自定义的 Rag 的检索增强顾问的工厂（工厂模式）
 */
public class LoveAppRagCustomAdvisorFactory{
    /**
     * 创建自定义的 Rag 的检索增强顾问
     * @param vectorStore
     * @param status
     * @return
     */
    public static Advisor createLoveAppRagCustomAdvisor(VectorStore vectorStore,String status) {
        //过滤表达式(过滤特定状态)
        Filter.Expression expression = new FilterExpressionBuilder()
                .eq("status", status)
                .build();

        //用向量数据库的文档检索器
        VectorStoreDocumentRetriever storeDocumentRetriever = VectorStoreDocumentRetriever.builder()
                .vectorStore(vectorStore)
                //添加过滤表达式
                .filterExpression(expression)
                //相似度阈值
                .similarityThreshold(0.5)
                //返回文档数量
                .topK(3)
                .build();

        return RetrievalAugmentationAdvisor.builder()
                //文档检索器
                .documentRetriever(storeDocumentRetriever)
                //文档增强器(空上下文时，给固定回复)
                .queryAugmenter(LoveAppContextualQueryAugmenterFactory.createLoveAppContextualQueryAugmenter())
                .build();

    }
}
