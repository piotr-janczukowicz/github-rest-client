package io.github.piotr_janczukowicz.github.api.enterpriseadmin;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitHubUserResponseBuilder {

    private List<GitHubUserResponseSchemaUrn> schemas;
    private String externalId;
    private boolean active;
    private String userName;
    private GitHubUserNameResponse name;
    private String displayName;
    private List<GitHubUserEmailResponse> emails;
    private List<GitHubUserRole> roles;

    private GitHubUserResponseBuilder() {}

    public static GitHubUserResponseBuilder builder() {
        return new GitHubUserResponseBuilder();
    }

    public static GitHubUserResponseBuilder builder(final GitHubUserResponse from) {
        return new GitHubUserResponseBuilder()
                .schemas(from.schemas())
                .externalId(from.externalId())
                .active(from.active())
                .userName(from.userName())
                .name(from.name())
                .displayName(from.displayName())
                .emails(from.emails())
                .roles(from.roles());
    }

    public GitHubUserResponseBuilder schemas(final List<GitHubUserResponseSchemaUrn> schemas) {
        this.schemas = schemas;
        return this;
    }

    public GitHubUserResponseBuilder externalId(final String externalId) {
        this.externalId = externalId;
        return this;
    }

    public GitHubUserResponseBuilder active(final boolean active) {
        this.active = active;
        return this;
    }

    public GitHubUserResponseBuilder userName(final String userName) {
        this.userName = userName;
        return this;
    }

    public GitHubUserResponseBuilder name(final GitHubUserNameResponse name) {
        this.name = name;
        return this;
    }

    public GitHubUserResponseBuilder displayName(final String displayName) {
        this.displayName = displayName;
        return this;
    }

    public GitHubUserResponseBuilder emails(final List<GitHubUserEmailResponse> emails) {
        this.emails = emails;
        return this;
    }

    public GitHubUserResponseBuilder roles(final List<GitHubUserRole> roles) {
        this.roles = roles;
        return this;
    }

    public GitHubUserResponse build() {
        return new GitHubUserResponse(schemas, externalId, active, userName, name, displayName, emails, roles);
    }
}
