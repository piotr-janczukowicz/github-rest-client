package io.github.piotr_janczukowicz.github.api.repositories;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import io.github.piotr_janczukowicz.github.api.common.GitHubSimpleUser;
import java.time.Instant;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
@RecordBuilder
public record GitHubRepositoryActivity(
        long id,
        String nodeId,
        String before,
        String after,
        String ref,
        Instant timestamp,
        GitHubRepositoryActivityType activityType,
        @JsonInclude(JsonInclude.Include.ALWAYS) @Nullable GitHubSimpleUser actor) {
    public GitHubRepositoryActivity {
        requireNonNull(nodeId, "nodeId");
        requireNonNull(before, "before");
        requireNonNull(after, "after");
        requireNonNull(ref, "ref");
        requireNonNull(timestamp, "timestamp");
        requireNonNull(activityType, "activityType");
    }
}
