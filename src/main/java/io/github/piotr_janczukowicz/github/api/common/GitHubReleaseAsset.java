package io.github.piotr_janczukowicz.github.api.common;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import java.time.Instant;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
@RecordBuilder
public record GitHubReleaseAsset(
        String url,
        String browserDownloadUrl,
        long id,
        String nodeId,
        String name,
        @JsonInclude(JsonInclude.Include.ALWAYS) @Nullable String label,
        GitHubReleaseAssetState state,
        String contentType,
        long size,
        @JsonInclude(JsonInclude.Include.ALWAYS) @Nullable String digest,
        int downloadCount,
        Instant createdAt,
        Instant updatedAt,
        @JsonInclude(JsonInclude.Include.ALWAYS) @Nullable GitHubSimpleUser uploader) {
    public GitHubReleaseAsset {
        requireNonNull(url, "url");
        requireNonNull(browserDownloadUrl, "browserDownloadUrl");
        requireNonNull(nodeId, "nodeId");
        requireNonNull(name, "name");
        requireNonNull(state, "state");
        requireNonNull(contentType, "contentType");
        requireNonNull(createdAt, "createdAt");
        requireNonNull(updatedAt, "updatedAt");
    }
}
