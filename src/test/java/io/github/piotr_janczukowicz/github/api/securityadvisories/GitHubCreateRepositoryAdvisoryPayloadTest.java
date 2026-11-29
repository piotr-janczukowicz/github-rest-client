package io.github.piotr_janczukowicz.github.api.securityadvisories;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.json.OptionalNull;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Stream;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

@UnitTest
class GitHubCreateRepositoryAdvisoryPayloadTest {

    private static GitHubCreateRepositoryAdvisoryPayloadBuilder valid() {
        return GitHubCreateRepositoryAdvisoryPayloadBuilder.builder(
                SecurityAdvisoriesCatalogFixtures.createRepositoryAdvisoryPayload());
    }

    private static Stream<Arguments> requiredComponents() {
        return Stream.of(
                Arguments.of("summary", valid().summary(null)),
                Arguments.of("description", valid().description(null)),
                Arguments.of("vulnerabilities", valid().vulnerabilities(null)));
    }

    @MethodSource("requiredComponents")
    @ParameterizedTest(name = "{0}")
    void constructor_shouldRefuseNull_whenARequiredComponentIsNull(
            final String component, final GitHubCreateRepositoryAdvisoryPayloadBuilder builder) {
        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining(component);
    }

    @Test
    void constructor_shouldRefuse_whenSummaryIsTooLong() {
        final GitHubCreateRepositoryAdvisoryPayloadBuilder builder =
                GitHubCreateRepositoryAdvisoryPayloadBuilder.builder(
                                SecurityAdvisoriesCatalogFixtures.createRepositoryAdvisoryPayload())
                        .summary("x".repeat(1025));

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void constructor_shouldAccept_whenSummaryHasTheMaximumLength() {
        final GitHubCreateRepositoryAdvisoryPayloadBuilder builder =
                GitHubCreateRepositoryAdvisoryPayloadBuilder.builder(
                                SecurityAdvisoriesCatalogFixtures.createRepositoryAdvisoryPayload())
                        .summary("x".repeat(1024));

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isNull();
    }

    @Test
    void constructor_shouldRefuse_whenDescriptionIsTooLong() {
        final GitHubCreateRepositoryAdvisoryPayloadBuilder builder =
                GitHubCreateRepositoryAdvisoryPayloadBuilder.builder(
                                SecurityAdvisoriesCatalogFixtures.createRepositoryAdvisoryPayload())
                        .description("x".repeat(65_536));

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void constructor_shouldAccept_whenDescriptionHasTheMaximumLength() {
        final GitHubCreateRepositoryAdvisoryPayloadBuilder builder =
                GitHubCreateRepositoryAdvisoryPayloadBuilder.builder(
                                SecurityAdvisoriesCatalogFixtures.createRepositoryAdvisoryPayload())
                        .description("x".repeat(65_535));

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isNull();
    }

    @Test
    void constructor_shouldCopyVulnerabilities_whenSourceChanges() {
        final List<GitHubRepositoryAdvisoryVulnerabilityPayload> source =
                new ArrayList<>(List.of(SecurityAdvisoriesCatalogFixtures.repositoryAdvisoryVulnerabilityPayload()));
        final GitHubCreateRepositoryAdvisoryPayload value = GitHubCreateRepositoryAdvisoryPayloadBuilder.builder(
                        SecurityAdvisoriesCatalogFixtures.createRepositoryAdvisoryPayload())
                .vulnerabilities(source)
                .build();

        source.clear();

        assertThat(value.vulnerabilities())
                .isEqualTo(List.of(SecurityAdvisoriesCatalogFixtures.repositoryAdvisoryVulnerabilityPayload()));
    }

    @Test
    void constructor_shouldCopyCweIds_whenSourceChanges() {
        final List<String> source = new ArrayList<>(List.of("item-0"));
        final GitHubCreateRepositoryAdvisoryPayload value = GitHubCreateRepositoryAdvisoryPayloadBuilder.builder(
                        SecurityAdvisoriesCatalogFixtures.createRepositoryAdvisoryPayload())
                .cweIds(OptionalNull.of(source))
                .build();

        source.clear();

        assertThat(value.cweIds()).isEqualTo(OptionalNull.of(List.of("item-0")));
    }

    @Test
    void constructor_shouldKeepCweIdsCleared_whenCweIdsIsOfNull() {
        final GitHubCreateRepositoryAdvisoryPayload value = GitHubCreateRepositoryAdvisoryPayloadBuilder.builder(
                        SecurityAdvisoriesCatalogFixtures.createRepositoryAdvisoryPayload())
                .cweIds(OptionalNull.ofNull())
                .build();

        assertThat(value.cweIds()).isEqualTo(OptionalNull.ofNull());
    }

    @Test
    void constructor_shouldLeaveCweIdsNull_whenCweIdsIsNull() {
        final GitHubCreateRepositoryAdvisoryPayload value = GitHubCreateRepositoryAdvisoryPayloadBuilder.builder(
                        SecurityAdvisoriesCatalogFixtures.createRepositoryAdvisoryPayload())
                .cweIds(null)
                .build();

        assertThat(value.cweIds()).isNull();
    }

    @Test
    void constructor_shouldCopyCredits_whenSourceChanges() {
        final List<GitHubRepositoryAdvisoryCreditPayload> source =
                new ArrayList<>(List.of(SecurityAdvisoriesCatalogFixtures.repositoryAdvisoryCreditPayload()));
        final GitHubCreateRepositoryAdvisoryPayload value = GitHubCreateRepositoryAdvisoryPayloadBuilder.builder(
                        SecurityAdvisoriesCatalogFixtures.createRepositoryAdvisoryPayload())
                .credits(OptionalNull.of(source))
                .build();

        source.clear();

        assertThat(value.credits())
                .isEqualTo(
                        OptionalNull.of(List.of(SecurityAdvisoriesCatalogFixtures.repositoryAdvisoryCreditPayload())));
    }

    @Test
    void constructor_shouldKeepCreditsCleared_whenCreditsIsOfNull() {
        final GitHubCreateRepositoryAdvisoryPayload value = GitHubCreateRepositoryAdvisoryPayloadBuilder.builder(
                        SecurityAdvisoriesCatalogFixtures.createRepositoryAdvisoryPayload())
                .credits(OptionalNull.ofNull())
                .build();

        assertThat(value.credits()).isEqualTo(OptionalNull.ofNull());
    }

    @Test
    void constructor_shouldLeaveCreditsNull_whenCreditsIsNull() {
        final GitHubCreateRepositoryAdvisoryPayload value = GitHubCreateRepositoryAdvisoryPayloadBuilder.builder(
                        SecurityAdvisoriesCatalogFixtures.createRepositoryAdvisoryPayload())
                .credits(null)
                .build();

        assertThat(value.credits()).isNull();
    }
}
