package io.github.piotr_janczukowicz.github.api.pullrequests;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.Map;
import org.junit.jupiter.api.Test;

@UnitTest
class GitHubListPullRequestArtifactsFilterTest {

    @Test
    void constructor_shouldRefuse_whenCommitOidIsTooShort() {
        final GitHubListPullRequestArtifactsFilterBuilder builder = GitHubListPullRequestArtifactsFilterBuilder.builder(
                        GitHubListPullRequestArtifactsFilterBuilder.builder()
                                .commitOid("current")
                                .build())
                .commitOid("");

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void constructor_shouldRefuse_whenCommitOidIsTooLong() {
        final GitHubListPullRequestArtifactsFilterBuilder builder = GitHubListPullRequestArtifactsFilterBuilder.builder(
                        GitHubListPullRequestArtifactsFilterBuilder.builder()
                                .commitOid("current")
                                .build())
                .commitOid("current" + "x".repeat(58));

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void constructor_shouldRefuse_whenCommitOidDoesNotMatchThePattern() {
        final GitHubListPullRequestArtifactsFilterBuilder builder = GitHubListPullRequestArtifactsFilterBuilder.builder(
                        GitHubListPullRequestArtifactsFilterBuilder.builder()
                                .commitOid("current")
                                .build())
                .commitOid("x");

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("commitOid");
    }

    @Test
    void toQueryParameters_shouldHoldEveryGivenParameterUnderItsWireName() {
        final GitHubListPullRequestArtifactsFilter filter = GitHubListPullRequestArtifactsFilterBuilder.builder()
                .commitOid("current")
                .build();

        final Map<String, String> query = filter.toQueryParameters();

        assertThat(query).containsExactly(Map.entry("commit_oid", "current"));
    }

    @Test
    void toQueryParameters_shouldBeEmpty_whenNoParameterIsSet() {
        final GitHubListPullRequestArtifactsFilter filter = GitHubListPullRequestArtifactsFilter.empty();

        final Map<String, String> query = filter.toQueryParameters();

        assertThat(query).isEmpty();
    }
}
