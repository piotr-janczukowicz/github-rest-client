package io.github.piotr_janczukowicz.github.api.deployments;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.json.OptionalNull;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitHubCreateOrUpdateEnvironmentPayloadTest {

    @Test
    void constructor_shouldRefuse_whenWaitTimerIsBelowTheMinimum() {
        final GitHubCreateOrUpdateEnvironmentPayloadBuilder builder =
                GitHubCreateOrUpdateEnvironmentPayloadBuilder.builder(
                                DeploymentsCatalogFixtures.createOrUpdateEnvironmentPayload())
                        .waitTimer(-1);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void constructor_shouldAccept_whenWaitTimerIsTheMinimum() {
        final GitHubCreateOrUpdateEnvironmentPayloadBuilder builder =
                GitHubCreateOrUpdateEnvironmentPayloadBuilder.builder(
                                DeploymentsCatalogFixtures.createOrUpdateEnvironmentPayload())
                        .waitTimer(0);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isNull();
    }

    @Test
    void constructor_shouldRefuse_whenWaitTimerIsAboveTheMaximum() {
        final GitHubCreateOrUpdateEnvironmentPayloadBuilder builder =
                GitHubCreateOrUpdateEnvironmentPayloadBuilder.builder(
                                DeploymentsCatalogFixtures.createOrUpdateEnvironmentPayload())
                        .waitTimer(43_201);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void constructor_shouldAccept_whenWaitTimerIsTheMaximum() {
        final GitHubCreateOrUpdateEnvironmentPayloadBuilder builder =
                GitHubCreateOrUpdateEnvironmentPayloadBuilder.builder(
                                DeploymentsCatalogFixtures.createOrUpdateEnvironmentPayload())
                        .waitTimer(43_200);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isNull();
    }

    @Test
    void constructor_shouldRefuse_whenReviewersHasTooManyItems() {
        final GitHubCreateOrUpdateEnvironmentPayloadBuilder builder =
                GitHubCreateOrUpdateEnvironmentPayloadBuilder.builder(
                                DeploymentsCatalogFixtures.createOrUpdateEnvironmentPayload())
                        .reviewers(OptionalNull.of(List.of(
                                DeploymentsCatalogFixtures.createOrUpdateEnvironmentReviewerPayload(),
                                DeploymentsCatalogFixtures.createOrUpdateEnvironmentReviewerPayload(),
                                DeploymentsCatalogFixtures.createOrUpdateEnvironmentReviewerPayload(),
                                DeploymentsCatalogFixtures.createOrUpdateEnvironmentReviewerPayload(),
                                DeploymentsCatalogFixtures.createOrUpdateEnvironmentReviewerPayload(),
                                DeploymentsCatalogFixtures.createOrUpdateEnvironmentReviewerPayload(),
                                DeploymentsCatalogFixtures.createOrUpdateEnvironmentReviewerPayload())));

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void constructor_shouldCopyReviewers_whenSourceChanges() {
        final List<GitHubCreateOrUpdateEnvironmentReviewerPayload> source =
                new ArrayList<>(List.of(DeploymentsCatalogFixtures.createOrUpdateEnvironmentReviewerPayload()));
        final GitHubCreateOrUpdateEnvironmentPayload value = GitHubCreateOrUpdateEnvironmentPayloadBuilder.builder(
                        DeploymentsCatalogFixtures.createOrUpdateEnvironmentPayload())
                .reviewers(OptionalNull.of(source))
                .build();

        source.clear();

        assertThat(value.reviewers())
                .isEqualTo(OptionalNull.of(
                        List.of(DeploymentsCatalogFixtures.createOrUpdateEnvironmentReviewerPayload())));
    }

    @Test
    void constructor_shouldKeepReviewersCleared_whenReviewersIsOfNull() {
        final GitHubCreateOrUpdateEnvironmentPayload value = GitHubCreateOrUpdateEnvironmentPayloadBuilder.builder(
                        DeploymentsCatalogFixtures.createOrUpdateEnvironmentPayload())
                .reviewers(OptionalNull.ofNull())
                .build();

        assertThat(value.reviewers()).isEqualTo(OptionalNull.ofNull());
    }

    @Test
    void constructor_shouldLeaveReviewersNull_whenReviewersIsNull() {
        final GitHubCreateOrUpdateEnvironmentPayload value = GitHubCreateOrUpdateEnvironmentPayloadBuilder.builder(
                        DeploymentsCatalogFixtures.createOrUpdateEnvironmentPayload())
                .reviewers(null)
                .build();

        assertThat(value.reviewers()).isNull();
    }
}
