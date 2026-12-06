package io.github.piotr_janczukowicz.github.api.apps;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.github.api.common.GitHubAppPermissions;
import io.github.piotr_janczukowicz.github.api.common.GitHubRepository;
import java.time.Instant;
import java.util.List;

@Generated
public final class GitHubInstallationTokenBuilder {

    private String token;
    private Instant expiresAt;
    private GitHubAppPermissions permissions;
    private GitHubInstallationTokenRepositorySelection repositorySelection;
    private List<GitHubRepository> repositories;
    private String singleFile;
    private Boolean hasMultipleSingleFiles;
    private List<String> singleFilePaths;

    private GitHubInstallationTokenBuilder() {}

    public static GitHubInstallationTokenBuilder builder() {
        return new GitHubInstallationTokenBuilder();
    }

    public static GitHubInstallationTokenBuilder builder(final GitHubInstallationToken from) {
        return new GitHubInstallationTokenBuilder()
                .token(from.token())
                .expiresAt(from.expiresAt())
                .permissions(from.permissions())
                .repositorySelection(from.repositorySelection())
                .repositories(from.repositories())
                .singleFile(from.singleFile())
                .hasMultipleSingleFiles(from.hasMultipleSingleFiles())
                .singleFilePaths(from.singleFilePaths());
    }

    public GitHubInstallationTokenBuilder token(final String token) {
        this.token = token;
        return this;
    }

    public GitHubInstallationTokenBuilder expiresAt(final Instant expiresAt) {
        this.expiresAt = expiresAt;
        return this;
    }

    public GitHubInstallationTokenBuilder permissions(final GitHubAppPermissions permissions) {
        this.permissions = permissions;
        return this;
    }

    public GitHubInstallationTokenBuilder repositorySelection(final GitHubInstallationTokenRepositorySelection repositorySelection) {
        this.repositorySelection = repositorySelection;
        return this;
    }

    public GitHubInstallationTokenBuilder repositories(final List<GitHubRepository> repositories) {
        this.repositories = repositories;
        return this;
    }

    public GitHubInstallationTokenBuilder singleFile(final String singleFile) {
        this.singleFile = singleFile;
        return this;
    }

    public GitHubInstallationTokenBuilder hasMultipleSingleFiles(final Boolean hasMultipleSingleFiles) {
        this.hasMultipleSingleFiles = hasMultipleSingleFiles;
        return this;
    }

    public GitHubInstallationTokenBuilder singleFilePaths(final List<String> singleFilePaths) {
        this.singleFilePaths = singleFilePaths;
        return this;
    }

    public GitHubInstallationToken build() {
        return new GitHubInstallationToken(token, expiresAt, permissions, repositorySelection, repositories, singleFile, hasMultipleSingleFiles, singleFilePaths);
    }
}
