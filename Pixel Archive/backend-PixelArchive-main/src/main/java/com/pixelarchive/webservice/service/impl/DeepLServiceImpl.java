package com.pixelarchive.webservice.service.impl;

import com.pixelarchive.webservice.dto.DeepLResponse;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.MediaType;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;
import reactor.core.publisher.Mono;
import org.springframework.cache.annotation.Cacheable;

@Service
public class DeepLServiceImpl {

    private final WebClient client;
    private final String apiKey;

    public DeepLServiceImpl(
            WebClient.Builder builder,
            @Value("${deepl.api.base-url}") String apiUrl,
            @Value("${deepl.api.key}") String apiKey
    ) {
        this.client = builder.baseUrl(apiUrl).build();
        this.apiKey = apiKey;
    }

    @Cacheable(value = "translations", key = "#text + ':' + #targetLang")
    public Mono<String> translate(String text, String targetLang) {
        return client.post()
                .contentType(MediaType.APPLICATION_FORM_URLENCODED)
                .bodyValue("auth_key=" + apiKey +
                        "&text=" + encode(text) +
                        "&target_lang=" + targetLang.toUpperCase())
                .retrieve()
                .bodyToMono(DeepLResponse.class)
                .map(resp -> resp.getTranslations().get(0).getText());
    }

    private String encode(String text) {
        return java.net.URLEncoder.encode(text, java.nio.charset.StandardCharsets.UTF_8);
    }
}
