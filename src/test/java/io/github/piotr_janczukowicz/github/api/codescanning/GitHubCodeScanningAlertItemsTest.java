package io.github.piotr_janczukowicz.github.api.codescanning;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.stream.Stream;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

@UnitTest
class GitHubCodeScanningAlertItemsTest {

    private static GitHubCodeScanningAlertItemsBuilder valid() {
        return GitHubCodeScanningAlertItemsBuilder.builder(CodeScanningCatalogFixtures.codeScanningAlertItems());
    }

    private static Stream<Arguments> requiredComponents() {
        return Stream.of(
                Arguments.of("createdAt", valid().createdAt(null)),
                Arguments.of("url", valid().url(null)),
                Arguments.of("htmlUrl", valid().htmlUrl(null)),
                Arguments.of("instancesUrl", valid().instancesUrl(null)),
                Arguments.of("rule", valid().rule(null)),
                Arguments.of("tool", valid().tool(null)),
                Arguments.of("mostRecentInstance", valid().mostRecentInstance(null)));
    }

    @MethodSource("requiredComponents")
    @ParameterizedTest(name = "{0}")
    void constructor_shouldRefuseNull_whenARequiredComponentIsNull(
            final String component, final GitHubCodeScanningAlertItemsBuilder builder) {
        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining(component);
    }

    @Test
    void constructor_shouldRefuse_whenDismissedCommentIsTooLong() {
        final GitHubCodeScanningAlertItemsBuilder builder = GitHubCodeScanningAlertItemsBuilder.builder(
                        CodeScanningCatalogFixtures.codeScanningAlertItems())
                .dismissedComment("x".repeat(281));

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void constructor_shouldAccept_whenDismissedCommentHasTheMaximumLength() {
        final GitHubCodeScanningAlertItemsBuilder builder = GitHubCodeScanningAlertItemsBuilder.builder(
                        CodeScanningCatalogFixtures.codeScanningAlertItems())
                .dismissedComment("x".repeat(280));

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isNull();
    }
}
