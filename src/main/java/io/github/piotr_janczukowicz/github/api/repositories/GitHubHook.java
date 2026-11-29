package io.github.piotr_janczukowicz.github.api.repositories;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import io.github.piotr_janczukowicz.github.api.common.GitHubWebhookConfig;
import java.time.Instant;
import java.util.List;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
@RecordBuilder
public record GitHubHook(
        String type,
        long id,
        String name,
        boolean active,
        List<String> events,
        GitHubWebhookConfig config,
        Instant updatedAt,
        Instant createdAt,
        String url,
        String testUrl,
        String pingUrl,
        @Nullable String deliveriesUrl,
        GitHubHookResponse lastResponse) {
    public GitHubHook {
        requireNonNull(type, "type");
        requireNonNull(name, "name");
        requireNonNull(events, "events");
        requireNonNull(config, "config");
        requireNonNull(updatedAt, "updatedAt");
        requireNonNull(createdAt, "createdAt");
        requireNonNull(url, "url");
        requireNonNull(testUrl, "testUrl");
        requireNonNull(pingUrl, "pingUrl");
        requireNonNull(lastResponse, "lastResponse");
    }
}
