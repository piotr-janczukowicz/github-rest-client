package io.github.piotr_janczukowicz.github.api.copilot;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitHubCopilotEnterpriseContentExclusionRuleIfNoneMatchBuilder {

    private List<String> ifNoneMatch;

    private GitHubCopilotEnterpriseContentExclusionRuleIfNoneMatchBuilder() {}

    public static GitHubCopilotEnterpriseContentExclusionRuleIfNoneMatchBuilder builder() {
        return new GitHubCopilotEnterpriseContentExclusionRuleIfNoneMatchBuilder();
    }

    public static GitHubCopilotEnterpriseContentExclusionRuleIfNoneMatchBuilder builder(final GitHubCopilotEnterpriseContentExclusionRuleIfNoneMatch from) {
        return new GitHubCopilotEnterpriseContentExclusionRuleIfNoneMatchBuilder()
                .ifNoneMatch(from.ifNoneMatch());
    }

    public GitHubCopilotEnterpriseContentExclusionRuleIfNoneMatchBuilder ifNoneMatch(final List<String> ifNoneMatch) {
        this.ifNoneMatch = ifNoneMatch;
        return this;
    }

    public GitHubCopilotEnterpriseContentExclusionRuleIfNoneMatch build() {
        return new GitHubCopilotEnterpriseContentExclusionRuleIfNoneMatch(ifNoneMatch);
    }
}
