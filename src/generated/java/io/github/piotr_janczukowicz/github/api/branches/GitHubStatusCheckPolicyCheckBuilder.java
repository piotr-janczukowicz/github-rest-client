package io.github.piotr_janczukowicz.github.api.branches;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubStatusCheckPolicyCheckBuilder {

    private String context;
    private Long appId;

    private GitHubStatusCheckPolicyCheckBuilder() {}

    public static GitHubStatusCheckPolicyCheckBuilder builder() {
        return new GitHubStatusCheckPolicyCheckBuilder();
    }

    public static GitHubStatusCheckPolicyCheckBuilder builder(final GitHubStatusCheckPolicyCheck from) {
        return new GitHubStatusCheckPolicyCheckBuilder()
                .context(from.context())
                .appId(from.appId());
    }

    public GitHubStatusCheckPolicyCheckBuilder context(final String context) {
        this.context = context;
        return this;
    }

    public GitHubStatusCheckPolicyCheckBuilder appId(final Long appId) {
        this.appId = appId;
        return this;
    }

    public GitHubStatusCheckPolicyCheck build() {
        return new GitHubStatusCheckPolicyCheck(context, appId);
    }
}
