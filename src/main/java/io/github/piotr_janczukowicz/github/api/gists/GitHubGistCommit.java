package io.github.piotr_janczukowicz.github.api.gists;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import io.github.piotr_janczukowicz.github.api.common.GitHubSimpleUser;
import java.time.Instant;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
@RecordBuilder
public record GitHubGistCommit(
        String url,
        String version,
        @JsonInclude(JsonInclude.Include.ALWAYS) @Nullable GitHubSimpleUser user,
        GitHubGistCommitChangeStatus changeStatus,
        Instant committedAt) {
    public GitHubGistCommit {
        requireNonNull(url, "url");
        requireNonNull(version, "version");
        requireNonNull(changeStatus, "changeStatus");
        requireNonNull(committedAt, "committedAt");
    }
}
