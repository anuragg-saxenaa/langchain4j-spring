package dev.langchain4j.store.embedding.qdrant.spring;

import dev.langchain4j.model.embedding.EmbeddingModel;
import dev.langchain4j.store.embedding.qdrant.QdrantEmbeddingStore;
import org.springframework.boot.autoconfigure.AutoConfiguration;
import org.springframework.boot.autoconfigure.condition.ConditionalOnMissingBean;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.boot.context.properties.EnableConfigurationProperties;
import org.springframework.context.annotation.Bean;
import org.springframework.lang.Nullable;

import java.util.Optional;

import static dev.langchain4j.store.embedding.qdrant.spring.QdrantEmbeddingStoreProperties.*;

@AutoConfiguration
@EnableConfigurationProperties(QdrantEmbeddingStoreProperties.class)
@ConditionalOnProperty(prefix = PREFIX, name = "enabled", havingValue = "true", matchIfMissing = true)
public class QdrantEmbeddingStoreAutoConfiguration {

    @Bean
    @ConditionalOnMissingBean
    public QdrantEmbeddingStore qdrantEmbeddingStore(QdrantEmbeddingStoreProperties properties,
                                                      @Nullable EmbeddingModel embeddingModel) {
        String host = Optional.ofNullable(properties.getHost()).orElse(DEFAULT_HOST);
        Integer port = Optional.ofNullable(properties.getPort()).orElse(DEFAULT_GRPC_PORT);
        Boolean useTls = Optional.ofNullable(properties.getUseTls()).orElse(false);
        String collectionName = Optional.ofNullable(properties.getCollectionName()).orElse(DEFAULT_COLLECTION_NAME);
        String payloadTextKey = Optional.ofNullable(properties.getPayloadTextKey()).orElse(DEFAULT_PAYLOAD_TEXT_KEY);
        String apiKey = properties.getApiKey();

        return QdrantEmbeddingStore.builder()
                .host(host)
                .port(port)
                .useTls(useTls)
                .collectionName(collectionName)
                .payloadTextKey(payloadTextKey)
                .apiKey(apiKey)
                .build();
    }
}