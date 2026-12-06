package io.github.piotr_janczukowicz.github.api.organizations;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitHubCreateNetworkConfigurationPayloadBuilder {

    private String name;
    private GitHubCreateNetworkConfigurationComputeService computeService;
    private List<String> networkSettingsIds;
    private List<String> failoverNetworkSettingsIds;
    private Boolean failoverNetworkEnabled;

    private GitHubCreateNetworkConfigurationPayloadBuilder() {}

    public static GitHubCreateNetworkConfigurationPayloadBuilder builder() {
        return new GitHubCreateNetworkConfigurationPayloadBuilder();
    }

    public static GitHubCreateNetworkConfigurationPayloadBuilder builder(final GitHubCreateNetworkConfigurationPayload from) {
        return new GitHubCreateNetworkConfigurationPayloadBuilder()
                .name(from.name())
                .computeService(from.computeService())
                .networkSettingsIds(from.networkSettingsIds())
                .failoverNetworkSettingsIds(from.failoverNetworkSettingsIds())
                .failoverNetworkEnabled(from.failoverNetworkEnabled());
    }

    public GitHubCreateNetworkConfigurationPayloadBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitHubCreateNetworkConfigurationPayloadBuilder computeService(final GitHubCreateNetworkConfigurationComputeService computeService) {
        this.computeService = computeService;
        return this;
    }

    public GitHubCreateNetworkConfigurationPayloadBuilder networkSettingsIds(final List<String> networkSettingsIds) {
        this.networkSettingsIds = networkSettingsIds;
        return this;
    }

    public GitHubCreateNetworkConfigurationPayloadBuilder failoverNetworkSettingsIds(final List<String> failoverNetworkSettingsIds) {
        this.failoverNetworkSettingsIds = failoverNetworkSettingsIds;
        return this;
    }

    public GitHubCreateNetworkConfigurationPayloadBuilder failoverNetworkEnabled(final Boolean failoverNetworkEnabled) {
        this.failoverNetworkEnabled = failoverNetworkEnabled;
        return this;
    }

    public GitHubCreateNetworkConfigurationPayload build() {
        return new GitHubCreateNetworkConfigurationPayload(name, computeService, networkSettingsIds, failoverNetworkSettingsIds, failoverNetworkEnabled);
    }
}
