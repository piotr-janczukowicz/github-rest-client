package io.github.piotr_janczukowicz.github.api.common;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitHubRepositoryRulePullRequestParametersTest {

    @Test
    void constructor_shouldCopyAllowedMergeMethods_whenSourceChanges() {
        final List<GitHubRepositoryRulePullRequestAllowedMergeMethod> source =
                new ArrayList<>(List.of(GitHubRepositoryRulePullRequestAllowedMergeMethod.MERGE));
        final GitHubRepositoryRulePullRequestParameters value =
                GitHubRepositoryRulePullRequestParametersBuilder.builder(
                                CommonCatalogFixtures.repositoryRulePullRequestParameters())
                        .allowedMergeMethods(source)
                        .build();

        source.clear();

        assertThat(value.allowedMergeMethods())
                .isEqualTo(List.of(GitHubRepositoryRulePullRequestAllowedMergeMethod.MERGE));
    }

    @Test
    void constructor_shouldRefuse_whenRequiredApprovingReviewCountIsBelowTheMinimum() {
        final GitHubRepositoryRulePullRequestParametersBuilder builder =
                GitHubRepositoryRulePullRequestParametersBuilder.builder(
                                CommonCatalogFixtures.repositoryRulePullRequestParameters())
                        .requiredApprovingReviewCount(-1);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void constructor_shouldAccept_whenRequiredApprovingReviewCountIsTheMinimum() {
        final GitHubRepositoryRulePullRequestParametersBuilder builder =
                GitHubRepositoryRulePullRequestParametersBuilder.builder(
                                CommonCatalogFixtures.repositoryRulePullRequestParameters())
                        .requiredApprovingReviewCount(0);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isNull();
    }

    @Test
    void constructor_shouldRefuse_whenRequiredApprovingReviewCountIsAboveTheMaximum() {
        final GitHubRepositoryRulePullRequestParametersBuilder builder =
                GitHubRepositoryRulePullRequestParametersBuilder.builder(
                                CommonCatalogFixtures.repositoryRulePullRequestParameters())
                        .requiredApprovingReviewCount(11);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void constructor_shouldAccept_whenRequiredApprovingReviewCountIsTheMaximum() {
        final GitHubRepositoryRulePullRequestParametersBuilder builder =
                GitHubRepositoryRulePullRequestParametersBuilder.builder(
                                CommonCatalogFixtures.repositoryRulePullRequestParameters())
                        .requiredApprovingReviewCount(10);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isNull();
    }

    @Test
    void constructor_shouldCopyRequiredReviewers_whenSourceChanges() {
        final List<GitHubRepositoryRuleParamsRequiredReviewerConfiguration> source =
                new ArrayList<>(List.of(CommonCatalogFixtures.repositoryRuleParamsRequiredReviewerConfiguration()));
        final GitHubRepositoryRulePullRequestParameters value =
                GitHubRepositoryRulePullRequestParametersBuilder.builder(
                                CommonCatalogFixtures.repositoryRulePullRequestParameters())
                        .requiredReviewers(source)
                        .build();

        source.clear();

        assertThat(value.requiredReviewers())
                .isEqualTo(List.of(CommonCatalogFixtures.repositoryRuleParamsRequiredReviewerConfiguration()));
    }
}
