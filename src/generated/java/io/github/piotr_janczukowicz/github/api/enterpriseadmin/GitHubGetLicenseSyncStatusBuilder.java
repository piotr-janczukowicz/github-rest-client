package io.github.piotr_janczukowicz.github.api.enterpriseadmin;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitHubGetLicenseSyncStatusBuilder {

    private List<GitHubGetLicenseSyncStatusServerInstance> serverInstances;

    private GitHubGetLicenseSyncStatusBuilder() {}

    public static GitHubGetLicenseSyncStatusBuilder builder() {
        return new GitHubGetLicenseSyncStatusBuilder();
    }

    public static GitHubGetLicenseSyncStatusBuilder builder(final GitHubGetLicenseSyncStatus from) {
        return new GitHubGetLicenseSyncStatusBuilder()
                .serverInstances(from.serverInstances());
    }

    public GitHubGetLicenseSyncStatusBuilder serverInstances(final List<GitHubGetLicenseSyncStatusServerInstance> serverInstances) {
        this.serverInstances = serverInstances;
        return this;
    }

    public GitHubGetLicenseSyncStatus build() {
        return new GitHubGetLicenseSyncStatus(serverInstances);
    }
}
