package io.github.piotr_janczukowicz.github.api.organizations;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import io.github.piotr_janczukowicz.github.api.common.GitHubWebhookConfigInsecureSsl;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
@RecordBuilder
public record GitHubCreateOrgWebhookConfig(
        String url,
        @Nullable String contentType,
        @Nullable String secret,
        @Nullable GitHubWebhookConfigInsecureSsl insecureSsl,
        @Nullable String username,
        @Nullable String password) {
    public GitHubCreateOrgWebhookConfig {
        requireNonNull(url, "url");
    }

    /**
     * Describes this record without its secret.
     *
     * @return text with {@code secret}, {@code password} redacted
     */
    @Override
    public String toString() {
        return "GitHubCreateOrgWebhookConfig[url=" + url + ", contentType=" + contentType
                + ", secret=<redacted>, insecureSsl=" + insecureSsl + ", username=" + username
                + ", password=<redacted>]";
    }
}
