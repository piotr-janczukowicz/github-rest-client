package io.github.piotr_janczukowicz.github.api.activity;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class ActivityCatalogFixturesTest {

    @Test
    void builder_shouldEqualTheFixture_whenActorIsCopied() {
        final GitHubActor fixture = ActivityCatalogFixtures.actor();

        assertThat(GitHubActorBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenCommitCommentEventIsCopied() {
        final GitHubCommitCommentEvent fixture = ActivityCatalogFixtures.commitCommentEvent();

        assertThat(GitHubCommitCommentEventBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenCommitCommentEventCommentIsCopied() {
        final GitHubCommitCommentEventComment fixture = ActivityCatalogFixtures.commitCommentEventComment();

        assertThat(GitHubCommitCommentEventCommentBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenCreateEventIsCopied() {
        final GitHubCreateEvent fixture = ActivityCatalogFixtures.createEvent();

        assertThat(GitHubCreateEventBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenDeleteEventIsCopied() {
        final GitHubDeleteEvent fixture = ActivityCatalogFixtures.deleteEvent();

        assertThat(GitHubDeleteEventBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenDiscussionIsCopied() {
        final GitHubDiscussion fixture = ActivityCatalogFixtures.discussion();

        assertThat(GitHubDiscussionBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenDiscussionCategoryIsCopied() {
        final GitHubDiscussionCategory fixture = ActivityCatalogFixtures.discussionCategory();

        assertThat(GitHubDiscussionCategoryBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenDiscussionEventIsCopied() {
        final GitHubDiscussionEvent fixture = ActivityCatalogFixtures.discussionEvent();

        assertThat(GitHubDiscussionEventBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenDiscussionReactionsIsCopied() {
        final GitHubDiscussionReactions fixture = ActivityCatalogFixtures.discussionReactions();

        assertThat(GitHubDiscussionReactionsBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenDiscussionUserIsCopied() {
        final GitHubDiscussionUser fixture = ActivityCatalogFixtures.discussionUser();

        assertThat(GitHubDiscussionUserBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenEventIsCopied() {
        final GitHubEvent fixture = ActivityCatalogFixtures.event();

        assertThat(GitHubEventBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenEventRepoIsCopied() {
        final GitHubEventRepo fixture = ActivityCatalogFixtures.eventRepo();

        assertThat(GitHubEventRepoBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenFeedIsCopied() {
        final GitHubFeed fixture = ActivityCatalogFixtures.feed();

        assertThat(GitHubFeedBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenFeedLinksIsCopied() {
        final GitHubFeedLinks fixture = ActivityCatalogFixtures.feedLinks();

        assertThat(GitHubFeedLinksBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenForkEventIsCopied() {
        final GitHubForkEvent fixture = ActivityCatalogFixtures.forkEvent();

        assertThat(GitHubForkEventBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenForkEventForkeeIsCopied() {
        final GitHubForkEventForkee fixture = ActivityCatalogFixtures.forkEventForkee();

        assertThat(GitHubForkEventForkeeBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenGetStargazerCountForRepoResponseIsCopied() {
        final GitHubGetStargazerCountForRepoResponse fixture =
                ActivityCatalogFixtures.getStargazerCountForRepoResponse();

        assertThat(GitHubGetStargazerCountForRepoResponseBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenGollumEventIsCopied() {
        final GitHubGollumEvent fixture = ActivityCatalogFixtures.gollumEvent();

        assertThat(GitHubGollumEventBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenGollumEventPageIsCopied() {
        final GitHubGollumEventPage fixture = ActivityCatalogFixtures.gollumEventPage();

        assertThat(GitHubGollumEventPageBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenIssueCommentEventIsCopied() {
        final GitHubIssueCommentEvent fixture = ActivityCatalogFixtures.issueCommentEvent();

        assertThat(GitHubIssueCommentEventBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenIssuesEventIsCopied() {
        final GitHubIssuesEvent fixture = ActivityCatalogFixtures.issuesEvent();

        assertThat(GitHubIssuesEventBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenLinkWithTypeIsCopied() {
        final GitHubLinkWithType fixture = ActivityCatalogFixtures.linkWithType();

        assertThat(GitHubLinkWithTypeBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenListNotificationsForAuthenticatedUserFilterIsCopied() {
        final GitHubListNotificationsForAuthenticatedUserFilter fixture =
                ActivityCatalogFixtures.listNotificationsForAuthenticatedUserFilter();

        assertThat(GitHubListNotificationsForAuthenticatedUserFilterBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenListRepoNotificationsForAuthenticatedUserFilterIsCopied() {
        final GitHubListRepoNotificationsForAuthenticatedUserFilter fixture =
                ActivityCatalogFixtures.listRepoNotificationsForAuthenticatedUserFilter();

        assertThat(GitHubListRepoNotificationsForAuthenticatedUserFilterBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenListReposStarredByAuthenticatedUserFilterIsCopied() {
        final GitHubListReposStarredByAuthenticatedUserFilter fixture =
                ActivityCatalogFixtures.listReposStarredByAuthenticatedUserFilter();

        assertThat(GitHubListReposStarredByAuthenticatedUserFilterBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenListReposStarredByUserFilterIsCopied() {
        final GitHubListReposStarredByUserFilter fixture = ActivityCatalogFixtures.listReposStarredByUserFilter();

        assertThat(GitHubListReposStarredByUserFilterBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenMarkNotificationsAsReadPayloadIsCopied() {
        final GitHubMarkNotificationsAsReadPayload fixture = ActivityCatalogFixtures.markNotificationsAsReadPayload();

        assertThat(GitHubMarkNotificationsAsReadPayloadBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenMarkNotificationsAsReadResponseIsCopied() {
        final GitHubMarkNotificationsAsReadResponse fixture = ActivityCatalogFixtures.markNotificationsAsReadResponse();

        assertThat(GitHubMarkNotificationsAsReadResponseBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenMarkRepoNotificationsAsReadPayloadIsCopied() {
        final GitHubMarkRepoNotificationsAsReadPayload fixture =
                ActivityCatalogFixtures.markRepoNotificationsAsReadPayload();

        assertThat(GitHubMarkRepoNotificationsAsReadPayloadBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenMarkRepoNotificationsAsReadResponseIsCopied() {
        final GitHubMarkRepoNotificationsAsReadResponse fixture =
                ActivityCatalogFixtures.markRepoNotificationsAsReadResponse();

        assertThat(GitHubMarkRepoNotificationsAsReadResponseBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenMemberEventIsCopied() {
        final GitHubMemberEvent fixture = ActivityCatalogFixtures.memberEvent();

        assertThat(GitHubMemberEventBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenPublicEventIsCopied() {
        final GitHubPublicEvent fixture = ActivityCatalogFixtures.publicEvent();

        assertThat(GitHubPublicEventBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenPullRequestEventIsCopied() {
        final GitHubPullRequestEvent fixture = ActivityCatalogFixtures.pullRequestEvent();

        assertThat(GitHubPullRequestEventBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenPullRequestEventPullRequestIsCopied() {
        final GitHubPullRequestEventPullRequest fixture = ActivityCatalogFixtures.pullRequestEventPullRequest();

        assertThat(GitHubPullRequestEventPullRequestBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenPullRequestEventPullRequestRefIsCopied() {
        final GitHubPullRequestEventPullRequestRef fixture = ActivityCatalogFixtures.pullRequestEventPullRequestRef();

        assertThat(GitHubPullRequestEventPullRequestRefBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenPullRequestEventPullRequestRepoIsCopied() {
        final GitHubPullRequestEventPullRequestRepo fixture = ActivityCatalogFixtures.pullRequestEventPullRequestRepo();

        assertThat(GitHubPullRequestEventPullRequestRepoBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenPullRequestReviewCommentEventIsCopied() {
        final GitHubPullRequestReviewCommentEvent fixture = ActivityCatalogFixtures.pullRequestReviewCommentEvent();

        assertThat(GitHubPullRequestReviewCommentEventBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenPullRequestReviewCommentEventCommentIsCopied() {
        final GitHubPullRequestReviewCommentEventComment fixture =
                ActivityCatalogFixtures.pullRequestReviewCommentEventComment();

        assertThat(GitHubPullRequestReviewCommentEventCommentBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenPullRequestReviewCommentEventCommentLinksIsCopied() {
        final GitHubPullRequestReviewCommentEventCommentLinks fixture =
                ActivityCatalogFixtures.pullRequestReviewCommentEventCommentLinks();

        assertThat(GitHubPullRequestReviewCommentEventCommentLinksBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenPullRequestReviewCommentEventCommentLinksHtmlIsCopied() {
        final GitHubPullRequestReviewCommentEventCommentLinksHtml fixture =
                ActivityCatalogFixtures.pullRequestReviewCommentEventCommentLinksHtml();

        assertThat(GitHubPullRequestReviewCommentEventCommentLinksHtmlBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenPullRequestReviewCommentEventCommentLinksPullRequestIsCopied() {
        final GitHubPullRequestReviewCommentEventCommentLinksPullRequest fixture =
                ActivityCatalogFixtures.pullRequestReviewCommentEventCommentLinksPullRequest();

        assertThat(GitHubPullRequestReviewCommentEventCommentLinksPullRequestBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenPullRequestReviewCommentEventCommentLinksSelfIsCopied() {
        final GitHubPullRequestReviewCommentEventCommentLinksSelf fixture =
                ActivityCatalogFixtures.pullRequestReviewCommentEventCommentLinksSelf();

        assertThat(GitHubPullRequestReviewCommentEventCommentLinksSelfBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenPullRequestReviewCommentEventCommentReactionsIsCopied() {
        final GitHubPullRequestReviewCommentEventCommentReactions fixture =
                ActivityCatalogFixtures.pullRequestReviewCommentEventCommentReactions();

        assertThat(GitHubPullRequestReviewCommentEventCommentReactionsBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenPullRequestReviewCommentEventCommentUserIsCopied() {
        final GitHubPullRequestReviewCommentEventCommentUser fixture =
                ActivityCatalogFixtures.pullRequestReviewCommentEventCommentUser();

        assertThat(GitHubPullRequestReviewCommentEventCommentUserBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenPullRequestReviewEventIsCopied() {
        final GitHubPullRequestReviewEvent fixture = ActivityCatalogFixtures.pullRequestReviewEvent();

        assertThat(GitHubPullRequestReviewEventBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenPullRequestReviewEventReviewIsCopied() {
        final GitHubPullRequestReviewEventReview fixture = ActivityCatalogFixtures.pullRequestReviewEventReview();

        assertThat(GitHubPullRequestReviewEventReviewBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenPullRequestReviewEventReviewLinksIsCopied() {
        final GitHubPullRequestReviewEventReviewLinks fixture =
                ActivityCatalogFixtures.pullRequestReviewEventReviewLinks();

        assertThat(GitHubPullRequestReviewEventReviewLinksBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenPullRequestReviewEventReviewLinksHtmlIsCopied() {
        final GitHubPullRequestReviewEventReviewLinksHtml fixture =
                ActivityCatalogFixtures.pullRequestReviewEventReviewLinksHtml();

        assertThat(GitHubPullRequestReviewEventReviewLinksHtmlBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenPullRequestReviewEventReviewLinksPullRequestIsCopied() {
        final GitHubPullRequestReviewEventReviewLinksPullRequest fixture =
                ActivityCatalogFixtures.pullRequestReviewEventReviewLinksPullRequest();

        assertThat(GitHubPullRequestReviewEventReviewLinksPullRequestBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenPushEventIsCopied() {
        final GitHubPushEvent fixture = ActivityCatalogFixtures.pushEvent();

        assertThat(GitHubPushEventBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenPushEventCommitIsCopied() {
        final GitHubPushEventCommit fixture = ActivityCatalogFixtures.pushEventCommit();

        assertThat(GitHubPushEventCommitBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenPushEventCommitAuthorIsCopied() {
        final GitHubPushEventCommitAuthor fixture = ActivityCatalogFixtures.pushEventCommitAuthor();

        assertThat(GitHubPushEventCommitAuthorBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenReleaseEventIsCopied() {
        final GitHubReleaseEvent fixture = ActivityCatalogFixtures.releaseEvent();

        assertThat(GitHubReleaseEventBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenReleaseEventReleaseIsCopied() {
        final GitHubReleaseEventRelease fixture = ActivityCatalogFixtures.releaseEventRelease();

        assertThat(GitHubReleaseEventReleaseBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenRepositorySubscriptionIsCopied() {
        final GitHubRepositorySubscription fixture = ActivityCatalogFixtures.repositorySubscription();

        assertThat(GitHubRepositorySubscriptionBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenSetRepoSubscriptionPayloadIsCopied() {
        final GitHubSetRepoSubscriptionPayload fixture = ActivityCatalogFixtures.setRepoSubscriptionPayload();

        assertThat(GitHubSetRepoSubscriptionPayloadBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenSetThreadSubscriptionPayloadIsCopied() {
        final GitHubSetThreadSubscriptionPayload fixture = ActivityCatalogFixtures.setThreadSubscriptionPayload();

        assertThat(GitHubSetThreadSubscriptionPayloadBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenStargazerIsCopied() {
        final GitHubStargazer fixture = ActivityCatalogFixtures.stargazer();

        assertThat(GitHubStargazerBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenStargazerHistoryIsCopied() {
        final GitHubStargazerHistory fixture = ActivityCatalogFixtures.stargazerHistory();

        assertThat(GitHubStargazerHistoryBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenStarredRepositoryIsCopied() {
        final GitHubStarredRepository fixture = ActivityCatalogFixtures.starredRepository();

        assertThat(GitHubStarredRepositoryBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenThreadIsCopied() {
        final GitHubThread fixture = ActivityCatalogFixtures.thread();

        assertThat(GitHubThreadBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenThreadSubjectIsCopied() {
        final GitHubThreadSubject fixture = ActivityCatalogFixtures.threadSubject();

        assertThat(GitHubThreadSubjectBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenThreadSubscriptionIsCopied() {
        final GitHubThreadSubscription fixture = ActivityCatalogFixtures.threadSubscription();

        assertThat(GitHubThreadSubscriptionBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWatchEventIsCopied() {
        final GitHubWatchEvent fixture = ActivityCatalogFixtures.watchEvent();

        assertThat(GitHubWatchEventBuilder.builder(fixture).build()).isEqualTo(fixture);
    }
}
