package io.github.piotr_janczukowicz.github.api.search;

import com.fasterxml.jackson.annotation.JsonInclude;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitHubCommitSearchResultItemParent(
        @Nullable String url,
        @Nullable String htmlUrl,
        @Nullable String sha) {}
