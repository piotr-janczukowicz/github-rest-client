package io.github.piotr_janczukowicz.github.api.common;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubNetworkSettingsBuilder {

    private String id;
    private String networkConfigurationId;
    private String name;
    private String subnetId;
    private String region;

    private GitHubNetworkSettingsBuilder() {}

    public static GitHubNetworkSettingsBuilder builder() {
        return new GitHubNetworkSettingsBuilder();
    }

    public static GitHubNetworkSettingsBuilder builder(final GitHubNetworkSettings from) {
        return new GitHubNetworkSettingsBuilder()
                .id(from.id())
                .networkConfigurationId(from.networkConfigurationId())
                .name(from.name())
                .subnetId(from.subnetId())
                .region(from.region());
    }

    public GitHubNetworkSettingsBuilder id(final String id) {
        this.id = id;
        return this;
    }

    public GitHubNetworkSettingsBuilder networkConfigurationId(final String networkConfigurationId) {
        this.networkConfigurationId = networkConfigurationId;
        return this;
    }

    public GitHubNetworkSettingsBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitHubNetworkSettingsBuilder subnetId(final String subnetId) {
        this.subnetId = subnetId;
        return this;
    }

    public GitHubNetworkSettingsBuilder region(final String region) {
        this.region = region;
        return this;
    }

    public GitHubNetworkSettings build() {
        return new GitHubNetworkSettings(id, networkConfigurationId, name, subnetId, region);
    }
}
