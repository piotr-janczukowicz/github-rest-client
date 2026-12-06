package io.github.piotr_janczukowicz.github.api.enterpriseadmin;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitHubCreateNetworkConfigurationForEnterprisePayloadBuilder {

    private String name;
    private GitHubCreateNetworkConfigurationForEnterpriseComputeService computeService;
    private List<String> networkSettingsIds;
    private List<String> failoverNetworkSettingsIds;
    private Boolean failoverNetworkEnabled;

    private GitHubCreateNetworkConfigurationForEnterprisePayloadBuilder() {}

    public static GitHubCreateNetworkConfigurationForEnterprisePayloadBuilder builder() {
        return new GitHubCreateNetworkConfigurationForEnterprisePayloadBuilder();
    }

    public static GitHubCreateNetworkConfigurationForEnterprisePayloadBuilder builder(final GitHubCreateNetworkConfigurationForEnterprisePayload from) {
        return new GitHubCreateNetworkConfigurationForEnterprisePayloadBuilder()
                .name(from.name())
                .computeService(from.computeService())
                .networkSettingsIds(from.networkSettingsIds())
                .failoverNetworkSettingsIds(from.failoverNetworkSettingsIds())
                .failoverNetworkEnabled(from.failoverNetworkEnabled());
    }

    public GitHubCreateNetworkConfigurationForEnterprisePayloadBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitHubCreateNetworkConfigurationForEnterprisePayloadBuilder computeService(final GitHubCreateNetworkConfigurationForEnterpriseComputeService computeService) {
        this.computeService = computeService;
        return this;
    }

    public GitHubCreateNetworkConfigurationForEnterprisePayloadBuilder networkSettingsIds(final List<String> networkSettingsIds) {
        this.networkSettingsIds = networkSettingsIds;
        return this;
    }

    public GitHubCreateNetworkConfigurationForEnterprisePayloadBuilder failoverNetworkSettingsIds(final List<String> failoverNetworkSettingsIds) {
        this.failoverNetworkSettingsIds = failoverNetworkSettingsIds;
        return this;
    }

    public GitHubCreateNetworkConfigurationForEnterprisePayloadBuilder failoverNetworkEnabled(final Boolean failoverNetworkEnabled) {
        this.failoverNetworkEnabled = failoverNetworkEnabled;
        return this;
    }

    public GitHubCreateNetworkConfigurationForEnterprisePayload build() {
        return new GitHubCreateNetworkConfigurationForEnterprisePayload(name, computeService, networkSettingsIds, failoverNetworkSettingsIds, failoverNetworkEnabled);
    }
}
