package io.github.piotr_janczukowicz.github.api.actions;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import java.util.List;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
@RecordBuilder
public record GitHubRunner(
        long id,
        @Nullable Long runnerGroupId,
        String name,
        String os,
        String status,
        boolean busy,
        List<GitHubRunnerLabel> labels,
        @Nullable Boolean ephemeral,
        @Nullable String version) {
    public GitHubRunner {
        requireNonNull(name, "name");
        requireNonNull(os, "os");
        requireNonNull(status, "status");
        requireNonNull(labels, "labels");
    }
}
