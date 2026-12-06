package io.github.piotr_janczukowicz.github.api.copilot;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitHubCopilotContentExclusionRuleIfAnyMatchBuilder {

    private List<String> ifAnyMatch;

    private GitHubCopilotContentExclusionRuleIfAnyMatchBuilder() {}

    public static GitHubCopilotContentExclusionRuleIfAnyMatchBuilder builder() {
        return new GitHubCopilotContentExclusionRuleIfAnyMatchBuilder();
    }

    public static GitHubCopilotContentExclusionRuleIfAnyMatchBuilder builder(final GitHubCopilotContentExclusionRuleIfAnyMatch from) {
        return new GitHubCopilotContentExclusionRuleIfAnyMatchBuilder()
                .ifAnyMatch(from.ifAnyMatch());
    }

    public GitHubCopilotContentExclusionRuleIfAnyMatchBuilder ifAnyMatch(final List<String> ifAnyMatch) {
        this.ifAnyMatch = ifAnyMatch;
        return this;
    }

    public GitHubCopilotContentExclusionRuleIfAnyMatch build() {
        return new GitHubCopilotContentExclusionRuleIfAnyMatch(ifAnyMatch);
    }
}
