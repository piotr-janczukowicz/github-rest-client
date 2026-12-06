package io.github.piotr_janczukowicz.github.api.enterpriseadmin;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitHubGroupResponseBuilder {

    private List<GitHubGroupResponseSchemaUrn> schemas;
    private String externalId;
    private String displayName;
    private List<GitHubGroupResponseMember> members;

    private GitHubGroupResponseBuilder() {}

    public static GitHubGroupResponseBuilder builder() {
        return new GitHubGroupResponseBuilder();
    }

    public static GitHubGroupResponseBuilder builder(final GitHubGroupResponse from) {
        return new GitHubGroupResponseBuilder()
                .schemas(from.schemas())
                .externalId(from.externalId())
                .displayName(from.displayName())
                .members(from.members());
    }

    public GitHubGroupResponseBuilder schemas(final List<GitHubGroupResponseSchemaUrn> schemas) {
        this.schemas = schemas;
        return this;
    }

    public GitHubGroupResponseBuilder externalId(final String externalId) {
        this.externalId = externalId;
        return this;
    }

    public GitHubGroupResponseBuilder displayName(final String displayName) {
        this.displayName = displayName;
        return this;
    }

    public GitHubGroupResponseBuilder members(final List<GitHubGroupResponseMember> members) {
        this.members = members;
        return this;
    }

    public GitHubGroupResponse build() {
        return new GitHubGroupResponse(schemas, externalId, displayName, members);
    }
}
