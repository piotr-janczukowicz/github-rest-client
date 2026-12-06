package io.github.piotr_janczukowicz.github.api.enterpriseadmin;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.time.Instant;

@Generated
public final class GitHubGetLicenseSyncStatusLastSyncBuilder {

    private Instant date;
    private String status;
    private String error;

    private GitHubGetLicenseSyncStatusLastSyncBuilder() {}

    public static GitHubGetLicenseSyncStatusLastSyncBuilder builder() {
        return new GitHubGetLicenseSyncStatusLastSyncBuilder();
    }

    public static GitHubGetLicenseSyncStatusLastSyncBuilder builder(final GitHubGetLicenseSyncStatusLastSync from) {
        return new GitHubGetLicenseSyncStatusLastSyncBuilder()
                .date(from.date())
                .status(from.status())
                .error(from.error());
    }

    public GitHubGetLicenseSyncStatusLastSyncBuilder date(final Instant date) {
        this.date = date;
        return this;
    }

    public GitHubGetLicenseSyncStatusLastSyncBuilder status(final String status) {
        this.status = status;
        return this;
    }

    public GitHubGetLicenseSyncStatusLastSyncBuilder error(final String error) {
        this.error = error;
        return this;
    }

    public GitHubGetLicenseSyncStatusLastSync build() {
        return new GitHubGetLicenseSyncStatusLastSync(date, status, error);
    }
}
