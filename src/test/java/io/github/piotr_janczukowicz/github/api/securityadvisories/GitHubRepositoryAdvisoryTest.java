package io.github.piotr_janczukowicz.github.api.securityadvisories;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.stream.Stream;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

@UnitTest
class GitHubRepositoryAdvisoryTest {

    private static GitHubRepositoryAdvisoryBuilder valid() {
        return GitHubRepositoryAdvisoryBuilder.builder(SecurityAdvisoriesCatalogFixtures.repositoryAdvisory());
    }

    private static Stream<Arguments> requiredComponents() {
        return Stream.of(
                Arguments.of("ghsaId", valid().ghsaId(null)),
                Arguments.of("url", valid().url(null)),
                Arguments.of("htmlUrl", valid().htmlUrl(null)),
                Arguments.of("summary", valid().summary(null)),
                Arguments.of("identifiers", valid().identifiers(null)),
                Arguments.of("state", valid().state(null)));
    }

    @MethodSource("requiredComponents")
    @ParameterizedTest(name = "{0}")
    void constructor_shouldRefuseNull_whenARequiredComponentIsNull(
            final String component, final GitHubRepositoryAdvisoryBuilder builder) {
        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining(component);
    }

    @Test
    void constructor_shouldRefuse_whenSummaryIsTooLong() {
        final GitHubRepositoryAdvisoryBuilder builder = GitHubRepositoryAdvisoryBuilder.builder(
                        SecurityAdvisoriesCatalogFixtures.repositoryAdvisory())
                .summary("x".repeat(1025));

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void constructor_shouldAccept_whenSummaryHasTheMaximumLength() {
        final GitHubRepositoryAdvisoryBuilder builder = GitHubRepositoryAdvisoryBuilder.builder(
                        SecurityAdvisoriesCatalogFixtures.repositoryAdvisory())
                .summary("x".repeat(1024));

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isNull();
    }

    @Test
    void constructor_shouldRefuse_whenDescriptionIsTooLong() {
        final GitHubRepositoryAdvisoryBuilder builder = GitHubRepositoryAdvisoryBuilder.builder(
                        SecurityAdvisoriesCatalogFixtures.repositoryAdvisory())
                .description("x".repeat(65_536));

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void constructor_shouldAccept_whenDescriptionHasTheMaximumLength() {
        final GitHubRepositoryAdvisoryBuilder builder = GitHubRepositoryAdvisoryBuilder.builder(
                        SecurityAdvisoriesCatalogFixtures.repositoryAdvisory())
                .description("x".repeat(65_535));

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isNull();
    }
}
