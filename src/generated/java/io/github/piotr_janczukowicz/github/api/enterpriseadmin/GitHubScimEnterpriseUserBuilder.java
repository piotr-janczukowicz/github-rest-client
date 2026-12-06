package io.github.piotr_janczukowicz.github.api.enterpriseadmin;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitHubScimEnterpriseUserBuilder {

    private List<GitHubScimEnterpriseUserSchemaUrn> schemas;
    private String externalId;
    private boolean active;
    private String userName;
    private GitHubUserName name;
    private String displayName;
    private List<GitHubUserEmail> emails;
    private List<GitHubUserRole> roles;

    private GitHubScimEnterpriseUserBuilder() {}

    public static GitHubScimEnterpriseUserBuilder builder() {
        return new GitHubScimEnterpriseUserBuilder();
    }

    public static GitHubScimEnterpriseUserBuilder builder(final GitHubScimEnterpriseUser from) {
        return new GitHubScimEnterpriseUserBuilder()
                .schemas(from.schemas())
                .externalId(from.externalId())
                .active(from.active())
                .userName(from.userName())
                .name(from.name())
                .displayName(from.displayName())
                .emails(from.emails())
                .roles(from.roles());
    }

    public GitHubScimEnterpriseUserBuilder schemas(final List<GitHubScimEnterpriseUserSchemaUrn> schemas) {
        this.schemas = schemas;
        return this;
    }

    public GitHubScimEnterpriseUserBuilder externalId(final String externalId) {
        this.externalId = externalId;
        return this;
    }

    public GitHubScimEnterpriseUserBuilder active(final boolean active) {
        this.active = active;
        return this;
    }

    public GitHubScimEnterpriseUserBuilder userName(final String userName) {
        this.userName = userName;
        return this;
    }

    public GitHubScimEnterpriseUserBuilder name(final GitHubUserName name) {
        this.name = name;
        return this;
    }

    public GitHubScimEnterpriseUserBuilder displayName(final String displayName) {
        this.displayName = displayName;
        return this;
    }

    public GitHubScimEnterpriseUserBuilder emails(final List<GitHubUserEmail> emails) {
        this.emails = emails;
        return this;
    }

    public GitHubScimEnterpriseUserBuilder roles(final List<GitHubUserRole> roles) {
        this.roles = roles;
        return this;
    }

    public GitHubScimEnterpriseUser build() {
        return new GitHubScimEnterpriseUser(schemas, externalId, active, userName, name, displayName, emails, roles);
    }
}
