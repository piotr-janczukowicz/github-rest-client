package io.github.piotr_janczukowicz.github.api.repositories;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitHubTransferRepositoryPayloadBuilder {

    private String newOwner;
    private String newName;
    private List<Long> teamIds;

    private GitHubTransferRepositoryPayloadBuilder() {}

    public static GitHubTransferRepositoryPayloadBuilder builder() {
        return new GitHubTransferRepositoryPayloadBuilder();
    }

    public static GitHubTransferRepositoryPayloadBuilder builder(final GitHubTransferRepositoryPayload from) {
        return new GitHubTransferRepositoryPayloadBuilder()
                .newOwner(from.newOwner())
                .newName(from.newName())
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

    public GitHubTransferRepositoryPayloadBuilder teamIds(final List<Long> teamIds) {
        this.teamIds = teamIds;
        return this;
    }

    public GitHubTransferRepositoryPayload build() {
        return new GitHubTransferRepositoryPayload(newOwner, newName, teamIds);
    }
}
