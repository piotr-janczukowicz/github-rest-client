package io.github.piotr_janczukowicz.github.api.gitdatabase;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
@RecordBuilder
public record GitHubGitTreeEntry(
        String path,
        String mode,
        String type,
        String sha,
        @Nullable Long size,
        @Nullable String url) {
    public GitHubGitTreeEntry {
        requireNonNull(path, "path");
        requireNonNull(mode, "mode");
        requireNonNull(type, "type");
        requireNonNull(sha, "sha");
    }
}
