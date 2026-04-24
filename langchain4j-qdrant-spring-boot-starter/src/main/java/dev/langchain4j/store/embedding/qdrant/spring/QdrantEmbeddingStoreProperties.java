package dev.langchain4j.store.embedding.qdrant.spring;

import org.springframework.boot.context.properties.ConfigurationProperties;

/**
 * Configuration properties for the Qdrant embedding store.
 * <p>
 * Maps to the {@code langchain4j.qdrant} prefix in application.properties / application.yml.
 *
 * @see <a href="https://docs.langchain4j.dev/integrations/embedding-stores/qdrant/">Qdrant integration docs</a>
 */
@ConfigurationProperties(prefix = QdrantEmbeddingStoreProperties.PREFIX)
public class QdrantEmbeddingStoreProperties {

    static final String PREFIX = "langchain4j.qdrant";
    static final String DEFAULT_HOST = "localhost";
    static final int DEFAULT_GRPC_PORT = 6334;
    static final String DEFAULT_COLLECTION_NAME = "langchain4j_collection";
    static final String DEFAULT_PAYLOAD_TEXT_KEY = "text_segment";

    private String host;
    private Integer port;
    private Boolean useTls;
    private String collectionName;
    private String payloadTextKey;
    private String apiKey;
    private Integer timeout;

    public String getHost() {
        return host;
    }

    public void setHost(String host) {
        this.host = host;
    }

    public Integer getPort() {
        return port;
    }

    public void setPort(Integer port) {
        this.port = port;
    }

    public Boolean getUseTls() {
        return useTls;
    }

    public void setUseTls(Boolean useTls) {
        this.useTls = useTls;
    }

    public String getCollectionName() {
        return collectionName;
    }

    public void setCollectionName(String collectionName) {
        this.collectionName = collectionName;
    }

    public String getPayloadTextKey() {
        return payloadTextKey;
    }

    public void setPayloadTextKey(String payloadTextKey) {
        this.payloadTextKey = payloadTextKey;
    }

    public String getApiKey() {
        return apiKey;
    }

    public void setApiKey(String apiKey) {
        this.apiKey = apiKey;
    }

    public Integer getTimeout() {
        return timeout;
    }

    public void setTimeout(Integer timeout) {
        this.timeout = timeout;
    }
}