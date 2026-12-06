package io.github.piotr_janczukowicz.github.api.dependencygraph;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitHubDependencyGraphDiffEntryBuilder {

    private GitHubDependencyGraphDiffChangeType changeType;
    private String manifest;
    private String ecosystem;
    private String name;
    private String version;
    private String packageUrl;
    private String license;
    private String sourceRepositoryUrl;
    private List<GitHubDependencyGraphDiffVulnerability> vulnerabilities;
    private GitHubDependencyGraphDiffScope scope;

    private GitHubDependencyGraphDiffEntryBuilder() {}

    public static GitHubDependencyGraphDiffEntryBuilder builder() {
        return new GitHubDependencyGraphDiffEntryBuilder();
    }

    public static GitHubDependencyGraphDiffEntryBuilder builder(final GitHubDependencyGraphDiffEntry from) {
        return new GitHubDependencyGraphDiffEntryBuilder()
                .changeType(from.changeType())
                .manifest(from.manifest())
                .ecosystem(from.ecosystem())
                .name(from.name())
                .version(from.version())
                .packageUrl(from.packageUrl())
                .license(from.license())
                .sourceRepositoryUrl(from.sourceRepositoryUrl())
                .vulnerabilities(from.vulnerabilities())
                .scope(from.scope());
    }

    public GitHubDependencyGraphDiffEntryBuilder changeType(final GitHubDependencyGraphDiffChangeType changeType) {
        this.changeType = changeType;
        return this;
    }

    public GitHubDependencyGraphDiffEntryBuilder manifest(final String manifest) {
        this.manifest = manifest;
        return this;
    }

    public GitHubDependencyGraphDiffEntryBuilder ecosystem(final String ecosystem) {
        this.ecosystem = ecosystem;
        return this;
    }

    public GitHubDependencyGraphDiffEntryBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitHubDependencyGraphDiffEntryBuilder version(final String version) {
        this.version = version;
        return this;
    }

    public GitHubDependencyGraphDiffEntryBuilder packageUrl(final String packageUrl) {
        this.packageUrl = packageUrl;
        return this;
    }

    public GitHubDependencyGraphDiffEntryBuilder license(final String license) {
        this.license = license;
        return this;
    }

    public GitHubDependencyGraphDiffEntryBuilder sourceRepositoryUrl(final String sourceRepositoryUrl) {
        this.sourceRepositoryUrl = sourceRepositoryUrl;
        return this;
    }

    public GitHubDependencyGraphDiffEntryBuilder vulnerabilities(final List<GitHubDependencyGraphDiffVulnerability> vulnerabilities) {
        this.vulnerabilities = vulnerabilities;
        return this;
    }

    public GitHubDependencyGraphDiffEntryBuilder scope(final GitHubDependencyGraphDiffScope scope) {
        this.scope = scope;
        return this;
    }

    public GitHubDependencyGraphDiffEntry build() {
        return new GitHubDependencyGraphDiffEntry(changeType, manifest, ecosystem, name, version, packageUrl, license, sourceRepositoryUrl, vulnerabilities, scope);
    }
}
