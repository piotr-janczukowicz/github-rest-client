package io.github.piotr_janczukowicz.github.api.activity;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import io.github.piotr_janczukowicz.github.api.common.GitHubMinimalRepository;
import java.time.Instant;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
@RecordBuilder
public record GitHubThread(
        String id,
        GitHubMinimalRepository repository,
        GitHubThreadSubject subject,
        String reason,
        boolean unread,

        Instant updatedAt,

        @JsonInclude(JsonInclude.Include.ALWAYS) @Nullable Instant lastReadAt,

        String url,
        String subscriptionUrl) {
    public GitHubThread {
        requireNonNull(id, "id");
        requireNonNull(repository, "repository");
        requireNonNull(subject, "subject");
        requireNonNull(reason, "reason");
        requireNonNull(updatedAt, "updatedAt");
        requireNonNull(url, "url");
        requireNonNull(subscriptionUrl, "subscriptionUrl");
    }
}
