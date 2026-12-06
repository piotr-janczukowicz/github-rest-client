package io.github.piotr_janczukowicz.github.api.secretscanning;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.json.OptionalNull;

@Generated
public final class GitHubUpdatePublicMonitoringAlertForEnterprisePayloadBuilder {

    private GitHubSecretScanningAlertState state;
    private OptionalNull<GitHubUpdatePublicMonitoringAlertForEnterpriseResolution> resolution;
    private OptionalNull<String> resolutionComment;

    private GitHubUpdatePublicMonitoringAlertForEnterprisePayloadBuilder() {}

    public static GitHubUpdatePublicMonitoringAlertForEnterprisePayloadBuilder builder() {
        return new GitHubUpdatePublicMonitoringAlertForEnterprisePayloadBuilder();
    }

    public static GitHubUpdatePublicMonitoringAlertForEnterprisePayloadBuilder builder(final GitHubUpdatePublicMonitoringAlertForEnterprisePayload from) {
        return new GitHubUpdatePublicMonitoringAlertForEnterprisePayloadBuilder()
                .state(from.state())
                .resolution(from.resolution())
                .resolutionComment(from.resolutionComment());
    }

    public GitHubUpdatePublicMonitoringAlertForEnterprisePayloadBuilder state(final GitHubSecretScanningAlertState state) {
        this.state = state;
        return this;
    }

    public GitHubUpdatePublicMonitoringAlertForEnterprisePayloadBuilder resolution(final OptionalNull<GitHubUpdatePublicMonitoringAlertForEnterpriseResolution> resolution) {
        this.resolution = resolution;
        return this;
    }

    public GitHubUpdatePublicMonitoringAlertForEnterprisePayloadBuilder resolutionComment(final OptionalNull<String> resolutionComment) {
        this.resolutionComment = resolutionComment;
        return this;
    }

    public GitHubUpdatePublicMonitoringAlertForEnterprisePayload build() {
        return new GitHubUpdatePublicMonitoringAlertForEnterprisePayload(state, resolution, resolutionComment);
    }
}
