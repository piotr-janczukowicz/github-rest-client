package io.github.piotr_janczukowicz.github.api.search;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class SearchCatalogFixturesTest {

    @Test
    void builder_shouldEqualTheFixture_whenCodeSearchResultItemIsCopied() {
        final GitHubCodeSearchResultItem fixture = SearchCatalogFixtures.codeSearchResultItem();

        assertThat(GitHubCodeSearchResultItemBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenCodeSearchResultsIsCopied() {
        final GitHubCodeSearchResults fixture = SearchCatalogFixtures.codeSearchResults();

        assertThat(GitHubCodeSearchResultsBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenCommitSearchResultItemIsCopied() {
        final GitHubCommitSearchResultItem fixture = SearchCatalogFixtures.commitSearchResultItem();

        assertThat(GitHubCommitSearchResultItemBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenCommitSearchResultItemCommitIsCopied() {
        final GitHubCommitSearchResultItemCommit fixture = SearchCatalogFixtures.commitSearchResultItemCommit();

        assertThat(GitHubCommitSearchResultItemCommitBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenCommitSearchResultItemCommitAuthorIsCopied() {
        final GitHubCommitSearchResultItemCommitAuthor fixture =
                SearchCatalogFixtures.commitSearchResultItemCommitAuthor();

        assertThat(GitHubCommitSearchResultItemCommitAuthorBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenCommitSearchResultItemCommitTreeIsCopied() {
        final GitHubCommitSearchResultItemCommitTree fixture = SearchCatalogFixtures.commitSearchResultItemCommitTree();

        assertThat(GitHubCommitSearchResultItemCommitTreeBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenCommitSearchResultItemParentIsCopied() {
        final GitHubCommitSearchResultItemParent fixture = SearchCatalogFixtures.commitSearchResultItemParent();

        assertThat(GitHubCommitSearchResultItemParentBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenCommitSearchResultsIsCopied() {
        final GitHubCommitSearchResults fixture = SearchCatalogFixtures.commitSearchResults();

        assertThat(GitHubCommitSearchResultsBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenIssueSearchResultItemIsCopied() {
        final GitHubIssueSearchResultItem fixture = SearchCatalogFixtures.issueSearchResultItem();

        assertThat(GitHubIssueSearchResultItemBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenIssueSearchResultItemLabelIsCopied() {
        final GitHubIssueSearchResultItemLabel fixture = SearchCatalogFixtures.issueSearchResultItemLabel();

        assertThat(GitHubIssueSearchResultItemLabelBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenIssueSearchResultItemPullRequestIsCopied() {
        final GitHubIssueSearchResultItemPullRequest fixture = SearchCatalogFixtures.issueSearchResultItemPullRequest();

        assertThat(GitHubIssueSearchResultItemPullRequestBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenIssueSearchResultItemStatusIsCopied() {
        final GitHubIssueSearchResultItemStatus fixture = SearchCatalogFixtures.issueSearchResultItemStatus();

        assertThat(GitHubIssueSearchResultItemStatusBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenIssueSearchResultsIsCopied() {
        final GitHubIssueSearchResults fixture = SearchCatalogFixtures.issueSearchResults();

        assertThat(GitHubIssueSearchResultsBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenLabelSearchResultItemIsCopied() {
        final GitHubLabelSearchResultItem fixture = SearchCatalogFixtures.labelSearchResultItem();

        assertThat(GitHubLabelSearchResultItemBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenLabelSearchResultsIsCopied() {
        final GitHubLabelSearchResults fixture = SearchCatalogFixtures.labelSearchResults();

        assertThat(GitHubLabelSearchResultsBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenRepoSearchResultItemIsCopied() {
        final GitHubRepoSearchResultItem fixture = SearchCatalogFixtures.repoSearchResultItem();

        assertThat(GitHubRepoSearchResultItemBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenRepoSearchResultItemPermissionsIsCopied() {
        final GitHubRepoSearchResultItemPermissions fixture = SearchCatalogFixtures.repoSearchResultItemPermissions();

        assertThat(GitHubRepoSearchResultItemPermissionsBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenRepoSearchResultsIsCopied() {
        final GitHubRepoSearchResults fixture = SearchCatalogFixtures.repoSearchResults();

        assertThat(GitHubRepoSearchResultsBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenSearchCodeFilterIsCopied() {
        final GitHubSearchCodeFilter fixture = SearchCatalogFixtures.searchCodeFilter();

        assertThat(GitHubSearchCodeFilterBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenSearchCommitsFilterIsCopied() {
        final GitHubSearchCommitsFilter fixture = SearchCatalogFixtures.searchCommitsFilter();

        assertThat(GitHubSearchCommitsFilterBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenSearchIssuesFilterIsCopied() {
        final GitHubSearchIssuesFilter fixture = SearchCatalogFixtures.searchIssuesFilter();

        assertThat(GitHubSearchIssuesFilterBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenSearchLabelsFilterIsCopied() {
        final GitHubSearchLabelsFilter fixture = SearchCatalogFixtures.searchLabelsFilter();

        assertThat(GitHubSearchLabelsFilterBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenSearchReposFilterIsCopied() {
        final GitHubSearchReposFilter fixture = SearchCatalogFixtures.searchReposFilter();

        assertThat(GitHubSearchReposFilterBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenSearchTextMatchIsCopied() {
        final GitHubSearchTextMatch fixture = SearchCatalogFixtures.searchTextMatch();

        assertThat(GitHubSearchTextMatchBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenSearchTextMatchItemIsCopied() {
        final GitHubSearchTextMatchItem fixture = SearchCatalogFixtures.searchTextMatchItem();

        assertThat(GitHubSearchTextMatchItemBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenSearchTopicsFilterIsCopied() {
        final GitHubSearchTopicsFilter fixture = SearchCatalogFixtures.searchTopicsFilter();

        assertThat(GitHubSearchTopicsFilterBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenSearchUsersFilterIsCopied() {
        final GitHubSearchUsersFilter fixture = SearchCatalogFixtures.searchUsersFilter();

        assertThat(GitHubSearchUsersFilterBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenTopicRelationIsCopied() {
        final GitHubTopicRelation fixture = SearchCatalogFixtures.topicRelation();

        assertThat(GitHubTopicRelationBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenTopicSearchResultItemIsCopied() {
        final GitHubTopicSearchResultItem fixture = SearchCatalogFixtures.topicSearchResultItem();

        assertThat(GitHubTopicSearchResultItemBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenTopicSearchResultItemRelatedTopicIsCopied() {
        final GitHubTopicSearchResultItemRelatedTopic fixture =
                SearchCatalogFixtures.topicSearchResultItemRelatedTopic();

        assertThat(GitHubTopicSearchResultItemRelatedTopicBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenTopicSearchResultsIsCopied() {
        final GitHubTopicSearchResults fixture = SearchCatalogFixtures.topicSearchResults();

        assertThat(GitHubTopicSearchResultsBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenUserSearchResultItemIsCopied() {
        final GitHubUserSearchResultItem fixture = SearchCatalogFixtures.userSearchResultItem();

        assertThat(GitHubUserSearchResultItemBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenUserSearchResultsIsCopied() {
        final GitHubUserSearchResults fixture = SearchCatalogFixtures.userSearchResults();

        assertThat(GitHubUserSearchResultsBuilder.builder(fixture).build()).isEqualTo(fixture);
    }
}
