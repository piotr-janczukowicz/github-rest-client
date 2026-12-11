package io.github.piotr_janczukowicz.github.api.secretscanning;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitHubBulkDryRunEnterpriseCustomPatternsPayloadBuilder {

    private List<GitHubSecretScanningCustomPatternToDryRun> patterns;
    private List<Long> selectedRepositoryIds;

    private GitHubBulkDryRunEnterpriseCustomPatternsPayloadBuilder() {}

    public static GitHubBulkDryRunEnterpriseCustomPatternsPayloadBuilder builder() {
        return new GitHubBulkDryRunEnterpriseCustomPatternsPayloadBuilder();
    }

    public static GitHubBulkDryRunEnterpriseCustomPatternsPayloadBuilder builder(final GitHubBulkDryRunEnterpriseCustomPatternsPayload from) {
        return new GitHubBulkDryRunEnterpriseCustomPatternsPayloadBuilder()
                .patterns(from.patterns())
                .selectedRepositoryIds(from.selectedRepositoryIds());
    }

    public GitHubBulkDryRunEnterpriseCustomPatternsPayloadBuilder patterns(final List<GitHubSecretScanningCustomPatternToDryRun> patterns) {
        this.patterns = patterns;
        return this;
    }

    public GitHubBulkDryRunEnterpriseCustomPatternsPayloadBuilder selectedRepositoryIds(final List<Long> selectedRepositoryIds) {
        this.selectedRepositoryIds = selectedRepositoryIds;
        return this;
    }

    public GitHubBulkDryRunEnterpriseCustomPatternsPayload build() {
        return new GitHubBulkDryRunEnterpriseCustomPatternsPayload(patterns, selectedRepositoryIds);
    }
}
