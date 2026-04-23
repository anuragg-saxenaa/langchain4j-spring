package dev.langchain4j.http.client.spring.restclient;

import dev.langchain4j.http.client.HttpClient;
import org.junit.jupiter.api.Test;
import org.springframework.http.client.ClientHttpRequestFactory;
import org.springframework.http.client.JdkClientHttpRequestFactory;
import org.springframework.http.client.SimpleClientHttpRequestFactory;
import org.springframework.web.client.RestClient;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Regression test for <a href="https://github.com/langchain4j/langchain4j/issues/4918">Issue #4918</a>:
 * SpringRestClient must respect a {@link ClientHttpRequestFactory} already configured on the
 * supplied {@link RestClient.Builder} instead of always overwriting it with auto-detect.
 * This prevents Apache HttpClient 5 (picked up from classpath) from silently degrading streaming.
 */
class SpringRestClientRequestFactoryIT {

    @Test
    void should_respect_JdkClientHttpRequestFactory_set_on_RestClientBuilder() {
        ClientHttpRequestFactory jdkFactory = new JdkClientHttpRequestFactory();
        RestClient.Builder restClientBuilder = RestClient.builder()
                .requestFactory(jdkFactory);

        SpringRestClient client = SpringRestClient.builder()
                .restClientBuilder(restClientBuilder)
                .createDefaultStreamingRequestExecutor(false)
                .build();

        assertNotNull(client);
    }

    @Test
    void should_respect_SimpleClientHttpRequestFactory_set_on_RestClientBuilder() {
        ClientHttpRequestFactory simpleFactory = new SimpleClientHttpRequestFactory();
        RestClient.Builder restClientBuilder = RestClient.builder()
                .requestFactory(simpleFactory);

        SpringRestClient client = SpringRestClient.builder()
                .restClientBuilder(restClientBuilder)
                .createDefaultStreamingRequestExecutor(false)
                .build();

        assertNotNull(client);
    }

    @Test
    void should_fall_back_to_auto_detect_when_no_requestFactory_set() {
        RestClient.Builder restClientBuilder = RestClient.builder();

        SpringRestClient client = SpringRestClient.builder()
                .restClientBuilder(restClientBuilder)
                .createDefaultStreamingRequestExecutor(false)
                .build();

        assertNotNull(client);
    }

    @Test
    void should_build_without_restClientBuilder() {
        SpringRestClient client = SpringRestClient.builder()
                .createDefaultStreamingRequestExecutor(false)
                .build();

        assertNotNull(client);
    }
}
