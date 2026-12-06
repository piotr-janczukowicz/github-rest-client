package io.github.piotr_janczukowicz.github.api.teams;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitHubGroupMappingBuilder {

    private List<GitHubGroupMappingGroup> groups;

    private GitHubGroupMappingBuilder() {}

    public static GitHubGroupMappingBuilder builder() {
        return new GitHubGroupMappingBuilder();
    }

    public static GitHubGroupMappingBuilder builder(final GitHubGroupMapping from) {
        return new GitHubGroupMappingBuilder()
                .groups(from.groups());
    }

    public GitHubGroupMappingBuilder groups(final List<GitHubGroupMappingGroup> groups) {
        this.groups = groups;
        return this;
    }

    public GitHubGroupMapping build() {
        return new GitHubGroupMapping(groups);
    }
}
