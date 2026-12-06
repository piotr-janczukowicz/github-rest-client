package io.github.piotr_janczukowicz.github.api.dependabot;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubDependabotAlertSecurityAdvisoryIdentifierBuilder {

    private GitHubDependabotAlertSecurityAdvisoryIdentifierType type;
    private String value;

    private GitHubDependabotAlertSecurityAdvisoryIdentifierBuilder() {}

    public static GitHubDependabotAlertSecurityAdvisoryIdentifierBuilder builder() {
        return new GitHubDependabotAlertSecurityAdvisoryIdentifierBuilder();
    }

    public static GitHubDependabotAlertSecurityAdvisoryIdentifierBuilder builder(final GitHubDependabotAlertSecurityAdvisoryIdentifier from) {
        return new GitHubDependabotAlertSecurityAdvisoryIdentifierBuilder()
                .type(from.type())
                .value(from.value());
    }

    public GitHubDependabotAlertSecurityAdvisoryIdentifierBuilder type(final GitHubDependabotAlertSecurityAdvisoryIdentifierType type) {
        this.type = type;
        return this;
    }

    public GitHubDependabotAlertSecurityAdvisoryIdentifierBuilder value(final String value) {
        this.value = value;
        return this;
    }

    public GitHubDependabotAlertSecurityAdvisoryIdentifier build() {
        return new GitHubDependabotAlertSecurityAdvisoryIdentifier(type, value);
    }
}
