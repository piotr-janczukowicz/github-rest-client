package io.github.piotr_janczukowicz.github.api.dependencygraph;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;
import java.util.Map;
import org.jspecify.annotations.Nullable;

@Generated
public final class GitHubDependencyBuilder {

    private String packageUrl;
    private Map<String, @Nullable String> metadata;
    private GitHubDependencyRelationship relationship;
    private GitHubDependencyScope scope;
    private List<String> dependencies;

    private GitHubDependencyBuilder() {}

    public static GitHubDependencyBuilder builder() {
        return new GitHubDependencyBuilder();
    }

    public static GitHubDependencyBuilder builder(final GitHubDependency from) {
        return new GitHubDependencyBuilder()
                .packageUrl(from.packageUrl())
                .metadata(from.metadata())
                .relationship(from.relationship())
                .scope(from.scope())
                .dependencies(from.dependencies());
    }

    public GitHubDependencyBuilder packageUrl(final String packageUrl) {
        this.packageUrl = packageUrl;
        return this;
    }

    public GitHubDependencyBuilder metadata(final Map<String, @Nullable String> metadata) {
        this.metadata = metadata;
        return this;
    }

    public GitHubDependencyBuilder relationship(final GitHubDependencyRelationship relationship) {
        this.relationship = relationship;
        return this;
    }

    public GitHubDependencyBuilder scope(final GitHubDependencyScope scope) {
        this.scope = scope;
        return this;
    }

    public GitHubDependencyBuilder dependencies(final List<String> dependencies) {
        this.dependencies = dependencies;
        return this;
    }

    public GitHubDependency build() {
        return new GitHubDependency(packageUrl, metadata, relationship, scope, dependencies);
    }
}
