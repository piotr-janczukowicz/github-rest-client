package io.github.piotr_janczukowicz.github.api.codespaces;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class GitHubCreateCodespaceWithRepoForAuthenticatedUserPayloadTest {

    @Test
    void constructor_shouldRefuse_whenRetentionPeriodMinutesIsBelowTheMinimum() {
        final GitHubCreateCodespaceWithRepoForAuthenticatedUserPayloadBuilder builder =
                GitHubCreateCodespaceWithRepoForAuthenticatedUserPayloadBuilder.builder(
                                CodespacesCatalogFixtures.createCodespaceWithRepoForAuthenticatedUserPayload())
                        .retentionPeriodMinutes(-1);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void constructor_shouldAccept_whenRetentionPeriodMinutesIsTheMinimum() {
        final GitHubCreateCodespaceWithRepoForAuthenticatedUserPayloadBuilder builder =
                GitHubCreateCodespaceWithRepoForAuthenticatedUserPayloadBuilder.builder(
                                CodespacesCatalogFixtures.createCodespaceWithRepoForAuthenticatedUserPayload())
                        .retentionPeriodMinutes(0);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isNull();
    }

    @Test
    void constructor_shouldRefuse_whenRetentionPeriodMinutesIsAboveTheMaximum() {
        final GitHubCreateCodespaceWithRepoForAuthenticatedUserPayloadBuilder builder =
                GitHubCreateCodespaceWithRepoForAuthenticatedUserPayloadBuilder.builder(
                                CodespacesCatalogFixtures.createCodespaceWithRepoForAuthenticatedUserPayload())
                        .retentionPeriodMinutes(43_201);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void constructor_shouldAccept_whenRetentionPeriodMinutesIsTheMaximum() {
        final GitHubCreateCodespaceWithRepoForAuthenticatedUserPayloadBuilder builder =
                GitHubCreateCodespaceWithRepoForAuthenticatedUserPayloadBuilder.builder(
                                CodespacesCatalogFixtures.createCodespaceWithRepoForAuthenticatedUserPayload())
                        .retentionPeriodMinutes(43_200);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isNull();
    }
}
