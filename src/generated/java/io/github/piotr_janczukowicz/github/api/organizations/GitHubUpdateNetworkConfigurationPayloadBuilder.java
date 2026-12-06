package io.github.piotr_janczukowicz.github.api.organizations;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitHubUpdateNetworkConfigurationPayloadBuilder {

    private String name;
    private GitHubCreateNetworkConfigurationComputeService computeService;
    private List<String> networkSettingsIds;
    private List<String> failoverNetworkSettingsIds;
    private Boolean failoverNetworkEnabled;

    private GitHubUpdateNetworkConfigurationPayloadBuilder() {}

    public static GitHubUpdateNetworkConfigurationPayloadBuilder builder() {
        return new GitHubUpdateNetworkConfigurationPayloadBuilder();
    }

    public static GitHubUpdateNetworkConfigurationPayloadBuilder builder(final GitHubUpdateNetworkConfigurationPayload from) {
        return new GitHubUpdateNetworkConfigurationPayloadBuilder()
                .name(from.name())
                .computeService(from.computeService())
                .networkSettingsIds(from.networkSettingsIds())
                .failoverNetworkSettingsIds(from.failoverNetworkSettingsIds())
                .failoverNetworkEnabled(from.failoverNetworkEnabled());
    }

    public GitHubUpdateNetworkConfigurationPayloadBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitHubUpdateNetworkConfigurationPayloadBuilder computeService(final GitHubCreateNetworkConfigurationComputeService computeService) {
        this.computeService = computeService;
        return this;
    }

    public GitHubUpdateNetworkConfigurationPayloadBuilder networkSettingsIds(final List<String> networkSettingsIds) {
        this.networkSettingsIds = networkSettingsIds;
        return this;
    }

    public GitHubUpdateNetworkConfigurationPayloadBuilder failoverNetworkSettingsIds(final List<String> failoverNetworkSettingsIds) {
        this.failoverNetworkSettingsIds = failoverNetworkSettingsIds;
        return this;
    }

    public GitHubUpdateNetworkConfigurationPayloadBuilder failoverNetworkEnabled(final Boolean failoverNetworkEnabled) {
        this.failoverNetworkEnabled = failoverNetworkEnabled;
        return this;
    }

    public GitHubUpdateNetworkConfigurationPayload build() {
        return new GitHubUpdateNetworkConfigurationPayload(name, computeService, networkSettingsIds, failoverNetworkSettingsIds, failoverNetworkEnabled);
    }
}
