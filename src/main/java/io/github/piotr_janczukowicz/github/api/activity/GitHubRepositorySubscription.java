package io.github.piotr_janczukowicz.github.api.activity;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import java.time.Instant;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
@RecordBuilder
public record GitHubRepositorySubscription(
        boolean subscribed,
        boolean ignored,
        @JsonInclude(JsonInclude.Include.ALWAYS) @Nullable String reason,
        Instant createdAt,
        String url,
        String repositoryUrl) {
    public GitHubRepositorySubscription {
        requireNonNull(createdAt, "createdAt");
        requireNonNull(url, "url");
        requireNonNull(repositoryUrl, "repositoryUrl");
    }
}
