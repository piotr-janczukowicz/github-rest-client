package io.github.piotr_janczukowicz.github.api.copilot;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitHubAddCopilotSeatsForUsersPayloadBuilder {

    private List<String> selectedUsernames;

    private GitHubAddCopilotSeatsForUsersPayloadBuilder() {}

    public static GitHubAddCopilotSeatsForUsersPayloadBuilder builder() {
        return new GitHubAddCopilotSeatsForUsersPayloadBuilder();
    }

    public static GitHubAddCopilotSeatsForUsersPayloadBuilder builder(final GitHubAddCopilotSeatsForUsersPayload from) {
        return new GitHubAddCopilotSeatsForUsersPayloadBuilder()
                .selectedUsernames(from.selectedUsernames());
    }

    public GitHubAddCopilotSeatsForUsersPayloadBuilder selectedUsernames(final List<String> selectedUsernames) {
        this.selectedUsernames = selectedUsernames;
        return this;
    }

    public GitHubAddCopilotSeatsForUsersPayload build() {
        return new GitHubAddCopilotSeatsForUsersPayload(selectedUsernames);
    }
}
