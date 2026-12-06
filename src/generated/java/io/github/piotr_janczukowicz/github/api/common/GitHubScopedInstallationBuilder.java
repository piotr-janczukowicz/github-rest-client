package io.github.piotr_janczukowicz.github.api.common;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitHubScopedInstallationBuilder {

    private GitHubAppPermissions permissions;
    private GitHubScopedInstallationRepositorySelection repositorySelection;
    private String singleFileName;
    private Boolean hasMultipleSingleFiles;
    private List<String> singleFilePaths;
    private String repositoriesUrl;
    private GitHubSimpleUser account;

    private GitHubScopedInstallationBuilder() {}

    public static GitHubScopedInstallationBuilder builder() {
        return new GitHubScopedInstallationBuilder();
    }

    public static GitHubScopedInstallationBuilder builder(final GitHubScopedInstallation from) {
        return new GitHubScopedInstallationBuilder()
                .permissions(from.permissions())
                .repositorySelection(from.repositorySelection())
                .singleFileName(from.singleFileName())
                .hasMultipleSingleFiles(from.hasMultipleSingleFiles())
                .singleFilePaths(from.singleFilePaths())
                .repositoriesUrl(from.repositoriesUrl())
                .account(from.account());
    }

    public GitHubScopedInstallationBuilder permissions(final GitHubAppPermissions permissions) {
        this.permissions = permissions;
        return this;
    }

    public GitHubScopedInstallationBuilder repositorySelection(final GitHubScopedInstallationRepositorySelection repositorySelection) {
        this.repositorySelection = repositorySelection;
        return this;
    }

    public GitHubScopedInstallationBuilder singleFileName(final String singleFileName) {
        this.singleFileName = singleFileName;
        return this;
    }

    public GitHubScopedInstallationBuilder hasMultipleSingleFiles(final Boolean hasMultipleSingleFiles) {
        this.hasMultipleSingleFiles = hasMultipleSingleFiles;
        return this;
    }

    public GitHubScopedInstallationBuilder singleFilePaths(final List<String> singleFilePaths) {
        this.singleFilePaths = singleFilePaths;
        return this;
    }

    public GitHubScopedInstallationBuilder repositoriesUrl(final String repositoriesUrl) {
        this.repositoriesUrl = repositoriesUrl;
        return this;
    }

    public GitHubScopedInstallationBuilder account(final GitHubSimpleUser account) {
        this.account = account;
        return this;
    }

    public GitHubScopedInstallation build() {
        return new GitHubScopedInstallation(permissions, repositorySelection, singleFileName, hasMultipleSingleFiles, singleFilePaths, repositoriesUrl, account);
    }
}
