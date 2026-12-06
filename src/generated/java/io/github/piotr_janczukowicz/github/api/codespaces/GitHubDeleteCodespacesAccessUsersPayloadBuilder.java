package io.github.piotr_janczukowicz.github.api.codespaces;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitHubDeleteCodespacesAccessUsersPayloadBuilder {

    private List<String> selectedUsernames;

    private GitHubDeleteCodespacesAccessUsersPayloadBuilder() {}

    public static GitHubDeleteCodespacesAccessUsersPayloadBuilder builder() {
        return new GitHubDeleteCodespacesAccessUsersPayloadBuilder();
    }

    public static GitHubDeleteCodespacesAccessUsersPayloadBuilder builder(final GitHubDeleteCodespacesAccessUsersPayload from) {
        return new GitHubDeleteCodespacesAccessUsersPayloadBuilder()
                .selectedUsernames(from.selectedUsernames());
    }

    public GitHubDeleteCodespacesAccessUsersPayloadBuilder selectedUsernames(final List<String> selectedUsernames) {
        this.selectedUsernames = selectedUsernames;
        return this;
    }

    public GitHubDeleteCodespacesAccessUsersPayload build() {
        return new GitHubDeleteCodespacesAccessUsersPayload(selectedUsernames);
    }
}
