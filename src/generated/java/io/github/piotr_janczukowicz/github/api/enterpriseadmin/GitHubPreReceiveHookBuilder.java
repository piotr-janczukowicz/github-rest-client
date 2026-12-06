package io.github.piotr_janczukowicz.github.api.enterpriseadmin;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubPreReceiveHookBuilder {

    private Long id;
    private String name;
    private String enforcement;
    private String script;
    private GitHubPreReceiveHookScriptRepository scriptRepository;
    private GitHubPreReceiveHookEnvironment environment;
    private Boolean allowDownstreamConfiguration;

    private GitHubPreReceiveHookBuilder() {}

    public static GitHubPreReceiveHookBuilder builder() {
        return new GitHubPreReceiveHookBuilder();
    }

    public static GitHubPreReceiveHookBuilder builder(final GitHubPreReceiveHook from) {
        return new GitHubPreReceiveHookBuilder()
                .id(from.id())
                .name(from.name())
                .enforcement(from.enforcement())
                .script(from.script())
                .scriptRepository(from.scriptRepository())
                .environment(from.environment())
                .allowDownstreamConfiguration(from.allowDownstreamConfiguration());
    }

    public GitHubPreReceiveHookBuilder id(final Long id) {
        this.id = id;
        return this;
    }

    public GitHubPreReceiveHookBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitHubPreReceiveHookBuilder enforcement(final String enforcement) {
        this.enforcement = enforcement;
        return this;
    }

    public GitHubPreReceiveHookBuilder script(final String script) {
        this.script = script;
        return this;
    }

    public GitHubPreReceiveHookBuilder scriptRepository(final GitHubPreReceiveHookScriptRepository scriptRepository) {
        this.scriptRepository = scriptRepository;
        return this;
    }

    public GitHubPreReceiveHookBuilder environment(final GitHubPreReceiveHookEnvironment environment) {
        this.environment = environment;
        return this;
    }

    public GitHubPreReceiveHookBuilder allowDownstreamConfiguration(final Boolean allowDownstreamConfiguration) {
        this.allowDownstreamConfiguration = allowDownstreamConfiguration;
        return this;
    }

    public GitHubPreReceiveHook build() {
        return new GitHubPreReceiveHook(id, name, enforcement, script, scriptRepository, environment, allowDownstreamConfiguration);
    }
}
