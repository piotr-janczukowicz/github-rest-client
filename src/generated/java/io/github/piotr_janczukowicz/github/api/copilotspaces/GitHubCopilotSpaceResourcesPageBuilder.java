package io.github.piotr_janczukowicz.github.api.copilotspaces;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitHubCopilotSpaceResourcesPageBuilder {

    private List<GitHubCopilotSpaceResource> resources;

    private GitHubCopilotSpaceResourcesPageBuilder() {}

    public static GitHubCopilotSpaceResourcesPageBuilder builder() {
        return new GitHubCopilotSpaceResourcesPageBuilder();
    }

    public static GitHubCopilotSpaceResourcesPageBuilder builder(final GitHubCopilotSpaceResourcesPage from) {
        return new GitHubCopilotSpaceResourcesPageBuilder()
                .resources(from.resources());
    }

    public GitHubCopilotSpaceResourcesPageBuilder resources(final List<GitHubCopilotSpaceResource> resources) {
        this.resources = resources;
        return this;
    }

    public GitHubCopilotSpaceResourcesPage build() {
        return new GitHubCopilotSpaceResourcesPage(resources);
    }
}
