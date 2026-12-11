package io.github.piotr_janczukowicz.github.api.secretscanning;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitHubBulkDryRunOrgCustomPatternsPayloadBuilder {

    private List<GitHubSecretScanningCustomPatternToDryRun> patterns;
    private List<Long> selectedRepositoryIds;

    private GitHubBulkDryRunOrgCustomPatternsPayloadBuilder() {}

    public static GitHubBulkDryRunOrgCustomPatternsPayloadBuilder builder() {
        return new GitHubBulkDryRunOrgCustomPatternsPayloadBuilder();
    }

    public static GitHubBulkDryRunOrgCustomPatternsPayloadBuilder builder(final GitHubBulkDryRunOrgCustomPatternsPayload from) {
        return new GitHubBulkDryRunOrgCustomPatternsPayloadBuilder()
                .patterns(from.patterns())
                .selectedRepositoryIds(from.selectedRepositoryIds());
    }

    public GitHubBulkDryRunOrgCustomPatternsPayloadBuilder patterns(final List<GitHubSecretScanningCustomPatternToDryRun> patterns) {
        this.patterns = patterns;
        return this;
    }

    public GitHubBulkDryRunOrgCustomPatternsPayloadBuilder selectedRepositoryIds(final List<Long> selectedRepositoryIds) {
        this.selectedRepositoryIds = selectedRepositoryIds;
        return this;
    }

    public GitHubBulkDryRunOrgCustomPatternsPayload build() {
        return new GitHubBulkDryRunOrgCustomPatternsPayload(patterns, selectedRepositoryIds);
    }
}
