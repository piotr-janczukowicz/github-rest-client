package io.github.piotr_janczukowicz.github.api.organizations;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.Map;

@Generated
public final class GitHubOrganizationPatPermissionsBuilder {

    private Map<String, String> organization;
    private Map<String, String> repository;
    private Map<String, String> other;

    private GitHubOrganizationPatPermissionsBuilder() {}

    public static GitHubOrganizationPatPermissionsBuilder builder() {
        return new GitHubOrganizationPatPermissionsBuilder();
    }

    public static GitHubOrganizationPatPermissionsBuilder builder(final GitHubOrganizationPatPermissions from) {
        return new GitHubOrganizationPatPermissionsBuilder()
                .organization(from.organization())
                .repository(from.repository())
                .other(from.other());
    }

    public GitHubOrganizationPatPermissionsBuilder organization(final Map<String, String> organization) {
        this.organization = organization;
        return this;
    }

    public GitHubOrganizationPatPermissionsBuilder repository(final Map<String, String> repository) {
        this.repository = repository;
        return this;
    }

    public GitHubOrganizationPatPermissionsBuilder other(final Map<String, String> other) {
        this.other = other;
        return this;
    }

    public GitHubOrganizationPatPermissions build() {
        return new GitHubOrganizationPatPermissions(organization, repository, other);
    }
}
