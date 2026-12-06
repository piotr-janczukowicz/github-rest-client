package io.github.piotr_janczukowicz.github.api.packages;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubPackageVersionMetadataBuilder {

    private GitHubPackageType packageType;
    private GitHubPackageContainerMetadata container;
    private GitHubPackageDockerMetadata docker;

    private GitHubPackageVersionMetadataBuilder() {}

    public static GitHubPackageVersionMetadataBuilder builder() {
        return new GitHubPackageVersionMetadataBuilder();
    }

    public static GitHubPackageVersionMetadataBuilder builder(final GitHubPackageVersionMetadata from) {
        return new GitHubPackageVersionMetadataBuilder()
                .packageType(from.packageType())
                .container(from.container())
                .docker(from.docker());
    }

    public GitHubPackageVersionMetadataBuilder packageType(final GitHubPackageType packageType) {
        this.packageType = packageType;
        return this;
    }

    public GitHubPackageVersionMetadataBuilder container(final GitHubPackageContainerMetadata container) {
        this.container = container;
        return this;
    }

    public GitHubPackageVersionMetadataBuilder docker(final GitHubPackageDockerMetadata docker) {
        this.docker = docker;
        return this;
    }

    public GitHubPackageVersionMetadata build() {
        return new GitHubPackageVersionMetadata(packageType, container, docker);
    }
}
