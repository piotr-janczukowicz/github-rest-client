package io.github.piotr_janczukowicz.github.api.meta;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitHubApiOverviewActionsInboundBuilder {

    private List<String> fullDomains;
    private List<String> wildcardDomains;

    private GitHubApiOverviewActionsInboundBuilder() {}

    public static GitHubApiOverviewActionsInboundBuilder builder() {
        return new GitHubApiOverviewActionsInboundBuilder();
    }

    public static GitHubApiOverviewActionsInboundBuilder builder(final GitHubApiOverviewActionsInbound from) {
        return new GitHubApiOverviewActionsInboundBuilder()
                .fullDomains(from.fullDomains())
                .wildcardDomains(from.wildcardDomains());
    }

    public GitHubApiOverviewActionsInboundBuilder fullDomains(final List<String> fullDomains) {
        this.fullDomains = fullDomains;
        return this;
    }

    public GitHubApiOverviewActionsInboundBuilder wildcardDomains(final List<String> wildcardDomains) {
        this.wildcardDomains = wildcardDomains;
        return this;
    }

    public GitHubApiOverviewActionsInbound build() {
        return new GitHubApiOverviewActionsInbound(fullDomains, wildcardDomains);
    }
}
