package io.github.piotr_janczukowicz.github.api.codescanning;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import io.github.piotr_janczukowicz.github.api.common.GitHubSimpleRepository;
import java.time.Instant;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
@RecordBuilder
public record GitHubPullRequestsOnAlerts(
        int number,
        long id,
        GitHubSimpleRepository repository,
        String title,
        GitHubPullRequestsOnAlertsState state,
        @JsonInclude(JsonInclude.Include.ALWAYS) @Nullable Instant mergedAt,
        String htmlUrl,
        String url,
        boolean draft) {
    public GitHubPullRequestsOnAlerts {
        requireNonNull(repository, "repository");
        requireNonNull(title, "title");
        requireNonNull(state, "state");
        requireNonNull(htmlUrl, "htmlUrl");
        requireNonNull(url, "url");
    }
}
