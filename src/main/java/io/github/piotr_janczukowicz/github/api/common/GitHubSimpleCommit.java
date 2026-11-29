package io.github.piotr_janczukowicz.github.api.common;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import java.time.Instant;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
@RecordBuilder
public record GitHubSimpleCommit(
        String id,
        String treeId,
        String message,
        Instant timestamp,
        @JsonInclude(JsonInclude.Include.ALWAYS) @Nullable GitHubSimpleCommitPerson author,
        @JsonInclude(JsonInclude.Include.ALWAYS) @Nullable GitHubSimpleCommitPerson committer) {
    public GitHubSimpleCommit {
        requireNonNull(id, "id");
        requireNonNull(treeId, "treeId");
        requireNonNull(message, "message");
        requireNonNull(timestamp, "timestamp");
    }
}
