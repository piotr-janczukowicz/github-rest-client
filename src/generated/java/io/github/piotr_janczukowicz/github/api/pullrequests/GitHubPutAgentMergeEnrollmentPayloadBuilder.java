package io.github.piotr_janczukowicz.github.api.pullrequests;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitHubPutAgentMergeEnrollmentPayloadBuilder {

    private List<GitHubPutAgentMergeEnrollmentAllowedAction> allowedActions;

    private GitHubPutAgentMergeEnrollmentPayloadBuilder() {}

    public static GitHubPutAgentMergeEnrollmentPayloadBuilder builder() {
        return new GitHubPutAgentMergeEnrollmentPayloadBuilder();
    }

    public static GitHubPutAgentMergeEnrollmentPayloadBuilder builder(final GitHubPutAgentMergeEnrollmentPayload from) {
        return new GitHubPutAgentMergeEnrollmentPayloadBuilder()
                .allowedActions(from.allowedActions());
    }

    public GitHubPutAgentMergeEnrollmentPayloadBuilder allowedActions(final List<GitHubPutAgentMergeEnrollmentAllowedAction> allowedActions) {
        this.allowedActions = allowedActions;
        return this;
    }

    public GitHubPutAgentMergeEnrollmentPayload build() {
        return new GitHubPutAgentMergeEnrollmentPayload(allowedActions);
    }
}
