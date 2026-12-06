package io.github.piotr_janczukowicz.github.api.enterpriseadmin;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.github.api.common.GitHubAppPermissions;
import java.time.Instant;
import java.util.List;

@Generated
public final class GitHubEnterpriseOrganizationInstallationBuilder {

    private long id;
    private String appSlug;
    private String clientId;
    private GitHubEnterpriseOrganizationInstallationRepositorySelection repositorySelection;
    private String repositoriesUrl;
    private GitHubAppPermissions permissions;
    private List<String> events;
    private Instant createdAt;
    private Instant updatedAt;

    private GitHubEnterpriseOrganizationInstallationBuilder() {}

    public static GitHubEnterpriseOrganizationInstallationBuilder builder() {
        return new GitHubEnterpriseOrganizationInstallationBuilder();
    }

    public static GitHubEnterpriseOrganizationInstallationBuilder builder(final GitHubEnterpriseOrganizationInstallation from) {
        return new GitHubEnterpriseOrganizationInstallationBuilder()
                .id(from.id())
                .appSlug(from.appSlug())
                .clientId(from.clientId())
                .repositorySelection(from.repositorySelection())
                .repositoriesUrl(from.repositoriesUrl())
                .permissions(from.permissions())
                .events(from.events())
                .createdAt(from.createdAt())
                .updatedAt(from.updatedAt());
    }

    public GitHubEnterpriseOrganizationInstallationBuilder id(final long id) {
        this.id = id;
        return this;
    }

    public GitHubEnterpriseOrganizationInstallationBuilder appSlug(final String appSlug) {
        this.appSlug = appSlug;
        return this;
    }

    public GitHubEnterpriseOrganizationInstallationBuilder clientId(final String clientId) {
        this.clientId = clientId;
        return this;
    }

    public GitHubEnterpriseOrganizationInstallationBuilder repositorySelection(final GitHubEnterpriseOrganizationInstallationRepositorySelection repositorySelection) {
        this.repositorySelection = repositorySelection;
        return this;
    }

    public GitHubEnterpriseOrganizationInstallationBuilder repositoriesUrl(final String repositoriesUrl) {
        this.repositoriesUrl = repositoriesUrl;
        return this;
    }

    public GitHubEnterpriseOrganizationInstallationBuilder permissions(final GitHubAppPermissions permissions) {
        this.permissions = permissions;
        return this;
    }

    public GitHubEnterpriseOrganizationInstallationBuilder events(final List<String> events) {
        this.events = events;
        return this;
    }

    public GitHubEnterpriseOrganizationInstallationBuilder createdAt(final Instant createdAt) {
        this.createdAt = createdAt;
        return this;
    }

    public GitHubEnterpriseOrganizationInstallationBuilder updatedAt(final Instant updatedAt) {
        this.updatedAt = updatedAt;
        return this;
    }

    public GitHubEnterpriseOrganizationInstallation build() {
        return new GitHubEnterpriseOrganizationInstallation(id, appSlug, clientId, repositorySelection, repositoriesUrl, permissions, events, createdAt, updatedAt);
    }
}
