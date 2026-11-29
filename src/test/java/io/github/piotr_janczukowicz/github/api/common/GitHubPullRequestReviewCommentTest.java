package io.github.piotr_janczukowicz.github.api.common;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.List;
import java.util.stream.Stream;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

@UnitTest
class GitHubPullRequestReviewCommentTest {

    @Test
    void constructor_shouldRefuse_whenCopilotCodeReviewSourcesHasTooManyItems() {
        final GitHubPullRequestReviewCommentBuilder builder = GitHubPullRequestReviewCommentBuilder.builder(
                        CommonCatalogFixtures.pullRequestReviewComment())
                .copilotCodeReviewSources(List.of(
                        CommonCatalogFixtures.pullRequestReviewCommentCopilotCodeReviewSource(),
                        CommonCatalogFixtures.pullRequestReviewCommentCopilotCodeReviewSource(),
                        CommonCatalogFixtures.pullRequestReviewCommentCopilotCodeReviewSource(),
                        CommonCatalogFixtures.pullRequestReviewCommentCopilotCodeReviewSource(),
                        CommonCatalogFixtures.pullRequestReviewCommentCopilotCodeReviewSource(),
                        CommonCatalogFixtures.pullRequestReviewCommentCopilotCodeReviewSource(),
                        CommonCatalogFixtures.pullRequestReviewCommentCopilotCodeReviewSource(),
                        CommonCatalogFixtures.pullRequestReviewCommentCopilotCodeReviewSource(),
                        CommonCatalogFixtures.pullRequestReviewCommentCopilotCodeReviewSource(),
                        CommonCatalogFixtures.pullRequestReviewCommentCopilotCodeReviewSource(),
                        CommonCatalogFixtures.pullRequestReviewCommentCopilotCodeReviewSource(),
                        CommonCatalogFixtures.pullRequestReviewCommentCopilotCodeReviewSource(),
                        CommonCatalogFixtures.pullRequestReviewCommentCopilotCodeReviewSource(),
                        CommonCatalogFixtures.pullRequestReviewCommentCopilotCodeReviewSource(),
                        CommonCatalogFixtures.pullRequestReviewCommentCopilotCodeReviewSource(),
                        CommonCatalogFixtures.pullRequestReviewCommentCopilotCodeReviewSource(),
                        CommonCatalogFixtures.pullRequestReviewCommentCopilotCodeReviewSource()));

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void constructor_shouldLeaveCopilotCodeReviewSourcesNull_whenCopilotCodeReviewSourcesIsNull() {
        final GitHubPullRequestReviewComment value = GitHubPullRequestReviewCommentBuilder.builder(
                        CommonCatalogFixtures.pullRequestReviewComment())
                .copilotCodeReviewSources(null)
                .build();

        assertThat(value.copilotCodeReviewSources()).isNull();
    }

    private static GitHubPullRequestReviewCommentBuilder valid() {
        return GitHubPullRequestReviewCommentBuilder.builder(CommonCatalogFixtures.pullRequestReviewComment());
    }

    private static Stream<Arguments> requiredComponents() {
        return Stream.of(
                Arguments.of("url", valid().url(null)),
                Arguments.of("nodeId", valid().nodeId(null)),
                Arguments.of("diffHunk", valid().diffHunk(null)),
                Arguments.of("path", valid().path(null)),
                Arguments.of("commitId", valid().commitId(null)),
                Arguments.of("originalCommitId", valid().originalCommitId(null)),
                Arguments.of("body", valid().body(null)),
                Arguments.of("createdAt", valid().createdAt(null)),
                Arguments.of("updatedAt", valid().updatedAt(null)),
                Arguments.of("htmlUrl", valid().htmlUrl(null)),
                Arguments.of("pullRequestUrl", valid().pullRequestUrl(null)),
                Arguments.of("authorAssociation", valid().authorAssociation(null)),
                Arguments.of("links", valid().links(null)));
    }

    @MethodSource("requiredComponents")
    @ParameterizedTest(name = "{0}")
    void constructor_shouldRefuseNull_whenARequiredComponentIsNull(
            final String component, final GitHubPullRequestReviewCommentBuilder builder) {
        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining(component);
    }
}
