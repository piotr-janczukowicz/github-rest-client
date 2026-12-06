package io.github.piotr_janczukowicz.github.api.codesecurity;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitHubDetachConfigurationPayloadBuilder {

    private List<Long> selectedRepositoryIds;

    private GitHubDetachConfigurationPayloadBuilder() {}

    public static GitHubDetachConfigurationPayloadBuilder builder() {
        return new GitHubDetachConfigurationPayloadBuilder();
    }

    public static GitHubDetachConfigurationPayloadBuilder builder(final GitHubDetachConfigurationPayload from) {
        return new GitHubDetachConfigurationPayloadBuilder()
                .selectedRepositoryIds(from.selectedRepositoryIds());
    }

    public GitHubDetachConfigurationPayloadBuilder selectedRepositoryIds(final List<Long> selectedRepositoryIds) {
        this.selectedRepositoryIds = selectedRepositoryIds;
        return this;
    }

    public GitHubDetachConfigurationPayload build() {
        return new GitHubDetachConfigurationPayload(selectedRepositoryIds);
    }
}
