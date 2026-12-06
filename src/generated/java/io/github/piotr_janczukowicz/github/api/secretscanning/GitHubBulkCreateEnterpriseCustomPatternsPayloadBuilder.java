package io.github.piotr_janczukowicz.github.api.secretscanning;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitHubBulkCreateEnterpriseCustomPatternsPayloadBuilder {

    private List<GitHubSecretScanningCustomPatternToCreate> patterns;

    private GitHubBulkCreateEnterpriseCustomPatternsPayloadBuilder() {}

    public static GitHubBulkCreateEnterpriseCustomPatternsPayloadBuilder builder() {
        return new GitHubBulkCreateEnterpriseCustomPatternsPayloadBuilder();
    }

    public static GitHubBulkCreateEnterpriseCustomPatternsPayloadBuilder builder(final GitHubBulkCreateEnterpriseCustomPatternsPayload from) {
        return new GitHubBulkCreateEnterpriseCustomPatternsPayloadBuilder()
                .patterns(from.patterns());
    }

    public GitHubBulkCreateEnterpriseCustomPatternsPayloadBuilder patterns(final List<GitHubSecretScanningCustomPatternToCreate> patterns) {
        this.patterns = patterns;
        return this;
    }

    public GitHubBulkCreateEnterpriseCustomPatternsPayload build() {
        return new GitHubBulkCreateEnterpriseCustomPatternsPayload(patterns);
    }
}
