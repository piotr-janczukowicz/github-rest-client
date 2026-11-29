package io.github.piotr_janczukowicz.github.api.search;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import io.github.piotr_janczukowicz.github.api.common.GitHubMinimalRepository;
import java.time.Instant;
import java.util.List;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
@RecordBuilder
public record GitHubCodeSearchResultItem(
        String name,
        String path,
        String sha,
        String url,
        String gitUrl,
        String htmlUrl,
        GitHubMinimalRepository repository,
        double score,
        @Nullable Long fileSize,
        @Nullable String language,
        @Nullable Instant lastModifiedAt,
        @Nullable List<String> lineNumbers,
        @Nullable List<GitHubSearchTextMatchItem> textMatches) {
    public GitHubCodeSearchResultItem {
        requireNonNull(name, "name");
        requireNonNull(path, "path");
        requireNonNull(sha, "sha");
        requireNonNull(url, "url");
        requireNonNull(gitUrl, "gitUrl");
        requireNonNull(htmlUrl, "htmlUrl");
        requireNonNull(repository, "repository");
    }
}
