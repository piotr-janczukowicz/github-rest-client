package io.github.piotr_janczukowicz.github.api.enterpriseadmin;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubServerStatisticsDormantUsersBuilder {

    private Integer totalDormantUsers;
    private String dormancyThreshold;

    private GitHubServerStatisticsDormantUsersBuilder() {}

    public static GitHubServerStatisticsDormantUsersBuilder builder() {
        return new GitHubServerStatisticsDormantUsersBuilder();
    }

    public static GitHubServerStatisticsDormantUsersBuilder builder(final GitHubServerStatisticsDormantUsers from) {
        return new GitHubServerStatisticsDormantUsersBuilder()
                .totalDormantUsers(from.totalDormantUsers())
                .dormancyThreshold(from.dormancyThreshold());
    }

    public GitHubServerStatisticsDormantUsersBuilder totalDormantUsers(final Integer totalDormantUsers) {
        this.totalDormantUsers = totalDormantUsers;
        return this;
    }

    public GitHubServerStatisticsDormantUsersBuilder dormancyThreshold(final String dormancyThreshold) {
        this.dormancyThreshold = dormancyThreshold;
        return this;
    }

    public GitHubServerStatisticsDormantUsers build() {
        return new GitHubServerStatisticsDormantUsers(totalDormantUsers, dormancyThreshold);
    }
}
