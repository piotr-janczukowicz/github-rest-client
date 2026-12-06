package io.github.piotr_janczukowicz.github.api.deployments;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.github.api.common.GitHubDeploymentPayloadValue;
import io.github.piotr_janczukowicz.json.OptionalNull;
import java.util.List;

@Generated
public final class GitHubCreateDeploymentPayloadBuilder {

    private String ref;
    private String task;
    private Boolean autoMerge;
    private List<String> requiredContexts;
    private GitHubDeploymentPayloadValue payload;
    private String environment;
    private OptionalNull<String> description;
    private Boolean transientEnvironment;
    private Boolean productionEnvironment;

    private GitHubCreateDeploymentPayloadBuilder() {}

    public static GitHubCreateDeploymentPayloadBuilder builder() {
        return new GitHubCreateDeploymentPayloadBuilder();
    }

    public static GitHubCreateDeploymentPayloadBuilder builder(final GitHubCreateDeploymentPayload from) {
        return new GitHubCreateDeploymentPayloadBuilder()
                .ref(from.ref())
                .task(from.task())
                .autoMerge(from.autoMerge())
                .requiredContexts(from.requiredContexts())
                .payload(from.payload())
                .environment(from.environment())
                .description(from.description())
                .transientEnvironment(from.transientEnvironment())
                .productionEnvironment(from.productionEnvironment());
    }

    public GitHubCreateDeploymentPayloadBuilder ref(final String ref) {
        this.ref = ref;
        return this;
    }

    public GitHubCreateDeploymentPayloadBuilder task(final String task) {
        this.task = task;
        return this;
    }

    public GitHubCreateDeploymentPayloadBuilder autoMerge(final Boolean autoMerge) {
        this.autoMerge = autoMerge;
        return this;
    }

    public GitHubCreateDeploymentPayloadBuilder requiredContexts(final List<String> requiredContexts) {
        this.requiredContexts = requiredContexts;
        return this;
    }

    public GitHubCreateDeploymentPayloadBuilder payload(final GitHubDeploymentPayloadValue payload) {
        this.payload = payload;
        return this;
    }

    public GitHubCreateDeploymentPayloadBuilder environment(final String environment) {
        this.environment = environment;
        return this;
    }

    public GitHubCreateDeploymentPayloadBuilder description(final OptionalNull<String> description) {
        this.description = description;
        return this;
    }

    public GitHubCreateDeploymentPayloadBuilder transientEnvironment(final Boolean transientEnvironment) {
        this.transientEnvironment = transientEnvironment;
        return this;
    }

    public GitHubCreateDeploymentPayloadBuilder productionEnvironment(final Boolean productionEnvironment) {
        this.productionEnvironment = productionEnvironment;
        return this;
    }

    public GitHubCreateDeploymentPayload build() {
        return new GitHubCreateDeploymentPayload(ref, task, autoMerge, requiredContexts, payload, environment, description, transientEnvironment, productionEnvironment);
    }
}
