package dev.langchain4j.store.embedding.qdrant.spring;

import dev.langchain4j.store.embedding.qdrant.QdrantEmbeddingStore;
import org.junit.jupiter.api.Test;
import org.springframework.boot.autoconfigure.AutoConfigurations;
import org.springframework.boot.test.context.runner.ApplicationContextRunner;

import static org.assertj.core.api.Assertions.assertThat;

class QdrantEmbeddingStoreAutoConfigurationTest {

    private final ApplicationContextRunner contextRunner = new ApplicationContextRunner()
            .withConfiguration(AutoConfigurations.of(QdrantEmbeddingStoreAutoConfiguration.class));

    @Test
    void should_create_qdrant_embedding_store_bean() {
        contextRunner
                .withPropertyValues(
                        "langchain4j.qdrant.host=localhost",
                        "langchain4j.qdrant.port=6334",
                        "langchain4j.qdrant.collectionName=test_collection",
                        "langchain4j.qdrant.enabled=true"
                )
                .run(context -> {
                    assertThat(context).hasSingleBean(QdrantEmbeddingStore.class);
                    QdrantEmbeddingStore store = context.getBean(QdrantEmbeddingStore.class);
                    assertThat(store).isNotNull();
                });
    }

    @Test
    void should_create_qdrant_embedding_store_bean_with_api_key() {
        contextRunner
                .withPropertyValues(
                        "langchain4j.qdrant.host=qdrant.example.com",
                        "langchain4j.qdrant.port=6334",
                        "langchain4j.qdrant.collectionName=my_collection",
                        "langchain4j.qdrant.api-key=my-secret-key",
                        "langchain4j.qdrant.use-tls=true",
                        "langchain4j.qdrant.enabled=true"
                )
                .run(context -> {
                    assertThat(context).hasSingleBean(QdrantEmbeddingStore.class);
                    QdrantEmbeddingStore store = context.getBean(QdrantEmbeddingStore.class);
                    assertThat(store).isNotNull();
                });
    }

    @Test
    void should_not_create_bean_when_disabled() {
        contextRunner
                .withPropertyValues(
                        "langchain4j.qdrant.host=localhost",
                        "langchain4j.qdrant.port=6334",
                        "langchain4j.qdrant.collectionName=test",
                        "langchain4j.qdrant.enabled=false"
                )
                .run(context -> {
                    assertThat(context).doesNotHaveBean(QdrantEmbeddingStore.class);
                });
    }

    @Test
    void should_use_default_values_when_properties_not_set() {
        contextRunner
                .withPropertyValues("langchain4j.qdrant.collectionName=test_collection")
                .run(context -> {
                    assertThat(context).hasSingleBean(QdrantEmbeddingStore.class);
                    QdrantEmbeddingStore store = context.getBean(QdrantEmbeddingStore.class);
                    assertThat(store).isNotNull();
                });
    }

    @Test
    void should_not_create_multiple_beans() {
        // First context creates a bean
        contextRunner
                .withPropertyValues(
                        "langchain4j.qdrant.host=localhost",
                        "langchain4j.qdrant.port=6334",
                        "langchain4j.qdrant.collectionName=test1"
                )
                .run(context -> {
                    assertThat(context).hasSingleBean(QdrantEmbeddingStore.class);
                });

        // Second context should also create only one bean
        new ApplicationContextRunner()
                .withConfiguration(AutoConfigurations.of(QdrantEmbeddingStoreAutoConfiguration.class))
                .withPropertyValues(
                        "langchain4j.qdrant.host=localhost",
                        "langchain4j.qdrant.port=6334",
                        "langchain4j.qdrant.collectionName=test2"
                )
                .run(context -> {
                    assertThat(context).hasSingleBean(QdrantEmbeddingStore.class);
                });
    }
}