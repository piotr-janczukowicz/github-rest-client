package io.github.piotr_janczukowicz.github.api.activity;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonTypeInfo;
import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import io.github.piotr_janczukowicz.github.api.common.GitHubLabel;
import io.github.piotr_janczukowicz.github.api.common.GitHubSimpleUser;
import java.util.List;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonTypeInfo(use = JsonTypeInfo.Id.NONE)
@RecordBuilder
public record GitHubPullRequestEvent(
        String action,
        int number,
        GitHubPullRequestEventPullRequest pullRequest,
        @Nullable GitHubSimpleUser assignee,
        @Nullable List<GitHubSimpleUser> assignees,
        @Nullable GitHubLabel label,
        @Nullable List<GitHubLabel> labels)
        implements GitHubEventPayload {
    public GitHubPullRequestEvent {
        requireNonNull(action, "action");
        requireNonNull(pullRequest, "pullRequest");
    }
}
