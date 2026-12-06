package io.github.piotr_janczukowicz.github.api.billing;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitHubGetCostCenterBuilder {

    private String id;
    private String name;
    private String azureSubscription;
    private GitHubGetCostCenterState state;
    private List<GitHubGetCostCenterResource> resources;
    private Boolean hasNextPage;
    private Boolean aiCreditPoolEnabled;
    private GitHubGetCostCenterAiCreditPoolState aiCreditPoolState;

    private GitHubGetCostCenterBuilder() {}

    public static GitHubGetCostCenterBuilder builder() {
        return new GitHubGetCostCenterBuilder();
    }

    public static GitHubGetCostCenterBuilder builder(final GitHubGetCostCenter from) {
        return new GitHubGetCostCenterBuilder()
                .id(from.id())
                .name(from.name())
                .azureSubscription(from.azureSubscription())
                .state(from.state())
                .resources(from.resources())
                .hasNextPage(from.hasNextPage())
                .aiCreditPoolEnabled(from.aiCreditPoolEnabled())
                .aiCreditPoolState(from.aiCreditPoolState());
    }

    public GitHubGetCostCenterBuilder id(final String id) {
        this.id = id;
        return this;
    }

    public GitHubGetCostCenterBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitHubGetCostCenterBuilder azureSubscription(final String azureSubscription) {
        this.azureSubscription = azureSubscription;
        return this;
    }

    public GitHubGetCostCenterBuilder state(final GitHubGetCostCenterState state) {
        this.state = state;
        return this;
    }

    public GitHubGetCostCenterBuilder resources(final List<GitHubGetCostCenterResource> resources) {
        this.resources = resources;
        return this;
    }

    public GitHubGetCostCenterBuilder hasNextPage(final Boolean hasNextPage) {
        this.hasNextPage = hasNextPage;
        return this;
    }

    public GitHubGetCostCenterBuilder aiCreditPoolEnabled(final Boolean aiCreditPoolEnabled) {
        this.aiCreditPoolEnabled = aiCreditPoolEnabled;
        return this;
    }

    public GitHubGetCostCenterBuilder aiCreditPoolState(final GitHubGetCostCenterAiCreditPoolState aiCreditPoolState) {
        this.aiCreditPoolState = aiCreditPoolState;
        return this;
    }

    public GitHubGetCostCenter build() {
        return new GitHubGetCostCenter(id, name, azureSubscription, state, resources, hasNextPage, aiCreditPoolEnabled, aiCreditPoolState);
    }
}
