package io.github.piotr_janczukowicz.github.api.actions;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitHubSetSelectedReposForOrgVariablePayloadBuilder {

    private List<Long> selectedRepositoryIds;

    private GitHubSetSelectedReposForOrgVariablePayloadBuilder() {}

    public static GitHubSetSelectedReposForOrgVariablePayloadBuilder builder() {
        return new GitHubSetSelectedReposForOrgVariablePayloadBuilder();
    }

    public static GitHubSetSelectedReposForOrgVariablePayloadBuilder builder(final GitHubSetSelectedReposForOrgVariablePayload from) {
        return new GitHubSetSelectedReposForOrgVariablePayloadBuilder()
                .selectedRepositoryIds(from.selectedRepositoryIds());
    }

    public GitHubSetSelectedReposForOrgVariablePayloadBuilder selectedRepositoryIds(final List<Long> selectedRepositoryIds) {
        this.selectedRepositoryIds = selectedRepositoryIds;
        return this;
    }

    public GitHubSetSelectedReposForOrgVariablePayload build() {
        return new GitHubSetSelectedReposForOrgVariablePayload(selectedRepositoryIds);
    }
}
