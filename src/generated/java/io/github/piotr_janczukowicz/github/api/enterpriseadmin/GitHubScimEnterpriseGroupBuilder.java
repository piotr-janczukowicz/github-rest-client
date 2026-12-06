package io.github.piotr_janczukowicz.github.api.enterpriseadmin;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitHubScimEnterpriseGroupBuilder {

    private List<GitHubScimEnterpriseGroupSchemaUrn> schemas;
    private String externalId;
    private String displayName;
    private List<GitHubScimEnterpriseGroupMember> members;

    private GitHubScimEnterpriseGroupBuilder() {}

    public static GitHubScimEnterpriseGroupBuilder builder() {
        return new GitHubScimEnterpriseGroupBuilder();
    }

    public static GitHubScimEnterpriseGroupBuilder builder(final GitHubScimEnterpriseGroup from) {
        return new GitHubScimEnterpriseGroupBuilder()
                .schemas(from.schemas())
                .externalId(from.externalId())
                .displayName(from.displayName())
                .members(from.members());
    }

    public GitHubScimEnterpriseGroupBuilder schemas(final List<GitHubScimEnterpriseGroupSchemaUrn> schemas) {
        this.schemas = schemas;
        return this;
    }

    public GitHubScimEnterpriseGroupBuilder externalId(final String externalId) {
        this.externalId = externalId;
        return this;
    }

    public GitHubScimEnterpriseGroupBuilder displayName(final String displayName) {
        this.displayName = displayName;
        return this;
    }

    public GitHubScimEnterpriseGroupBuilder members(final List<GitHubScimEnterpriseGroupMember> members) {
        this.members = members;
        return this;
    }

    public GitHubScimEnterpriseGroup build() {
        return new GitHubScimEnterpriseGroup(schemas, externalId, displayName, members);
    }
}
