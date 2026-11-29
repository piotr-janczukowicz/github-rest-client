package io.github.piotr_janczukowicz.github.api.dependabot;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.stream.Stream;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

@UnitTest
class GitHubDependabotAlertWithRepositoryTest {

    private static GitHubDependabotAlertWithRepositoryBuilder valid() {
        return GitHubDependabotAlertWithRepositoryBuilder.builder(
                DependabotCatalogFixtures.dependabotAlertWithRepository());
    }

    private static Stream<Arguments> requiredComponents() {
        return Stream.of(
                Arguments.of("state", valid().state(null)),
                Arguments.of("dependency", valid().dependency(null)),
                Arguments.of("securityAdvisory", valid().securityAdvisory(null)),
                Arguments.of("securityVulnerability", valid().securityVulnerability(null)),
                Arguments.of("url", valid().url(null)),
                Arguments.of("htmlUrl", valid().htmlUrl(null)),
                Arguments.of("createdAt", valid().createdAt(null)),
                Arguments.of("updatedAt", valid().updatedAt(null)),
                Arguments.of("repository", valid().repository(null)));
    }

    @MethodSource("requiredComponents")
    @ParameterizedTest(name = "{0}")
    void constructor_shouldRefuseNull_whenARequiredComponentIsNull(
            final String component, final GitHubDependabotAlertWithRepositoryBuilder builder) {
        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining(component);
    }

    @Test
    void constructor_shouldRefuse_whenDismissedCommentIsTooLong() {
        final GitHubDependabotAlertWithRepositoryBuilder builder = GitHubDependabotAlertWithRepositoryBuilder.builder(
                        DependabotCatalogFixtures.dependabotAlertWithRepository())
                .dismissedComment("x".repeat(281));

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void constructor_shouldAccept_whenDismissedCommentHasTheMaximumLength() {
        final GitHubDependabotAlertWithRepositoryBuilder builder = GitHubDependabotAlertWithRepositoryBuilder.builder(
                        DependabotCatalogFixtures.dependabotAlertWithRepository())
                .dismissedComment("x".repeat(280));

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isNull();
    }
}
