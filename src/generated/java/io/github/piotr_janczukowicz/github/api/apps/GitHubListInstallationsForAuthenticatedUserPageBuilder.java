package io.github.piotr_janczukowicz.github.api.apps;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.github.api.common.GitHubInstallation;
import java.util.List;

@Generated
public final class GitHubListInstallationsForAuthenticatedUserPageBuilder {

    private int totalCount;
    private List<GitHubInstallation> installations;

    private GitHubListInstallationsForAuthenticatedUserPageBuilder() {}

    public static GitHubListInstallationsForAuthenticatedUserPageBuilder builder() {
        return new GitHubListInstallationsForAuthenticatedUserPageBuilder();
    }

    public static GitHubListInstallationsForAuthenticatedUserPageBuilder builder(final GitHubListInstallationsForAuthenticatedUserPage from) {
        return new GitHubListInstallationsForAuthenticatedUserPageBuilder()
                .totalCount(from.totalCount())
                .installations(from.installations());
    }

    public GitHubListInstallationsForAuthenticatedUserPageBuilder totalCount(final int totalCount) {
        this.totalCount = totalCount;
        return this;
    }

    public GitHubListInstallationsForAuthenticatedUserPageBuilder installations(final List<GitHubInstallation> installations) {
        this.installations = installations;
        return this;
    }

    public GitHubListInstallationsForAuthenticatedUserPage build() {
        return new GitHubListInstallationsForAuthenticatedUserPage(totalCount, installations);
    }
}
