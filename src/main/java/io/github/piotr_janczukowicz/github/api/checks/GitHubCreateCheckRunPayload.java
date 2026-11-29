package io.github.piotr_janczukowicz.github.api.checks;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;
import static io.github.piotr_janczukowicz.util.ValidationUtils.requireSizeAtMost;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import io.github.piotr_janczukowicz.util.ListUtils;
import java.time.Instant;
import java.util.List;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
@RecordBuilder
public record GitHubCreateCheckRunPayload(
        String name,
        String headSha,
        @Nullable String detailsUrl,
        @Nullable String externalId,
        @Nullable GitHubCreateCheckRunStatus status,
        @Nullable Instant startedAt,
        @Nullable GitHubCreateCheckRunConclusion conclusion,
        @Nullable Instant completedAt,
        @Nullable GitHubCreateCheckRunOutput output,
        @Nullable List<GitHubCreateCheckRunAction> actions) {
    public GitHubCreateCheckRunPayload {
        requireNonNull(name, "name");
        requireNonNull(headSha, "headSha");
        actions = ListUtils.copy(requireSizeAtMost(actions, 3, "actions"));
        if (status == GitHubCreateCheckRunStatus.COMPLETED && conclusion == null) {
            throw new IllegalArgumentException("conclusion is required when status is completed");
        }
    }
}
