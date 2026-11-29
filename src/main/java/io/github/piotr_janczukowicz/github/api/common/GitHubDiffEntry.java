package io.github.piotr_janczukowicz.github.api.common;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
@RecordBuilder
public record GitHubDiffEntry(
        @JsonInclude(JsonInclude.Include.ALWAYS) @Nullable String sha,
        String filename,
        GitHubDiffEntryStatus status,
        int additions,
        int deletions,
        int changes,
        String blobUrl,
        String rawUrl,
        String contentsUrl,
        @Nullable String patch,
        @Nullable String previousFilename) {
    public GitHubDiffEntry {
        requireNonNull(filename, "filename");
        requireNonNull(status, "status");
        requireNonNull(blobUrl, "blobUrl");
        requireNonNull(rawUrl, "rawUrl");
        requireNonNull(contentsUrl, "contentsUrl");
    }
}
