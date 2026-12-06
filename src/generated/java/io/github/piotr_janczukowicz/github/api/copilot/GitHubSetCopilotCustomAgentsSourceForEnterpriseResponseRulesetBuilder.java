package io.github.piotr_janczukowicz.github.api.copilot;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubSetCopilotCustomAgentsSourceForEnterpriseResponseRulesetBuilder {

    private Long id;
    private String name;
    private String enforcement;

    private GitHubSetCopilotCustomAgentsSourceForEnterpriseResponseRulesetBuilder() {}

    public static GitHubSetCopilotCustomAgentsSourceForEnterpriseResponseRulesetBuilder builder() {
        return new GitHubSetCopilotCustomAgentsSourceForEnterpriseResponseRulesetBuilder();
    }

    public static GitHubSetCopilotCustomAgentsSourceForEnterpriseResponseRulesetBuilder builder(final GitHubSetCopilotCustomAgentsSourceForEnterpriseResponseRuleset from) {
        return new GitHubSetCopilotCustomAgentsSourceForEnterpriseResponseRulesetBuilder()
                .id(from.id())
                .name(from.name())
                .enforcement(from.enforcement());
    }

    public GitHubSetCopilotCustomAgentsSourceForEnterpriseResponseRulesetBuilder id(final Long id) {
        this.id = id;
        return this;
    }

    public GitHubSetCopilotCustomAgentsSourceForEnterpriseResponseRulesetBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitHubSetCopilotCustomAgentsSourceForEnterpriseResponseRulesetBuilder enforcement(final String enforcement) {
        this.enforcement = enforcement;
        return this;
    }

    public GitHubSetCopilotCustomAgentsSourceForEnterpriseResponseRuleset build() {
        return new GitHubSetCopilotCustomAgentsSourceForEnterpriseResponseRuleset(id, name, enforcement);
    }
}
