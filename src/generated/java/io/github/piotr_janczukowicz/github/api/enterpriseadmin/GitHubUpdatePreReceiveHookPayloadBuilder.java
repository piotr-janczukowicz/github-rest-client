package io.github.piotr_janczukowicz.github.api.enterpriseadmin;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.Map;

@Generated
public final class GitHubUpdatePreReceiveHookPayloadBuilder {

    private String name;
    private String script;
    private Map<String, Object> scriptRepository;
    private Map<String, Object> environment;
    private String enforcement;
    private Boolean allowDownstreamConfiguration;

    private GitHubUpdatePreReceiveHookPayloadBuilder() {}

    public static GitHubUpdatePreReceiveHookPayloadBuilder builder() {
        return new GitHubUpdatePreReceiveHookPayloadBuilder();
    }

    public static GitHubUpdatePreReceiveHookPayloadBuilder builder(final GitHubUpdatePreReceiveHookPayload from) {
        return new GitHubUpdatePreReceiveHookPayloadBuilder()
                .name(from.name())
                .script(from.script())
                .scriptRepository(from.scriptRepository())
                .environment(from.environment())
                .enforcement(from.enforcement())
                .allowDownstreamConfiguration(from.allowDownstreamConfiguration());
    }

    public GitHubUpdatePreReceiveHookPayloadBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitHubUpdatePreReceiveHookPayloadBuilder script(final String script) {
        this.script = script;
        return this;
    }

    public GitHubUpdatePreReceiveHookPayloadBuilder scriptRepository(final Map<String, Object> scriptRepository) {
        this.scriptRepository = scriptRepository;
        return this;
    }

    public GitHubUpdatePreReceiveHookPayloadBuilder environment(final Map<String, Object> environment) {
        this.environment = environment;
        return this;
    }

    public GitHubUpdatePreReceiveHookPayloadBuilder enforcement(final String enforcement) {
        this.enforcement = enforcement;
        return this;
    }

    public GitHubUpdatePreReceiveHookPayloadBuilder allowDownstreamConfiguration(final Boolean allowDownstreamConfiguration) {
        this.allowDownstreamConfiguration = allowDownstreamConfiguration;
        return this;
    }

    public GitHubUpdatePreReceiveHookPayload build() {
        return new GitHubUpdatePreReceiveHookPayload(name, script, scriptRepository, environment, enforcement, allowDownstreamConfiguration);
    }
}
