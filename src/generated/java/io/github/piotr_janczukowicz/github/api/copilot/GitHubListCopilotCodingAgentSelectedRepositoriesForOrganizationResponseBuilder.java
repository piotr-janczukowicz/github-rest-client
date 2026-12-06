package io.github.piotr_janczukowicz.github.api.copilot;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.github.api.common.GitHubMinimalRepository;
import java.util.List;

@Generated
public final class GitHubListCopilotCodingAgentSelectedRepositoriesForOrganizationResponseBuilder {

    private int totalCount;
    private List<GitHubMinimalRepository> repositories;

    private GitHubListCopilotCodingAgentSelectedRepositoriesForOrganizationResponseBuilder() {}

    public static GitHubListCopilotCodingAgentSelectedRepositoriesForOrganizationResponseBuilder builder() {
        return new GitHubListCopilotCodingAgentSelectedRepositoriesForOrganizationResponseBuilder();
    }

    public static GitHubListCopilotCodingAgentSelectedRepositoriesForOrganizationResponseBuilder builder(final GitHubListCopilotCodingAgentSelectedRepositoriesForOrganizationResponse from) {
        return new GitHubListCopilotCodingAgentSelectedRepositoriesForOrganizationResponseBuilder()
                .totalCount(from.totalCount())
                .repositories(from.repositories());
    }

    public GitHubListCopilotCodingAgentSelectedRepositoriesForOrganizationResponseBuilder totalCount(final int totalCount) {
        this.totalCount = totalCount;
        return this;
    }

    public GitHubListCopilotCodingAgentSelectedRepositoriesForOrganizationResponseBuilder repositories(final List<GitHubMinimalRepository> repositories) {
        this.repositories = repositories;
        return this;
    }

    public GitHubListCopilotCodingAgentSelectedRepositoriesForOrganizationResponse build() {
        return new GitHubListCopilotCodingAgentSelectedRepositoriesForOrganizationResponse(totalCount, repositories);
    }
}
