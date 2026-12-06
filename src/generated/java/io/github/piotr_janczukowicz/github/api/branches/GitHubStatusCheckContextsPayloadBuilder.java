package io.github.piotr_janczukowicz.github.api.branches;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitHubStatusCheckContextsPayloadBuilder {

    private List<String> contexts;

    private GitHubStatusCheckContextsPayloadBuilder() {}

    public static GitHubStatusCheckContextsPayloadBuilder builder() {
        return new GitHubStatusCheckContextsPayloadBuilder();
    }

    public static GitHubStatusCheckContextsPayloadBuilder builder(final GitHubStatusCheckContextsPayload from) {
        return new GitHubStatusCheckContextsPayloadBuilder()
                .contexts(from.contexts());
    }

    public GitHubStatusCheckContextsPayloadBuilder contexts(final List<String> contexts) {
        this.contexts = contexts;
        return this;
    }

    public GitHubStatusCheckContextsPayload build() {
        return new GitHubStatusCheckContextsPayload(contexts);
    }
}
