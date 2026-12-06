package io.github.piotr_janczukowicz.github.api.copilot;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitHubCopilotContentExclusionRuleIfNoneMatchBuilder {

    private List<String> ifNoneMatch;

    private GitHubCopilotContentExclusionRuleIfNoneMatchBuilder() {}

    public static GitHubCopilotContentExclusionRuleIfNoneMatchBuilder builder() {
        return new GitHubCopilotContentExclusionRuleIfNoneMatchBuilder();
    }

    public static GitHubCopilotContentExclusionRuleIfNoneMatchBuilder builder(final GitHubCopilotContentExclusionRuleIfNoneMatch from) {
        return new GitHubCopilotContentExclusionRuleIfNoneMatchBuilder()
                .ifNoneMatch(from.ifNoneMatch());
    }

    public GitHubCopilotContentExclusionRuleIfNoneMatchBuilder ifNoneMatch(final List<String> ifNoneMatch) {
        this.ifNoneMatch = ifNoneMatch;
        return this;
    }

    public GitHubCopilotContentExclusionRuleIfNoneMatch build() {
        return new GitHubCopilotContentExclusionRuleIfNoneMatch(ifNoneMatch);
    }
}
