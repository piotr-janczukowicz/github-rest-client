package io.github.piotr_janczukowicz.github.api.meta;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitHubApiOverviewDomainsBuilder {

    private List<String> website;
    private List<String> codespaces;
    private List<String> copilot;
    private List<String> packages;
    private List<String> storage;
    private List<String> actions;
    private GitHubApiOverviewActionsInbound actionsInbound;
    private GitHubApiOverviewArtifactAttestations artifactAttestations;

    private GitHubApiOverviewDomainsBuilder() {}

    public static GitHubApiOverviewDomainsBuilder builder() {
        return new GitHubApiOverviewDomainsBuilder();
    }

    public static GitHubApiOverviewDomainsBuilder builder(final GitHubApiOverviewDomains from) {
        return new GitHubApiOverviewDomainsBuilder()
                .website(from.website())
                .codespaces(from.codespaces())
                .copilot(from.copilot())
                .packages(from.packages())
                .storage(from.storage())
                .actions(from.actions())
                .actionsInbound(from.actionsInbound())
                .artifactAttestations(from.artifactAttestations());
    }

    public GitHubApiOverviewDomainsBuilder website(final List<String> website) {
        this.website = website;
        return this;
    }

    public GitHubApiOverviewDomainsBuilder codespaces(final List<String> codespaces) {
        this.codespaces = codespaces;
        return this;
    }

    public GitHubApiOverviewDomainsBuilder copilot(final List<String> copilot) {
        this.copilot = copilot;
        return this;
    }

    public GitHubApiOverviewDomainsBuilder packages(final List<String> packages) {
        this.packages = packages;
        return this;
    }

    public GitHubApiOverviewDomainsBuilder storage(final List<String> storage) {
        this.storage = storage;
        return this;
    }

    public GitHubApiOverviewDomainsBuilder actions(final List<String> actions) {
        this.actions = actions;
        return this;
    }

    public GitHubApiOverviewDomainsBuilder actionsInbound(final GitHubApiOverviewActionsInbound actionsInbound) {
        this.actionsInbound = actionsInbound;
        return this;
    }

    public GitHubApiOverviewDomainsBuilder artifactAttestations(final GitHubApiOverviewArtifactAttestations artifactAttestations) {
        this.artifactAttestations = artifactAttestations;
        return this;
    }

    public GitHubApiOverviewDomains build() {
        return new GitHubApiOverviewDomains(website, codespaces, copilot, packages, storage, actions, actionsInbound, artifactAttestations);
    }
}
