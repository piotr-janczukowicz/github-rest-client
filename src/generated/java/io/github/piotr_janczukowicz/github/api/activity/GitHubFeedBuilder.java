package io.github.piotr_janczukowicz.github.api.activity;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitHubFeedBuilder {

    private String timelineUrl;
    private String userUrl;
    private String currentUserPublicUrl;
    private String currentUserUrl;
    private String currentUserActorUrl;
    private String currentUserOrganizationUrl;
    private List<String> currentUserOrganizationUrls;
    private String securityAdvisoriesUrl;
    private String repositoryDiscussionsUrl;
    private String repositoryDiscussionsCategoryUrl;
    private GitHubFeedLinks links;

    private GitHubFeedBuilder() {}

    public static GitHubFeedBuilder builder() {
        return new GitHubFeedBuilder();
    }

    public static GitHubFeedBuilder builder(final GitHubFeed from) {
        return new GitHubFeedBuilder()
                .timelineUrl(from.timelineUrl())
                .userUrl(from.userUrl())
                .currentUserPublicUrl(from.currentUserPublicUrl())
                .currentUserUrl(from.currentUserUrl())
                .currentUserActorUrl(from.currentUserActorUrl())
                .currentUserOrganizationUrl(from.currentUserOrganizationUrl())
                .currentUserOrganizationUrls(from.currentUserOrganizationUrls())
                .securityAdvisoriesUrl(from.securityAdvisoriesUrl())
                .repositoryDiscussionsUrl(from.repositoryDiscussionsUrl())
                .repositoryDiscussionsCategoryUrl(from.repositoryDiscussionsCategoryUrl())
                .links(from.links());
    }

    public GitHubFeedBuilder timelineUrl(final String timelineUrl) {
        this.timelineUrl = timelineUrl;
        return this;
    }

    public GitHubFeedBuilder userUrl(final String userUrl) {
        this.userUrl = userUrl;
        return this;
    }

    public GitHubFeedBuilder currentUserPublicUrl(final String currentUserPublicUrl) {
        this.currentUserPublicUrl = currentUserPublicUrl;
        return this;
    }

    public GitHubFeedBuilder currentUserUrl(final String currentUserUrl) {
        this.currentUserUrl = currentUserUrl;
        return this;
    }

    public GitHubFeedBuilder currentUserActorUrl(final String currentUserActorUrl) {
        this.currentUserActorUrl = currentUserActorUrl;
        return this;
    }

    public GitHubFeedBuilder currentUserOrganizationUrl(final String currentUserOrganizationUrl) {
        this.currentUserOrganizationUrl = currentUserOrganizationUrl;
        return this;
    }

    public GitHubFeedBuilder currentUserOrganizationUrls(final List<String> currentUserOrganizationUrls) {
        this.currentUserOrganizationUrls = currentUserOrganizationUrls;
        return this;
    }

    public GitHubFeedBuilder securityAdvisoriesUrl(final String securityAdvisoriesUrl) {
        this.securityAdvisoriesUrl = securityAdvisoriesUrl;
        return this;
    }

    public GitHubFeedBuilder repositoryDiscussionsUrl(final String repositoryDiscussionsUrl) {
        this.repositoryDiscussionsUrl = repositoryDiscussionsUrl;
        return this;
    }

    public GitHubFeedBuilder repositoryDiscussionsCategoryUrl(final String repositoryDiscussionsCategoryUrl) {
        this.repositoryDiscussionsCategoryUrl = repositoryDiscussionsCategoryUrl;
        return this;
    }

    public GitHubFeedBuilder links(final GitHubFeedLinks links) {
        this.links = links;
        return this;
    }

    public GitHubFeed build() {
        return new GitHubFeed(timelineUrl, userUrl, currentUserPublicUrl, currentUserUrl, currentUserActorUrl, currentUserOrganizationUrl, currentUserOrganizationUrls, securityAdvisoriesUrl, repositoryDiscussionsUrl, repositoryDiscussionsCategoryUrl, links);
    }
}
