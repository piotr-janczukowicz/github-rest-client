package io.github.piotr_janczukowicz.github.api.packages;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitHubPackageContainerMetadataBuilder {

    private List<String> tags;

    private GitHubPackageContainerMetadataBuilder() {}

    public static GitHubPackageContainerMetadataBuilder builder() {
        return new GitHubPackageContainerMetadataBuilder();
    }

    public static GitHubPackageContainerMetadataBuilder builder(final GitHubPackageContainerMetadata from) {
        return new GitHubPackageContainerMetadataBuilder()
                .tags(from.tags());
    }

    public GitHubPackageContainerMetadataBuilder tags(final List<String> tags) {
        this.tags = tags;
        return this;
    }

    public GitHubPackageContainerMetadata build() {
        return new GitHubPackageContainerMetadata(tags);
    }
}
