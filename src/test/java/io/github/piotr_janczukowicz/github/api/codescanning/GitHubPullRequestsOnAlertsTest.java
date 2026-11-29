package io.github.piotr_janczukowicz.github.api.codescanning;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.stream.Stream;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

@UnitTest
class GitHubPullRequestsOnAlertsTest {

    private static GitHubPullRequestsOnAlertsBuilder valid() {
        return GitHubPullRequestsOnAlertsBuilder.builder(CodeScanningCatalogFixtures.pullRequestsOnAlerts());
    }

    private static Stream<Arguments> requiredComponents() {
        return Stream.of(
                Arguments.of("repository", valid().repository(null)),
                Arguments.of("title", valid().title(null)),
                Arguments.of("state", valid().state(null)),
                Arguments.of("htmlUrl", valid().htmlUrl(null)),
                Arguments.of("url", valid().url(null)));
    }

    @MethodSource("requiredComponents")
    @ParameterizedTest(name = "{0}")
    void constructor_shouldRefuseNull_whenARequiredComponentIsNull(
            final String component, final GitHubPullRequestsOnAlertsBuilder builder) {
        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining(component);
    }
}
