package io.github.piotr_janczukowicz.github.api.enterpriseadmin;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitHubScimEnterpriseGroupResponseBuilder {

    private List<GitHubGroupResponseSchemaUrn> schemas;
    private String externalId;
    private String displayName;
    private List<GitHubGroupResponseMember> members;
    private String id;
    private GitHubMeta meta;

    private GitHubScimEnterpriseGroupResponseBuilder() {}

    public static GitHubScimEnterpriseGroupResponseBuilder builder() {
        return new GitHubScimEnterpriseGroupResponseBuilder();
    }

    public static GitHubScimEnterpriseGroupResponseBuilder builder(final GitHubScimEnterpriseGroupResponse from) {
        return new GitHubScimEnterpriseGroupResponseBuilder()
                .schemas(from.schemas())
                .externalId(from.externalId())
                .displayName(from.displayName())
                .members(from.members())
                .id(from.id())
                .meta(from.meta());
    }

    public GitHubScimEnterpriseGroupResponseBuilder schemas(final List<GitHubGroupResponseSchemaUrn> schemas) {
        this.schemas = schemas;
        return this;
    }

    public GitHubScimEnterpriseGroupResponseBuilder externalId(final String externalId) {
        this.externalId = externalId;
        return this;
    }

    public GitHubScimEnterpriseGroupResponseBuilder displayName(final String displayName) {
        this.displayName = displayName;
        return this;
    }

    public GitHubScimEnterpriseGroupResponseBuilder members(final List<GitHubGroupResponseMember> members) {
        this.members = members;
        return this;
    }

    public GitHubScimEnterpriseGroupResponseBuilder id(final String id) {
        this.id = id;
        return this;
    }

    public GitHubScimEnterpriseGroupResponseBuilder meta(final GitHubMeta meta) {
        this.meta = meta;
        return this;
    }

    public GitHubScimEnterpriseGroupResponse build() {
        return new GitHubScimEnterpriseGroupResponse(schemas, externalId, displayName, members, id, meta);
    }
}
