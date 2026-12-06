package io.github.piotr_janczukowicz.github.api.billing;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitHubGetAllCostCentersBuilder {

    private List<GitHubGetAllCostCentersCostCenter> costCenters;

    private GitHubGetAllCostCentersBuilder() {}

    public static GitHubGetAllCostCentersBuilder builder() {
        return new GitHubGetAllCostCentersBuilder();
    }

    public static GitHubGetAllCostCentersBuilder builder(final GitHubGetAllCostCenters from) {
        return new GitHubGetAllCostCentersBuilder()
                .costCenters(from.costCenters());
    }

    public GitHubGetAllCostCentersBuilder costCenters(final List<GitHubGetAllCostCentersCostCenter> costCenters) {
        this.costCenters = costCenters;
        return this;
    }

    public GitHubGetAllCostCenters build() {
        return new GitHubGetAllCostCenters(costCenters);
    }
}
