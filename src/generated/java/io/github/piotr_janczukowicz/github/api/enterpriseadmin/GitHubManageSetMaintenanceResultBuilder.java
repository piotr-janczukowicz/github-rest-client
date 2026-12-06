package io.github.piotr_janczukowicz.github.api.enterpriseadmin;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubManageSetMaintenanceResultBuilder {

    private String hostname;
    private String uuid;
    private String message;
    private String error;

    private GitHubManageSetMaintenanceResultBuilder() {}

    public static GitHubManageSetMaintenanceResultBuilder builder() {
        return new GitHubManageSetMaintenanceResultBuilder();
    }

    public static GitHubManageSetMaintenanceResultBuilder builder(final GitHubManageSetMaintenanceResult from) {
        return new GitHubManageSetMaintenanceResultBuilder()
                .hostname(from.hostname())
                .uuid(from.uuid())
                .message(from.message())
                .error(from.error());
    }

    public GitHubManageSetMaintenanceResultBuilder hostname(final String hostname) {
        this.hostname = hostname;
        return this;
    }

    public GitHubManageSetMaintenanceResultBuilder uuid(final String uuid) {
        this.uuid = uuid;
        return this;
    }

    public GitHubManageSetMaintenanceResultBuilder message(final String message) {
        this.message = message;
        return this;
    }

    public GitHubManageSetMaintenanceResultBuilder error(final String error) {
        this.error = error;
        return this;
    }

    public GitHubManageSetMaintenanceResult build() {
        return new GitHubManageSetMaintenanceResult(hostname, uuid, message, error);
    }
}
