package io.github.piotr_janczukowicz.github.api.checks;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubCreateSuitePayloadBuilder {

    private String headSha;

    private GitHubCreateSuitePayloadBuilder() {}

    public static GitHubCreateSuitePayloadBuilder builder() {
        return new GitHubCreateSuitePayloadBuilder();
    }

    public static GitHubCreateSuitePayloadBuilder builder(final GitHubCreateSuitePayload from) {
        return new GitHubCreateSuitePayloadBuilder()
                .headSha(from.headSha());
    }

    public GitHubCreateSuitePayloadBuilder headSha(final String headSha) {
        this.headSha = headSha;
        return this;
    }

    public GitHubCreateSuitePayload build() {
        return new GitHubCreateSuitePayload(headSha);
    }
}
