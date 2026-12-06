package io.github.piotr_janczukowicz.github.api.enterpriseadmin;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitHubEnterpriseRoleListBuilder {

    private Integer totalCount;
    private List<GitHubEnterpriseRole> roles;

    private GitHubEnterpriseRoleListBuilder() {}

    public static GitHubEnterpriseRoleListBuilder builder() {
        return new GitHubEnterpriseRoleListBuilder();
    }

    public static GitHubEnterpriseRoleListBuilder builder(final GitHubEnterpriseRoleList from) {
        return new GitHubEnterpriseRoleListBuilder()
                .totalCount(from.totalCount())
                .roles(from.roles());
    }

    public GitHubEnterpriseRoleListBuilder totalCount(final Integer totalCount) {
        this.totalCount = totalCount;
        return this;
    }

    public GitHubEnterpriseRoleListBuilder roles(final List<GitHubEnterpriseRole> roles) {
        this.roles = roles;
        return this;
    }

    public GitHubEnterpriseRoleList build() {
        return new GitHubEnterpriseRoleList(totalCount, roles);
    }
}
