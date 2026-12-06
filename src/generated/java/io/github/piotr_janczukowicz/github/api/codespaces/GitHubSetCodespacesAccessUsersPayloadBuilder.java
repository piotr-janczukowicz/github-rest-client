package io.github.piotr_janczukowicz.github.api.codespaces;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitHubSetCodespacesAccessUsersPayloadBuilder {

    private List<String> selectedUsernames;

    private GitHubSetCodespacesAccessUsersPayloadBuilder() {}

    public static GitHubSetCodespacesAccessUsersPayloadBuilder builder() {
        return new GitHubSetCodespacesAccessUsersPayloadBuilder();
    }

    public static GitHubSetCodespacesAccessUsersPayloadBuilder builder(final GitHubSetCodespacesAccessUsersPayload from) {
        return new GitHubSetCodespacesAccessUsersPayloadBuilder()
                .selectedUsernames(from.selectedUsernames());
    }

    public GitHubSetCodespacesAccessUsersPayloadBuilder selectedUsernames(final List<String> selectedUsernames) {
        this.selectedUsernames = selectedUsernames;
        return this;
    }

    public GitHubSetCodespacesAccessUsersPayload build() {
        return new GitHubSetCodespacesAccessUsersPayload(selectedUsernames);
    }
}
