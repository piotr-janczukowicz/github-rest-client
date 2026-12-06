package io.github.piotr_janczukowicz.github.api.gitignore;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubGitignoreTemplateBuilder {

    private String name;
    private String source;

    private GitHubGitignoreTemplateBuilder() {}

    public static GitHubGitignoreTemplateBuilder builder() {
        return new GitHubGitignoreTemplateBuilder();
    }

    public static GitHubGitignoreTemplateBuilder builder(final GitHubGitignoreTemplate from) {
        return new GitHubGitignoreTemplateBuilder()
                .name(from.name())
                .source(from.source());
    }

    public GitHubGitignoreTemplateBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitHubGitignoreTemplateBuilder source(final String source) {
        this.source = source;
        return this;
    }

    public GitHubGitignoreTemplate build() {
        return new GitHubGitignoreTemplate(name, source);
    }
}
