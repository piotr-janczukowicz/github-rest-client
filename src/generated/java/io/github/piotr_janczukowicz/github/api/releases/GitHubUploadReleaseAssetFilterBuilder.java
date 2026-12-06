package io.github.piotr_janczukowicz.github.api.releases;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubUploadReleaseAssetFilterBuilder {

    private String name;
    private String label;

    private GitHubUploadReleaseAssetFilterBuilder() {}

    public static GitHubUploadReleaseAssetFilterBuilder builder() {
        return new GitHubUploadReleaseAssetFilterBuilder();
    }

    public static GitHubUploadReleaseAssetFilterBuilder builder(final GitHubUploadReleaseAssetFilter from) {
        return new GitHubUploadReleaseAssetFilterBuilder()
                .name(from.name())
                .label(from.label());
    }

    public GitHubUploadReleaseAssetFilterBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitHubUploadReleaseAssetFilterBuilder label(final String label) {
        this.label = label;
        return this;
    }

    public GitHubUploadReleaseAssetFilter build() {
        return new GitHubUploadReleaseAssetFilter(name, label);
    }
}
