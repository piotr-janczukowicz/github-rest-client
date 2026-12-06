package io.github.piotr_janczukowicz.github.api.enterpriseadmin;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitHubVisualStudioSubscriptionsPageBuilder {

    private int totalCount;
    private List<GitHubVisualStudioSubscriptionAssignment> visualStudioSubscriptions;

    private GitHubVisualStudioSubscriptionsPageBuilder() {}

    public static GitHubVisualStudioSubscriptionsPageBuilder builder() {
        return new GitHubVisualStudioSubscriptionsPageBuilder();
    }

    public static GitHubVisualStudioSubscriptionsPageBuilder builder(final GitHubVisualStudioSubscriptionsPage from) {
        return new GitHubVisualStudioSubscriptionsPageBuilder()
                .totalCount(from.totalCount())
                .visualStudioSubscriptions(from.visualStudioSubscriptions());
    }

    public GitHubVisualStudioSubscriptionsPageBuilder totalCount(final int totalCount) {
        this.totalCount = totalCount;
        return this;
    }

    public GitHubVisualStudioSubscriptionsPageBuilder visualStudioSubscriptions(final List<GitHubVisualStudioSubscriptionAssignment> visualStudioSubscriptions) {
        this.visualStudioSubscriptions = visualStudioSubscriptions;
        return this;
    }

    public GitHubVisualStudioSubscriptionsPage build() {
        return new GitHubVisualStudioSubscriptionsPage(totalCount, visualStudioSubscriptions);
    }
}
