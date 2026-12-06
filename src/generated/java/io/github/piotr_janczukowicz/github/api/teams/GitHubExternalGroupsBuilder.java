package io.github.piotr_janczukowicz.github.api.teams;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitHubExternalGroupsBuilder {

    private List<GitHubExternalGroupsGroup> groups;

    private GitHubExternalGroupsBuilder() {}

    public static GitHubExternalGroupsBuilder builder() {
        return new GitHubExternalGroupsBuilder();
    }

    public static GitHubExternalGroupsBuilder builder(final GitHubExternalGroups from) {
        return new GitHubExternalGroupsBuilder()
                .groups(from.groups());
    }

    public GitHubExternalGroupsBuilder groups(final List<GitHubExternalGroupsGroup> groups) {
        this.groups = groups;
        return this;
    }

    public GitHubExternalGroups build() {
        return new GitHubExternalGroups(groups);
    }
}
