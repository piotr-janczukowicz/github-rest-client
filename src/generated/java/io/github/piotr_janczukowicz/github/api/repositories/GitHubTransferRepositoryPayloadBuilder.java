package io.github.piotr_janczukowicz.github.api.repositories;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;
import java.util.Map;

@Generated
public final class GitHubTransferRepositoryPayloadBuilder {

    private String newOwner;
    private String newName;
    private Map<String, Object> customProperties;
    private List<Long> teamIds;

    private GitHubTransferRepositoryPayloadBuilder() {}

    public static GitHubTransferRepositoryPayloadBuilder builder() {
        return new GitHubTransferRepositoryPayloadBuilder();
    }

    public static GitHubTransferRepositoryPayloadBuilder builder(final GitHubTransferRepositoryPayload from) {
        return new GitHubTransferRepositoryPayloadBuilder()
                .newOwner(from.newOwner())
                .newName(from.newName())
                .customProperties(from.customProperties())
                .teamIds(from.teamIds());
    }

    public GitHubTransferRepositoryPayloadBuilder newOwner(final String newOwner) {
        this.newOwner = newOwner;
        return this;
    }

    public GitHubTransferRepositoryPayloadBuilder newName(final String newName) {
        this.newName = newName;
        return this;
    }

    public GitHubTransferRepositoryPayloadBuilder customProperties(final Map<String, Object> customProperties) {
        this.customProperties = customProperties;
        return this;
    }

    public GitHubTransferRepositoryPayloadBuilder teamIds(final List<Long> teamIds) {
        this.teamIds = teamIds;
        return this;
    }

    public GitHubTransferRepositoryPayload build() {
        return new GitHubTransferRepositoryPayload(newOwner, newName, customProperties, teamIds);
    }
}
