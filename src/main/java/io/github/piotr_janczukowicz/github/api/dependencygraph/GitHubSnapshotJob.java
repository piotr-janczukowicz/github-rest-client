package io.github.piotr_janczukowicz.github.api.dependencygraph;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
@RecordBuilder
public record GitHubSnapshotJob(
        String id, String correlator, @Nullable String htmlUrl) {
    public GitHubSnapshotJob {
        requireNonNull(id, "id");
        requireNonNull(correlator, "correlator");
    }
}
