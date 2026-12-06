package io.github.piotr_janczukowicz.github.api.dependencygraph;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubDependencyGraphSpdxSbomBuilder {

    private GitHubSpdxSbom sbom;

    private GitHubDependencyGraphSpdxSbomBuilder() {}

    public static GitHubDependencyGraphSpdxSbomBuilder builder() {
        return new GitHubDependencyGraphSpdxSbomBuilder();
    }

    public static GitHubDependencyGraphSpdxSbomBuilder builder(final GitHubDependencyGraphSpdxSbom from) {
        return new GitHubDependencyGraphSpdxSbomBuilder()
                .sbom(from.sbom());
    }

    public GitHubDependencyGraphSpdxSbomBuilder sbom(final GitHubSpdxSbom sbom) {
        this.sbom = sbom;
        return this;
    }

    public GitHubDependencyGraphSpdxSbom build() {
        return new GitHubDependencyGraphSpdxSbom(sbom);
    }
}
