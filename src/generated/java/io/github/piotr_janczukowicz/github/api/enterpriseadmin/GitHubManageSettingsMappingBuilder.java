package io.github.piotr_janczukowicz.github.api.enterpriseadmin;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubManageSettingsMappingBuilder {

    private Boolean enabled;
    private String tileserver;
    private String basemap;
    private String token;

    private GitHubManageSettingsMappingBuilder() {}

    public static GitHubManageSettingsMappingBuilder builder() {
        return new GitHubManageSettingsMappingBuilder();
    }

    public static GitHubManageSettingsMappingBuilder builder(final GitHubManageSettingsMapping from) {
        return new GitHubManageSettingsMappingBuilder()
                .enabled(from.enabled())
                .tileserver(from.tileserver())
                .basemap(from.basemap())
                .token(from.token());
    }

    public GitHubManageSettingsMappingBuilder enabled(final Boolean enabled) {
        this.enabled = enabled;
        return this;
    }

    public GitHubManageSettingsMappingBuilder tileserver(final String tileserver) {
        this.tileserver = tileserver;
        return this;
    }

    public GitHubManageSettingsMappingBuilder basemap(final String basemap) {
        this.basemap = basemap;
        return this;
    }

    public GitHubManageSettingsMappingBuilder token(final String token) {
        this.token = token;
        return this;
    }

    public GitHubManageSettingsMapping build() {
        return new GitHubManageSettingsMapping(enabled, tileserver, basemap, token);
    }
}
