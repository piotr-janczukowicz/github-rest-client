package io.github.piotr_janczukowicz.github.api.copilot;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitHubAddCopilotSeatsForEnterpriseUsersPayloadBuilder {

    private List<String> selectedUsernames;

    private GitHubAddCopilotSeatsForEnterpriseUsersPayloadBuilder() {}

    public static GitHubAddCopilotSeatsForEnterpriseUsersPayloadBuilder builder() {
        return new GitHubAddCopilotSeatsForEnterpriseUsersPayloadBuilder();
    }

    public static GitHubAddCopilotSeatsForEnterpriseUsersPayloadBuilder builder(final GitHubAddCopilotSeatsForEnterpriseUsersPayload from) {
        return new GitHubAddCopilotSeatsForEnterpriseUsersPayloadBuilder()
                .selectedUsernames(from.selectedUsernames());
    }

    public GitHubAddCopilotSeatsForEnterpriseUsersPayloadBuilder selectedUsernames(final List<String> selectedUsernames) {
        this.selectedUsernames = selectedUsernames;
        return this;
    }

    public GitHubAddCopilotSeatsForEnterpriseUsersPayload build() {
        return new GitHubAddCopilotSeatsForEnterpriseUsersPayload(selectedUsernames);
    }
}
