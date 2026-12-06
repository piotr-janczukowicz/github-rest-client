package io.github.piotr_janczukowicz.github.api.gitdatabase;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonInclude;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitHubBlob(
        String content,
        String encoding,
        String url,
        String sha,
        @JsonInclude(JsonInclude.Include.ALWAYS) @Nullable Long size,
        String nodeId,
        @Nullable String highlightedContent) {
    public GitHubBlob {
        requireNonNull(content, "content");
        requireNonNull(encoding, "encoding");
        requireNonNull(url, "url");
        requireNonNull(sha, "sha");
        requireNonNull(nodeId, "nodeId");
    }
}
