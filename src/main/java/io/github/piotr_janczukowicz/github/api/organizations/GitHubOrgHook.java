package io.github.piotr_janczukowicz.github.api.organizations;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import java.time.Instant;
import java.util.List;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
@RecordBuilder
public record GitHubOrgHook(
        long id,
        String url,
        String pingUrl,
        @Nullable String deliveriesUrl,
        String name,
        List<String> events,
        boolean active,
        GitHubOrgHookConfig config,
        Instant updatedAt,
        Instant createdAt,
        String type) {
    public GitHubOrgHook {
        requireNonNull(url, "url");
        requireNonNull(pingUrl, "pingUrl");
        requireNonNull(name, "name");
        requireNonNull(events, "events");
        requireNonNull(config, "config");
        requireNonNull(updatedAt, "updatedAt");
        requireNonNull(createdAt, "createdAt");
        requireNonNull(type, "type");
    }
}
