package io.github.piotr_janczukowicz.github.api.copilotspaces;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitHubCopilotSpacesPageBuilder {

    private List<GitHubCopilotSpace> spaces;

    private GitHubCopilotSpacesPageBuilder() {}

    public static GitHubCopilotSpacesPageBuilder builder() {
        return new GitHubCopilotSpacesPageBuilder();
    }

    public static GitHubCopilotSpacesPageBuilder builder(final GitHubCopilotSpacesPage from) {
        return new GitHubCopilotSpacesPageBuilder()
                .spaces(from.spaces());
    }

    public GitHubCopilotSpacesPageBuilder spaces(final List<GitHubCopilotSpace> spaces) {
        this.spaces = spaces;
        return this;
    }

    public GitHubCopilotSpacesPage build() {
        return new GitHubCopilotSpacesPage(spaces);
    }
}
