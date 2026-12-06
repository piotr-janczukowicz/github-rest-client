package io.github.piotr_janczukowicz.github.api.organizations;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitHubArtifactStorageRecordsPageBuilder {

    private int totalCount;
    private List<GitHubArtifactStorageRecord> storageRecords;

    private GitHubArtifactStorageRecordsPageBuilder() {}

    public static GitHubArtifactStorageRecordsPageBuilder builder() {
        return new GitHubArtifactStorageRecordsPageBuilder();
    }

    public static GitHubArtifactStorageRecordsPageBuilder builder(final GitHubArtifactStorageRecordsPage from) {
        return new GitHubArtifactStorageRecordsPageBuilder()
                .totalCount(from.totalCount())
                .storageRecords(from.storageRecords());
    }

    public GitHubArtifactStorageRecordsPageBuilder totalCount(final int totalCount) {
        this.totalCount = totalCount;
        return this;
    }

    public GitHubArtifactStorageRecordsPageBuilder storageRecords(final List<GitHubArtifactStorageRecord> storageRecords) {
        this.storageRecords = storageRecords;
        return this;
    }

    public GitHubArtifactStorageRecordsPage build() {
        return new GitHubArtifactStorageRecordsPage(totalCount, storageRecords);
    }
}
