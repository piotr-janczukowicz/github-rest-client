package io.github.piotr_janczukowicz.github.api.securityadvisories;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.json.OptionalNull;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitHubUpdateRepositoryAdvisoryPayloadTest {

    @Test
    void constructor_shouldRefuse_whenSummaryIsTooLong() {
        final GitHubUpdateRepositoryAdvisoryPayloadBuilder builder =
                GitHubUpdateRepositoryAdvisoryPayloadBuilder.builder(
                                SecurityAdvisoriesCatalogFixtures.updateRepositoryAdvisoryPayload())
                        .summary("x".repeat(1025));

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void constructor_shouldAccept_whenSummaryHasTheMaximumLength() {
        final GitHubUpdateRepositoryAdvisoryPayloadBuilder builder =
                GitHubUpdateRepositoryAdvisoryPayloadBuilder.builder(
                                SecurityAdvisoriesCatalogFixtures.updateRepositoryAdvisoryPayload())
                        .summary("x".repeat(1024));

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isNull();
    }

    @Test
    void constructor_shouldRefuse_whenDescriptionIsTooLong() {
        final GitHubUpdateRepositoryAdvisoryPayloadBuilder builder =
                GitHubUpdateRepositoryAdvisoryPayloadBuilder.builder(
                                SecurityAdvisoriesCatalogFixtures.updateRepositoryAdvisoryPayload())
                        .description("x".repeat(65_536));

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void constructor_shouldAccept_whenDescriptionHasTheMaximumLength() {
        final GitHubUpdateRepositoryAdvisoryPayloadBuilder builder =
                GitHubUpdateRepositoryAdvisoryPayloadBuilder.builder(
                                SecurityAdvisoriesCatalogFixtures.updateRepositoryAdvisoryPayload())
                        .description("x".repeat(65_535));

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isNull();
    }

    @Test
    void constructor_shouldCopyVulnerabilities_whenSourceChanges() {
        final List<GitHubRepositoryAdvisoryVulnerabilityPayload> source =
                new ArrayList<>(List.of(SecurityAdvisoriesCatalogFixtures.repositoryAdvisoryVulnerabilityPayload()));
        final GitHubUpdateRepositoryAdvisoryPayload value = GitHubUpdateRepositoryAdvisoryPayloadBuilder.builder(
                        SecurityAdvisoriesCatalogFixtures.updateRepositoryAdvisoryPayload())
                .vulnerabilities(source)
                .build();

        source.clear();

        assertThat(value.vulnerabilities())
                .isEqualTo(List.of(SecurityAdvisoriesCatalogFixtures.repositoryAdvisoryVulnerabilityPayload()));
    }

    @Test
    void constructor_shouldCopyCweIds_whenSourceChanges() {
        final List<String> source = new ArrayList<>(List.of("item-0"));
        final GitHubUpdateRepositoryAdvisoryPayload value = GitHubUpdateRepositoryAdvisoryPayloadBuilder.builder(
                        SecurityAdvisoriesCatalogFixtures.updateRepositoryAdvisoryPayload())
                .cweIds(OptionalNull.of(source))
                .build();

        source.clear();

        assertThat(value.cweIds()).isEqualTo(OptionalNull.of(List.of("item-0")));
    }

    @Test
    void constructor_shouldKeepCweIdsCleared_whenCweIdsIsOfNull() {
        final GitHubUpdateRepositoryAdvisoryPayload value = GitHubUpdateRepositoryAdvisoryPayloadBuilder.builder(
                        SecurityAdvisoriesCatalogFixtures.updateRepositoryAdvisoryPayload())
                .cweIds(OptionalNull.ofNull())
                .build();

        assertThat(value.cweIds()).isEqualTo(OptionalNull.ofNull());
    }

    @Test
    void constructor_shouldLeaveCweIdsNull_whenCweIdsIsNull() {
        final GitHubUpdateRepositoryAdvisoryPayload value = GitHubUpdateRepositoryAdvisoryPayloadBuilder.builder(
                        SecurityAdvisoriesCatalogFixtures.updateRepositoryAdvisoryPayload())
                .cweIds(null)
                .build();

        assertThat(value.cweIds()).isNull();
    }

    @Test
    void constructor_shouldCopyCredits_whenSourceChanges() {
        final List<GitHubRepositoryAdvisoryCreditPayload> source =
                new ArrayList<>(List.of(SecurityAdvisoriesCatalogFixtures.repositoryAdvisoryCreditPayload()));
        final GitHubUpdateRepositoryAdvisoryPayload value = GitHubUpdateRepositoryAdvisoryPayloadBuilder.builder(
                        SecurityAdvisoriesCatalogFixtures.updateRepositoryAdvisoryPayload())
                .credits(OptionalNull.of(source))
                .build();

        source.clear();

        assertThat(value.credits())
                .isEqualTo(
                        OptionalNull.of(List.of(SecurityAdvisoriesCatalogFixtures.repositoryAdvisoryCreditPayload())));
    }

    @Test
    void constructor_shouldKeepCreditsCleared_whenCreditsIsOfNull() {
        final GitHubUpdateRepositoryAdvisoryPayload value = GitHubUpdateRepositoryAdvisoryPayloadBuilder.builder(
                        SecurityAdvisoriesCatalogFixtures.updateRepositoryAdvisoryPayload())
                .credits(OptionalNull.ofNull())
                .build();

        assertThat(value.credits()).isEqualTo(OptionalNull.ofNull());
    }

    @Test
    void constructor_shouldLeaveCreditsNull_whenCreditsIsNull() {
        final GitHubUpdateRepositoryAdvisoryPayload value = GitHubUpdateRepositoryAdvisoryPayloadBuilder.builder(
                        SecurityAdvisoriesCatalogFixtures.updateRepositoryAdvisoryPayload())
                .credits(null)
                .build();

        assertThat(value.credits()).isNull();
    }

    @Test
    void constructor_shouldCopyCollaboratingUsers_whenSourceChanges() {
        final List<String> source = new ArrayList<>(List.of("item-0"));
        final GitHubUpdateRepositoryAdvisoryPayload value = GitHubUpdateRepositoryAdvisoryPayloadBuilder.builder(
                        SecurityAdvisoriesCatalogFixtures.updateRepositoryAdvisoryPayload())
                .collaboratingUsers(OptionalNull.of(source))
                .build();

        source.clear();

        assertThat(value.collaboratingUsers()).isEqualTo(OptionalNull.of(List.of("item-0")));
    }

    @Test
    void constructor_shouldKeepCollaboratingUsersCleared_whenCollaboratingUsersIsOfNull() {
        final GitHubUpdateRepositoryAdvisoryPayload value = GitHubUpdateRepositoryAdvisoryPayloadBuilder.builder(
                        SecurityAdvisoriesCatalogFixtures.updateRepositoryAdvisoryPayload())
                .collaboratingUsers(OptionalNull.ofNull())
                .build();

        assertThat(value.collaboratingUsers()).isEqualTo(OptionalNull.ofNull());
    }

    @Test
    void constructor_shouldLeaveCollaboratingUsersNull_whenCollaboratingUsersIsNull() {
        final GitHubUpdateRepositoryAdvisoryPayload value = GitHubUpdateRepositoryAdvisoryPayloadBuilder.builder(
                        SecurityAdvisoriesCatalogFixtures.updateRepositoryAdvisoryPayload())
                .collaboratingUsers(null)
                .build();

        assertThat(value.collaboratingUsers()).isNull();
    }

    @Test
    void constructor_shouldCopyCollaboratingTeams_whenSourceChanges() {
        final List<String> source = new ArrayList<>(List.of("item-0"));
        final GitHubUpdateRepositoryAdvisoryPayload value = GitHubUpdateRepositoryAdvisoryPayloadBuilder.builder(
                        SecurityAdvisoriesCatalogFixtures.updateRepositoryAdvisoryPayload())
                .collaboratingTeams(OptionalNull.of(source))
                .build();

        source.clear();

        assertThat(value.collaboratingTeams()).isEqualTo(OptionalNull.of(List.of("item-0")));
    }

    @Test
    void constructor_shouldKeepCollaboratingTeamsCleared_whenCollaboratingTeamsIsOfNull() {
        final GitHubUpdateRepositoryAdvisoryPayload value = GitHubUpdateRepositoryAdvisoryPayloadBuilder.builder(
                        SecurityAdvisoriesCatalogFixtures.updateRepositoryAdvisoryPayload())
                .collaboratingTeams(OptionalNull.ofNull())
                .build();

        assertThat(value.collaboratingTeams()).isEqualTo(OptionalNull.ofNull());
    }

    @Test
    void constructor_shouldLeaveCollaboratingTeamsNull_whenCollaboratingTeamsIsNull() {
        final GitHubUpdateRepositoryAdvisoryPayload value = GitHubUpdateRepositoryAdvisoryPayloadBuilder.builder(
                        SecurityAdvisoriesCatalogFixtures.updateRepositoryAdvisoryPayload())
                .collaboratingTeams(null)
                .build();

        assertThat(value.collaboratingTeams()).isNull();
    }
}
