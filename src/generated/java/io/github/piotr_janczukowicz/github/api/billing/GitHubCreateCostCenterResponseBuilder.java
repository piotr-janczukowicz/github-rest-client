package io.github.piotr_janczukowicz.github.api.billing;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitHubCreateCostCenterResponseBuilder {

    private String id;
    private String name;
    private String azureSubscription;
    private GitHubCreateCostCenterResponseState state;
    private List<GitHubCreateCostCenterResponseResource> resources;
    private Boolean aiCreditPoolEnabled;
    private GitHubCreateCostCenterResponseAiCreditPoolState aiCreditPoolState;

    private GitHubCreateCostCenterResponseBuilder() {}

    public static GitHubCreateCostCenterResponseBuilder builder() {
        return new GitHubCreateCostCenterResponseBuilder();
    }

    public static GitHubCreateCostCenterResponseBuilder builder(final GitHubCreateCostCenterResponse from) {
        return new GitHubCreateCostCenterResponseBuilder()
                .id(from.id())
                .name(from.name())
                .azureSubscription(from.azureSubscription())
                .state(from.state())
                .resources(from.resources())
                .aiCreditPoolEnabled(from.aiCreditPoolEnabled())
                .aiCreditPoolState(from.aiCreditPoolState());
    }

    public GitHubCreateCostCenterResponseBuilder id(final String id) {
        this.id = id;
        return this;
    }

    public GitHubCreateCostCenterResponseBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitHubCreateCostCenterResponseBuilder azureSubscription(final String azureSubscription) {
        this.azureSubscription = azureSubscription;
        return this;
    }

    public GitHubCreateCostCenterResponseBuilder state(final GitHubCreateCostCenterResponseState state) {
        this.state = state;
        return this;
    }

    public GitHubCreateCostCenterResponseBuilder resources(final List<GitHubCreateCostCenterResponseResource> resources) {
        this.resources = resources;
        return this;
    }

    public GitHubCreateCostCenterResponseBuilder aiCreditPoolEnabled(final Boolean aiCreditPoolEnabled) {
        this.aiCreditPoolEnabled = aiCreditPoolEnabled;
        return this;
    }

    public GitHubCreateCostCenterResponseBuilder aiCreditPoolState(final GitHubCreateCostCenterResponseAiCreditPoolState aiCreditPoolState) {
        this.aiCreditPoolState = aiCreditPoolState;
        return this;
    }

    public GitHubCreateCostCenterResponse build() {
        return new GitHubCreateCostCenterResponse(id, name, azureSubscription, state, resources, aiCreditPoolEnabled, aiCreditPoolState);
    }
}
