package io.github.piotr_janczukowicz.github.api.common;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubAuditLogEventActorLocationBuilder {

    private String countryName;

    private GitHubAuditLogEventActorLocationBuilder() {}

    public static GitHubAuditLogEventActorLocationBuilder builder() {
        return new GitHubAuditLogEventActorLocationBuilder();
    }

    public static GitHubAuditLogEventActorLocationBuilder builder(final GitHubAuditLogEventActorLocation from) {
        return new GitHubAuditLogEventActorLocationBuilder()
                .countryName(from.countryName());
    }

    public GitHubAuditLogEventActorLocationBuilder countryName(final String countryName) {
        this.countryName = countryName;
        return this;
    }

    public GitHubAuditLogEventActorLocation build() {
        return new GitHubAuditLogEventActorLocation(countryName);
    }
}
