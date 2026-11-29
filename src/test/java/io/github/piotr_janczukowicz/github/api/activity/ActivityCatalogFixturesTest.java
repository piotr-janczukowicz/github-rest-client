package io.github.piotr_janczukowicz.github.api.activity;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class ActivityCatalogFixturesTest {

    @Test
    void actor_shouldEqualItsBuilderCopy() {
        final GitHubActor fixture = ActivityCatalogFixtures.actor();

        assertThat(GitHubActorBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void commitCommentEvent_shouldEqualItsBuilderCopy() {
        final GitHubCommitCommentEvent fixture = ActivityCatalogFixtures.commitCommentEvent();

        assertThat(GitHubCommitCommentEventBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void commitCommentEventComment_shouldEqualItsBuilderCopy() {
        final GitHubCommitCommentEventComment fixture = ActivityCatalogFixtures.commitCommentEventComment();

        assertThat(GitHubCommitCommentEventCommentBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void createEvent_shouldEqualItsBuilderCopy() {
        final GitHubCreateEvent fixture = ActivityCatalogFixtures.createEvent();

        assertThat(GitHubCreateEventBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void deleteEvent_shouldEqualItsBuilderCopy() {
        final GitHubDeleteEvent fixture = ActivityCatalogFixtures.deleteEvent();

        assertThat(GitHubDeleteEventBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void discussion_shouldEqualItsBuilderCopy() {
        final GitHubDiscussion fixture = ActivityCatalogFixtures.discussion();

        assertThat(GitHubDiscussionBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void discussionCategory_shouldEqualItsBuilderCopy() {
        final GitHubDiscussionCategory fixture = ActivityCatalogFixtures.discussionCategory();

        assertThat(GitHubDiscussionCategoryBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void discussionEvent_shouldEqualItsBuilderCopy() {
        final GitHubDiscussionEvent fixture = ActivityCatalogFixtures.discussionEvent();

        assertThat(GitHubDiscussionEventBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void discussionReactions_shouldEqualItsBuilderCopy() {
        final GitHubDiscussionReactions fixture = ActivityCatalogFixtures.discussionReactions();

        assertThat(GitHubDiscussionReactionsBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void discussionUser_shouldEqualItsBuilderCopy() {
        final GitHubDiscussionUser fixture = ActivityCatalogFixtures.discussionUser();

        assertThat(GitHubDiscussionUserBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void event_shouldEqualItsBuilderCopy() {
        final GitHubEvent fixture = ActivityCatalogFixtures.event();

        assertThat(GitHubEventBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void eventRepo_shouldEqualItsBuilderCopy() {
        final GitHubEventRepo fixture = ActivityCatalogFixtures.eventRepo();

        assertThat(GitHubEventRepoBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void feed_shouldEqualItsBuilderCopy() {
        final GitHubFeed fixture = ActivityCatalogFixtures.feed();

        assertThat(GitHubFeedBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void feedLinks_shouldEqualItsBuilderCopy() {
        final GitHubFeedLinks fixture = ActivityCatalogFixtures.feedLinks();

        assertThat(GitHubFeedLinksBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void forkEvent_shouldEqualItsBuilderCopy() {
        final GitHubForkEvent fixture = ActivityCatalogFixtures.forkEvent();

        assertThat(GitHubForkEventBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void forkEventForkee_shouldEqualItsBuilderCopy() {
        final GitHubForkEventForkee fixture = ActivityCatalogFixtures.forkEventForkee();

        assertThat(GitHubForkEventForkeeBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void getStargazerCountForRepoResponse_shouldEqualItsBuilderCopy() {
        final GitHubGetStargazerCountForRepoResponse fixture =
                ActivityCatalogFixtures.getStargazerCountForRepoResponse();

        assertThat(GitHubGetStargazerCountForRepoResponseBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void gollumEvent_shouldEqualItsBuilderCopy() {
        final GitHubGollumEvent fixture = ActivityCatalogFixtures.gollumEvent();

        assertThat(GitHubGollumEventBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void gollumEventPage_shouldEqualItsBuilderCopy() {
        final GitHubGollumEventPage fixture = ActivityCatalogFixtures.gollumEventPage();

        assertThat(GitHubGollumEventPageBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void issueCommentEvent_shouldEqualItsBuilderCopy() {
        final GitHubIssueCommentEvent fixture = ActivityCatalogFixtures.issueCommentEvent();

        assertThat(GitHubIssueCommentEventBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void issuesEvent_shouldEqualItsBuilderCopy() {
        final GitHubIssuesEvent fixture = ActivityCatalogFixtures.issuesEvent();

        assertThat(GitHubIssuesEventBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void linkWithType_shouldEqualItsBuilderCopy() {
        final GitHubLinkWithType fixture = ActivityCatalogFixtures.linkWithType();

        assertThat(GitHubLinkWithTypeBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void listNotificationsForAuthenticatedUserFilter_shouldEqualItsBuilderCopy() {
        final GitHubListNotificationsForAuthenticatedUserFilter fixture =
                ActivityCatalogFixtures.listNotificationsForAuthenticatedUserFilter();

        assertThat(GitHubListNotificationsForAuthenticatedUserFilterBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void listRepoNotificationsForAuthenticatedUserFilter_shouldEqualItsBuilderCopy() {
        final GitHubListRepoNotificationsForAuthenticatedUserFilter fixture =
                ActivityCatalogFixtures.listRepoNotificationsForAuthenticatedUserFilter();

        assertThat(GitHubListRepoNotificationsForAuthenticatedUserFilterBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void listReposStarredByAuthenticatedUserFilter_shouldEqualItsBuilderCopy() {
        final GitHubListReposStarredByAuthenticatedUserFilter fixture =
                ActivityCatalogFixtures.listReposStarredByAuthenticatedUserFilter();

        assertThat(GitHubListReposStarredByAuthenticatedUserFilterBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void listReposStarredByUserFilter_shouldEqualItsBuilderCopy() {
        final GitHubListReposStarredByUserFilter fixture = ActivityCatalogFixtures.listReposStarredByUserFilter();

        assertThat(GitHubListReposStarredByUserFilterBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void markNotificationsAsReadPayload_shouldEqualItsBuilderCopy() {
        final GitHubMarkNotificationsAsReadPayload fixture = ActivityCatalogFixtures.markNotificationsAsReadPayload();

        assertThat(GitHubMarkNotificationsAsReadPayloadBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void markNotificationsAsReadResponse_shouldEqualItsBuilderCopy() {
        final GitHubMarkNotificationsAsReadResponse fixture = ActivityCatalogFixtures.markNotificationsAsReadResponse();

        assertThat(GitHubMarkNotificationsAsReadResponseBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void markRepoNotificationsAsReadPayload_shouldEqualItsBuilderCopy() {
        final GitHubMarkRepoNotificationsAsReadPayload fixture =
                ActivityCatalogFixtures.markRepoNotificationsAsReadPayload();

        assertThat(GitHubMarkRepoNotificationsAsReadPayloadBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void markRepoNotificationsAsReadResponse_shouldEqualItsBuilderCopy() {
        final GitHubMarkRepoNotificationsAsReadResponse fixture =
                ActivityCatalogFixtures.markRepoNotificationsAsReadResponse();

        assertThat(GitHubMarkRepoNotificationsAsReadResponseBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void memberEvent_shouldEqualItsBuilderCopy() {
        final GitHubMemberEvent fixture = ActivityCatalogFixtures.memberEvent();

        assertThat(GitHubMemberEventBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void publicEvent_shouldEqualItsBuilderCopy() {
        final GitHubPublicEvent fixture = ActivityCatalogFixtures.publicEvent();

        assertThat(GitHubPublicEventBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void pullRequestEvent_shouldEqualItsBuilderCopy() {
        final GitHubPullRequestEvent fixture = ActivityCatalogFixtures.pullRequestEvent();

        assertThat(GitHubPullRequestEventBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void pullRequestEventPullRequest_shouldEqualItsBuilderCopy() {
        final GitHubPullRequestEventPullRequest fixture = ActivityCatalogFixtures.pullRequestEventPullRequest();

        assertThat(GitHubPullRequestEventPullRequestBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void pullRequestEventPullRequestRef_shouldEqualItsBuilderCopy() {
        final GitHubPullRequestEventPullRequestRef fixture = ActivityCatalogFixtures.pullRequestEventPullRequestRef();

        assertThat(GitHubPullRequestEventPullRequestRefBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void pullRequestEventPullRequestRepo_shouldEqualItsBuilderCopy() {
        final GitHubPullRequestEventPullRequestRepo fixture = ActivityCatalogFixtures.pullRequestEventPullRequestRepo();

        assertThat(GitHubPullRequestEventPullRequestRepoBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void pullRequestReviewCommentEvent_shouldEqualItsBuilderCopy() {
        final GitHubPullRequestReviewCommentEvent fixture = ActivityCatalogFixtures.pullRequestReviewCommentEvent();

        assertThat(GitHubPullRequestReviewCommentEventBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void pullRequestReviewCommentEventComment_shouldEqualItsBuilderCopy() {
        final GitHubPullRequestReviewCommentEventComment fixture =
                ActivityCatalogFixtures.pullRequestReviewCommentEventComment();

        assertThat(GitHubPullRequestReviewCommentEventCommentBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void pullRequestReviewCommentEventCommentLinks_shouldEqualItsBuilderCopy() {
        final GitHubPullRequestReviewCommentEventCommentLinks fixture =
                ActivityCatalogFixtures.pullRequestReviewCommentEventCommentLinks();

        assertThat(GitHubPullRequestReviewCommentEventCommentLinksBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void pullRequestReviewCommentEventCommentLinksHtml_shouldEqualItsBuilderCopy() {
        final GitHubPullRequestReviewCommentEventCommentLinksHtml fixture =
                ActivityCatalogFixtures.pullRequestReviewCommentEventCommentLinksHtml();

        assertThat(GitHubPullRequestReviewCommentEventCommentLinksHtmlBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void pullRequestReviewCommentEventCommentLinksPullRequest_shouldEqualItsBuilderCopy() {
        final GitHubPullRequestReviewCommentEventCommentLinksPullRequest fixture =
                ActivityCatalogFixtures.pullRequestReviewCommentEventCommentLinksPullRequest();

        assertThat(GitHubPullRequestReviewCommentEventCommentLinksPullRequestBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void pullRequestReviewCommentEventCommentLinksSelf_shouldEqualItsBuilderCopy() {
        final GitHubPullRequestReviewCommentEventCommentLinksSelf fixture =
                ActivityCatalogFixtures.pullRequestReviewCommentEventCommentLinksSelf();

        assertThat(GitHubPullRequestReviewCommentEventCommentLinksSelfBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void pullRequestReviewCommentEventCommentReactions_shouldEqualItsBuilderCopy() {
        final GitHubPullRequestReviewCommentEventCommentReactions fixture =
                ActivityCatalogFixtures.pullRequestReviewCommentEventCommentReactions();

        assertThat(GitHubPullRequestReviewCommentEventCommentReactionsBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void pullRequestReviewCommentEventCommentUser_shouldEqualItsBuilderCopy() {
        final GitHubPullRequestReviewCommentEventCommentUser fixture =
                ActivityCatalogFixtures.pullRequestReviewCommentEventCommentUser();

        assertThat(GitHubPullRequestReviewCommentEventCommentUserBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void pullRequestReviewEvent_shouldEqualItsBuilderCopy() {
        final GitHubPullRequestReviewEvent fixture = ActivityCatalogFixtures.pullRequestReviewEvent();

        assertThat(GitHubPullRequestReviewEventBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void pullRequestReviewEventReview_shouldEqualItsBuilderCopy() {
        final GitHubPullRequestReviewEventReview fixture = ActivityCatalogFixtures.pullRequestReviewEventReview();

        assertThat(GitHubPullRequestReviewEventReviewBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void pullRequestReviewEventReviewLinks_shouldEqualItsBuilderCopy() {
        final GitHubPullRequestReviewEventReviewLinks fixture =
                ActivityCatalogFixtures.pullRequestReviewEventReviewLinks();

        assertThat(GitHubPullRequestReviewEventReviewLinksBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void pullRequestReviewEventReviewLinksHtml_shouldEqualItsBuilderCopy() {
        final GitHubPullRequestReviewEventReviewLinksHtml fixture =
                ActivityCatalogFixtures.pullRequestReviewEventReviewLinksHtml();

        assertThat(GitHubPullRequestReviewEventReviewLinksHtmlBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void pullRequestReviewEventReviewLinksPullRequest_shouldEqualItsBuilderCopy() {
        final GitHubPullRequestReviewEventReviewLinksPullRequest fixture =
                ActivityCatalogFixtures.pullRequestReviewEventReviewLinksPullRequest();

        assertThat(GitHubPullRequestReviewEventReviewLinksPullRequestBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void pushEvent_shouldEqualItsBuilderCopy() {
        final GitHubPushEvent fixture = ActivityCatalogFixtures.pushEvent();

        assertThat(GitHubPushEventBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void pushEventCommit_shouldEqualItsBuilderCopy() {
        final GitHubPushEventCommit fixture = ActivityCatalogFixtures.pushEventCommit();

        assertThat(GitHubPushEventCommitBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void pushEventCommitAuthor_shouldEqualItsBuilderCopy() {
        final GitHubPushEventCommitAuthor fixture = ActivityCatalogFixtures.pushEventCommitAuthor();

        assertThat(GitHubPushEventCommitAuthorBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void releaseEvent_shouldEqualItsBuilderCopy() {
        final GitHubReleaseEvent fixture = ActivityCatalogFixtures.releaseEvent();

        assertThat(GitHubReleaseEventBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void releaseEventRelease_shouldEqualItsBuilderCopy() {
        final GitHubReleaseEventRelease fixture = ActivityCatalogFixtures.releaseEventRelease();

        assertThat(GitHubReleaseEventReleaseBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void repositorySubscription_shouldEqualItsBuilderCopy() {
        final GitHubRepositorySubscription fixture = ActivityCatalogFixtures.repositorySubscription();

        assertThat(GitHubRepositorySubscriptionBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void setRepoSubscriptionPayload_shouldEqualItsBuilderCopy() {
        final GitHubSetRepoSubscriptionPayload fixture = ActivityCatalogFixtures.setRepoSubscriptionPayload();

        assertThat(GitHubSetRepoSubscriptionPayloadBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void setThreadSubscriptionPayload_shouldEqualItsBuilderCopy() {
        final GitHubSetThreadSubscriptionPayload fixture = ActivityCatalogFixtures.setThreadSubscriptionPayload();

        assertThat(GitHubSetThreadSubscriptionPayloadBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void stargazer_shouldEqualItsBuilderCopy() {
        final GitHubStargazer fixture = ActivityCatalogFixtures.stargazer();

        assertThat(GitHubStargazerBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void stargazerHistory_shouldEqualItsBuilderCopy() {
        final GitHubStargazerHistory fixture = ActivityCatalogFixtures.stargazerHistory();

        assertThat(GitHubStargazerHistoryBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void starredRepository_shouldEqualItsBuilderCopy() {
        final GitHubStarredRepository fixture = ActivityCatalogFixtures.starredRepository();

        assertThat(GitHubStarredRepositoryBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void thread_shouldEqualItsBuilderCopy() {
        final GitHubThread fixture = ActivityCatalogFixtures.thread();

        assertThat(GitHubThreadBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void threadSubject_shouldEqualItsBuilderCopy() {
        final GitHubThreadSubject fixture = ActivityCatalogFixtures.threadSubject();

        assertThat(GitHubThreadSubjectBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void threadSubscription_shouldEqualItsBuilderCopy() {
        final GitHubThreadSubscription fixture = ActivityCatalogFixtures.threadSubscription();

        assertThat(GitHubThreadSubscriptionBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void watchEvent_shouldEqualItsBuilderCopy() {
        final GitHubWatchEvent fixture = ActivityCatalogFixtures.watchEvent();

        assertThat(GitHubWatchEventBuilder.builder(fixture).build()).isEqualTo(fixture);
    }
}
