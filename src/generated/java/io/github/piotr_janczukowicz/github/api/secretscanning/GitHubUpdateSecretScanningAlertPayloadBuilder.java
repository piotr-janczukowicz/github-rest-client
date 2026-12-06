package io.github.piotr_janczukowicz.github.api.secretscanning;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.json.OptionalNull;

@Generated
public final class GitHubUpdateSecretScanningAlertPayloadBuilder {

    private GitHubSecretScanningAlertState state;
    private OptionalNull<GitHubSecretScanningAlertResolution> resolution;
    private OptionalNull<String> resolutionComment;
    private OptionalNull<String> assignee;
    private OptionalNull<GitHubSecretScanningAlertUpdateValidity> validity;

    private GitHubUpdateSecretScanningAlertPayloadBuilder() {}

    public static GitHubUpdateSecretScanningAlertPayloadBuilder builder() {
        return new GitHubUpdateSecretScanningAlertPayloadBuilder();
    }

    public static GitHubUpdateSecretScanningAlertPayloadBuilder builder(final GitHubUpdateSecretScanningAlertPayload from) {
        return new GitHubUpdateSecretScanningAlertPayloadBuilder()
                .state(from.state())
                .resolution(from.resolution())
                .resolutionComment(from.resolutionComment())
                .assignee(from.assignee())
                .validity(from.validity());
    }

    public GitHubUpdateSecretScanningAlertPayloadBuilder state(final GitHubSecretScanningAlertState state) {
        this.state = state;
        return this;
    }

    public GitHubUpdateSecretScanningAlertPayloadBuilder resolution(final OptionalNull<GitHubSecretScanningAlertResolution> resolution) {
        this.resolution = resolution;
        return this;
    }

    public GitHubUpdateSecretScanningAlertPayloadBuilder resolutionComment(final OptionalNull<String> resolutionComment) {
        this.resolutionComment = resolutionComment;
        return this;
    }

    public GitHubUpdateSecretScanningAlertPayloadBuilder assignee(final OptionalNull<String> assignee) {
        this.assignee = assignee;
        return this;
    }

    public GitHubUpdateSecretScanningAlertPayloadBuilder validity(final OptionalNull<GitHubSecretScanningAlertUpdateValidity> validity) {
        this.validity = validity;
        return this;
    }

    public GitHubUpdateSecretScanningAlertPayload build() {
        return new GitHubUpdateSecretScanningAlertPayload(state, resolution, resolutionComment, assignee, validity);
    }
}
