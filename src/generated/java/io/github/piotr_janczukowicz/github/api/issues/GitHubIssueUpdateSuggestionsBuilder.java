package io.github.piotr_janczukowicz.github.api.issues;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitHubIssueUpdateSuggestionsBuilder {

    private List<GitHubIssueUpdateTypeSuggestion> type;
    private List<GitHubIssueUpdateFieldSuggestion> issueFieldValues;
    private List<GitHubIssueUpdateLabelSuggestion> labels;
    private List<GitHubIssueUpdateAssigneeSuggestion> assignees;
    private List<GitHubIssueUpdateStateSuggestion> state;

    private GitHubIssueUpdateSuggestionsBuilder() {}

    public static GitHubIssueUpdateSuggestionsBuilder builder() {
        return new GitHubIssueUpdateSuggestionsBuilder();
    }

    public static GitHubIssueUpdateSuggestionsBuilder builder(final GitHubIssueUpdateSuggestions from) {
        return new GitHubIssueUpdateSuggestionsBuilder()
                .type(from.type())
                .issueFieldValues(from.issueFieldValues())
                .labels(from.labels())
                .assignees(from.assignees())
                .state(from.state());
    }

    public GitHubIssueUpdateSuggestionsBuilder type(final List<GitHubIssueUpdateTypeSuggestion> type) {
        this.type = type;
        return this;
    }

    public GitHubIssueUpdateSuggestionsBuilder issueFieldValues(final List<GitHubIssueUpdateFieldSuggestion> issueFieldValues) {
        this.issueFieldValues = issueFieldValues;
        return this;
    }

    public GitHubIssueUpdateSuggestionsBuilder labels(final List<GitHubIssueUpdateLabelSuggestion> labels) {
        this.labels = labels;
        return this;
    }

    public GitHubIssueUpdateSuggestionsBuilder assignees(final List<GitHubIssueUpdateAssigneeSuggestion> assignees) {
        this.assignees = assignees;
        return this;
    }

    public GitHubIssueUpdateSuggestionsBuilder state(final List<GitHubIssueUpdateStateSuggestion> state) {
        this.state = state;
        return this;
    }

    public GitHubIssueUpdateSuggestions build() {
        return new GitHubIssueUpdateSuggestions(type, issueFieldValues, labels, assignees, state);
    }
}
