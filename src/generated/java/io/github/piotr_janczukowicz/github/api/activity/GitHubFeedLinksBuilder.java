package io.github.piotr_janczukowicz.github.api.activity;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitHubFeedLinksBuilder {

    private GitHubLinkWithType timeline;
    private GitHubLinkWithType user;
    private GitHubLinkWithType securityAdvisories;
    private GitHubLinkWithType currentUser;
    private GitHubLinkWithType currentUserPublic;
    private GitHubLinkWithType currentUserActor;
    private GitHubLinkWithType currentUserOrganization;
    private List<GitHubLinkWithType> currentUserOrganizations;
    private GitHubLinkWithType repositoryDiscussions;
    private GitHubLinkWithType repositoryDiscussionsCategory;

    private GitHubFeedLinksBuilder() {}

    public static GitHubFeedLinksBuilder builder() {
        return new GitHubFeedLinksBuilder();
    }

    public static GitHubFeedLinksBuilder builder(final GitHubFeedLinks from) {
        return new GitHubFeedLinksBuilder()
                .timeline(from.timeline())
                .user(from.user())
                .securityAdvisories(from.securityAdvisories())
                .currentUser(from.currentUser())
                .currentUserPublic(from.currentUserPublic())
                .currentUserActor(from.currentUserActor())
                .currentUserOrganization(from.currentUserOrganization())
                .currentUserOrganizations(from.currentUserOrganizations())
                .repositoryDiscussions(from.repositoryDiscussions())
                .repositoryDiscussionsCategory(from.repositoryDiscussionsCategory());
    }

    public GitHubFeedLinksBuilder timeline(final GitHubLinkWithType timeline) {
        this.timeline = timeline;
        return this;
    }

    public GitHubFeedLinksBuilder user(final GitHubLinkWithType user) {
        this.user = user;
        return this;
    }

    public GitHubFeedLinksBuilder securityAdvisories(final GitHubLinkWithType securityAdvisories) {
        this.securityAdvisories = securityAdvisories;
        return this;
    }

    public GitHubFeedLinksBuilder currentUser(final GitHubLinkWithType currentUser) {
        this.currentUser = currentUser;
        return this;
    }

    public GitHubFeedLinksBuilder currentUserPublic(final GitHubLinkWithType currentUserPublic) {
        this.currentUserPublic = currentUserPublic;
        return this;
    }

    public GitHubFeedLinksBuilder currentUserActor(final GitHubLinkWithType currentUserActor) {
        this.currentUserActor = currentUserActor;
        return this;
    }

    public GitHubFeedLinksBuilder currentUserOrganization(final GitHubLinkWithType currentUserOrganization) {
        this.currentUserOrganization = currentUserOrganization;
        return this;
    }

    public GitHubFeedLinksBuilder currentUserOrganizations(final List<GitHubLinkWithType> currentUserOrganizations) {
        this.currentUserOrganizations = currentUserOrganizations;
        return this;
    }

    public GitHubFeedLinksBuilder repositoryDiscussions(final GitHubLinkWithType repositoryDiscussions) {
        this.repositoryDiscussions = repositoryDiscussions;
        return this;
    }

    public GitHubFeedLinksBuilder repositoryDiscussionsCategory(final GitHubLinkWithType repositoryDiscussionsCategory) {
        this.repositoryDiscussionsCategory = repositoryDiscussionsCategory;
        return this;
    }

    public GitHubFeedLinks build() {
        return new GitHubFeedLinks(timeline, user, securityAdvisories, currentUser, currentUserPublic, currentUserActor, currentUserOrganization, currentUserOrganizations, repositoryDiscussions, repositoryDiscussionsCategory);
    }
}
