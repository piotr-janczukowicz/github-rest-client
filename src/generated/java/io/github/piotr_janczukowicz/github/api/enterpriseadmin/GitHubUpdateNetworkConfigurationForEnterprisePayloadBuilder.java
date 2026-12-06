package io.github.piotr_janczukowicz.github.api.enterpriseadmin;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitHubUpdateNetworkConfigurationForEnterprisePayloadBuilder {

    private String name;
    private GitHubUpdateNetworkConfigurationForEnterpriseComputeService computeService;
    private List<String> networkSettingsIds;
    private List<String> failoverNetworkSettingsIds;
    private Boolean failoverNetworkEnabled;

    private GitHubUpdateNetworkConfigurationForEnterprisePayloadBuilder() {}

    public static GitHubUpdateNetworkConfigurationForEnterprisePayloadBuilder builder() {
        return new GitHubUpdateNetworkConfigurationForEnterprisePayloadBuilder();
    }

    public static GitHubUpdateNetworkConfigurationForEnterprisePayloadBuilder builder(final GitHubUpdateNetworkConfigurationForEnterprisePayload from) {
        return new GitHubUpdateNetworkConfigurationForEnterprisePayloadBuilder()
                .name(from.name())
                .computeService(from.computeService())
                .networkSettingsIds(from.networkSettingsIds())
                .failoverNetworkSettingsIds(from.failoverNetworkSettingsIds())
                .failoverNetworkEnabled(from.failoverNetworkEnabled());
    }

    public GitHubUpdateNetworkConfigurationForEnterprisePayloadBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitHubUpdateNetworkConfigurationForEnterprisePayloadBuilder computeService(final GitHubUpdateNetworkConfigurationForEnterpriseComputeService computeService) {
        this.computeService = computeService;
        return this;
    }

    public GitHubUpdateNetworkConfigurationForEnterprisePayloadBuilder networkSettingsIds(final List<String> networkSettingsIds) {
        this.networkSettingsIds = networkSettingsIds;
        return this;
    }

    public GitHubUpdateNetworkConfigurationForEnterprisePayloadBuilder failoverNetworkSettingsIds(final List<String> failoverNetworkSettingsIds) {
        this.failoverNetworkSettingsIds = failoverNetworkSettingsIds;
        return this;
    }

    public GitHubUpdateNetworkConfigurationForEnterprisePayloadBuilder failoverNetworkEnabled(final Boolean failoverNetworkEnabled) {
        this.failoverNetworkEnabled = failoverNetworkEnabled;
        return this;
    }

    public GitHubUpdateNetworkConfigurationForEnterprisePayload build() {
        return new GitHubUpdateNetworkConfigurationForEnterprisePayload(name, computeService, networkSettingsIds, failoverNetworkSettingsIds, failoverNetworkEnabled);
    }
}
