package io.github.piotr_janczukowicz.github.api.branches;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitHubProtectedBranchRequiredStatusCheckBuilder {

    private String url;
    private String enforcementLevel;
    private List<String> contexts;
    private List<GitHubStatusCheckPolicyCheck> checks;
    private String contextsUrl;
    private Boolean strict;

    private GitHubProtectedBranchRequiredStatusCheckBuilder() {}

    public static GitHubProtectedBranchRequiredStatusCheckBuilder builder() {
        return new GitHubProtectedBranchRequiredStatusCheckBuilder();
    }

    public static GitHubProtectedBranchRequiredStatusCheckBuilder builder(final GitHubProtectedBranchRequiredStatusCheck from) {
        return new GitHubProtectedBranchRequiredStatusCheckBuilder()
                .url(from.url())
                .enforcementLevel(from.enforcementLevel())
                .contexts(from.contexts())
                .checks(from.checks())
                .contextsUrl(from.contextsUrl())
                .strict(from.strict());
    }

    public GitHubProtectedBranchRequiredStatusCheckBuilder url(final String url) {
        this.url = url;
        return this;
    }

    public GitHubProtectedBranchRequiredStatusCheckBuilder enforcementLevel(final String enforcementLevel) {
        this.enforcementLevel = enforcementLevel;
        return this;
    }

    public GitHubProtectedBranchRequiredStatusCheckBuilder contexts(final List<String> contexts) {
        this.contexts = contexts;
        return this;
    }

    public GitHubProtectedBranchRequiredStatusCheckBuilder checks(final List<GitHubStatusCheckPolicyCheck> checks) {
        this.checks = checks;
        return this;
    }

    public GitHubProtectedBranchRequiredStatusCheckBuilder contextsUrl(final String contextsUrl) {
        this.contextsUrl = contextsUrl;
        return this;
    }

    public GitHubProtectedBranchRequiredStatusCheckBuilder strict(final Boolean strict) {
        this.strict = strict;
        return this;
    }

    public GitHubProtectedBranchRequiredStatusCheck build() {
        return new GitHubProtectedBranchRequiredStatusCheck(url, enforcementLevel, contexts, checks, contextsUrl, strict);
    }
}
