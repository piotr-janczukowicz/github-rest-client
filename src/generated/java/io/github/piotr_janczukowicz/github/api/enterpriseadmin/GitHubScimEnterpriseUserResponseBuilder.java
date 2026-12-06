package io.github.piotr_janczukowicz.github.api.enterpriseadmin;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitHubScimEnterpriseUserResponseBuilder {

    private List<GitHubUserResponseSchemaUrn> schemas;
    private String externalId;
    private boolean active;
    private String userName;
    private GitHubUserNameResponse name;
    private String displayName;
    private List<GitHubUserEmailResponse> emails;
    private List<GitHubUserRole> roles;
    private String id;
    private List<GitHubScimEnterpriseUserGroup> groups;
    private GitHubMeta meta;

    private GitHubScimEnterpriseUserResponseBuilder() {}

    public static GitHubScimEnterpriseUserResponseBuilder builder() {
        return new GitHubScimEnterpriseUserResponseBuilder();
    }

    public static GitHubScimEnterpriseUserResponseBuilder builder(final GitHubScimEnterpriseUserResponse from) {
        return new GitHubScimEnterpriseUserResponseBuilder()
                .schemas(from.schemas())
                .externalId(from.externalId())
                .active(from.active())
                .userName(from.userName())
                .name(from.name())
                .displayName(from.displayName())
                .emails(from.emails())
                .roles(from.roles())
                .id(from.id())
                .groups(from.groups())
                .meta(from.meta());
    }

    public GitHubScimEnterpriseUserResponseBuilder schemas(final List<GitHubUserResponseSchemaUrn> schemas) {
        this.schemas = schemas;
        return this;
    }

    public GitHubScimEnterpriseUserResponseBuilder externalId(final String externalId) {
        this.externalId = externalId;
        return this;
    }

    public GitHubScimEnterpriseUserResponseBuilder active(final boolean active) {
        this.active = active;
        return this;
    }

    public GitHubScimEnterpriseUserResponseBuilder userName(final String userName) {
        this.userName = userName;
        return this;
    }

    public GitHubScimEnterpriseUserResponseBuilder name(final GitHubUserNameResponse name) {
        this.name = name;
        return this;
    }

    public GitHubScimEnterpriseUserResponseBuilder displayName(final String displayName) {
        this.displayName = displayName;
        return this;
    }

    public GitHubScimEnterpriseUserResponseBuilder emails(final List<GitHubUserEmailResponse> emails) {
        this.emails = emails;
        return this;
    }

    public GitHubScimEnterpriseUserResponseBuilder roles(final List<GitHubUserRole> roles) {
        this.roles = roles;
        return this;
    }

    public GitHubScimEnterpriseUserResponseBuilder id(final String id) {
        this.id = id;
        return this;
    }

    public GitHubScimEnterpriseUserResponseBuilder groups(final List<GitHubScimEnterpriseUserGroup> groups) {
        this.groups = groups;
        return this;
    }

    public GitHubScimEnterpriseUserResponseBuilder meta(final GitHubMeta meta) {
        this.meta = meta;
        return this;
    }

    public GitHubScimEnterpriseUserResponse build() {
        return new GitHubScimEnterpriseUserResponse(schemas, externalId, active, userName, name, displayName, emails, roles, id, groups, meta);
    }
}
