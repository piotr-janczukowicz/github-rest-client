package io.github.piotr_janczukowicz.github.api.dependencygraph;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.time.Instant;
import java.util.List;

@Generated
public final class GitHubEnterpriseLicensePolicyItemPackageBuilder {

    private GitHubEnterpriseLicensePolicyItemPackageManager packageManager;
    private String name;
    private GitHubEnterpriseLicensePolicyItemPackageAction action;
    private String reason;
    private List<String> extraAllowedSpdxIds;
    private Instant addedAt;

    private GitHubEnterpriseLicensePolicyItemPackageBuilder() {}

    public static GitHubEnterpriseLicensePolicyItemPackageBuilder builder() {
        return new GitHubEnterpriseLicensePolicyItemPackageBuilder();
    }

    public static GitHubEnterpriseLicensePolicyItemPackageBuilder builder(final GitHubEnterpriseLicensePolicyItemPackage from) {
        return new GitHubEnterpriseLicensePolicyItemPackageBuilder()
                .packageManager(from.packageManager())
                .name(from.name())
                .action(from.action())
                .reason(from.reason())
                .extraAllowedSpdxIds(from.extraAllowedSpdxIds())
                .addedAt(from.addedAt());
    }

    public GitHubEnterpriseLicensePolicyItemPackageBuilder packageManager(final GitHubEnterpriseLicensePolicyItemPackageManager packageManager) {
        this.packageManager = packageManager;
        return this;
    }

    public GitHubEnterpriseLicensePolicyItemPackageBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitHubEnterpriseLicensePolicyItemPackageBuilder action(final GitHubEnterpriseLicensePolicyItemPackageAction action) {
        this.action = action;
        return this;
    }

    public GitHubEnterpriseLicensePolicyItemPackageBuilder reason(final String reason) {
        this.reason = reason;
        return this;
    }

    public GitHubEnterpriseLicensePolicyItemPackageBuilder extraAllowedSpdxIds(final List<String> extraAllowedSpdxIds) {
        this.extraAllowedSpdxIds = extraAllowedSpdxIds;
        return this;
    }

    public GitHubEnterpriseLicensePolicyItemPackageBuilder addedAt(final Instant addedAt) {
        this.addedAt = addedAt;
        return this;
    }

    public GitHubEnterpriseLicensePolicyItemPackage build() {
        return new GitHubEnterpriseLicensePolicyItemPackage(packageManager, name, action, reason, extraAllowedSpdxIds, addedAt);
    }
}
