package io.github.piotr_janczukowicz.github.api.billing;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitHubUpdateCostCenterBuilder {

    private String id;
    private String name;
    private String azureSubscription;
    private GitHubUpdateCostCenterState state;
    private List<GitHubUpdateCostCenterResource> resources;
    private Boolean aiCreditPoolEnabled;
    private GitHubUpdateCostCenterAiCreditPoolState aiCreditPoolState;

    private GitHubUpdateCostCenterBuilder() {}

    public static GitHubUpdateCostCenterBuilder builder() {
        return new GitHubUpdateCostCenterBuilder();
    }

    public static GitHubUpdateCostCenterBuilder builder(final GitHubUpdateCostCenter from) {
        return new GitHubUpdateCostCenterBuilder()
                .id(from.id())
                .name(from.name())
                .azureSubscription(from.azureSubscription())
                .state(from.state())
                .resources(from.resources())
                .aiCreditPoolEnabled(from.aiCreditPoolEnabled())
                .aiCreditPoolState(from.aiCreditPoolState());
    }

    public GitHubUpdateCostCenterBuilder id(final String id) {
        this.id = id;
        return this;
    }

    public GitHubUpdateCostCenterBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitHubUpdateCostCenterBuilder azureSubscription(final String azureSubscription) {
        this.azureSubscription = azureSubscription;
        return this;
    }

    public GitHubUpdateCostCenterBuilder state(final GitHubUpdateCostCenterState state) {
        this.state = state;
        return this;
    }

    public GitHubUpdateCostCenterBuilder resources(final List<GitHubUpdateCostCenterResource> resources) {
        this.resources = resources;
        return this;
    }

    public GitHubUpdateCostCenterBuilder aiCreditPoolEnabled(final Boolean aiCreditPoolEnabled) {
        this.aiCreditPoolEnabled = aiCreditPoolEnabled;
        return this;
    }

    public GitHubUpdateCostCenterBuilder aiCreditPoolState(final GitHubUpdateCostCenterAiCreditPoolState aiCreditPoolState) {
        this.aiCreditPoolState = aiCreditPoolState;
        return this;
    }

    public GitHubUpdateCostCenter build() {
        return new GitHubUpdateCostCenter(id, name, azureSubscription, state, resources, aiCreditPoolEnabled, aiCreditPoolState);
    }
}
