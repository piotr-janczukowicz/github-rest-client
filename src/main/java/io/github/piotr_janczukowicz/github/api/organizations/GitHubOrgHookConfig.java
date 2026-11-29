package io.github.piotr_janczukowicz.github.api.organizations;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
@RecordBuilder
public record GitHubOrgHookConfig(
        @Nullable String url,
        @Nullable String insecureSsl,
        @Nullable String contentType,
        @Nullable String secret) {
    /**
     * Describes this record without its secret.
     *
     * @return text with {@code secret} redacted
     */
    @Override
    public String toString() {
        return "GitHubOrgHookConfig[url=" + url + ", insecureSsl=" + insecureSsl + ", contentType=" + contentType
                + ", secret=<redacted>]";
    }
}
