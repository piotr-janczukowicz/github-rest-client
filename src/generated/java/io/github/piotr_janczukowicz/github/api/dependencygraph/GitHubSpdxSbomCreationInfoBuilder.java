package io.github.piotr_janczukowicz.github.api.dependencygraph;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.time.Instant;
import java.util.List;

@Generated
public final class GitHubSpdxSbomCreationInfoBuilder {

    private Instant created;
    private List<String> creators;

    private GitHubSpdxSbomCreationInfoBuilder() {}

    public static GitHubSpdxSbomCreationInfoBuilder builder() {
        return new GitHubSpdxSbomCreationInfoBuilder();
    }

    public static GitHubSpdxSbomCreationInfoBuilder builder(final GitHubSpdxSbomCreationInfo from) {
        return new GitHubSpdxSbomCreationInfoBuilder()
                .created(from.created())
                .creators(from.creators());
    }

    public GitHubSpdxSbomCreationInfoBuilder created(final Instant created) {
        this.created = created;
        return this;
    }

    public GitHubSpdxSbomCreationInfoBuilder creators(final List<String> creators) {
        this.creators = creators;
        return this;
    }

    public GitHubSpdxSbomCreationInfo build() {
        return new GitHubSpdxSbomCreationInfo(created, creators);
    }
}
