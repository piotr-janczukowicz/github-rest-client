package io.github.piotr_janczukowicz.github.api.issues;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class GitHubGetIssueArtifactResponseWithVersionsTest {

    @Test
    void constructor_shouldRefuseNull_whenArtifactIsNull() {
        final GitHubGetIssueArtifactResponseWithVersionsBuilder builder =
                GitHubGetIssueArtifactResponseWithVersionsBuilder.builder(
                                IssuesCatalogFixtures.getIssueArtifactResponseWithVersions())
                        .artifact(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("artifact");
    }

    @Test
    void constructor_shouldRefuse_whenTotalCountIsBelowTheMinimum() {
        final GitHubGetIssueArtifactResponseWithVersionsBuilder builder =
                GitHubGetIssueArtifactResponseWithVersionsBuilder.builder(
                                IssuesCatalogFixtures.getIssueArtifactResponseWithVersions())
                        .totalCount(-1);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void constructor_shouldAccept_whenTotalCountIsTheMinimum() {
        final GitHubGetIssueArtifactResponseWithVersionsBuilder builder =
                GitHubGetIssueArtifactResponseWithVersionsBuilder.builder(
                                IssuesCatalogFixtures.getIssueArtifactResponseWithVersions())
                        .totalCount(0);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isNull();
    }

    @Test
    void constructor_shouldRefuseNull_whenVersionsIsNull() {
        final GitHubGetIssueArtifactResponseWithVersionsBuilder builder =
                GitHubGetIssueArtifactResponseWithVersionsBuilder.builder(
                                IssuesCatalogFixtures.getIssueArtifactResponseWithVersions())
                        .versions(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("versions");
    }
}
