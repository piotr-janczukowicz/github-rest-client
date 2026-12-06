package io.github.piotr_janczukowicz.github.api.copilot;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubSetCopilotCustomAgentsSourceForEnterpriseResponseRepositoryBuilder {

    private Long id;
    private String name;
    private String fullName;

    private GitHubSetCopilotCustomAgentsSourceForEnterpriseResponseRepositoryBuilder() {}

    public static GitHubSetCopilotCustomAgentsSourceForEnterpriseResponseRepositoryBuilder builder() {
        return new GitHubSetCopilotCustomAgentsSourceForEnterpriseResponseRepositoryBuilder();
    }

    public static GitHubSetCopilotCustomAgentsSourceForEnterpriseResponseRepositoryBuilder builder(final GitHubSetCopilotCustomAgentsSourceForEnterpriseResponseRepository from) {
        return new GitHubSetCopilotCustomAgentsSourceForEnterpriseResponseRepositoryBuilder()
                .id(from.id())
                .name(from.name())
                .fullName(from.fullName());
    }

    public GitHubSetCopilotCustomAgentsSourceForEnterpriseResponseRepositoryBuilder id(final Long id) {
        this.id = id;
        return this;
    }

    public GitHubSetCopilotCustomAgentsSourceForEnterpriseResponseRepositoryBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitHubSetCopilotCustomAgentsSourceForEnterpriseResponseRepositoryBuilder fullName(final String fullName) {
        this.fullName = fullName;
        return this;
    }

    public GitHubSetCopilotCustomAgentsSourceForEnterpriseResponseRepository build() {
        return new GitHubSetCopilotCustomAgentsSourceForEnterpriseResponseRepository(id, name, fullName);
    }
}
