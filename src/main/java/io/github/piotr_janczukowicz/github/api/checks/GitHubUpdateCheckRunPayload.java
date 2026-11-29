package io.github.piotr_janczukowicz.github.api.checks;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireSizeAtMost;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import io.github.piotr_janczukowicz.util.ListUtils;
import java.time.Instant;
import java.util.List;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
@RecordBuilder
public record GitHubUpdateCheckRunPayload(
        @Nullable String name,
        @Nullable String detailsUrl,
        @Nullable String externalId,
        @Nullable Instant startedAt,
        @Nullable GitHubUpdateCheckRunStatus status,
        @Nullable GitHubUpdateCheckRunConclusion conclusion,
        @Nullable Instant completedAt,
        @Nullable GitHubUpdateCheckRunOutput output,
        @Nullable List<GitHubUpdateCheckRunAction> actions) {
    public GitHubUpdateCheckRunPayload {
        actions = ListUtils.copy(requireSizeAtMost(actions, 3, "actions"));
        if (status == GitHubUpdateCheckRunStatus.COMPLETED && conclusion == null) {
            throw new IllegalArgumentException("conclusion is required when status is completed");
        }
    }
}
