package io.github.piotr_janczukowicz.github.api.enterpriseadmin;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitHubGrantRepositoryAccessPayloadBuilder {

    private List<String> repositories;

    private GitHubGrantRepositoryAccessPayloadBuilder() {}

    public static GitHubGrantRepositoryAccessPayloadBuilder builder() {
        return new GitHubGrantRepositoryAccessPayloadBuilder();
    }

    public static GitHubGrantRepositoryAccessPayloadBuilder builder(final GitHubGrantRepositoryAccessPayload from) {
        return new GitHubGrantRepositoryAccessPayloadBuilder()
                .repositories(from.repositories());
    }

    public GitHubGrantRepositoryAccessPayloadBuilder repositories(final List<String> repositories) {
        this.repositories = repositories;
        return this;
    }

    public GitHubGrantRepositoryAccessPayload build() {
        return new GitHubGrantRepositoryAccessPayload(repositories);
    }
}
