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
class GitHubGlobalAdvisoryTest {

    private static GitHubGlobalAdvisoryBuilder valid() {
        return GitHubGlobalAdvisoryBuilder.builder(SecurityAdvisoriesCatalogFixtures.globalAdvisory());
    }

    private static Stream<Arguments> requiredComponents() {
        return Stream.of(
                Arguments.of("ghsaId", valid().ghsaId(null)),
                Arguments.of("url", valid().url(null)),
                Arguments.of("htmlUrl", valid().htmlUrl(null)),
                Arguments.of("summary", valid().summary(null)),
                Arguments.of("type", valid().type(null)),
                Arguments.of("severity", valid().severity(null)),
                Arguments.of("publishedAt", valid().publishedAt(null)),
                Arguments.of("updatedAt", valid().updatedAt(null)));
    }

    @MethodSource("requiredComponents")
    @ParameterizedTest(name = "{0}")
    void constructor_shouldRefuseNull_whenARequiredComponentIsNull(
            final String component, final GitHubGlobalAdvisoryBuilder builder) {
        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining(component);
    }

    @Test
    void constructor_shouldRefuse_whenSummaryIsTooLong() {
        final GitHubGlobalAdvisoryBuilder builder = GitHubGlobalAdvisoryBuilder.builder(
                        SecurityAdvisoriesCatalogFixtures.globalAdvisory())
                .summary("x".repeat(1025));

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void constructor_shouldAccept_whenSummaryHasTheMaximumLength() {
        final GitHubGlobalAdvisoryBuilder builder = GitHubGlobalAdvisoryBuilder.builder(
                        SecurityAdvisoriesCatalogFixtures.globalAdvisory())
                .summary("x".repeat(1024));

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isNull();
    }

    @Test
    void constructor_shouldRefuse_whenDescriptionIsTooLong() {
        final GitHubGlobalAdvisoryBuilder builder = GitHubGlobalAdvisoryBuilder.builder(
                        SecurityAdvisoriesCatalogFixtures.globalAdvisory())
                .description("x".repeat(65_536));

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void constructor_shouldAccept_whenDescriptionHasTheMaximumLength() {
        final GitHubGlobalAdvisoryBuilder builder = GitHubGlobalAdvisoryBuilder.builder(
                        SecurityAdvisoriesCatalogFixtures.globalAdvisory())
                .description("x".repeat(65_535));

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isNull();
    }
}
