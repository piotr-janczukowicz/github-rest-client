package io.github.piotr_janczukowicz.github.api.campaigns;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.github.api.common.GitHubDirection;

@Generated
public final class GitHubListOrgCampaignsFilterBuilder {

    private GitHubDirection direction;
    private GitHubCampaignState state;
    private GitHubListOrgCampaignsSort sort;

    private GitHubListOrgCampaignsFilterBuilder() {}

    public static GitHubListOrgCampaignsFilterBuilder builder() {
        return new GitHubListOrgCampaignsFilterBuilder();
    }

    public static GitHubListOrgCampaignsFilterBuilder builder(final GitHubListOrgCampaignsFilter from) {
        return new GitHubListOrgCampaignsFilterBuilder()
                .direction(from.direction())
                .state(from.state())
                .sort(from.sort());
    }

    public GitHubListOrgCampaignsFilterBuilder direction(final GitHubDirection direction) {
        this.direction = direction;
        return this;
    }

    public GitHubListOrgCampaignsFilterBuilder state(final GitHubCampaignState state) {
        this.state = state;
        return this;
    }

    public GitHubListOrgCampaignsFilterBuilder sort(final GitHubListOrgCampaignsSort sort) {
        this.sort = sort;
        return this;
    }

    public GitHubListOrgCampaignsFilter build() {
        return new GitHubListOrgCampaignsFilter(direction, state, sort);
    }
}
