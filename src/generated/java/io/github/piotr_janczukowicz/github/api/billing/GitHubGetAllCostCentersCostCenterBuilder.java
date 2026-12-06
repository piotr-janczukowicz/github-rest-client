package io.github.piotr_janczukowicz.github.api.billing;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitHubGetAllCostCentersCostCenterBuilder {

    private String id;
    private String name;
    private GitHubGetAllCostCentersCostCenterState state;
    private String azureSubscription;
    private Boolean aiCreditPoolEnabled;
    private GitHubGetAllCostCentersCostCenterAiCreditPoolState aiCreditPoolState;
    private List<GitHubGetAllCostCentersCostCenterResource> resources;

    private GitHubGetAllCostCentersCostCenterBuilder() {}

    public static GitHubGetAllCostCentersCostCenterBuilder builder() {
        return new GitHubGetAllCostCentersCostCenterBuilder();
    }

    public static GitHubGetAllCostCentersCostCenterBuilder builder(final GitHubGetAllCostCentersCostCenter from) {
        return new GitHubGetAllCostCentersCostCenterBuilder()
                .id(from.id())
                .name(from.name())
                .state(from.state())
                .azureSubscription(from.azureSubscription())
                .aiCreditPoolEnabled(from.aiCreditPoolEnabled())
                .aiCreditPoolState(from.aiCreditPoolState())
                .resources(from.resources());
    }

    public GitHubGetAllCostCentersCostCenterBuilder id(final String id) {
        this.id = id;
        return this;
    }

    public GitHubGetAllCostCentersCostCenterBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitHubGetAllCostCentersCostCenterBuilder state(final GitHubGetAllCostCentersCostCenterState state) {
        this.state = state;
        return this;
    }

    public GitHubGetAllCostCentersCostCenterBuilder azureSubscription(final String azureSubscription) {
        this.azureSubscription = azureSubscription;
        return this;
    }

    public GitHubGetAllCostCentersCostCenterBuilder aiCreditPoolEnabled(final Boolean aiCreditPoolEnabled) {
        this.aiCreditPoolEnabled = aiCreditPoolEnabled;
        return this;
    }

    public GitHubGetAllCostCentersCostCenterBuilder aiCreditPoolState(final GitHubGetAllCostCentersCostCenterAiCreditPoolState aiCreditPoolState) {
        this.aiCreditPoolState = aiCreditPoolState;
        return this;
    }

    public GitHubGetAllCostCentersCostCenterBuilder resources(final List<GitHubGetAllCostCentersCostCenterResource> resources) {
        this.resources = resources;
        return this;
    }

    public GitHubGetAllCostCentersCostCenter build() {
        return new GitHubGetAllCostCentersCostCenter(id, name, state, azureSubscription, aiCreditPoolEnabled, aiCreditPoolState, resources);
    }
}
