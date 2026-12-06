package io.github.piotr_janczukowicz.github.api.issues;

import com.fasterxml.jackson.annotation.JsonInclude;
import java.util.List;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitHubIssueUpdateSuggestions(
        @Nullable List<GitHubIssueUpdateTypeSuggestion> type,
        @Nullable List<GitHubIssueUpdateFieldSuggestion> issueFieldValues,
        @Nullable List<GitHubIssueUpdateLabelSuggestion> labels,
        @Nullable List<GitHubIssueUpdateAssigneeSuggestion> assignees,
        @Nullable List<GitHubIssueUpdateStateSuggestion> state) {}
