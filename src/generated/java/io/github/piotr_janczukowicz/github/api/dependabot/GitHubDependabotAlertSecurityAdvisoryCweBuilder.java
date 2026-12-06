package io.github.piotr_janczukowicz.github.api.dependabot;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubDependabotAlertSecurityAdvisoryCweBuilder {

    private String cweId;
    private String name;

    private GitHubDependabotAlertSecurityAdvisoryCweBuilder() {}

    public static GitHubDependabotAlertSecurityAdvisoryCweBuilder builder() {
        return new GitHubDependabotAlertSecurityAdvisoryCweBuilder();
    }

    public static GitHubDependabotAlertSecurityAdvisoryCweBuilder builder(final GitHubDependabotAlertSecurityAdvisoryCwe from) {
        return new GitHubDependabotAlertSecurityAdvisoryCweBuilder()
                .cweId(from.cweId())
                .name(from.name());
    }

    public GitHubDependabotAlertSecurityAdvisoryCweBuilder cweId(final String cweId) {
        this.cweId = cweId;
        return this;
    }

    public GitHubDependabotAlertSecurityAdvisoryCweBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitHubDependabotAlertSecurityAdvisoryCwe build() {
        return new GitHubDependabotAlertSecurityAdvisoryCwe(cweId, name);
    }
}
