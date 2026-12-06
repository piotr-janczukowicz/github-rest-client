package io.github.piotr_janczukowicz.github.api.branches;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitHubUpdateStatusCheckProtectionPayloadBuilder {

    private Boolean strict;
    private List<String> contexts;
    private List<GitHubUpdateBranchProtectionRequiredStatusCheck> checks;

    private GitHubUpdateStatusCheckProtectionPayloadBuilder() {}

    public static GitHubUpdateStatusCheckProtectionPayloadBuilder builder() {
        return new GitHubUpdateStatusCheckProtectionPayloadBuilder();
    }

    public static GitHubUpdateStatusCheckProtectionPayloadBuilder builder(final GitHubUpdateStatusCheckProtectionPayload from) {
        return new GitHubUpdateStatusCheckProtectionPayloadBuilder()
                .strict(from.strict())
                .contexts(from.contexts())
                .checks(from.checks());
    }

    public GitHubUpdateStatusCheckProtectionPayloadBuilder strict(final Boolean strict) {
        this.strict = strict;
        return this;
    }

    public GitHubUpdateStatusCheckProtectionPayloadBuilder contexts(final List<String> contexts) {
        this.contexts = contexts;
        return this;
    }

    public GitHubUpdateStatusCheckProtectionPayloadBuilder checks(final List<GitHubUpdateBranchProtectionRequiredStatusCheck> checks) {
        this.checks = checks;
        return this;
    }

    public GitHubUpdateStatusCheckProtectionPayload build() {
        return new GitHubUpdateStatusCheckProtectionPayload(strict, contexts, checks);
    }
}
