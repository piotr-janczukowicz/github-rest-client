package io.github.piotr_janczukowicz.github.api.common;

import com.fasterxml.jackson.annotation.JsonInclude;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitHubWebhookConfig(
        @Nullable String url,
        @Nullable String contentType,
        @Nullable String secret,
        @Nullable GitHubWebhookConfigInsecureSsl insecureSsl) {
    /**
     * Describes this record without its secret.
     *
     * @return text with {@code secret} redacted
     */
    @Override
    public String toString() {
        return "GitHubWebhookConfig[url=" + url + ", contentType=" + contentType + ", secret=<redacted>, insecureSsl="
                + insecureSsl + "]";
    }
}
