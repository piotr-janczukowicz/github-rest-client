package io.github.piotr_janczukowicz.github.api.secretscanning;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitHubBulkDeleteSecretScanningCustomPatternsPayloadBuilder {

    private List<GitHubSecretScanningCustomPatternToDelete> patterns;
    private GitHubSecretScanningCustomPatternPostDeleteAction postDeleteAction;

    private GitHubBulkDeleteSecretScanningCustomPatternsPayloadBuilder() {}

    public static GitHubBulkDeleteSecretScanningCustomPatternsPayloadBuilder builder() {
        return new GitHubBulkDeleteSecretScanningCustomPatternsPayloadBuilder();
    }

    public static GitHubBulkDeleteSecretScanningCustomPatternsPayloadBuilder builder(final GitHubBulkDeleteSecretScanningCustomPatternsPayload from) {
        return new GitHubBulkDeleteSecretScanningCustomPatternsPayloadBuilder()
                .patterns(from.patterns())
                .postDeleteAction(from.postDeleteAction());
    }

    public GitHubBulkDeleteSecretScanningCustomPatternsPayloadBuilder patterns(final List<GitHubSecretScanningCustomPatternToDelete> patterns) {
        this.patterns = patterns;
        return this;
    }

    public GitHubBulkDeleteSecretScanningCustomPatternsPayloadBuilder postDeleteAction(final GitHubSecretScanningCustomPatternPostDeleteAction postDeleteAction) {
        this.postDeleteAction = postDeleteAction;
        return this;
    }

    public GitHubBulkDeleteSecretScanningCustomPatternsPayload build() {
        return new GitHubBulkDeleteSecretScanningCustomPatternsPayload(patterns, postDeleteAction);
    }
}
