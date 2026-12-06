package io.github.piotr_janczukowicz.github.api.actions;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.Map;

@Generated
public final class GitHubCreateWorkflowDispatchPayloadBuilder {

    private String ref;
    private Map<String, Object> inputs;

    private GitHubCreateWorkflowDispatchPayloadBuilder() {}

    public static GitHubCreateWorkflowDispatchPayloadBuilder builder() {
        return new GitHubCreateWorkflowDispatchPayloadBuilder();
    }

    public static GitHubCreateWorkflowDispatchPayloadBuilder builder(final GitHubCreateWorkflowDispatchPayload from) {
        return new GitHubCreateWorkflowDispatchPayloadBuilder()
                .ref(from.ref())
                .inputs(from.inputs());
    }

    public GitHubCreateWorkflowDispatchPayloadBuilder ref(final String ref) {
        this.ref = ref;
        return this;
    }

    public GitHubCreateWorkflowDispatchPayloadBuilder inputs(final Map<String, Object> inputs) {
        this.inputs = inputs;
        return this;
    }

    public GitHubCreateWorkflowDispatchPayload build() {
        return new GitHubCreateWorkflowDispatchPayload(ref, inputs);
    }
}
