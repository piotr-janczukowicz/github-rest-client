package io.github.piotr_janczukowicz.github.api.codescanning;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.github.api.common.GitHubIssueType;
import io.github.piotr_janczukowicz.github.api.common.GitHubSimpleRepository;

@Generated
public final class GitHubCodeScanningAlertLinkedIssueBuilder {

    private int number;
    private String title;
    private String state;
    private String url;
    private String htmlUrl;
    private GitHubSimpleRepository repository;
    private GitHubIssueType issueType;

    private GitHubCodeScanningAlertLinkedIssueBuilder() {}

    public static GitHubCodeScanningAlertLinkedIssueBuilder builder() {
        return new GitHubCodeScanningAlertLinkedIssueBuilder();
    }

    public static GitHubCodeScanningAlertLinkedIssueBuilder builder(final GitHubCodeScanningAlertLinkedIssue from) {
        return new GitHubCodeScanningAlertLinkedIssueBuilder()
                .number(from.number())
                .title(from.title())
                .state(from.state())
                .url(from.url())
                .htmlUrl(from.htmlUrl())
                .repository(from.repository())
                .issueType(from.issueType());
    }

    public GitHubCodeScanningAlertLinkedIssueBuilder number(final int number) {
        this.number = number;
        return this;
    }

    public GitHubCodeScanningAlertLinkedIssueBuilder title(final String title) {
        this.title = title;
        return this;
    }

    public GitHubCodeScanningAlertLinkedIssueBuilder state(final String state) {
        this.state = state;
        return this;
    }

    public GitHubCodeScanningAlertLinkedIssueBuilder url(final String url) {
        this.url = url;
        return this;
    }

    public GitHubCodeScanningAlertLinkedIssueBuilder htmlUrl(final String htmlUrl) {
        this.htmlUrl = htmlUrl;
        return this;
    }

    public GitHubCodeScanningAlertLinkedIssueBuilder repository(final GitHubSimpleRepository repository) {
        this.repository = repository;
        return this;
    }

    public GitHubCodeScanningAlertLinkedIssueBuilder issueType(final GitHubIssueType issueType) {
        this.issueType = issueType;
        return this;
    }

    public GitHubCodeScanningAlertLinkedIssue build() {
        return new GitHubCodeScanningAlertLinkedIssue(number, title, state, url, htmlUrl, repository, issueType);
    }
}
