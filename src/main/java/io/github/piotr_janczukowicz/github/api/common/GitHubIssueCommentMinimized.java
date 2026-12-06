package io.github.piotr_janczukowicz.github.api.common;

import com.fasterxml.jackson.annotation.JsonInclude;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitHubIssueCommentMinimized(
        @JsonInclude(JsonInclude.Include.ALWAYS) @Nullable String reason) {}
