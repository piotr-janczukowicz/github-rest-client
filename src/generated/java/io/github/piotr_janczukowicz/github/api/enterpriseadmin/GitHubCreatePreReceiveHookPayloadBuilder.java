package io.github.piotr_janczukowicz.github.api.enterpriseadmin;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.Map;

@Generated
public final class GitHubCreatePreReceiveHookPayloadBuilder {

    private String name;
    private String script;
    private Map<String, Object> scriptRepository;
    private Map<String, Object> environment;
    private String enforcement;
    private Boolean allowDownstreamConfiguration;

    private GitHubCreatePreReceiveHookPayloadBuilder() {}

    public static GitHubCreatePreReceiveHookPayloadBuilder builder() {
        return new GitHubCreatePreReceiveHookPayloadBuilder();
    }

    public static GitHubCreatePreReceiveHookPayloadBuilder builder(final GitHubCreatePreReceiveHookPayload from) {
        return new GitHubCreatePreReceiveHookPayloadBuilder()
                .name(from.name())
                .script(from.script())
                .scriptRepository(from.scriptRepository())
                .environment(from.environment())
                .enforcement(from.enforcement())
                .allowDownstreamConfiguration(from.allowDownstreamConfiguration());
    }

    public GitHubCreatePreReceiveHookPayloadBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitHubCreatePreReceiveHookPayloadBuilder script(final String script) {
        this.script = script;
        return this;
    }

    public GitHubCreatePreReceiveHookPayloadBuilder scriptRepository(final Map<String, Object> scriptRepository) {
        this.scriptRepository = scriptRepository;
        return this;
    }

    public GitHubCreatePreReceiveHookPayloadBuilder environment(final Map<String, Object> environment) {
        this.environment = environment;
        return this;
    }

    public GitHubCreatePreReceiveHookPayloadBuilder enforcement(final String enforcement) {
        this.enforcement = enforcement;
        return this;
    }

    public GitHubCreatePreReceiveHookPayloadBuilder allowDownstreamConfiguration(final Boolean allowDownstreamConfiguration) {
        this.allowDownstreamConfiguration = allowDownstreamConfiguration;
        return this;
    }

    public GitHubCreatePreReceiveHookPayload build() {
        return new GitHubCreatePreReceiveHookPayload(name, script, scriptRepository, environment, enforcement, allowDownstreamConfiguration);
    }
}
