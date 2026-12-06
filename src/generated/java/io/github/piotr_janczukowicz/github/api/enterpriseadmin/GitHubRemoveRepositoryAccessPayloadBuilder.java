package io.github.piotr_janczukowicz.github.api.enterpriseadmin;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitHubRemoveRepositoryAccessPayloadBuilder {

    private List<String> repositories;

    private GitHubRemoveRepositoryAccessPayloadBuilder() {}

    public static GitHubRemoveRepositoryAccessPayloadBuilder builder() {
        return new GitHubRemoveRepositoryAccessPayloadBuilder();
    }

    public static GitHubRemoveRepositoryAccessPayloadBuilder builder(final GitHubRemoveRepositoryAccessPayload from) {
        return new GitHubRemoveRepositoryAccessPayloadBuilder()
                .repositories(from.repositories());
    }

    public GitHubRemoveRepositoryAccessPayloadBuilder repositories(final List<String> repositories) {
        this.repositories = repositories;
        return this;
    }

    public GitHubRemoveRepositoryAccessPayload build() {
        return new GitHubRemoveRepositoryAccessPayload(repositories);
    }
}
