package io.github.piotr_janczukowicz.github.api.branches;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubBranchRestrictionPolicyAppPermissionsBuilder {

    private String metadata;
    private String contents;
    private String issues;
    private String singleFile;

    private GitHubBranchRestrictionPolicyAppPermissionsBuilder() {}

    public static GitHubBranchRestrictionPolicyAppPermissionsBuilder builder() {
        return new GitHubBranchRestrictionPolicyAppPermissionsBuilder();
    }

    public static GitHubBranchRestrictionPolicyAppPermissionsBuilder builder(final GitHubBranchRestrictionPolicyAppPermissions from) {
        return new GitHubBranchRestrictionPolicyAppPermissionsBuilder()
                .metadata(from.metadata())
                .contents(from.contents())
                .issues(from.issues())
                .singleFile(from.singleFile());
    }

    public GitHubBranchRestrictionPolicyAppPermissionsBuilder metadata(final String metadata) {
        this.metadata = metadata;
        return this;
    }

    public GitHubBranchRestrictionPolicyAppPermissionsBuilder contents(final String contents) {
        this.contents = contents;
        return this;
    }

    public GitHubBranchRestrictionPolicyAppPermissionsBuilder issues(final String issues) {
        this.issues = issues;
        return this;
    }

    public GitHubBranchRestrictionPolicyAppPermissionsBuilder singleFile(final String singleFile) {
        this.singleFile = singleFile;
        return this;
    }

    public GitHubBranchRestrictionPolicyAppPermissions build() {
        return new GitHubBranchRestrictionPolicyAppPermissions(metadata, contents, issues, singleFile);
    }
}
