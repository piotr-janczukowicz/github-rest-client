package io.github.piotr_janczukowicz.github.api.dependabot;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubDependabotDismissalRequestOrganizationBuilder {

    private Long id;
    private String name;

    private GitHubDependabotDismissalRequestOrganizationBuilder() {}

    public static GitHubDependabotDismissalRequestOrganizationBuilder builder() {
        return new GitHubDependabotDismissalRequestOrganizationBuilder();
    }

    public static GitHubDependabotDismissalRequestOrganizationBuilder builder(final GitHubDependabotDismissalRequestOrganization from) {
        return new GitHubDependabotDismissalRequestOrganizationBuilder()
                .id(from.id())
                .name(from.name());
    }

    public GitHubDependabotDismissalRequestOrganizationBuilder id(final Long id) {
        this.id = id;
        return this;
    }

    public GitHubDependabotDismissalRequestOrganizationBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitHubDependabotDismissalRequestOrganization build() {
        return new GitHubDependabotDismissalRequestOrganization(id, name);
    }
}
