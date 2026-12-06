package io.github.piotr_janczukowicz.github.api.secretscanning;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitHubBulkDeleteEnterpriseCustomPatternsPayloadBuilder {

    private List<GitHubSecretScanningCustomPatternToDelete> patterns;
    private GitHubBulkDeleteEnterpriseCustomPatternsPostDeleteAction postDeleteAction;

    private GitHubBulkDeleteEnterpriseCustomPatternsPayloadBuilder() {}

    public static GitHubBulkDeleteEnterpriseCustomPatternsPayloadBuilder builder() {
        return new GitHubBulkDeleteEnterpriseCustomPatternsPayloadBuilder();
    }

    public static GitHubBulkDeleteEnterpriseCustomPatternsPayloadBuilder builder(final GitHubBulkDeleteEnterpriseCustomPatternsPayload from) {
        return new GitHubBulkDeleteEnterpriseCustomPatternsPayloadBuilder()
                .patterns(from.patterns())
                .postDeleteAction(from.postDeleteAction());
    }

    public GitHubBulkDeleteEnterpriseCustomPatternsPayloadBuilder patterns(final List<GitHubSecretScanningCustomPatternToDelete> patterns) {
        this.patterns = patterns;
        return this;
    }

    public GitHubBulkDeleteEnterpriseCustomPatternsPayloadBuilder postDeleteAction(final GitHubBulkDeleteEnterpriseCustomPatternsPostDeleteAction postDeleteAction) {
        this.postDeleteAction = postDeleteAction;
        return this;
    }

    public GitHubBulkDeleteEnterpriseCustomPatternsPayload build() {
        return new GitHubBulkDeleteEnterpriseCustomPatternsPayload(patterns, postDeleteAction);
    }
}
