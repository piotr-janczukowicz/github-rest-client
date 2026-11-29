package io.github.piotr_janczukowicz.github.api.search;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class SearchCatalogFixturesTest {

    @Test
    void codeSearchResultItem_shouldEqualItsBuilderCopy() {
        final GitHubCodeSearchResultItem fixture = SearchCatalogFixtures.codeSearchResultItem();

        assertThat(GitHubCodeSearchResultItemBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void codeSearchResults_shouldEqualItsBuilderCopy() {
        final GitHubCodeSearchResults fixture = SearchCatalogFixtures.codeSearchResults();

        assertThat(GitHubCodeSearchResultsBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void commitSearchResultItem_shouldEqualItsBuilderCopy() {
        final GitHubCommitSearchResultItem fixture = SearchCatalogFixtures.commitSearchResultItem();

        assertThat(GitHubCommitSearchResultItemBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void commitSearchResultItemCommit_shouldEqualItsBuilderCopy() {
        final GitHubCommitSearchResultItemCommit fixture = SearchCatalogFixtures.commitSearchResultItemCommit();

        assertThat(GitHubCommitSearchResultItemCommitBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void commitSearchResultItemCommitAuthor_shouldEqualItsBuilderCopy() {
        final GitHubCommitSearchResultItemCommitAuthor fixture =
                SearchCatalogFixtures.commitSearchResultItemCommitAuthor();

        assertThat(GitHubCommitSearchResultItemCommitAuthorBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void commitSearchResultItemCommitTree_shouldEqualItsBuilderCopy() {
        final GitHubCommitSearchResultItemCommitTree fixture = SearchCatalogFixtures.commitSearchResultItemCommitTree();

        assertThat(GitHubCommitSearchResultItemCommitTreeBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void commitSearchResultItemParent_shouldEqualItsBuilderCopy() {
        final GitHubCommitSearchResultItemParent fixture = SearchCatalogFixtures.commitSearchResultItemParent();

        assertThat(GitHubCommitSearchResultItemParentBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void commitSearchResults_shouldEqualItsBuilderCopy() {
        final GitHubCommitSearchResults fixture = SearchCatalogFixtures.commitSearchResults();

        assertThat(GitHubCommitSearchResultsBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void issueSearchResultItem_shouldEqualItsBuilderCopy() {
        final GitHubIssueSearchResultItem fixture = SearchCatalogFixtures.issueSearchResultItem();

        assertThat(GitHubIssueSearchResultItemBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void issueSearchResultItemLabel_shouldEqualItsBuilderCopy() {
        final GitHubIssueSearchResultItemLabel fixture = SearchCatalogFixtures.issueSearchResultItemLabel();

        assertThat(GitHubIssueSearchResultItemLabelBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void issueSearchResultItemPullRequest_shouldEqualItsBuilderCopy() {
        final GitHubIssueSearchResultItemPullRequest fixture = SearchCatalogFixtures.issueSearchResultItemPullRequest();

        assertThat(GitHubIssueSearchResultItemPullRequestBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void issueSearchResultItemStatus_shouldEqualItsBuilderCopy() {
        final GitHubIssueSearchResultItemStatus fixture = SearchCatalogFixtures.issueSearchResultItemStatus();

        assertThat(GitHubIssueSearchResultItemStatusBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void issueSearchResults_shouldEqualItsBuilderCopy() {
        final GitHubIssueSearchResults fixture = SearchCatalogFixtures.issueSearchResults();

        assertThat(GitHubIssueSearchResultsBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void labelSearchResultItem_shouldEqualItsBuilderCopy() {
        final GitHubLabelSearchResultItem fixture = SearchCatalogFixtures.labelSearchResultItem();

        assertThat(GitHubLabelSearchResultItemBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void labelSearchResults_shouldEqualItsBuilderCopy() {
        final GitHubLabelSearchResults fixture = SearchCatalogFixtures.labelSearchResults();

        assertThat(GitHubLabelSearchResultsBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void repoSearchResultItem_shouldEqualItsBuilderCopy() {
        final GitHubRepoSearchResultItem fixture = SearchCatalogFixtures.repoSearchResultItem();

        assertThat(GitHubRepoSearchResultItemBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void repoSearchResultItemPermissions_shouldEqualItsBuilderCopy() {
        final GitHubRepoSearchResultItemPermissions fixture = SearchCatalogFixtures.repoSearchResultItemPermissions();

        assertThat(GitHubRepoSearchResultItemPermissionsBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void repoSearchResults_shouldEqualItsBuilderCopy() {
        final GitHubRepoSearchResults fixture = SearchCatalogFixtures.repoSearchResults();

        assertThat(GitHubRepoSearchResultsBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void searchCodeFilter_shouldEqualItsBuilderCopy() {
        final GitHubSearchCodeFilter fixture = SearchCatalogFixtures.searchCodeFilter();

        assertThat(GitHubSearchCodeFilterBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void searchCommitsFilter_shouldEqualItsBuilderCopy() {
        final GitHubSearchCommitsFilter fixture = SearchCatalogFixtures.searchCommitsFilter();

        assertThat(GitHubSearchCommitsFilterBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void searchIssuesFilter_shouldEqualItsBuilderCopy() {
        final GitHubSearchIssuesFilter fixture = SearchCatalogFixtures.searchIssuesFilter();

        assertThat(GitHubSearchIssuesFilterBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void searchLabelsFilter_shouldEqualItsBuilderCopy() {
        final GitHubSearchLabelsFilter fixture = SearchCatalogFixtures.searchLabelsFilter();

        assertThat(GitHubSearchLabelsFilterBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void searchReposFilter_shouldEqualItsBuilderCopy() {
        final GitHubSearchReposFilter fixture = SearchCatalogFixtures.searchReposFilter();

        assertThat(GitHubSearchReposFilterBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void searchTextMatch_shouldEqualItsBuilderCopy() {
        final GitHubSearchTextMatch fixture = SearchCatalogFixtures.searchTextMatch();

        assertThat(GitHubSearchTextMatchBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void searchTextMatchItem_shouldEqualItsBuilderCopy() {
        final GitHubSearchTextMatchItem fixture = SearchCatalogFixtures.searchTextMatchItem();

        assertThat(GitHubSearchTextMatchItemBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void searchTopicsFilter_shouldEqualItsBuilderCopy() {
        final GitHubSearchTopicsFilter fixture = SearchCatalogFixtures.searchTopicsFilter();

        assertThat(GitHubSearchTopicsFilterBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void searchUsersFilter_shouldEqualItsBuilderCopy() {
        final GitHubSearchUsersFilter fixture = SearchCatalogFixtures.searchUsersFilter();

        assertThat(GitHubSearchUsersFilterBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void topicRelation_shouldEqualItsBuilderCopy() {
        final GitHubTopicRelation fixture = SearchCatalogFixtures.topicRelation();

        assertThat(GitHubTopicRelationBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void topicSearchResultItem_shouldEqualItsBuilderCopy() {
        final GitHubTopicSearchResultItem fixture = SearchCatalogFixtures.topicSearchResultItem();

        assertThat(GitHubTopicSearchResultItemBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void topicSearchResultItemRelatedTopic_shouldEqualItsBuilderCopy() {
        final GitHubTopicSearchResultItemRelatedTopic fixture =
                SearchCatalogFixtures.topicSearchResultItemRelatedTopic();

        assertThat(GitHubTopicSearchResultItemRelatedTopicBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void topicSearchResults_shouldEqualItsBuilderCopy() {
        final GitHubTopicSearchResults fixture = SearchCatalogFixtures.topicSearchResults();

        assertThat(GitHubTopicSearchResultsBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void userSearchResultItem_shouldEqualItsBuilderCopy() {
        final GitHubUserSearchResultItem fixture = SearchCatalogFixtures.userSearchResultItem();

        assertThat(GitHubUserSearchResultItemBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void userSearchResults_shouldEqualItsBuilderCopy() {
        final GitHubUserSearchResults fixture = SearchCatalogFixtures.userSearchResults();

        assertThat(GitHubUserSearchResultsBuilder.builder(fixture).build()).isEqualTo(fixture);
    }
}
