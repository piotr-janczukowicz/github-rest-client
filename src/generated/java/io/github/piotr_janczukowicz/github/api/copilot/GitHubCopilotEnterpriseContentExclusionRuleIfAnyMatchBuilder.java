package io.github.piotr_janczukowicz.github.api.copilot;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitHubCopilotEnterpriseContentExclusionRuleIfAnyMatchBuilder {

    private List<String> ifAnyMatch;

    private GitHubCopilotEnterpriseContentExclusionRuleIfAnyMatchBuilder() {}

    public static GitHubCopilotEnterpriseContentExclusionRuleIfAnyMatchBuilder builder() {
        return new GitHubCopilotEnterpriseContentExclusionRuleIfAnyMatchBuilder();
    }

    public static GitHubCopilotEnterpriseContentExclusionRuleIfAnyMatchBuilder builder(final GitHubCopilotEnterpriseContentExclusionRuleIfAnyMatch from) {
        return new GitHubCopilotEnterpriseContentExclusionRuleIfAnyMatchBuilder()
                .ifAnyMatch(from.ifAnyMatch());
    }

    public GitHubCopilotEnterpriseContentExclusionRuleIfAnyMatchBuilder ifAnyMatch(final List<String> ifAnyMatch) {
        this.ifAnyMatch = ifAnyMatch;
        return this;
    }

    public GitHubCopilotEnterpriseContentExclusionRuleIfAnyMatch build() {
        return new GitHubCopilotEnterpriseContentExclusionRuleIfAnyMatch(ifAnyMatch);
    }
}
