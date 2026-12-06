package io.github.piotr_janczukowicz.github.api.issues;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.github.api.common.GitHubSimpleRepository;

@Generated
public final class GitHubIssueReferenceBuilder {

    private int number;
    private String title;
    private String state;
    private String stateReason;
    private GitHubSimpleRepository repository;
    private GitHubIssueReferenceIssueType issueType;

    private GitHubIssueReferenceBuilder() {}

    public static GitHubIssueReferenceBuilder builder() {
        return new GitHubIssueReferenceBuilder();
    }

    public static GitHubIssueReferenceBuilder builder(final GitHubIssueReference from) {
        return new GitHubIssueReferenceBuilder()
                .number(from.number())
                .title(from.title())
                .state(from.state())
                .stateReason(from.stateReason())
                .repository(from.repository())
                .issueType(from.issueType());
    }

    public GitHubIssueReferenceBuilder number(final int number) {
        this.number = number;
        return this;
    }

    public GitHubIssueReferenceBuilder title(final String title) {
        this.title = title;
        return this;
    }

    public GitHubIssueReferenceBuilder state(final String state) {
        this.state = state;
        return this;
    }

    public GitHubIssueReferenceBuilder stateReason(final String stateReason) {
        this.stateReason = stateReason;
        return this;
    }

    public GitHubIssueReferenceBuilder repository(final GitHubSimpleRepository repository) {
        this.repository = repository;
        return this;
    }

    public GitHubIssueReferenceBuilder issueType(final GitHubIssueReferenceIssueType issueType) {
        this.issueType = issueType;
        return this;
    }

    public GitHubIssueReference build() {
        return new GitHubIssueReference(number, title, state, stateReason, repository, issueType);
    }
}
