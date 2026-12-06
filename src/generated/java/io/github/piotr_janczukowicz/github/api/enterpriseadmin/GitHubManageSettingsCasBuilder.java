package io.github.piotr_janczukowicz.github.api.enterpriseadmin;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubManageSettingsCasBuilder {

    private String url;

    private GitHubManageSettingsCasBuilder() {}

    public static GitHubManageSettingsCasBuilder builder() {
        return new GitHubManageSettingsCasBuilder();
    }

    public static GitHubManageSettingsCasBuilder builder(final GitHubManageSettingsCas from) {
        return new GitHubManageSettingsCasBuilder()
                .url(from.url());
    }

    public GitHubManageSettingsCasBuilder url(final String url) {
        this.url = url;
        return this;
    }

    public GitHubManageSettingsCas build() {
        return new GitHubManageSettingsCas(url);
    }
}
