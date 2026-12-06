package io.github.piotr_janczukowicz.github.api.dependabot;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitHubUpdateRepositoryAccessPayloadBuilder {

    private List<Long> repositoryIdsToAdd;
    private List<Long> repositoryIdsToRemove;

    private GitHubUpdateRepositoryAccessPayloadBuilder() {}

    public static GitHubUpdateRepositoryAccessPayloadBuilder builder() {
        return new GitHubUpdateRepositoryAccessPayloadBuilder();
    }

    public static GitHubUpdateRepositoryAccessPayloadBuilder builder(final GitHubUpdateRepositoryAccessPayload from) {
        return new GitHubUpdateRepositoryAccessPayloadBuilder()
                .repositoryIdsToAdd(from.repositoryIdsToAdd())
                .repositoryIdsToRemove(from.repositoryIdsToRemove());
    }

    public GitHubUpdateRepositoryAccessPayloadBuilder repositoryIdsToAdd(final List<Long> repositoryIdsToAdd) {
        this.repositoryIdsToAdd = repositoryIdsToAdd;
        return this;
    }

    public GitHubUpdateRepositoryAccessPayloadBuilder repositoryIdsToRemove(final List<Long> repositoryIdsToRemove) {
        this.repositoryIdsToRemove = repositoryIdsToRemove;
        return this;
    }

    public GitHubUpdateRepositoryAccessPayload build() {
        return new GitHubUpdateRepositoryAccessPayload(repositoryIdsToAdd, repositoryIdsToRemove);
    }
}
