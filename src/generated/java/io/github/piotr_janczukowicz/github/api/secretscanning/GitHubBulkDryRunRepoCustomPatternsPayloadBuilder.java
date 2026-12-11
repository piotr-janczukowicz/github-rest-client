package io.github.piotr_janczukowicz.github.api.secretscanning;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitHubBulkDryRunRepoCustomPatternsPayloadBuilder {

    private List<GitHubSecretScanningCustomPatternToDryRun> patterns;

    private GitHubBulkDryRunRepoCustomPatternsPayloadBuilder() {}

    public static GitHubBulkDryRunRepoCustomPatternsPayloadBuilder builder() {
        return new GitHubBulkDryRunRepoCustomPatternsPayloadBuilder();
    }

    public static GitHubBulkDryRunRepoCustomPatternsPayloadBuilder builder(final GitHubBulkDryRunRepoCustomPatternsPayload from) {
        return new GitHubBulkDryRunRepoCustomPatternsPayloadBuilder()
                .patterns(from.patterns());
    }

    public GitHubBulkDryRunRepoCustomPatternsPayloadBuilder patterns(final List<GitHubSecretScanningCustomPatternToDryRun> patterns) {
        this.patterns = patterns;
        return this;
    }

    public GitHubBulkDryRunRepoCustomPatternsPayload build() {
        return new GitHubBulkDryRunRepoCustomPatternsPayload(patterns);
    }
}
