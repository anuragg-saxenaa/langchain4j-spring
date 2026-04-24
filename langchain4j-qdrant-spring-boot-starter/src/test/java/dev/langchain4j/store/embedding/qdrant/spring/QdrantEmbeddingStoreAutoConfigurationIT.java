package dev.langchain4j.store.embedding.qdrant.spring;

import dev.langchain4j.data.segment.TextSegment;
import dev.langchain4j.store.embedding.EmbeddingStore;
import dev.langchain4j.store.embedding.qdrant.QdrantEmbeddingStore;
import dev.langchain4j.store.embedding.spring.EmbeddingStoreAutoConfigurationIT;
import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.BeforeEach;
import org.testcontainers.qdrant.QdrantContainer;

import static dev.langchain4j.internal.Utils.randomUUID;

class QdrantEmbeddingStoreAutoConfigurationIT extends EmbeddingStoreAutoConfigurationIT {

    static QdrantContainer qdrant = new QdrantContainer("qdrant/qdrant:v1.12.0");

    private String collectionName;

    @BeforeEach
    void setCollectionName() {
        collectionName = "langchain4j_" + randomUUID().replace("-", "_");
    }

    @BeforeAll
    static void startContainer() {
        qdrant.start();
    }

    @AfterAll
    static void stopContainer() {
        qdrant.stop();
    }

    @Override
    protected Class<?> autoConfigurationClass() {
        return QdrantEmbeddingStoreAutoConfiguration.class;
    }

    @Override
    protected Class<? extends EmbeddingStore<TextSegment>> embeddingStoreClass() {
        return QdrantEmbeddingStore.class;
    }

    @Override
    protected String[] properties() {
        return new String[]{
                "langchain4j.qdrant.host=" + qdrant.getHost(),
                "langchain4j.qdrant.port=" + qdrant.getMappedPort(6334),
                "langchain4j.qdrant.collectionName=" + collectionName
        };
    }

    @Override
    protected String dimensionPropertyKey() {
        return "langchain4j.qdrant.dimension";
    }
}