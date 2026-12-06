package io.github.piotr_janczukowicz.github.api.enterpriseadmin;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.time.LocalDate;

@Generated
public final class GitHubManageVersionVersionBuilder {

    private String version;
    private GitHubManageVersionVersionPlatform platform;
    private String buildId;
    private LocalDate buildDate;

    private GitHubManageVersionVersionBuilder() {}

    public static GitHubManageVersionVersionBuilder builder() {
        return new GitHubManageVersionVersionBuilder();
    }

    public static GitHubManageVersionVersionBuilder builder(final GitHubManageVersionVersion from) {
        return new GitHubManageVersionVersionBuilder()
                .version(from.version())
                .platform(from.platform())
                .buildId(from.buildId())
                .buildDate(from.buildDate());
    }

    public GitHubManageVersionVersionBuilder version(final String version) {
        this.version = version;
        return this;
    }

    public GitHubManageVersionVersionBuilder platform(final GitHubManageVersionVersionPlatform platform) {
        this.platform = platform;
        return this;
    }

    public GitHubManageVersionVersionBuilder buildId(final String buildId) {
        this.buildId = buildId;
        return this;
    }

    public GitHubManageVersionVersionBuilder buildDate(final LocalDate buildDate) {
        this.buildDate = buildDate;
        return this;
    }

    public GitHubManageVersionVersion build() {
        return new GitHubManageVersionVersion(version, platform, buildId, buildDate);
    }
}
