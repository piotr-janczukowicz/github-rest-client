package io.github.piotr_janczukowicz.github.api.dependabot;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubDependabotAlertSecurityAdvisoryReferenceBuilder {

    private String url;

    private GitHubDependabotAlertSecurityAdvisoryReferenceBuilder() {}

    public static GitHubDependabotAlertSecurityAdvisoryReferenceBuilder builder() {
        return new GitHubDependabotAlertSecurityAdvisoryReferenceBuilder();
    }

    public static GitHubDependabotAlertSecurityAdvisoryReferenceBuilder builder(final GitHubDependabotAlertSecurityAdvisoryReference from) {
        return new GitHubDependabotAlertSecurityAdvisoryReferenceBuilder()
                .url(from.url());
    }

    public GitHubDependabotAlertSecurityAdvisoryReferenceBuilder url(final String url) {
        this.url = url;
        return this;
    }

    public GitHubDependabotAlertSecurityAdvisoryReference build() {
        return new GitHubDependabotAlertSecurityAdvisoryReference(url);
    }
}
