package io.github.piotr_janczukowicz.github.api.packages;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitHubPackageDockerMetadataBuilder {

    private List<String> tags;

    private GitHubPackageDockerMetadataBuilder() {}

    public static GitHubPackageDockerMetadataBuilder builder() {
        return new GitHubPackageDockerMetadataBuilder();
    }

    public static GitHubPackageDockerMetadataBuilder builder(final GitHubPackageDockerMetadata from) {
        return new GitHubPackageDockerMetadataBuilder()
                .tags(from.tags());
    }

    public GitHubPackageDockerMetadataBuilder tags(final List<String> tags) {
        this.tags = tags;
        return this;
    }

    public GitHubPackageDockerMetadata build() {
        return new GitHubPackageDockerMetadata(tags);
    }
}
