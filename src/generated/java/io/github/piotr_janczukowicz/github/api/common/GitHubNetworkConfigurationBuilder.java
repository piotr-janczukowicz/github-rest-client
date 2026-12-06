package io.github.piotr_janczukowicz.github.api.common;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.time.Instant;
import java.util.List;

@Generated
public final class GitHubNetworkConfigurationBuilder {

    private String id;
    private String name;
    private GitHubNetworkConfigurationComputeService computeService;
    private List<String> networkSettingsIds;
    private List<String> failoverNetworkSettingsIds;
    private Boolean failoverNetworkEnabled;
    private Instant createdOn;

    private GitHubNetworkConfigurationBuilder() {}

    public static GitHubNetworkConfigurationBuilder builder() {
        return new GitHubNetworkConfigurationBuilder();
    }

    public static GitHubNetworkConfigurationBuilder builder(final GitHubNetworkConfiguration from) {
        return new GitHubNetworkConfigurationBuilder()
                .id(from.id())
                .name(from.name())
                .computeService(from.computeService())
                .networkSettingsIds(from.networkSettingsIds())
                .failoverNetworkSettingsIds(from.failoverNetworkSettingsIds())
                .failoverNetworkEnabled(from.failoverNetworkEnabled())
                .createdOn(from.createdOn());
    }

    public GitHubNetworkConfigurationBuilder id(final String id) {
        this.id = id;
        return this;
    }

    public GitHubNetworkConfigurationBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitHubNetworkConfigurationBuilder computeService(final GitHubNetworkConfigurationComputeService computeService) {
        this.computeService = computeService;
        return this;
    }

    public GitHubNetworkConfigurationBuilder networkSettingsIds(final List<String> networkSettingsIds) {
        this.networkSettingsIds = networkSettingsIds;
        return this;
    }

    public GitHubNetworkConfigurationBuilder failoverNetworkSettingsIds(final List<String> failoverNetworkSettingsIds) {
        this.failoverNetworkSettingsIds = failoverNetworkSettingsIds;
        return this;
    }

    public GitHubNetworkConfigurationBuilder failoverNetworkEnabled(final Boolean failoverNetworkEnabled) {
        this.failoverNetworkEnabled = failoverNetworkEnabled;
        return this;
    }

    public GitHubNetworkConfigurationBuilder createdOn(final Instant createdOn) {
        this.createdOn = createdOn;
        return this;
    }

    public GitHubNetworkConfiguration build() {
        return new GitHubNetworkConfiguration(id, name, computeService, networkSettingsIds, failoverNetworkSettingsIds, failoverNetworkEnabled, createdOn);
    }
}
