package io.github.piotr_janczukowicz.github.api.copilot;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubGetCopilotCustomAgentsSourceForEnterpriseResponseRepositoryBuilder {

    private long id;
    private String name;
    private String fullName;

    private GitHubGetCopilotCustomAgentsSourceForEnterpriseResponseRepositoryBuilder() {}

    public static GitHubGetCopilotCustomAgentsSourceForEnterpriseResponseRepositoryBuilder builder() {
        return new GitHubGetCopilotCustomAgentsSourceForEnterpriseResponseRepositoryBuilder();
    }

    public static GitHubGetCopilotCustomAgentsSourceForEnterpriseResponseRepositoryBuilder builder(final GitHubGetCopilotCustomAgentsSourceForEnterpriseResponseRepository from) {
        return new GitHubGetCopilotCustomAgentsSourceForEnterpriseResponseRepositoryBuilder()
                .id(from.id())
                .name(from.name())
                .fullName(from.fullName());
    }

    public GitHubGetCopilotCustomAgentsSourceForEnterpriseResponseRepositoryBuilder id(final long id) {
        this.id = id;
        return this;
    }

    public GitHubGetCopilotCustomAgentsSourceForEnterpriseResponseRepositoryBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitHubGetCopilotCustomAgentsSourceForEnterpriseResponseRepositoryBuilder fullName(final String fullName) {
        this.fullName = fullName;
        return this;
    }

    public GitHubGetCopilotCustomAgentsSourceForEnterpriseResponseRepository build() {
        return new GitHubGetCopilotCustomAgentsSourceForEnterpriseResponseRepository(id, name, fullName);
    }
}
