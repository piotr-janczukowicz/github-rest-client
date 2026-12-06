package io.github.piotr_janczukowicz.github.api.organizations;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitHubArtifactListedStorageRecordsBuilder {

    private Integer totalCount;
    private List<GitHubArtifactListedStorageRecordsStorageRecord> storageRecords;

    private GitHubArtifactListedStorageRecordsBuilder() {}

    public static GitHubArtifactListedStorageRecordsBuilder builder() {
        return new GitHubArtifactListedStorageRecordsBuilder();
    }

    public static GitHubArtifactListedStorageRecordsBuilder builder(final GitHubArtifactListedStorageRecords from) {
        return new GitHubArtifactListedStorageRecordsBuilder()
                .totalCount(from.totalCount())
                .storageRecords(from.storageRecords());
    }

    public GitHubArtifactListedStorageRecordsBuilder totalCount(final Integer totalCount) {
        this.totalCount = totalCount;
        return this;
    }

    public GitHubArtifactListedStorageRecordsBuilder storageRecords(final List<GitHubArtifactListedStorageRecordsStorageRecord> storageRecords) {
        this.storageRecords = storageRecords;
        return this;
    }

    public GitHubArtifactListedStorageRecords build() {
        return new GitHubArtifactListedStorageRecords(totalCount, storageRecords);
    }
}
