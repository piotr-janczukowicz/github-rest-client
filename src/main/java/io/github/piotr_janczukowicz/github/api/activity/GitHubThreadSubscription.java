package io.github.piotr_janczukowicz.github.api.activity;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import java.time.Instant;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
@RecordBuilder
public record GitHubThreadSubscription(
        boolean subscribed,
        boolean ignored,
        @JsonInclude(JsonInclude.Include.ALWAYS) @Nullable String reason,
        @JsonInclude(JsonInclude.Include.ALWAYS) @Nullable Instant createdAt,
        String url,
        @Nullable String threadUrl,
        @Nullable String repositoryUrl) {
    public GitHubThreadSubscription {
        requireNonNull(url, "url");
    }
}
