package io.github.piotr_janczukowicz.github.api.copilot;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitHubSetCopilotCodingAgentSelectedRepositoriesForOrganizationPayloadBuilder {

    private List<Long> selectedRepositoryIds;

    private GitHubSetCopilotCodingAgentSelectedRepositoriesForOrganizationPayloadBuilder() {}

    public static GitHubSetCopilotCodingAgentSelectedRepositoriesForOrganizationPayloadBuilder builder() {
        return new GitHubSetCopilotCodingAgentSelectedRepositoriesForOrganizationPayloadBuilder();
    }

    public static GitHubSetCopilotCodingAgentSelectedRepositoriesForOrganizationPayloadBuilder builder(final GitHubSetCopilotCodingAgentSelectedRepositoriesForOrganizationPayload from) {
        return new GitHubSetCopilotCodingAgentSelectedRepositoriesForOrganizationPayloadBuilder()
                .selectedRepositoryIds(from.selectedRepositoryIds());
    }

    public GitHubSetCopilotCodingAgentSelectedRepositoriesForOrganizationPayloadBuilder selectedRepositoryIds(final List<Long> selectedRepositoryIds) {
        this.selectedRepositoryIds = selectedRepositoryIds;
        return this;
    }

    public GitHubSetCopilotCodingAgentSelectedRepositoriesForOrganizationPayload build() {
        return new GitHubSetCopilotCodingAgentSelectedRepositoriesForOrganizationPayload(selectedRepositoryIds);
    }
}
