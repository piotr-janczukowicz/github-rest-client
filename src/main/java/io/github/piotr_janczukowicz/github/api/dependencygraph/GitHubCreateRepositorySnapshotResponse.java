package io.github.piotr_janczukowicz.github.api.dependencygraph;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import java.time.Instant;

@JsonInclude(JsonInclude.Include.NON_NULL)
@RecordBuilder
public record GitHubCreateRepositorySnapshotResponse(long id, Instant createdAt, String result, String message) {

    public GitHubCreateRepositorySnapshotResponse {
        requireNonNull(createdAt, "createdAt");
        requireNonNull(result, "result");
        requireNonNull(message, "message");
    }
}
