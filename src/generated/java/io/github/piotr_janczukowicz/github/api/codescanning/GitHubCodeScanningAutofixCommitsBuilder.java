package io.github.piotr_janczukowicz.github.api.codescanning;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubCodeScanningAutofixCommitsBuilder {

    private String targetRef;
    private String message;

    private GitHubCodeScanningAutofixCommitsBuilder() {}

    public static GitHubCodeScanningAutofixCommitsBuilder builder() {
        return new GitHubCodeScanningAutofixCommitsBuilder();
    }

    public static GitHubCodeScanningAutofixCommitsBuilder builder(final GitHubCodeScanningAutofixCommits from) {
        return new GitHubCodeScanningAutofixCommitsBuilder()
                .targetRef(from.targetRef())
                .message(from.message());
    }

    public GitHubCodeScanningAutofixCommitsBuilder targetRef(final String targetRef) {
        this.targetRef = targetRef;
        return this;
    }

    public GitHubCodeScanningAutofixCommitsBuilder message(final String message) {
        this.message = message;
        return this;
    }

    public GitHubCodeScanningAutofixCommits build() {
        return new GitHubCodeScanningAutofixCommits(targetRef, message);
    }
}
