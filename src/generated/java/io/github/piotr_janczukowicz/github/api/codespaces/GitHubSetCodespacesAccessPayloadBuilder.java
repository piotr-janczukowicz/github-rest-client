package io.github.piotr_janczukowicz.github.api.codespaces;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitHubSetCodespacesAccessPayloadBuilder {

    private GitHubCodespacesAccessVisibility visibility;
    private List<String> selectedUsernames;

    private GitHubSetCodespacesAccessPayloadBuilder() {}

    public static GitHubSetCodespacesAccessPayloadBuilder builder() {
        return new GitHubSetCodespacesAccessPayloadBuilder();
    }

    public static GitHubSetCodespacesAccessPayloadBuilder builder(final GitHubSetCodespacesAccessPayload from) {
        return new GitHubSetCodespacesAccessPayloadBuilder()
                .visibility(from.visibility())
                .selectedUsernames(from.selectedUsernames());
    }

    public GitHubSetCodespacesAccessPayloadBuilder visibility(final GitHubCodespacesAccessVisibility visibility) {
        this.visibility = visibility;
        return this;
    }

    public GitHubSetCodespacesAccessPayloadBuilder selectedUsernames(final List<String> selectedUsernames) {
        this.selectedUsernames = selectedUsernames;
        return this;
    }

    public GitHubSetCodespacesAccessPayload build() {
        return new GitHubSetCodespacesAccessPayload(visibility, selectedUsernames);
    }
}
