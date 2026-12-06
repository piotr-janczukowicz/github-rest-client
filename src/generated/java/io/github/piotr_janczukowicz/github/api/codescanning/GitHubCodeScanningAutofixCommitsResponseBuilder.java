package io.github.piotr_janczukowicz.github.api.codescanning;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubCodeScanningAutofixCommitsResponseBuilder {

    private String targetRef;
    private String sha;

    private GitHubCodeScanningAutofixCommitsResponseBuilder() {}

    public static GitHubCodeScanningAutofixCommitsResponseBuilder builder() {
        return new GitHubCodeScanningAutofixCommitsResponseBuilder();
    }

    public static GitHubCodeScanningAutofixCommitsResponseBuilder builder(final GitHubCodeScanningAutofixCommitsResponse from) {
        return new GitHubCodeScanningAutofixCommitsResponseBuilder()
                .targetRef(from.targetRef())
                .sha(from.sha());
    }

    public GitHubCodeScanningAutofixCommitsResponseBuilder targetRef(final String targetRef) {
        this.targetRef = targetRef;
        return this;
    }

    public GitHubCodeScanningAutofixCommitsResponseBuilder sha(final String sha) {
        this.sha = sha;
        return this;
    }

    public GitHubCodeScanningAutofixCommitsResponse build() {
        return new GitHubCodeScanningAutofixCommitsResponse(targetRef, sha);
    }
}
