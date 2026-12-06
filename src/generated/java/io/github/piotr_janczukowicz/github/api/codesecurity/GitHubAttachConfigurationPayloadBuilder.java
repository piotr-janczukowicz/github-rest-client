package io.github.piotr_janczukowicz.github.api.codesecurity;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitHubAttachConfigurationPayloadBuilder {

    private GitHubAttachConfigurationScope scope;
    private List<Long> selectedRepositoryIds;

    private GitHubAttachConfigurationPayloadBuilder() {}

    public static GitHubAttachConfigurationPayloadBuilder builder() {
        return new GitHubAttachConfigurationPayloadBuilder();
    }

    public static GitHubAttachConfigurationPayloadBuilder builder(final GitHubAttachConfigurationPayload from) {
        return new GitHubAttachConfigurationPayloadBuilder()
                .scope(from.scope())
                .selectedRepositoryIds(from.selectedRepositoryIds());
    }

    public GitHubAttachConfigurationPayloadBuilder scope(final GitHubAttachConfigurationScope scope) {
        this.scope = scope;
        return this;
    }

    public GitHubAttachConfigurationPayloadBuilder selectedRepositoryIds(final List<Long> selectedRepositoryIds) {
        this.selectedRepositoryIds = selectedRepositoryIds;
        return this;
    }

    public GitHubAttachConfigurationPayload build() {
        return new GitHubAttachConfigurationPayload(scope, selectedRepositoryIds);
    }
}
