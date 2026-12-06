package io.github.piotr_janczukowicz.github.api.issues;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.github.api.common.GitHubLink;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitHubTimelineEventLinks(GitHubLink html, GitHubLink pullRequest) {
    public GitHubTimelineEventLinks {
        requireNonNull(html, "html");
        requireNonNull(pullRequest, "pullRequest");
    }
}
